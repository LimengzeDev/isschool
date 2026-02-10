package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.xckj.httplibrary.ErrorCodeUtil;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.gj;
import com.xiaomi.push.gk;
import com.xiaomi.push.gq;
import com.xiaomi.push.hf;
import com.xiaomi.push.hq;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

public class az {
    private static String a;

    /* renamed from: a  reason: collision with other field name */
    private static SimpleDateFormat f990a;

    /* renamed from: a  reason: collision with other field name */
    private static AtomicLong f991a = new AtomicLong(0);

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd");
        f990a = simpleDateFormat;
        a = simpleDateFormat.format(Long.valueOf(System.currentTimeMillis()));
    }

    public static synchronized String a() {
        String str;
        synchronized (az.class) {
            String format = f990a.format(Long.valueOf(System.currentTimeMillis()));
            if (!TextUtils.equals(a, format)) {
                f991a.set(0L);
                a = format;
            }
            str = format + Constants.ACCEPT_TIME_SEPARATOR_SERVER + f991a.incrementAndGet();
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList<hf> a(List<gk> list, String str, String str2, int i) {
        int i2;
        if (list == null) {
            com.xiaomi.channel.commonutils.logger.b.d("requests can not be null in TinyDataHelper.transToThriftObj().");
            return null;
        } else if (list.size() == 0) {
            com.xiaomi.channel.commonutils.logger.b.d("requests.length is 0 in TinyDataHelper.transToThriftObj().");
            return null;
        } else {
            ArrayList<hf> arrayList = new ArrayList<>();
            gj gjVar = new gj();
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                gk gkVar = list.get(i4);
                if (gkVar != null) {
                    if (gkVar.m429a() == null || !gkVar.m429a().containsKey("item_size")) {
                        i2 = 0;
                    } else {
                        String str3 = gkVar.m429a().get("item_size");
                        if (!TextUtils.isEmpty(str3)) {
                            try {
                                i2 = Integer.parseInt(str3);
                            } catch (Exception unused) {
                            }
                            if (gkVar.m429a().size() != 1) {
                                gkVar.a((Map<String, String>) null);
                            } else {
                                gkVar.m429a().remove("item_size");
                            }
                        }
                        i2 = 0;
                        if (gkVar.m429a().size() != 1) {
                        }
                    }
                    if (i2 <= 0) {
                        i2 = hq.a(gkVar).length;
                    }
                    if (i2 > i) {
                        com.xiaomi.channel.commonutils.logger.b.d("TinyData is too big, ignore upload request item:" + gkVar.d());
                    } else {
                        if (i3 + i2 > i) {
                            arrayList.add(a(str, str2, gjVar));
                            gjVar = new gj();
                            i3 = 0;
                        }
                        gjVar.a(gkVar);
                        i3 += i2;
                    }
                }
            }
            if (gjVar.a() != 0) {
                arrayList.add(a(str, str2, gjVar));
            }
            return arrayList;
        }
    }

    private static hf a(String str, String str2, gj gjVar) {
        return new hf(ErrorCodeUtil.ERROR_UNKNOWN, false).d(str).b(str2).a(com.xiaomi.push.x.a(hq.a(gjVar))).c(gq.UploadTinyData.f561a);
    }

    public static boolean a(gk gkVar, boolean z) {
        if (gkVar == null) {
            com.xiaomi.channel.commonutils.logger.b.m14a("item is null, verfiy ClientUploadDataItem failed.");
            return true;
        } else if (!z && TextUtils.isEmpty(gkVar.f533a)) {
            com.xiaomi.channel.commonutils.logger.b.m14a("item.channel is null or empty, verfiy ClientUploadDataItem failed.");
            return true;
        } else if (TextUtils.isEmpty(gkVar.f540d)) {
            com.xiaomi.channel.commonutils.logger.b.m14a("item.category is null or empty, verfiy ClientUploadDataItem failed.");
            return true;
        } else if (TextUtils.isEmpty(gkVar.f539c)) {
            com.xiaomi.channel.commonutils.logger.b.m14a("item.name is null or empty, verfiy ClientUploadDataItem failed.");
            return true;
        } else if (!com.xiaomi.push.bc.m143a(gkVar.f540d)) {
            com.xiaomi.channel.commonutils.logger.b.m14a("item.category can only contain ascii char, verfiy ClientUploadDataItem failed.");
            return true;
        } else if (!com.xiaomi.push.bc.m143a(gkVar.f539c)) {
            com.xiaomi.channel.commonutils.logger.b.m14a("item.name can only contain ascii char, verfiy ClientUploadDataItem failed.");
            return true;
        } else if (gkVar.f538b == null || gkVar.f538b.length() <= 30720) {
            return false;
        } else {
            com.xiaomi.channel.commonutils.logger.b.m14a("item.data is too large(" + gkVar.f538b.length() + "), max size for data is 30720 , verfiy ClientUploadDataItem failed.");
            return true;
        }
    }

    public static void a(Context context, String str, String str2, long j, String str3) {
        gk gkVar = new gk();
        gkVar.d(str);
        gkVar.c(str2);
        gkVar.a(j);
        gkVar.b(str3);
        gkVar.a("push_sdk_channel");
        gkVar.g(context.getPackageName());
        gkVar.e(context.getPackageName());
        gkVar.a(true);
        gkVar.b(System.currentTimeMillis());
        gkVar.f(a());
        ba.a(context, gkVar);
    }

    public static boolean a(String str) {
        return !com.xiaomi.push.s.m607b() || Constants.HYBRID_PACKAGE_NAME.equals(str);
    }
}