package com.xckj.isptchat.model;

import android.graphics.Bitmap;
import androidx.collection.LruCache;

public class EaseImageCache {
    private static EaseImageCache imageCache;
    private LruCache<String, Bitmap> cache;

    private EaseImageCache() {
        this.cache = null;
        this.cache = new LruCache<String, Bitmap>((int) (Runtime.getRuntime().maxMemory() / 8)) { // from class: com.xckj.isptchat.model.EaseImageCache.1
            /* JADX INFO: Access modifiers changed from: protected */
            public int sizeOf(String str, Bitmap bitmap) {
                return bitmap.getRowBytes() * bitmap.getHeight();
            }
        };
    }

    public static synchronized EaseImageCache getInstance() {
        EaseImageCache easeImageCache;
        synchronized (EaseImageCache.class) {
            if (imageCache == null) {
                imageCache = new EaseImageCache();
            }
            easeImageCache = imageCache;
        }
        return easeImageCache;
    }

    public Bitmap put(String str, Bitmap bitmap) {
        return (Bitmap) this.cache.put(str, bitmap);
    }

    public Bitmap get(String str) {
        return (Bitmap) this.cache.get(str);
    }
}