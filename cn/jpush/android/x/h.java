package cn.jpush.android.x;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import java.util.ArrayList;
import java.util.Iterator;

public class h {
    public static boolean a(ArrayList<String> arrayList, Context context, String str, String str2, boolean z) {
        String str3;
        Logger.v("RichHelper", "action:loadHtmlImageResources - urlPrefix:" + str);
        if (!cn.jpush.android.ad.a.c(str) || context == null || arrayList.size() <= 0 || TextUtils.isEmpty(str2)) {
            return true;
        }
        Iterator<String> it = arrayList.iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            String next = it.next();
            if (next == null || next.startsWith(JPushConstants.HTTP_PRE) || next.startsWith(JPushConstants.HTTPS_PRE)) {
                str3 = next;
            } else {
                str3 = str + next;
            }
            if (cn.jpush.android.ad.a.a(str3, false)) {
                byte[] b = cn.jpush.android.w.a.b(str3, 5, 5000L);
                if (b != null) {
                    try {
                        String str4 = "";
                        if (next.startsWith(JPushConstants.HTTP_PRE) || next.startsWith(JPushConstants.HTTPS_PRE)) {
                            str4 = next.substring(0, next.lastIndexOf("/") + 1);
                            next = cn.jpush.android.ad.c.a(next, false);
                        }
                        String b2 = !z ? cn.jpush.android.ad.c.b(context, str2) : cn.jpush.android.ad.c.c(context, str2);
                        if (!TextUtils.isEmpty(str4)) {
                            b2 = str4.replaceAll(str, b2);
                        }
                        String str5 = b2 + next;
                        cn.jpush.android.ad.c.a(str5, b);
                        Logger.v("RichHelper", "Succeed to load image - " + str5);
                    } catch (Exception e) {
                        Logger.ww("RichHelper", "Write storage error,  create img file fail.", e);
                    }
                } else {
                    cn.jpush.android.helper.c.a(str2, 1020L, (String) null, context);
                }
            }
            z2 = false;
        }
        return z2;
    }
}