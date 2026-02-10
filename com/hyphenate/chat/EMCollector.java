package com.hyphenate.chat;

import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: Access modifiers changed from: package-private */
public class EMCollector {
    static boolean collectorEnabled = false;

    EMCollector() {
    }

    public static String getTagPrefix(String str) {
        return "[" + str + "]";
    }

    public static String timeToString(long j) {
        return new SimpleDateFormat("mm:ss:SSS").format(new Date(j));
    }

    public void enableCollector(boolean z) {
        collectorEnabled = z;
    }
}