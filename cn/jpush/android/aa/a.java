package cn.jpush.android.aa;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.ad.f;
import cn.jpush.android.cache.Key;
import cn.jpush.android.cache.Sp;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.helper.c;
import java.util.Map;

public class a {
    private Context a;
    private cn.jpush.android.aa.b b;

    /* renamed from: cn.jpush.android.aa.a$a  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    class C0025a extends f {
        private String b;

        public C0025a(String str) {
            this.b = str;
        }

        @Override // cn.jpush.android.ad.f
        public void a() {
            if (!TextUtils.isEmpty(this.b)) {
                a.this.b.a(this.b);
                return;
            }
            Map<String, Integer> a = a.this.b.a();
            if (a == null || a.size() <= 0) {
                return;
            }
            Sp.set(a.this.a, Key.LastReportApiStatisticTime().set(Long.valueOf(System.currentTimeMillis())));
            if (c.a(a.this.a, a)) {
                a.this.b.b();
            }
        }
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private static class b {
        private static final a a = new a();
    }

    private a() {
    }

    public static final a a() {
        return b.a;
    }

    public void a(Context context) {
        if (this.a == null || this.b == null) {
            Context applicationContext = context.getApplicationContext();
            this.a = applicationContext;
            this.b = new cn.jpush.android.aa.b(applicationContext);
        }
    }

    public void a(Context context, String str) {
        String str2;
        a(context);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1589456679:
                if (str.equals("clear_all_notify")) {
                    c = 0;
                    break;
                }
                break;
            case -1346339041:
                if (str.equals("set_mobile")) {
                    c = 1;
                    break;
                }
                break;
            case -1258365551:
                if (str.equals("clear_by_id")) {
                    c = 2;
                    break;
                }
                break;
            case -834809288:
                if (str.equals("is_enable")) {
                    c = 3;
                    break;
                }
                break;
            case -653414577:
                if (str.equals("clear_local_notify")) {
                    c = 4;
                    break;
                }
                break;
            case -370069005:
                if (str.equals("geo_interval")) {
                    c = 5;
                    break;
                }
                break;
            case -98347653:
                if (str.equals("add_local_notify")) {
                    c = 6;
                    break;
                }
                break;
            case -63913041:
                if (str.equals("geo_fence_max_num")) {
                    c = 7;
                    break;
                }
                break;
            case 283445295:
                if (str.equals("delete_geo_fence")) {
                    c = '\b';
                    break;
                }
                break;
            case 784590234:
                if (str.equals("go_settings")) {
                    c = '\t';
                    break;
                }
                break;
            case 1554655777:
                if (str.equals("rm_local_notify")) {
                    c = '\n';
                    break;
                }
                break;
            case 1833972392:
                if (str.equals("on_check")) {
                    c = 11;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                str2 = "JPushInterface#clearAllNotifications";
                break;
            case 1:
                str2 = "JPushInterface#setMobileNumber";
                break;
            case 2:
                str2 = "JPushInterface#clearNotificationById";
                break;
            case 3:
                str2 = "JPushInterface#isNotificationEnabled";
                break;
            case 4:
                str2 = "JPushInterface#clearLocalNotifications";
                break;
            case 5:
                str2 = "JPushInterface#setGeofenceInterval";
                break;
            case 6:
                str2 = "JPushInterface#addLocalNotification";
                break;
            case 7:
                str2 = "JPushInterface#setMaxGeofenceNumber";
                break;
            case '\b':
                str2 = "JPushInterface#deleteGeofence";
                break;
            case '\t':
                str2 = "JPushInterface#goToAppNotificationSettings";
                break;
            case '\n':
                str2 = "JPushInterface#removeLocalNotification";
                break;
            case 11:
                str2 = "JPushMessageService#onNotificationSettingsCheck";
                break;
            default:
                str2 = "";
                break;
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Logger.d("JPushApiStatistics", "  statistic api =" + str2);
        JCoreHelper.normalExecutor(this.a, null, new C0025a(str2));
    }

    public void b() {
        long longValue = ((Long) Sp.get(this.a, Key.LastReportApiStatisticTime())).longValue();
        long currentTimeMillis = System.currentTimeMillis();
        long abs = Math.abs(currentTimeMillis - longValue);
        if (longValue == 0 || abs >= JConstants.DAY) {
            JCoreHelper.normalExecutor(this.a, null, new C0025a(""));
            return;
        }
        Logger.dd("JPushApiStatistics", "Less 24 hours since the last report so return. lastTime=" + longValue + " currentTime=" + currentTimeMillis + " diffTime=" + abs);
    }
}