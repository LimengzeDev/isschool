package org.xutils.image;

/* JADX INFO: Access modifiers changed from: package-private */
public interface ReusableDrawable {
    MemCacheKey getMemCacheKey();

    void setMemCacheKey(MemCacheKey memCacheKey);
}