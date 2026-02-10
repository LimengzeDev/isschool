package com.example.is.utils.ui;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xckj.fileselectorlibrary.utils.photoSelect.ImageLoader;
import com.xckj.fileselectorlibrary.utils.ui.GFImageView;
import java.io.ByteArrayOutputStream;

public class MyImageLoader implements ImageLoader {
    private static final long serialVersionUID = 1;

    public void clearMemoryCache() {
    }

    public void displayImage(Activity activity, String str, GFImageView gFImageView, Drawable drawable, int i, int i2) {
        RequestManager with = Glide.with(activity);
        with.load("file://" + str).error(drawable).placeholder(drawable).diskCacheStrategy(DiskCacheStrategy.NONE).skipMemoryCache(true).fitCenter().into((ImageView) gFImageView);
    }

    public void displayImage(final Activity activity, Bitmap bitmap, final GFImageView gFImageView, final Drawable drawable, int i, int i2) {
        if (bitmap == null) {
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            final byte[] byteArray = byteArrayOutputStream.toByteArray();
            activity.runOnUiThread(new Runnable() { // from class: com.example.is.utils.ui.MyImageLoader.1
                @Override // java.lang.Runnable
                public void run() {
                    if (activity.isFinishing()) {
                        return;
                    }
                    Glide.with(activity).load(byteArray).error(drawable).placeholder(drawable).diskCacheStrategy(DiskCacheStrategy.NONE).skipMemoryCache(true).fitCenter().into((ImageView) gFImageView);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}