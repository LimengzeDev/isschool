package com.google.android.exoplayer2.ui;

import android.graphics.Color;
import com.google.android.exoplayer2.util.Util;

final class HtmlUtils {
    private HtmlUtils() {
    }

    public static String toCssRgba(int color) {
        return Util.formatInvariant("rgba(%d,%d,%d,%.3f)", Integer.valueOf(Color.red(color)), Integer.valueOf(Color.green(color)), Integer.valueOf(Color.blue(color)), Double.valueOf(Color.alpha(color) / 255.0d));
    }

    public static String cssAllClassDescendantsSelector(String className) {
        StringBuilder sb = new StringBuilder(String.valueOf(className).length() + 5 + String.valueOf(className).length());
        sb.append(".");
        sb.append(className);
        sb.append(",.");
        sb.append(className);
        sb.append(" *");
        return sb.toString();
    }
}