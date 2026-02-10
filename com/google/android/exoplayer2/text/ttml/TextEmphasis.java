package com.google.android.exoplayer2.text.ttml;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterables;
import com.google.common.collect.Sets;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
public final class TextEmphasis {
    public static final int MARK_SHAPE_AUTO = -1;
    public static final int POSITION_OUTSIDE = -2;
    public final int markFill;
    public final int markShape;
    public final int position;
    private static final Pattern WHITESPACE_PATTERN = Pattern.compile("\\s+");
    private static final ImmutableSet<String> SINGLE_STYLE_VALUES = ImmutableSet.of(TtmlNode.TEXT_EMPHASIS_AUTO, "none");
    private static final ImmutableSet<String> MARK_SHAPE_VALUES = ImmutableSet.of(TtmlNode.TEXT_EMPHASIS_MARK_DOT, TtmlNode.TEXT_EMPHASIS_MARK_SESAME, TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);
    private static final ImmutableSet<String> MARK_FILL_VALUES = ImmutableSet.of(TtmlNode.TEXT_EMPHASIS_MARK_FILLED, TtmlNode.TEXT_EMPHASIS_MARK_OPEN);
    private static final ImmutableSet<String> POSITION_VALUES = ImmutableSet.of(TtmlNode.ANNOTATION_POSITION_AFTER, TtmlNode.ANNOTATION_POSITION_BEFORE, TtmlNode.ANNOTATION_POSITION_OUTSIDE);

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public @interface Position {
    }

    private TextEmphasis(int markShape, int markFill, int position) {
        this.markShape = markShape;
        this.markFill = markFill;
        this.position = position;
    }

    public static TextEmphasis parse(String value) {
        if (value == null) {
            return null;
        }
        String lowerCase = Ascii.toLowerCase(value.trim());
        if (lowerCase.isEmpty()) {
            return null;
        }
        return parseWords(ImmutableSet.copyOf(TextUtils.split(lowerCase, WHITESPACE_PATTERN)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0081, code lost:
        if (r9.equals(com.google.android.exoplayer2.text.ttml.TtmlNode.TEXT_EMPHASIS_AUTO) != false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static TextEmphasis parseWords(ImmutableSet<String> nodes) {
        char c;
        char c2;
        String str = (String) Iterables.getFirst(Sets.intersection(POSITION_VALUES, nodes), TtmlNode.ANNOTATION_POSITION_OUTSIDE);
        int hashCode = str.hashCode();
        char c3 = 1;
        if (hashCode == -1392885889) {
            if (str.equals(TtmlNode.ANNOTATION_POSITION_BEFORE)) {
                c = 2;
            }
            c = 65535;
        } else if (hashCode != -1106037339) {
            if (hashCode == 92734940 && str.equals(TtmlNode.ANNOTATION_POSITION_AFTER)) {
                c = 0;
            }
            c = 65535;
        } else {
            if (str.equals(TtmlNode.ANNOTATION_POSITION_OUTSIDE)) {
                c = 1;
            }
            c = 65535;
        }
        int i = c != 0 ? c != 1 ? 1 : -2 : 2;
        Sets.SetView intersection = Sets.intersection(SINGLE_STYLE_VALUES, nodes);
        if (!intersection.isEmpty()) {
            String str2 = (String) intersection.iterator().next();
            int hashCode2 = str2.hashCode();
            if (hashCode2 != 3005871) {
                if (hashCode2 == 3387192 && str2.equals("none")) {
                    c3 = 0;
                }
                c3 = 65535;
            }
            return new TextEmphasis(c3 == 0 ? 0 : -1, 0, i);
        }
        Sets.SetView intersection2 = Sets.intersection(MARK_FILL_VALUES, nodes);
        Sets.SetView intersection3 = Sets.intersection(MARK_SHAPE_VALUES, nodes);
        if (intersection2.isEmpty() && intersection3.isEmpty()) {
            return new TextEmphasis(-1, 0, i);
        }
        String str3 = (String) Iterables.getFirst(intersection2, TtmlNode.TEXT_EMPHASIS_MARK_FILLED);
        int hashCode3 = str3.hashCode();
        if (hashCode3 != -1274499742) {
            if (hashCode3 == 3417674 && str3.equals(TtmlNode.TEXT_EMPHASIS_MARK_OPEN)) {
                c2 = 0;
            }
            c2 = 65535;
        } else {
            if (str3.equals(TtmlNode.TEXT_EMPHASIS_MARK_FILLED)) {
                c2 = 1;
            }
            c2 = 65535;
        }
        int i2 = c2 != 0 ? 1 : 2;
        String str4 = (String) Iterables.getFirst(intersection3, TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);
        int hashCode4 = str4.hashCode();
        if (hashCode4 != -1360216880) {
            if (hashCode4 != -905816648) {
                if (hashCode4 == 99657 && str4.equals(TtmlNode.TEXT_EMPHASIS_MARK_DOT)) {
                    r5 = 0;
                }
            } else if (str4.equals(TtmlNode.TEXT_EMPHASIS_MARK_SESAME)) {
                r5 = 1;
            }
        } else if (str4.equals(TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE)) {
            r5 = 2;
        }
        return new TextEmphasis(r5 != 0 ? r5 != 1 ? 1 : 3 : 2, i2, i);
    }
}