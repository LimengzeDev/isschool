package com.tencent.tbs.one.impl.a;

import android.content.Context;
import com.tencent.smtt.sdk.TbsConfig;

public final class a {
    private static final EnumC0041a[] a = {EnumC0041a.Mqq, EnumC0041a.Mtt, EnumC0041a.SogouExplorer, EnumC0041a.SogouReader};
    private static final EnumC0041a[] b = {EnumC0041a.Mqq};

    /* renamed from: com.tencent.tbs.one.impl.a.a$a  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public enum EnumC0041a {
        Mm("com.tencent.mm"),
        Mqq(TbsConfig.APP_QQ),
        Mtt(TbsConfig.APP_QB),
        SogouExplorer("sogou.mobile.explorer"),
        SogouReader("com.sogou.reader.free");
        
        private final String f;

        EnumC0041a(String str) {
            this.f = str;
        }
    }

    public static boolean a(Context context) {
        if (context == null) {
            return false;
        }
        return a(context, a);
    }

    public static boolean a(Context context, EnumC0041a... enumC0041aArr) {
        if (enumC0041aArr != null && context != null) {
            for (EnumC0041a enumC0041a : enumC0041aArr) {
                if (context.getPackageName().equals(enumC0041a.f)) {
                    return true;
                }
            }
        }
        return false;
    }
}