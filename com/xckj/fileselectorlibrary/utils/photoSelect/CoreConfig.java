package com.xckj.fileselectorlibrary.utils.photoSelect;

import android.content.Context;
import android.os.Environment;
import com.xckj.fileselectorlibrary.R;
import java.io.File;

public class CoreConfig {
    private Context context;
    private boolean debug;
    private File editPhotoCacheFolder;
    private ImageLoader imageLoader;
    private int mAnimRes;
    private FunctionConfig mFunctionConfig;
    private File takePhotoFolder;
    private ThemeConfig themeConfig;

    private CoreConfig(Builder builder) {
        this.debug = builder.debug;
        this.context = builder.context;
        this.imageLoader = builder.imageLoader;
        this.takePhotoFolder = builder.takePhotoFolder;
        this.editPhotoCacheFolder = builder.editPhotoCacheFolder;
        this.themeConfig = builder.themeConfig;
        this.mFunctionConfig = builder.mFunctionConfig;
        this.mAnimRes = builder.mAnimRes;
        if (this.takePhotoFolder == null) {
            this.takePhotoFolder = new File(Environment.getExternalStorageDirectory(), "/DCIM/GalleryFinal/");
        }
        if (!this.takePhotoFolder.exists()) {
            this.takePhotoFolder.mkdirs();
        }
        if (this.editPhotoCacheFolder == null) {
            this.editPhotoCacheFolder = new File(Environment.getExternalStorageDirectory() + "/DCIM/GalleryFinal/edittemp/");
        }
        if (this.editPhotoCacheFolder.exists()) {
            return;
        }
        this.editPhotoCacheFolder.mkdirs();
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class Builder {
        private Context context;
        private boolean debug;
        private File editPhotoCacheFolder;
        private ImageLoader imageLoader;
        private int mAnimRes = R.anim.gf_flip_horizontal_in;
        private FunctionConfig mFunctionConfig;
        private File takePhotoFolder;
        private ThemeConfig themeConfig;

        public Builder(Context context, ImageLoader imageLoader, ThemeConfig themeConfig) {
            this.context = context;
            this.imageLoader = imageLoader;
            this.themeConfig = themeConfig;
        }

        public Builder setDebug(boolean z) {
            this.debug = z;
            return this;
        }

        public Builder setTakePhotoFolder(File file) {
            this.takePhotoFolder = file;
            return this;
        }

        public Builder setEditPhotoCacheFolder(File file) {
            this.editPhotoCacheFolder = file;
            return this;
        }

        public Builder setFunctionConfig(FunctionConfig functionConfig) {
            this.mFunctionConfig = functionConfig;
            return this;
        }

        public Builder setAnimation(int i) {
            this.mAnimRes = i;
            return this;
        }

        public CoreConfig build() {
            return new CoreConfig(this);
        }
    }

    public boolean isDebug() {
        return this.debug;
    }

    public Context getContext() {
        return this.context;
    }

    public ImageLoader getImageLoader() {
        return this.imageLoader;
    }

    public File getTakePhotoFolder() {
        return this.takePhotoFolder;
    }

    public File getEditPhotoCacheFolder() {
        return this.editPhotoCacheFolder;
    }

    public int getAnimation() {
        return this.mAnimRes;
    }

    public ThemeConfig getThemeConfig() {
        return this.themeConfig;
    }

    public FunctionConfig getFunctionConfig() {
        return this.mFunctionConfig;
    }
}