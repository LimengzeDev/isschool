package com.xckj.fileselectorlibrary.utils;

import android.content.Intent;
import android.os.Environment;
import android.widget.Toast;
import com.tencent.tbs.reader.ITbsReader;
import com.xckj.base.Utils.tool.FileUtils;
import com.xckj.fileselectorlibrary.R;
import com.xckj.fileselectorlibrary.activity.PhotoSelectActivity;
import com.xckj.fileselectorlibrary.model.PhotoInfo;
import com.xckj.fileselectorlibrary.utils.photoSelect.CoreConfig;
import com.xckj.fileselectorlibrary.utils.photoSelect.FunctionConfig;
import com.xckj.fileselectorlibrary.utils.photoSelect.ThemeConfig;
import java.util.ArrayList;

public class FileSelect {
    public static final int PERMISSIONS_CODE_CAMERA = 2000;
    public static final int PERMISSIONS_CODE_GALLERY = 2001;
    public static final int TAKE_REQUEST_CODE = 1001;
    private static OnHanlderResultCallback mCallback;
    private static CoreConfig mCoreConfig;
    private static FunctionConfig mCurrentFunctionConfig;
    private static FunctionConfig mGlobalFunctionConfig;
    private static int mRequestCode;
    private static ThemeConfig mThemeConfig;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface OnHanlderResultCallback {
        void onHanlderFailure(int i, String str);

        void onHanlderSuccess(int i, ArrayList<PhotoInfo> arrayList);
    }

    public static void init(CoreConfig coreConfig) {
        mThemeConfig = coreConfig.getThemeConfig();
        mCoreConfig = coreConfig;
        mGlobalFunctionConfig = coreConfig.getFunctionConfig();
    }

    public static FunctionConfig copyGlobalFuncationConfig() {
        FunctionConfig functionConfig = mGlobalFunctionConfig;
        if (functionConfig != null) {
            return functionConfig.m11clone();
        }
        return null;
    }

    public static CoreConfig getCoreConfig() {
        return mCoreConfig;
    }

    public static FunctionConfig getFunctionConfig() {
        return mCurrentFunctionConfig;
    }

    public static ThemeConfig getGalleryTheme() {
        if (mThemeConfig == null) {
            mThemeConfig = ThemeConfig.DEFAULT;
        }
        return mThemeConfig;
    }

    public static void openGallerySingle(int i, OnHanlderResultCallback onHanlderResultCallback) {
        FunctionConfig copyGlobalFuncationConfig = copyGlobalFuncationConfig();
        if (copyGlobalFuncationConfig != null) {
            openGallerySingle(i, copyGlobalFuncationConfig, onHanlderResultCallback);
        } else if (onHanlderResultCallback != null) {
            onHanlderResultCallback.onHanlderFailure(i, mCoreConfig.getContext().getString(R.string.open_photo_select_fail));
        }
    }

    public static void openGallerySingle(int i, FunctionConfig functionConfig, OnHanlderResultCallback onHanlderResultCallback) {
        CoreConfig coreConfig = mCoreConfig;
        if (coreConfig == null || coreConfig.getImageLoader() == null) {
            if (onHanlderResultCallback != null) {
                onHanlderResultCallback.onHanlderFailure(i, mCoreConfig.getContext().getString(R.string.open_photo_select_fail));
            }
        } else if (functionConfig == null && mGlobalFunctionConfig == null) {
            if (onHanlderResultCallback != null) {
                onHanlderResultCallback.onHanlderFailure(i, mCoreConfig.getContext().getString(R.string.open_photo_select_fail));
            }
        } else if (!isHaveSDCard()) {
            Toast.makeText(mCoreConfig.getContext(), R.string.empty_sdcard, 0).show();
        } else {
            functionConfig.setMutiSelect(false);
            mRequestCode = i;
            mCallback = onHanlderResultCallback;
            mCurrentFunctionConfig = functionConfig;
            Intent intent = new Intent(mCoreConfig.getContext(), PhotoSelectActivity.class);
            intent.addFlags(ITbsReader.READER_MENU_ID_FILE_SEND);
            mCoreConfig.getContext().startActivity(intent);
        }
    }

    public static void openGalleryMuti(int i, int i2, OnHanlderResultCallback onHanlderResultCallback) {
        FunctionConfig copyGlobalFuncationConfig = copyGlobalFuncationConfig();
        if (copyGlobalFuncationConfig != null) {
            copyGlobalFuncationConfig.setMaxSize(i2);
            openGalleryMuti(i, copyGlobalFuncationConfig, onHanlderResultCallback);
        } else if (onHanlderResultCallback != null) {
            onHanlderResultCallback.onHanlderFailure(i, mCoreConfig.getContext().getString(R.string.open_photo_select_fail));
        }
    }

    public static void openGalleryMuti(int i, FunctionConfig functionConfig, OnHanlderResultCallback onHanlderResultCallback) {
        CoreConfig coreConfig = mCoreConfig;
        if (coreConfig == null || coreConfig.getImageLoader() == null) {
            if (onHanlderResultCallback != null) {
                onHanlderResultCallback.onHanlderFailure(i, mCoreConfig.getContext().getString(R.string.open_photo_select_fail));
            }
        } else if (functionConfig == null && mGlobalFunctionConfig == null) {
            if (onHanlderResultCallback != null) {
                onHanlderResultCallback.onHanlderFailure(i, mCoreConfig.getContext().getString(R.string.open_photo_select_fail));
            }
        } else if (!isHaveSDCard()) {
            Toast.makeText(mCoreConfig.getContext(), R.string.empty_sdcard, 0).show();
        } else {
            mRequestCode = i;
            mCallback = onHanlderResultCallback;
            mCurrentFunctionConfig = functionConfig;
            if (functionConfig != null) {
                functionConfig.setMutiSelect(true);
            }
            Intent intent = new Intent(mCoreConfig.getContext(), PhotoSelectActivity.class);
            intent.addFlags(ITbsReader.READER_MENU_ID_FILE_SEND);
            mCoreConfig.getContext().startActivity(intent);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.xckj.fileselectorlibrary.utils.FileSelect$1] */
    public static void cleanCacheFile() {
        if (mCurrentFunctionConfig == null || mCoreConfig.getEditPhotoCacheFolder() == null) {
            return;
        }
        new Thread() { // from class: com.xckj.fileselectorlibrary.utils.FileSelect.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                super.run();
                FileUtils.delteFiles(FileSelect.mCoreConfig.getEditPhotoCacheFolder());
            }
        }.start();
    }

    public static boolean isHaveSDCard() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    public static int getRequestCode() {
        return mRequestCode;
    }

    public static OnHanlderResultCallback getCallback() {
        return mCallback;
    }
}