package com.mob.commons;

import cn.sharesdk.framework.ShareSDK;
import java.lang.reflect.Method;

public class SHARESDK implements MobProduct {
    @Override // com.mob.commons.MobProduct
    public String getProductTag() {
        initBusiness();
        return "SHARESDK";
    }

    @Override // com.mob.commons.MobProduct
    public int getSdkver() {
        initBusiness();
        return ShareSDK.SDK_VERSION_CODE;
    }

    private void initBusiness() {
        try {
            Method declaredMethod = Class.forName("cn.sharesdk.framework").getDeclaredMethod("init", new Class[0]);
            if (!declaredMethod.isAccessible()) {
                declaredMethod.setAccessible(true);
            }
            declaredMethod.invoke(null, new Object[0]);
        } catch (Throwable unused) {
        }
    }
}