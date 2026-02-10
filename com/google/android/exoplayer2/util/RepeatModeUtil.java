package com.google.android.exoplayer2.util;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public final class RepeatModeUtil {
    public static final int REPEAT_TOGGLE_MODE_ALL = 2;
    public static final int REPEAT_TOGGLE_MODE_NONE = 0;
    public static final int REPEAT_TOGGLE_MODE_ONE = 1;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public @interface RepeatToggleModes {
    }

    public static boolean isRepeatModeEnabled(int repeatMode, int enabledModes) {
        if (repeatMode != 0) {
            return repeatMode != 1 ? repeatMode == 2 && (enabledModes & 2) != 0 : (enabledModes & 1) != 0;
        }
        return true;
    }

    private RepeatModeUtil() {
    }

    public static int getNextRepeatMode(int currentMode, int enabledModes) {
        for (int i = 1; i <= 2; i++) {
            int i2 = (currentMode + i) % 3;
            if (isRepeatModeEnabled(i2, enabledModes)) {
                return i2;
            }
        }
        return currentMode;
    }
}