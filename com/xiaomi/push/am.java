package com.xiaomi.push;

import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: Access modifiers changed from: package-private */
public class am implements aj {
    private Context a;

    /* renamed from: a  reason: collision with other field name */
    private Class<?> f145a;

    /* renamed from: a  reason: collision with other field name */
    private Object f146a;

    /* renamed from: a  reason: collision with other field name */
    private Method f147a = null;
    private Method b = null;
    private Method c = null;
    private Method d = null;

    public am(Context context) {
        this.a = context;
        a(context);
    }

    private void a(Context context) {
        try {
            Class<?> a = s.a(context, "com.android.id.impl.IdProviderImpl");
            this.f145a = a;
            this.f146a = a.newInstance();
            this.b = this.f145a.getMethod("getOAID", Context.class);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a("miui load class error", e);
        }
    }

    @Override // com.xiaomi.push.aj
    /* renamed from: a */
    public boolean mo103a() {
        return (this.f145a == null || this.f146a == null) ? false : true;
    }

    @Override // com.xiaomi.push.aj
    /* renamed from: a */
    public String mo102a() {
        return a(this.a, this.b);
    }

    private String a(Context context, Method method) {
        Object obj = this.f146a;
        if (obj == null || method == null) {
            return null;
        }
        try {
            Object invoke = method.invoke(obj, context);
            if (invoke != null) {
                return (String) invoke;
            }
            return null;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a("miui invoke error", e);
            return null;
        }
    }
}