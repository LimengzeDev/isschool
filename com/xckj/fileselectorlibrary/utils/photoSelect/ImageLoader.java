package com.xckj.fileselectorlibrary.utils.photoSelect;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.xckj.fileselectorlibrary.utils.ui.GFImageView;
import java.io.Serializable;

public interface ImageLoader extends Serializable {
    void clearMemoryCache();

    void displayImage(Activity activity, Bitmap bitmap, GFImageView gFImageView, Drawable drawable, int i, int i2);

    void displayImage(Activity activity, String str, GFImageView gFImageView, Drawable drawable, int i, int i2);
}