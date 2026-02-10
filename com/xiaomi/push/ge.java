package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

public class ge {
    private static volatile ge a;

    /* renamed from: a  reason: collision with other field name */
    private final Context f521a;

    /* renamed from: a  reason: collision with other field name */
    private Map<String, gf> f522a = new HashMap();

    public static ge a(Context context) {
        if (context == null) {
            com.xiaomi.channel.commonutils.logger.b.d("[TinyDataManager]:mContext is null, TinyDataManager.getInstance(Context) failed.");
            return null;
        }
        if (a == null) {
            synchronized (ge.class) {
                if (a == null) {
                    a = new ge(context);
                }
            }
        }
        return a;
    }

    private ge(Context context) {
        this.f521a = context;
    }

    public void a(gf gfVar, String str) {
        if (gfVar == null) {
            com.xiaomi.channel.commonutils.logger.b.d("[TinyDataManager]: please do not add null mUploader to TinyDataManager.");
        } else if (TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.d("[TinyDataManager]: can not add a provider from unkown resource.");
        } else {
            m424a().put(str, gfVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public gf a() {
        gf gfVar = this.f522a.get("UPLOADER_PUSH_CHANNEL");
        if (gfVar != null) {
            return gfVar;
        }
        gf gfVar2 = this.f522a.get("UPLOADER_HTTP");
        if (gfVar2 != null) {
            return gfVar2;
        }
        return null;
    }

    /* renamed from: a  reason: collision with other method in class */
    Map<String, gf> m424a() {
        return this.f522a;
    }

    public boolean a(gk gkVar, String str) {
        if (TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.m14a("pkgName is null or empty, upload ClientUploadDataItem failed.");
            return false;
        } else if (com.xiaomi.push.service.az.a(gkVar, false)) {
            return false;
        } else {
            if (TextUtils.isEmpty(gkVar.d())) {
                gkVar.f(com.xiaomi.push.service.az.a());
            }
            gkVar.g(str);
            com.xiaomi.push.service.ba.a(this.f521a, gkVar);
            return true;
        }
    }
}