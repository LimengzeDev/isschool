package com.xckj.isptchat.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: EaseImageView.java */
public class CanvasLegacy {
    static final int CLIP_SAVE_FLAG;
    static final int CLIP_TO_LAYER_SAVE_FLAG;
    static final int FULL_COLOR_LAYER_SAVE_FLAG;
    static final int HAS_ALPHA_LAYER_SAVE_FLAG;
    static final int MATRIX_SAVE_FLAG;
    private static final Method SAVE;

    CanvasLegacy() {
    }

    static {
        try {
            MATRIX_SAVE_FLAG = ((Integer) Canvas.class.getField("MATRIX_SAVE_FLAG").get(null)).intValue();
            CLIP_SAVE_FLAG = ((Integer) Canvas.class.getField("CLIP_SAVE_FLAG").get(null)).intValue();
            HAS_ALPHA_LAYER_SAVE_FLAG = ((Integer) Canvas.class.getField("HAS_ALPHA_LAYER_SAVE_FLAG").get(null)).intValue();
            FULL_COLOR_LAYER_SAVE_FLAG = ((Integer) Canvas.class.getField("FULL_COLOR_LAYER_SAVE_FLAG").get(null)).intValue();
            CLIP_TO_LAYER_SAVE_FLAG = ((Integer) Canvas.class.getField("CLIP_TO_LAYER_SAVE_FLAG").get(null)).intValue();
            SAVE = Canvas.class.getMethod("saveLayer", Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE, Paint.class, Integer.TYPE);
        } catch (Throwable th) {
            throw sneakyThrow(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void saveLayer(Canvas canvas, float f, float f2, float f3, float f4, Paint paint, int i) {
        try {
            SAVE.invoke(canvas, Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4), paint, Integer.valueOf(i));
        } catch (Throwable th) {
            throw sneakyThrow(th);
        }
    }

    private static RuntimeException sneakyThrow(Throwable th) {
        Objects.requireNonNull(th, "t");
        return (RuntimeException) sneakyThrow0(th);
    }

    private static <T extends Throwable> T sneakyThrow0(Throwable th) throws Throwable {
        throw th;
    }
}