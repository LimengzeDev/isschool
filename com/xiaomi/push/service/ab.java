package com.xiaomi.push.service;

import android.app.Notification;
import android.content.Context;
import com.xiaomi.push.dw;
import com.xiaomi.push.hc;
import java.util.Map;

public abstract class ab {
    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract long a(Context context, dw dwVar, Map<String, String> map);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract dw a(Context context, int i, String str, Map<String, String> map);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void a(hc hcVar, Map<String, String> map, int i, Notification notification);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void a(String str);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a  reason: collision with other method in class */
    public abstract boolean m637a(Context context, int i, String str, Map<String, String> map);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean a(Map<String, String> map, int i, Notification notification);
}