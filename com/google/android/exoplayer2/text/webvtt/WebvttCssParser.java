package com.google.android.exoplayer2.text.webvtt;

import android.text.TextUtils;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ColorParser;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
public final class WebvttCssParser {
    private static final String PROPERTY_BGCOLOR = "background-color";
    private static final String PROPERTY_COLOR = "color";
    private static final String PROPERTY_FONT_FAMILY = "font-family";
    private static final String PROPERTY_FONT_SIZE = "font-size";
    private static final String PROPERTY_FONT_STYLE = "font-style";
    private static final String PROPERTY_FONT_WEIGHT = "font-weight";
    private static final String PROPERTY_RUBY_POSITION = "ruby-position";
    private static final String PROPERTY_TEXT_COMBINE_UPRIGHT = "text-combine-upright";
    private static final String PROPERTY_TEXT_DECORATION = "text-decoration";
    private static final String RULE_END = "}";
    private static final String RULE_START = "{";
    private static final String TAG = "WebvttCssParser";
    private static final String VALUE_ALL = "all";
    private static final String VALUE_BOLD = "bold";
    private static final String VALUE_DIGITS = "digits";
    private static final String VALUE_ITALIC = "italic";
    private static final String VALUE_OVER = "over";
    private static final String VALUE_UNDER = "under";
    private static final String VALUE_UNDERLINE = "underline";
    private static final Pattern VOICE_NAME_PATTERN = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    private static final Pattern FONT_SIZE_PATTERN = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    private final ParsableByteArray styleInput = new ParsableByteArray();
    private final StringBuilder stringBuilder = new StringBuilder();

    public List<WebvttCssStyle> parseBlock(ParsableByteArray input) {
        this.stringBuilder.setLength(0);
        int position = input.getPosition();
        skipStyleBlock(input);
        this.styleInput.reset(input.getData(), input.getPosition());
        this.styleInput.setPosition(position);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String parseSelector = parseSelector(this.styleInput, this.stringBuilder);
            if (parseSelector == null || !RULE_START.equals(parseNextToken(this.styleInput, this.stringBuilder))) {
                return arrayList;
            }
            WebvttCssStyle webvttCssStyle = new WebvttCssStyle();
            applySelectorToStyle(webvttCssStyle, parseSelector);
            String str = null;
            boolean z = false;
            while (!z) {
                int position2 = this.styleInput.getPosition();
                String parseNextToken = parseNextToken(this.styleInput, this.stringBuilder);
                boolean z2 = parseNextToken == null || RULE_END.equals(parseNextToken);
                if (!z2) {
                    this.styleInput.setPosition(position2);
                    parseStyleDeclaration(this.styleInput, webvttCssStyle, this.stringBuilder);
                }
                str = parseNextToken;
                z = z2;
            }
            if (RULE_END.equals(str)) {
                arrayList.add(webvttCssStyle);
            }
        }
    }

    private static String parseSelector(ParsableByteArray input, StringBuilder stringBuilder) {
        skipWhitespaceAndComments(input);
        if (input.bytesLeft() >= 5 && "::cue".equals(input.readString(5))) {
            int position = input.getPosition();
            String parseNextToken = parseNextToken(input, stringBuilder);
            if (parseNextToken == null) {
                return null;
            }
            if (RULE_START.equals(parseNextToken)) {
                input.setPosition(position);
                return "";
            }
            String readCueTarget = "(".equals(parseNextToken) ? readCueTarget(input) : null;
            if (")".equals(parseNextToken(input, stringBuilder))) {
                return readCueTarget;
            }
            return null;
        }
        return null;
    }

    private static String readCueTarget(ParsableByteArray input) {
        int position = input.getPosition();
        int limit = input.limit();
        boolean z = false;
        while (position < limit && !z) {
            int i = position + 1;
            z = ((char) input.getData()[position]) == ')';
            position = i;
        }
        return input.readString((position - 1) - input.getPosition()).trim();
    }

    private static void parseStyleDeclaration(ParsableByteArray input, WebvttCssStyle style, StringBuilder stringBuilder) {
        skipWhitespaceAndComments(input);
        String parseIdentifier = parseIdentifier(input, stringBuilder);
        if (!"".equals(parseIdentifier) && ":".equals(parseNextToken(input, stringBuilder))) {
            skipWhitespaceAndComments(input);
            String parsePropertyValue = parsePropertyValue(input, stringBuilder);
            if (parsePropertyValue == null || "".equals(parsePropertyValue)) {
                return;
            }
            int position = input.getPosition();
            String parseNextToken = parseNextToken(input, stringBuilder);
            if (!";".equals(parseNextToken)) {
                if (!RULE_END.equals(parseNextToken)) {
                    return;
                }
                input.setPosition(position);
            }
            if ("color".equals(parseIdentifier)) {
                style.setFontColor(ColorParser.parseCssColor(parsePropertyValue));
            } else if (PROPERTY_BGCOLOR.equals(parseIdentifier)) {
                style.setBackgroundColor(ColorParser.parseCssColor(parsePropertyValue));
            } else {
                boolean z = true;
                if (PROPERTY_RUBY_POSITION.equals(parseIdentifier)) {
                    if (VALUE_OVER.equals(parsePropertyValue)) {
                        style.setRubyPosition(1);
                    } else if (VALUE_UNDER.equals(parsePropertyValue)) {
                        style.setRubyPosition(2);
                    }
                } else if (PROPERTY_TEXT_COMBINE_UPRIGHT.equals(parseIdentifier)) {
                    if (!"all".equals(parsePropertyValue) && !parsePropertyValue.startsWith(VALUE_DIGITS)) {
                        z = false;
                    }
                    style.setCombineUpright(z);
                } else if (PROPERTY_TEXT_DECORATION.equals(parseIdentifier)) {
                    if ("underline".equals(parsePropertyValue)) {
                        style.setUnderline(true);
                    }
                } else if (PROPERTY_FONT_FAMILY.equals(parseIdentifier)) {
                    style.setFontFamily(parsePropertyValue);
                } else if (PROPERTY_FONT_WEIGHT.equals(parseIdentifier)) {
                    if ("bold".equals(parsePropertyValue)) {
                        style.setBold(true);
                    }
                } else if (PROPERTY_FONT_STYLE.equals(parseIdentifier)) {
                    if ("italic".equals(parsePropertyValue)) {
                        style.setItalic(true);
                    }
                } else if (PROPERTY_FONT_SIZE.equals(parseIdentifier)) {
                    parseFontSize(parsePropertyValue, style);
                }
            }
        }
    }

    static void skipWhitespaceAndComments(ParsableByteArray input) {
        while (true) {
            for (boolean z = true; input.bytesLeft() > 0 && z; z = false) {
                if (!maybeSkipWhitespace(input) && !maybeSkipComment(input)) {
                }
            }
            return;
        }
    }

    static String parseNextToken(ParsableByteArray input, StringBuilder stringBuilder) {
        skipWhitespaceAndComments(input);
        if (input.bytesLeft() == 0) {
            return null;
        }
        String parseIdentifier = parseIdentifier(input, stringBuilder);
        if ("".equals(parseIdentifier)) {
            StringBuilder sb = new StringBuilder(1);
            sb.append((char) input.readUnsignedByte());
            return sb.toString();
        }
        return parseIdentifier;
    }

    private static boolean maybeSkipWhitespace(ParsableByteArray input) {
        char peekCharAtPosition = peekCharAtPosition(input, input.getPosition());
        if (peekCharAtPosition == '\t' || peekCharAtPosition == '\n' || peekCharAtPosition == '\f' || peekCharAtPosition == '\r' || peekCharAtPosition == ' ') {
            input.skipBytes(1);
            return true;
        }
        return false;
    }

    static void skipStyleBlock(ParsableByteArray input) {
        do {
        } while (!TextUtils.isEmpty(input.readLine()));
    }

    private static char peekCharAtPosition(ParsableByteArray input, int position) {
        return (char) input.getData()[position];
    }

    private static String parsePropertyValue(ParsableByteArray input, StringBuilder stringBuilder) {
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        while (!z) {
            int position = input.getPosition();
            String parseNextToken = parseNextToken(input, stringBuilder);
            if (parseNextToken == null) {
                return null;
            }
            if (RULE_END.equals(parseNextToken) || ";".equals(parseNextToken)) {
                input.setPosition(position);
                z = true;
            } else {
                sb.append(parseNextToken);
            }
        }
        return sb.toString();
    }

    private static boolean maybeSkipComment(ParsableByteArray input) {
        int position = input.getPosition();
        int limit = input.limit();
        byte[] data = input.getData();
        if (position + 2 > limit) {
            return false;
        }
        int i = position + 1;
        if (data[position] != 47) {
            return false;
        }
        int i2 = i + 1;
        if (data[i] != 42) {
            return false;
        }
        while (true) {
            int i3 = i2 + 1;
            if (i3 < limit) {
                if (((char) data[i2]) == '*' && ((char) data[i3]) == '/') {
                    i2 = i3 + 1;
                    limit = i2;
                } else {
                    i2 = i3;
                }
            } else {
                input.skipBytes(limit - input.getPosition());
                return true;
            }
        }
    }

    private static String parseIdentifier(ParsableByteArray input, StringBuilder stringBuilder) {
        boolean z = false;
        stringBuilder.setLength(0);
        int position = input.getPosition();
        int limit = input.limit();
        while (position < limit && !z) {
            char c = (char) input.getData()[position];
            if ((c < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !((c >= '0' && c <= '9') || c == '#' || c == '-' || c == '.' || c == '_'))) {
                z = true;
            } else {
                position++;
                stringBuilder.append(c);
            }
        }
        input.skipBytes(position - input.getPosition());
        return stringBuilder.toString();
    }

    private static void parseFontSize(String fontSize, WebvttCssStyle style) {
        Matcher matcher = FONT_SIZE_PATTERN.matcher(Ascii.toLowerCase(fontSize));
        if (!matcher.matches()) {
            StringBuilder sb = new StringBuilder(String.valueOf(fontSize).length() + 22);
            sb.append("Invalid font-size: '");
            sb.append(fontSize);
            sb.append("'.");
            Log.w(TAG, sb.toString());
            return;
        }
        String str = (String) Assertions.checkNotNull(matcher.group(2));
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case 37:
                if (str.equals("%")) {
                    c = 0;
                    break;
                }
                break;
            case 3240:
                if (str.equals("em")) {
                    c = 1;
                    break;
                }
                break;
            case 3592:
                if (str.equals("px")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                style.setFontSizeUnit(3);
                break;
            case 1:
                style.setFontSizeUnit(2);
                break;
            case 2:
                style.setFontSizeUnit(1);
                break;
            default:
                throw new IllegalStateException();
        }
        style.setFontSize(Float.parseFloat((String) Assertions.checkNotNull(matcher.group(1))));
    }

    private void applySelectorToStyle(WebvttCssStyle style, String selector) {
        if ("".equals(selector)) {
            return;
        }
        int indexOf = selector.indexOf(91);
        if (indexOf != -1) {
            Matcher matcher = VOICE_NAME_PATTERN.matcher(selector.substring(indexOf));
            if (matcher.matches()) {
                style.setTargetVoice((String) Assertions.checkNotNull(matcher.group(1)));
            }
            selector = selector.substring(0, indexOf);
        }
        String[] split = Util.split(selector, "\\.");
        String str = split[0];
        int indexOf2 = str.indexOf(35);
        if (indexOf2 != -1) {
            style.setTargetTagName(str.substring(0, indexOf2));
            style.setTargetId(str.substring(indexOf2 + 1));
        } else {
            style.setTargetTagName(str);
        }
        if (split.length > 1) {
            style.setTargetClasses((String[]) Util.nullSafeArrayCopyOfRange(split, 1, split.length));
        }
    }
}