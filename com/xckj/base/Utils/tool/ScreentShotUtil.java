package com.xckj.base.Utils.tool;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import android.view.View;
import com.xckj.base.Constant.BlockConstant;
import com.xckj.base.R;
import com.xckj.base.Utils.ToastUtil;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;

public class ScreentShotUtil {
    private static final String CLASS1_NAME = "android.view.SurfaceControl";
    private static final String CLASS2_NAME = "android.view.Surface";
    private static final String METHOD_NAME = "screenshot";
    private static final String TAG = "ScreentShotUtil";
    private static volatile ScreentShotUtil instance;

    private static float getDegreesForRotation(int i) {
        if (i != 1) {
            if (i != 2) {
                return i != 3 ? 0.0f : 90.0f;
            }
            return 180.0f;
        }
        return 270.0f;
    }

    private ScreentShotUtil() {
    }

    public static ScreentShotUtil getInstance() {
        if (instance == null) {
            synchronized (ScreentShotUtil.class) {
                if (instance == null) {
                    instance = new ScreentShotUtil();
                }
            }
        }
        return instance;
    }

    private static Bitmap screenShot(int i, int i2) {
        Class<?> cls;
        Log.i(TAG, "android.os.Build.VERSION.SDK : " + Build.VERSION.SDK_INT);
        try {
            Log.i(TAG, "width : " + i);
            Log.i(TAG, "height : " + i2);
            if (Build.VERSION.SDK_INT >= 18) {
                cls = Class.forName(CLASS1_NAME);
            } else {
                cls = Class.forName(CLASS2_NAME);
            }
            Method declaredMethod = cls.getDeclaredMethod(METHOD_NAME, Integer.TYPE, Integer.TYPE);
            declaredMethod.setAccessible(true);
            return (Bitmap) declaredMethod.invoke(null, Integer.valueOf(i), Integer.valueOf(i2));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void requestTakeScreenshot(Activity activity) {
        try {
            Intent intent = new Intent();
            intent.setAction(BlockConstant.ACTION_BLOCK);
            for (String str : BlockConstant.CATEGORY_BLOCK) {
                intent.addCategory(str);
            }
            intent.putExtra("flag", BlockConstant.VALUE_FLAG_OPERATION_CAPTURE_SCREEN);
            if (AppInfoUtil.isIntentAvaileble(activity, intent)) {
                activity.startActivityForResult(intent, BlockConstant.INTENT_GOTO_OPERATION);
            } else {
                ToastUtil.showToast(activity, R.string.alert_no_intent_target);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void saveCurrentImage(Activity activity, String str) {
        if (IsStringUtil.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
        activity.getWindow().getDecorView().getRootView().getWidth();
        activity.getWindow().getDecorView().getRootView().getHeight();
        View rootView = activity.getWindow().getDecorView().getRootView();
        rootView.setDrawingCacheEnabled(true);
        rootView.buildDrawingCache();
        try {
            CompressImageUtil.saveToSD(rootView.getDrawingCache(), str);
            rootView.destroyDrawingCache();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}