package com.google.android.exoplayer2.text.webvtt;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.span.HorizontalTextInVerticalContextSpan;
import com.google.android.exoplayer2.text.span.RubySpan;
import com.google.android.exoplayer2.text.span.SpanUtil;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.hyphenate.util.HanziToPinyin;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class WebvttCueParser {
    private static final char CHAR_AMPERSAND = '&';
    private static final char CHAR_GREATER_THAN = '>';
    private static final char CHAR_LESS_THAN = '<';
    private static final char CHAR_SEMI_COLON = ';';
    private static final char CHAR_SLASH = '/';
    private static final char CHAR_SPACE = ' ';
    public static final Pattern CUE_HEADER_PATTERN = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");
    private static final Pattern CUE_SETTING_PATTERN = Pattern.compile("(\\S+?):(\\S+)");
    private static final Map<String, Integer> DEFAULT_BACKGROUND_COLORS;
    static final float DEFAULT_POSITION = 0.5f;
    private static final Map<String, Integer> DEFAULT_TEXT_COLORS;
    private static final String ENTITY_AMPERSAND = "amp";
    private static final String ENTITY_GREATER_THAN = "gt";
    private static final String ENTITY_LESS_THAN = "lt";
    private static final String ENTITY_NON_BREAK_SPACE = "nbsp";
    private static final int STYLE_BOLD = 1;
    private static final int STYLE_ITALIC = 2;
    private static final String TAG = "WebvttCueParser";
    private static final String TAG_BOLD = "b";
    private static final String TAG_CLASS = "c";
    private static final String TAG_ITALIC = "i";
    private static final String TAG_LANG = "lang";
    private static final String TAG_RUBY = "ruby";
    private static final String TAG_RUBY_TEXT = "rt";
    private static final String TAG_UNDERLINE = "u";
    private static final String TAG_VOICE = "v";
    private static final int TEXT_ALIGNMENT_CENTER = 2;
    private static final int TEXT_ALIGNMENT_END = 3;
    private static final int TEXT_ALIGNMENT_LEFT = 4;
    private static final int TEXT_ALIGNMENT_RIGHT = 5;
    private static final int TEXT_ALIGNMENT_START = 1;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        hashMap.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        hashMap.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        hashMap.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        hashMap.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        hashMap.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        hashMap.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        hashMap.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        DEFAULT_TEXT_COLORS = Collections.unmodifiableMap(hashMap);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        hashMap2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        hashMap2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        hashMap2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        hashMap2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        hashMap2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        hashMap2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        hashMap2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        DEFAULT_BACKGROUND_COLORS = Collections.unmodifiableMap(hashMap2);
    }

    public static WebvttCueInfo parseCue(ParsableByteArray webvttData, List<WebvttCssStyle> styles) {
        String readLine = webvttData.readLine();
        if (readLine == null) {
            return null;
        }
        Pattern pattern = CUE_HEADER_PATTERN;
        Matcher matcher = pattern.matcher(readLine);
        if (matcher.matches()) {
            return parseCue(null, matcher, webvttData, styles);
        }
        String readLine2 = webvttData.readLine();
        if (readLine2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(readLine2);
        if (matcher2.matches()) {
            return parseCue(readLine.trim(), matcher2, webvttData, styles);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Cue.Builder parseCueSettingsList(String cueSettingsList) {
        WebvttCueInfoBuilder webvttCueInfoBuilder = new WebvttCueInfoBuilder();
        parseCueSettingsList(cueSettingsList, webvttCueInfoBuilder);
        return webvttCueInfoBuilder.toCueBuilder();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Cue newCueForText(CharSequence text) {
        WebvttCueInfoBuilder webvttCueInfoBuilder = new WebvttCueInfoBuilder();
        webvttCueInfoBuilder.text = text;
        return webvttCueInfoBuilder.toCueBuilder().build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static SpannedString parseCueText(String id, String markup, List<WebvttCssStyle> styles) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < markup.length()) {
            char charAt = markup.charAt(i);
            if (charAt == '&') {
                i++;
                int indexOf = markup.indexOf(59, i);
                int indexOf2 = markup.indexOf(32, i);
                if (indexOf == -1) {
                    indexOf = indexOf2;
                } else if (indexOf2 != -1) {
                    indexOf = Math.min(indexOf, indexOf2);
                }
                if (indexOf != -1) {
                    applyEntity(markup.substring(i, indexOf), spannableStringBuilder);
                    if (indexOf == indexOf2) {
                        spannableStringBuilder.append((CharSequence) HanziToPinyin.Token.SEPARATOR);
                    }
                    i = indexOf + 1;
                } else {
                    spannableStringBuilder.append(charAt);
                }
            } else if (charAt == '<') {
                int i2 = i + 1;
                if (i2 < markup.length()) {
                    boolean z = markup.charAt(i2) == '/';
                    i2 = findEndOfTag(markup, i2);
                    int i3 = i2 - 2;
                    boolean z2 = markup.charAt(i3) == '/';
                    int i4 = i + (z ? 2 : 1);
                    if (!z2) {
                        i3 = i2 - 1;
                    }
                    String substring = markup.substring(i4, i3);
                    if (!substring.trim().isEmpty()) {
                        String tagName = getTagName(substring);
                        if (isSupportedTag(tagName)) {
                            if (z) {
                                while (!arrayDeque.isEmpty()) {
                                    StartTag startTag = (StartTag) arrayDeque.pop();
                                    applySpansForTag(id, startTag, arrayList, spannableStringBuilder, styles);
                                    if (!arrayDeque.isEmpty()) {
                                        arrayList.add(new Element(startTag, spannableStringBuilder.length()));
                                    } else {
                                        arrayList.clear();
                                    }
                                    if (startTag.name.equals(tagName)) {
                                        break;
                                    }
                                }
                            } else if (!z2) {
                                arrayDeque.push(StartTag.buildStartTag(substring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i = i2;
            } else {
                spannableStringBuilder.append(charAt);
                i++;
            }
        }
        while (!arrayDeque.isEmpty()) {
            applySpansForTag(id, (StartTag) arrayDeque.pop(), arrayList, spannableStringBuilder, styles);
        }
        applySpansForTag(id, StartTag.buildWholeCueVirtualTag(), Collections.emptyList(), spannableStringBuilder, styles);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    private static WebvttCueInfo parseCue(String id, Matcher cueHeaderMatcher, ParsableByteArray webvttData, List<WebvttCssStyle> styles) {
        WebvttCueInfoBuilder webvttCueInfoBuilder = new WebvttCueInfoBuilder();
        try {
            webvttCueInfoBuilder.startTimeUs = WebvttParserUtil.parseTimestampUs((String) Assertions.checkNotNull(cueHeaderMatcher.group(1)));
            webvttCueInfoBuilder.endTimeUs = WebvttParserUtil.parseTimestampUs((String) Assertions.checkNotNull(cueHeaderMatcher.group(2)));
            parseCueSettingsList((String) Assertions.checkNotNull(cueHeaderMatcher.group(3)), webvttCueInfoBuilder);
            StringBuilder sb = new StringBuilder();
            String readLine = webvttData.readLine();
            while (!TextUtils.isEmpty(readLine)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(readLine.trim());
                readLine = webvttData.readLine();
            }
            webvttCueInfoBuilder.text = parseCueText(id, sb.toString(), styles);
            return webvttCueInfoBuilder.build();
        } catch (NumberFormatException unused) {
            String valueOf = String.valueOf(cueHeaderMatcher.group());
            Log.w(TAG, valueOf.length() != 0 ? "Skipping cue with bad header: ".concat(valueOf) : new String("Skipping cue with bad header: "));
            return null;
        }
    }

    private static void parseCueSettingsList(String cueSettingsList, WebvttCueInfoBuilder builder) {
        Matcher matcher = CUE_SETTING_PATTERN.matcher(cueSettingsList);
        while (matcher.find()) {
            String str = (String) Assertions.checkNotNull(matcher.group(1));
            String str2 = (String) Assertions.checkNotNull(matcher.group(2));
            try {
                if ("line".equals(str)) {
                    parseLineAttribute(str2, builder);
                } else if ("align".equals(str)) {
                    builder.textAlignment = parseTextAlignment(str2);
                } else if ("position".equals(str)) {
                    parsePositionAttribute(str2, builder);
                } else if ("size".equals(str)) {
                    builder.size = WebvttParserUtil.parsePercentage(str2);
                } else if ("vertical".equals(str)) {
                    builder.verticalType = parseVerticalAttribute(str2);
                } else {
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 21 + String.valueOf(str2).length());
                    sb.append("Unknown cue setting ");
                    sb.append(str);
                    sb.append(":");
                    sb.append(str2);
                    Log.w(TAG, sb.toString());
                }
            } catch (NumberFormatException unused) {
                String valueOf = String.valueOf(matcher.group());
                Log.w(TAG, valueOf.length() != 0 ? "Skipping bad cue setting: ".concat(valueOf) : new String("Skipping bad cue setting: "));
            }
        }
    }

    private static void parseLineAttribute(String s, WebvttCueInfoBuilder builder) {
        int indexOf = s.indexOf(44);
        if (indexOf != -1) {
            builder.lineAnchor = parseLineAnchor(s.substring(indexOf + 1));
            s = s.substring(0, indexOf);
        }
        if (s.endsWith("%")) {
            builder.line = WebvttParserUtil.parsePercentage(s);
            builder.lineType = 0;
            return;
        }
        builder.line = Integer.parseInt(s);
        builder.lineType = 1;
    }

    private static int parseLineAnchor(String s) {
        s.hashCode();
        char c = 65535;
        switch (s.hashCode()) {
            case -1364013995:
                if (s.equals(TtmlNode.CENTER)) {
                    c = 0;
                    break;
                }
                break;
            case -1074341483:
                if (s.equals("middle")) {
                    c = 1;
                    break;
                }
                break;
            case 100571:
                if (s.equals(TtmlNode.END)) {
                    c = 2;
                    break;
                }
                break;
            case 109757538:
                if (s.equals(TtmlNode.START)) {
                    c = 3;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 0;
            default:
                String valueOf = String.valueOf(s);
                Log.w(TAG, valueOf.length() != 0 ? "Invalid anchor value: ".concat(valueOf) : new String("Invalid anchor value: "));
                return Integer.MIN_VALUE;
        }
    }

    private static void parsePositionAttribute(String s, WebvttCueInfoBuilder builder) {
        int indexOf = s.indexOf(44);
        if (indexOf != -1) {
            builder.positionAnchor = parsePositionAnchor(s.substring(indexOf + 1));
            s = s.substring(0, indexOf);
        }
        builder.position = WebvttParserUtil.parsePercentage(s);
    }

    private static int parsePositionAnchor(String s) {
        s.hashCode();
        char c = 65535;
        switch (s.hashCode()) {
            case -1842484672:
                if (s.equals("line-left")) {
                    c = 0;
                    break;
                }
                break;
            case -1364013995:
                if (s.equals(TtmlNode.CENTER)) {
                    c = 1;
                    break;
                }
                break;
            case -1276788989:
                if (s.equals("line-right")) {
                    c = 2;
                    break;
                }
                break;
            case -1074341483:
                if (s.equals("middle")) {
                    c = 3;
                    break;
                }
                break;
            case 100571:
                if (s.equals(TtmlNode.END)) {
                    c = 4;
                    break;
                }
                break;
            case 109757538:
                if (s.equals(TtmlNode.START)) {
                    c = 5;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 5:
                return 0;
            case 1:
            case 3:
                return 1;
            case 2:
            case 4:
                return 2;
            default:
                String valueOf = String.valueOf(s);
                Log.w(TAG, valueOf.length() != 0 ? "Invalid anchor value: ".concat(valueOf) : new String("Invalid anchor value: "));
                return Integer.MIN_VALUE;
        }
    }

    private static int parseVerticalAttribute(String s) {
        s.hashCode();
        if (s.equals("lr")) {
            return 2;
        }
        if (s.equals("rl")) {
            return 1;
        }
        String valueOf = String.valueOf(s);
        Log.w(TAG, valueOf.length() != 0 ? "Invalid 'vertical' value: ".concat(valueOf) : new String("Invalid 'vertical' value: "));
        return Integer.MIN_VALUE;
    }

    private static int parseTextAlignment(String s) {
        s.hashCode();
        char c = 65535;
        switch (s.hashCode()) {
            case -1364013995:
                if (s.equals(TtmlNode.CENTER)) {
                    c = 0;
                    break;
                }
                break;
            case -1074341483:
                if (s.equals("middle")) {
                    c = 1;
                    break;
                }
                break;
            case 100571:
                if (s.equals(TtmlNode.END)) {
                    c = 2;
                    break;
                }
                break;
            case 3317767:
                if (s.equals(TtmlNode.LEFT)) {
                    c = 3;
                    break;
                }
                break;
            case 108511772:
                if (s.equals(TtmlNode.RIGHT)) {
                    c = 4;
                    break;
                }
                break;
            case 109757538:
                if (s.equals(TtmlNode.START)) {
                    c = 5;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 1;
            default:
                String valueOf = String.valueOf(s);
                Log.w(TAG, valueOf.length() != 0 ? "Invalid alignment value: ".concat(valueOf) : new String("Invalid alignment value: "));
                return 2;
        }
    }

    private static int findEndOfTag(String markup, int startPos) {
        int indexOf = markup.indexOf(62, startPos);
        return indexOf == -1 ? markup.length() : indexOf + 1;
    }

    private static void applyEntity(String entity, SpannableStringBuilder spannedText) {
        entity.hashCode();
        char c = 65535;
        switch (entity.hashCode()) {
            case 3309:
                if (entity.equals(ENTITY_GREATER_THAN)) {
                    c = 0;
                    break;
                }
                break;
            case 3464:
                if (entity.equals(ENTITY_LESS_THAN)) {
                    c = 1;
                    break;
                }
                break;
            case 96708:
                if (entity.equals(ENTITY_AMPERSAND)) {
                    c = 2;
                    break;
                }
                break;
            case 3374865:
                if (entity.equals(ENTITY_NON_BREAK_SPACE)) {
                    c = 3;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                spannedText.append(CHAR_GREATER_THAN);
                return;
            case 1:
                spannedText.append(CHAR_LESS_THAN);
                return;
            case 2:
                spannedText.append(CHAR_AMPERSAND);
                return;
            case 3:
                spannedText.append(CHAR_SPACE);
                return;
            default:
                StringBuilder sb = new StringBuilder(String.valueOf(entity).length() + 33);
                sb.append("ignoring unsupported entity: '&");
                sb.append(entity);
                sb.append(";'");
                Log.w(TAG, sb.toString());
                return;
        }
    }

    private static boolean isSupportedTag(String tagName) {
        tagName.hashCode();
        char c = 65535;
        switch (tagName.hashCode()) {
            case 98:
                if (tagName.equals(TAG_BOLD)) {
                    c = 0;
                    break;
                }
                break;
            case 99:
                if (tagName.equals(TAG_CLASS)) {
                    c = 1;
                    break;
                }
                break;
            case 105:
                if (tagName.equals(TAG_ITALIC)) {
                    c = 2;
                    break;
                }
                break;
            case 117:
                if (tagName.equals(TAG_UNDERLINE)) {
                    c = 3;
                    break;
                }
                break;
            case 118:
                if (tagName.equals(TAG_VOICE)) {
                    c = 4;
                    break;
                }
                break;
            case 3650:
                if (tagName.equals(TAG_RUBY_TEXT)) {
                    c = 5;
                    break;
                }
                break;
            case 3314158:
                if (tagName.equals(TAG_LANG)) {
                    c = 6;
                    break;
                }
                break;
            case 3511770:
                if (tagName.equals("ruby")) {
                    c = 7;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return true;
            default:
                return false;
        }
    }

    private static void applySpansForTag(String cueId, StartTag startTag, List<Element> nestedElements, SpannableStringBuilder text, List<WebvttCssStyle> styles) {
        int i = startTag.position;
        int length = text.length();
        String str = startTag.name;
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case 0:
                if (str.equals("")) {
                    c = 0;
                    break;
                }
                break;
            case 98:
                if (str.equals(TAG_BOLD)) {
                    c = 1;
                    break;
                }
                break;
            case 99:
                if (str.equals(TAG_CLASS)) {
                    c = 2;
                    break;
                }
                break;
            case 105:
                if (str.equals(TAG_ITALIC)) {
                    c = 3;
                    break;
                }
                break;
            case 117:
                if (str.equals(TAG_UNDERLINE)) {
                    c = 4;
                    break;
                }
                break;
            case 118:
                if (str.equals(TAG_VOICE)) {
                    c = 5;
                    break;
                }
                break;
            case 3314158:
                if (str.equals(TAG_LANG)) {
                    c = 6;
                    break;
                }
                break;
            case 3511770:
                if (str.equals("ruby")) {
                    c = 7;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 5:
            case 6:
                break;
            case 1:
                text.setSpan(new StyleSpan(1), i, length, 33);
                break;
            case 2:
                applyDefaultColors(text, startTag.classes, i, length);
                break;
            case 3:
                text.setSpan(new StyleSpan(2), i, length, 33);
                break;
            case 4:
                text.setSpan(new UnderlineSpan(), i, length, 33);
                break;
            case 7:
                applyRubySpans(text, cueId, startTag, nestedElements, styles);
                break;
            default:
                return;
        }
        List<StyleMatch> applicableStyles = getApplicableStyles(styles, cueId, startTag);
        for (int i2 = 0; i2 < applicableStyles.size(); i2++) {
            applyStyleToText(text, applicableStyles.get(i2).style, i, length);
        }
    }

    private static void applyRubySpans(SpannableStringBuilder text, String cueId, StartTag startTag, List<Element> nestedElements, List<WebvttCssStyle> styles) {
        int rubyPosition = getRubyPosition(styles, cueId, startTag);
        ArrayList arrayList = new ArrayList(nestedElements.size());
        arrayList.addAll(nestedElements);
        Collections.sort(arrayList, Element.BY_START_POSITION_ASC);
        int i = startTag.position;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (TAG_RUBY_TEXT.equals(((Element) arrayList.get(i3)).startTag.name)) {
                Element element = (Element) arrayList.get(i3);
                int firstKnownRubyPosition = firstKnownRubyPosition(getRubyPosition(styles, cueId, element.startTag), rubyPosition, 1);
                int i4 = element.startTag.position - i2;
                int i5 = element.endPosition - i2;
                CharSequence subSequence = text.subSequence(i4, i5);
                text.delete(i4, i5);
                text.setSpan(new RubySpan(subSequence.toString(), firstKnownRubyPosition), i, i4, 33);
                i2 += subSequence.length();
                i = i4;
            }
        }
    }

    private static int getRubyPosition(List<WebvttCssStyle> styles, String cueId, StartTag startTag) {
        List<StyleMatch> applicableStyles = getApplicableStyles(styles, cueId, startTag);
        for (int i = 0; i < applicableStyles.size(); i++) {
            WebvttCssStyle webvttCssStyle = applicableStyles.get(i).style;
            if (webvttCssStyle.getRubyPosition() != -1) {
                return webvttCssStyle.getRubyPosition();
            }
        }
        return -1;
    }

    private static int firstKnownRubyPosition(int position1, int position2, int position3) {
        if (position1 != -1) {
            return position1;
        }
        if (position2 != -1) {
            return position2;
        }
        if (position3 != -1) {
            return position3;
        }
        throw new IllegalArgumentException();
    }

    private static void applyDefaultColors(SpannableStringBuilder text, Set<String> classes, int start, int end) {
        for (String str : classes) {
            Map<String, Integer> map = DEFAULT_TEXT_COLORS;
            if (map.containsKey(str)) {
                text.setSpan(new ForegroundColorSpan(map.get(str).intValue()), start, end, 33);
            } else {
                Map<String, Integer> map2 = DEFAULT_BACKGROUND_COLORS;
                if (map2.containsKey(str)) {
                    text.setSpan(new BackgroundColorSpan(map2.get(str).intValue()), start, end, 33);
                }
            }
        }
    }

    private static void applyStyleToText(SpannableStringBuilder spannedText, WebvttCssStyle style, int start, int end) {
        if (style == null) {
            return;
        }
        if (style.getStyle() != -1) {
            SpanUtil.addOrReplaceSpan(spannedText, new StyleSpan(style.getStyle()), start, end, 33);
        }
        if (style.isLinethrough()) {
            spannedText.setSpan(new StrikethroughSpan(), start, end, 33);
        }
        if (style.isUnderline()) {
            spannedText.setSpan(new UnderlineSpan(), start, end, 33);
        }
        if (style.hasFontColor()) {
            SpanUtil.addOrReplaceSpan(spannedText, new ForegroundColorSpan(style.getFontColor()), start, end, 33);
        }
        if (style.hasBackgroundColor()) {
            SpanUtil.addOrReplaceSpan(spannedText, new BackgroundColorSpan(style.getBackgroundColor()), start, end, 33);
        }
        if (style.getFontFamily() != null) {
            SpanUtil.addOrReplaceSpan(spannedText, new TypefaceSpan(style.getFontFamily()), start, end, 33);
        }
        int fontSizeUnit = style.getFontSizeUnit();
        if (fontSizeUnit == 1) {
            SpanUtil.addOrReplaceSpan(spannedText, new AbsoluteSizeSpan((int) style.getFontSize(), true), start, end, 33);
        } else if (fontSizeUnit == 2) {
            SpanUtil.addOrReplaceSpan(spannedText, new RelativeSizeSpan(style.getFontSize()), start, end, 33);
        } else if (fontSizeUnit == 3) {
            SpanUtil.addOrReplaceSpan(spannedText, new RelativeSizeSpan(style.getFontSize() / 100.0f), start, end, 33);
        }
        if (style.getCombineUpright()) {
            spannedText.setSpan(new HorizontalTextInVerticalContextSpan(), start, end, 33);
        }
    }

    private static String getTagName(String tagExpression) {
        String trim = tagExpression.trim();
        Assertions.checkArgument(!trim.isEmpty());
        return Util.splitAtFirst(trim, "[ \\.]")[0];
    }

    private static List<StyleMatch> getApplicableStyles(List<WebvttCssStyle> declaredStyles, String id, StartTag tag) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < declaredStyles.size(); i++) {
            WebvttCssStyle webvttCssStyle = declaredStyles.get(i);
            int specificityScore = webvttCssStyle.getSpecificityScore(id, tag.name, tag.classes, tag.voice);
            if (specificityScore > 0) {
                arrayList.add(new StyleMatch(specificityScore, webvttCssStyle));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static final class WebvttCueInfoBuilder {
        public CharSequence text;
        public long startTimeUs = 0;
        public long endTimeUs = 0;
        public int textAlignment = 2;
        public float line = -3.4028235E38f;
        public int lineType = 1;
        public int lineAnchor = 0;
        public float position = -3.4028235E38f;
        public int positionAnchor = Integer.MIN_VALUE;
        public float size = 1.0f;
        public int verticalType = Integer.MIN_VALUE;

        private static float computeLine(float line, int lineType) {
            int i = (line > (-3.4028235E38f) ? 1 : (line == (-3.4028235E38f) ? 0 : -1));
            if (i == 0 || lineType != 0 || (line >= 0.0f && line <= 1.0f)) {
                return i != 0 ? line : lineType == 0 ? 1.0f : -3.4028235E38f;
            }
            return 1.0f;
        }

        private static float derivePosition(int textAlignment) {
            if (textAlignment != 4) {
                if (textAlignment != 5) {
                    return WebvttCueParser.DEFAULT_POSITION;
                }
                return 1.0f;
            }
            return 0.0f;
        }

        private static int derivePositionAnchor(int textAlignment) {
            if (textAlignment != 1) {
                if (textAlignment != 3) {
                    if (textAlignment != 4) {
                        return textAlignment != 5 ? 1 : 2;
                    }
                    return 0;
                }
                return 2;
            }
            return 0;
        }

        public WebvttCueInfo build() {
            return new WebvttCueInfo(toCueBuilder().build(), this.startTimeUs, this.endTimeUs);
        }

        public Cue.Builder toCueBuilder() {
            float f = this.position;
            if (f == -3.4028235E38f) {
                f = derivePosition(this.textAlignment);
            }
            int i = this.positionAnchor;
            if (i == Integer.MIN_VALUE) {
                i = derivePositionAnchor(this.textAlignment);
            }
            Cue.Builder verticalType = new Cue.Builder().setTextAlignment(convertTextAlignment(this.textAlignment)).setLine(computeLine(this.line, this.lineType), this.lineType).setLineAnchor(this.lineAnchor).setPosition(f).setPositionAnchor(i).setSize(Math.min(this.size, deriveMaxSize(i, f))).setVerticalType(this.verticalType);
            CharSequence charSequence = this.text;
            if (charSequence != null) {
                verticalType.setText(charSequence);
            }
            return verticalType;
        }

        private static Layout.Alignment convertTextAlignment(int textAlignment) {
            if (textAlignment != 1) {
                if (textAlignment == 2) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (textAlignment != 3) {
                    if (textAlignment != 4) {
                        if (textAlignment != 5) {
                            StringBuilder sb = new StringBuilder(34);
                            sb.append("Unknown textAlignment: ");
                            sb.append(textAlignment);
                            Log.w(WebvttCueParser.TAG, sb.toString());
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        private static float deriveMaxSize(int positionAnchor, float position) {
            if (positionAnchor != 0) {
                if (positionAnchor == 1) {
                    return position <= WebvttCueParser.DEFAULT_POSITION ? position * 2.0f : (1.0f - position) * 2.0f;
                } else if (positionAnchor == 2) {
                    return position;
                } else {
                    throw new IllegalStateException(String.valueOf(positionAnchor));
                }
            }
            return 1.0f - position;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static final class StyleMatch implements Comparable<StyleMatch> {
        public final int score;
        public final WebvttCssStyle style;

        public StyleMatch(int score, WebvttCssStyle style) {
            this.score = score;
            this.style = style;
        }

        @Override // java.lang.Comparable
        public int compareTo(StyleMatch another) {
            return Integer.compare(this.score, another.score);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static final class StartTag {
        public final Set<String> classes;
        public final String name;
        public final int position;
        public final String voice;

        private StartTag(String name, int position, String voice, Set<String> classes) {
            this.position = position;
            this.name = name;
            this.voice = voice;
            this.classes = classes;
        }

        public static StartTag buildStartTag(String fullTagExpression, int position) {
            String str;
            String trim = fullTagExpression.trim();
            Assertions.checkArgument(!trim.isEmpty());
            int indexOf = trim.indexOf(HanziToPinyin.Token.SEPARATOR);
            if (indexOf == -1) {
                str = "";
            } else {
                String trim2 = trim.substring(indexOf).trim();
                trim = trim.substring(0, indexOf);
                str = trim2;
            }
            String[] split = Util.split(trim, "\\.");
            String str2 = split[0];
            HashSet hashSet = new HashSet();
            for (int i = 1; i < split.length; i++) {
                hashSet.add(split[i]);
            }
            return new StartTag(str2, position, str, hashSet);
        }

        public static StartTag buildWholeCueVirtualTag() {
            return new StartTag("", 0, "", Collections.emptySet());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class Element {
        private static final Comparator<Element> BY_START_POSITION_ASC = new Comparator() { // from class: com.google.android.exoplayer2.text.webvtt.WebvttCueParser$Element$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int compare;
                compare = Integer.compare(((WebvttCueParser.Element) obj).startTag.position, ((WebvttCueParser.Element) obj2).startTag.position);
                return compare;
            }
        };
        private final int endPosition;
        private final StartTag startTag;

        private Element(StartTag startTag, int endPosition) {
            this.startTag = startTag;
            this.endPosition = endPosition;
        }
    }
}