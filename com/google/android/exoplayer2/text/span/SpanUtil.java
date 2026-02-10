package com.google.android.exoplayer2.text.span;

import android.text.Spannable;

public final class SpanUtil {
    public static void addOrReplaceSpan(Spannable spannable, Object span, int start, int end, int spanFlags) {
        Object[] spans;
        for (Object obj : spannable.getSpans(start, end, span.getClass())) {
            if (spannable.getSpanStart(obj) == start && spannable.getSpanEnd(obj) == end && spannable.getSpanFlags(obj) == spanFlags) {
                spannable.removeSpan(obj);
            }
        }
        spannable.setSpan(span, start, end, spanFlags);
    }

    private SpanUtil() {
    }
}