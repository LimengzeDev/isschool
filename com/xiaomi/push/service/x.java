package com.xiaomi.push.service;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.RemoteViews;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.tbs.reader.ITbsReader;
import com.xckj.base.Constant.ISKeyConstant;
import com.xckj.base.Constant.ISMsgConstant;
import com.xiaomi.push.C0114r;
import com.xiaomi.push.af;
import com.xiaomi.push.du;
import com.xiaomi.push.dv;
import com.xiaomi.push.dw;
import com.xiaomi.push.dx;
import com.xiaomi.push.g;
import com.xiaomi.push.gg;
import com.xiaomi.push.gt;
import com.xiaomi.push.hc;
import com.xiaomi.push.service.ae;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

public class x {
    public static long a;

    /* renamed from: a  reason: collision with other field name */
    private static volatile ab f1051a;

    /* renamed from: a  reason: collision with other field name */
    private static final LinkedList<Pair<Integer, hc>> f1052a = new LinkedList<>();

    /* renamed from: a  reason: collision with other field name */
    private static ExecutorService f1053a = Executors.newCachedThreadPool();

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class b {
        long a = 0;

        /* renamed from: a  reason: collision with other field name */
        Notification f1058a;
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class c {

        /* renamed from: a  reason: collision with other field name */
        public String f1059a;
        public long a = 0;

        /* renamed from: a  reason: collision with other field name */
        public boolean f1060a = false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public static boolean m722a(Context context, String str) {
        return com.xiaomi.push.g.m416b(context, str);
    }

    /* renamed from: a  reason: collision with other method in class */
    public static boolean m723a(Context context, String str, boolean z) {
        return com.xiaomi.push.j.m590a() && !z && m722a(context, str);
    }

    /* renamed from: a  reason: collision with other method in class */
    public static c m720a(Context context, hc hcVar, byte[] bArr) {
        Map<String, String> map;
        int i;
        c cVar = new c();
        g.b a2 = com.xiaomi.push.g.a(context, a(hcVar), true);
        gt m494a = hcVar.m494a();
        if (m494a != null) {
            i = m494a.c();
            map = m494a.m461a();
        } else {
            map = null;
            i = 0;
        }
        final int b2 = com.xiaomi.push.t.b(a(hcVar), i);
        if (com.xiaomi.push.j.m591a(context) && a2 == g.b.NOT_ALLOWED) {
            if (m494a != null) {
                du.a(context.getApplicationContext()).a(hcVar.b(), b(hcVar), m494a.m460a(), "10:" + a(hcVar));
            }
            com.xiaomi.channel.commonutils.logger.b.m14a("Do not notify because user block " + a(hcVar) + "‘s notification");
            return cVar;
        } else if (com.xiaomi.push.j.m591a(context) && f1051a != null && f1051a.m637a(context, b2, a(hcVar), map)) {
            if (m494a != null) {
                du.a(context.getApplicationContext()).a(hcVar.b(), b(hcVar), m494a.m460a(), "14:" + a(hcVar));
            }
            com.xiaomi.channel.commonutils.logger.b.m14a("Do not notify because card notification is canceled or sequence incorrect");
            return cVar;
        } else {
            RemoteViews a3 = a(context, hcVar, bArr);
            Bundle bundle = new Bundle();
            PendingIntent a4 = a(context, hcVar, hcVar.b(), bArr, b2, bundle);
            if (a4 == null) {
                if (m494a != null) {
                    du.a(context.getApplicationContext()).a(hcVar.b(), b(hcVar), m494a.m460a(), "11");
                }
                com.xiaomi.channel.commonutils.logger.b.m14a("The click PendingIntent is null. ");
                return cVar;
            }
            b a5 = a(context, hcVar, bArr, a3, a4, b2);
            cVar.a = a5.a;
            cVar.f1059a = a(hcVar);
            Notification notification = a5.f1058a;
            if (com.xiaomi.push.j.m591a(context) && notification != null && notification.extras != null && map != null) {
                notification.extras.putAll(bundle);
                ag.a(map, notification.extras, "use_clicked_activity", "xmsf.stat.useNCA", false);
            }
            if (com.xiaomi.push.j.m590a()) {
                if (!TextUtils.isEmpty(m494a.m460a())) {
                    notification.extras.putString("message_id", m494a.m460a());
                }
                notification.extras.putString("local_paid", hcVar.m495a());
                ag.a(map, notification.extras, "msg_busi_type");
                ag.a(map, notification.extras, "disable_notification_flags");
                String str = m494a.m466b() == null ? null : m494a.m466b().get("score_info");
                if (!TextUtils.isEmpty(str)) {
                    notification.extras.putString("score_info", str);
                }
                notification.extras.putString("pushUid", a(m494a.f596a, "n_stats_expose"));
                int i2 = -1;
                if (c(hcVar)) {
                    i2 = 1000;
                } else if (m724a(hcVar)) {
                    i2 = 3000;
                }
                notification.extras.putString("eventMessageType", String.valueOf(i2));
                notification.extras.putString("target_package", a(hcVar));
            }
            String str2 = m494a.m461a() == null ? null : m494a.m461a().get("message_count");
            if (com.xiaomi.push.j.m590a() && str2 != null) {
                try {
                    ag.a(notification, Integer.parseInt(str2));
                } catch (NumberFormatException e) {
                    if (m494a != null) {
                        du.a(context.getApplicationContext()).b(hcVar.b(), b(hcVar), m494a.m460a(), "8");
                    }
                    com.xiaomi.channel.commonutils.logger.b.d("fail to set message count. " + e);
                }
            }
            String a6 = a(hcVar);
            ag.m655a(notification, a6);
            final af a7 = af.a(context, a6);
            if (com.xiaomi.push.j.m591a(context) && f1051a != null) {
                f1051a.a(hcVar, m494a.m461a(), b2, notification);
            }
            if (com.xiaomi.push.j.m591a(context) && f1051a != null && f1051a.a(m494a.m461a(), b2, notification)) {
                com.xiaomi.channel.commonutils.logger.b.b("consume this notificaiton by agent");
            } else {
                a7.a(b2, notification);
                cVar.f1060a = true;
                com.xiaomi.channel.commonutils.logger.b.m14a("notification: " + m494a.m460a() + " is notifyied");
            }
            if (com.xiaomi.push.j.m590a() && com.xiaomi.push.j.m591a(context)) {
                ad.a().a(context, b2, notification);
                bb.m680a(context, a6, b2, m494a.m460a(), notification);
            }
            if (m724a(hcVar)) {
                du.a(context.getApplicationContext()).a(hcVar.b(), b(hcVar), m494a.m460a(), 3002, null);
            }
            if (c(hcVar)) {
                du.a(context.getApplicationContext()).a(hcVar.b(), b(hcVar), m494a.m460a(), 1002, null);
            }
            if (Build.VERSION.SDK_INT < 26) {
                String m460a = m494a != null ? m494a.m460a() : null;
                com.xiaomi.push.af a8 = com.xiaomi.push.af.a(context);
                int a9 = a(m494a.m461a());
                if (a9 > 0 && !TextUtils.isEmpty(m460a)) {
                    final String str3 = "n_timeout_" + m460a;
                    a8.m97a(str3);
                    a8.b(new af.a() { // from class: com.xiaomi.push.service.x.1
                        @Override // com.xiaomi.push.af.a
                        /* renamed from: a */
                        public String mo149a() {
                            return str3;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            a7.a(b2);
                        }
                    }, a9);
                }
            }
            Pair<Integer, hc> pair = new Pair<>(Integer.valueOf(b2), hcVar);
            LinkedList<Pair<Integer, hc>> linkedList = f1052a;
            synchronized (linkedList) {
                linkedList.add(pair);
                if (linkedList.size() > 100) {
                    linkedList.remove();
                }
            }
            return cVar;
        }
    }

    private static PendingIntent a(Context context, hc hcVar, String str, byte[] bArr, int i, Bundle bundle) {
        return a(context, hcVar, str, bArr, i, 0, a(context, hcVar, str), bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static PendingIntent a(Context context, hc hcVar, String str, byte[] bArr, int i, int i2, boolean z, Bundle bundle) {
        int i3;
        Intent intent;
        String protocol;
        if (c(hcVar)) {
            i3 = 1000;
        } else {
            i3 = m724a(hcVar) ? 3000 : -1;
        }
        gt m494a = hcVar.m494a();
        String m460a = m494a != null ? m494a.m460a() : "";
        boolean m724a = m724a(hcVar);
        if (m494a != null && !TextUtils.isEmpty(m494a.f605e)) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setData(Uri.parse(m494a.f605e));
            try {
                protocol = new URL(m494a.f605e).getProtocol();
            } catch (MalformedURLException unused) {
                com.xiaomi.channel.commonutils.logger.b.m14a("meet URL exception : " + m494a.f605e);
                intent2.setPackage(str);
            }
            if (!"http".equals(protocol) && !"https".equals(protocol)) {
                intent2.setPackage(str);
                intent2.addFlags(ITbsReader.READER_MENU_ID_FILE_SEND);
                intent2.putExtra("messageId", m460a);
                intent2.putExtra("eventMessageType", i3);
                if (Build.VERSION.SDK_INT < 31) {
                    return PendingIntent.getActivity(context, 0, intent2, 167772160);
                }
                return PendingIntent.getActivity(context, 0, intent2, 134217728);
            }
            ag.a(context, str, intent2);
            intent2.addFlags(ITbsReader.READER_MENU_ID_FILE_SEND);
            intent2.putExtra("messageId", m460a);
            intent2.putExtra("eventMessageType", i3);
            if (Build.VERSION.SDK_INT < 31) {
            }
        } else {
            if (m724a) {
                intent = new Intent();
                intent.setComponent(new ComponentName("com.xiaomi.xmsf", "com.xiaomi.mipush.sdk.PushMessageHandler"));
                intent.putExtra("mipush_payload", bArr);
                intent.putExtra("mipush_notified", true);
                intent.addCategory(String.valueOf(i));
                intent.addCategory(String.valueOf(m460a));
            } else {
                intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
                intent.setComponent(new ComponentName(str, "com.xiaomi.mipush.sdk.PushMessageHandler"));
                intent.putExtra("mipush_payload", bArr);
                intent.putExtra("mipush_notified", true);
                intent.addCategory(String.valueOf(i));
                intent.addCategory(String.valueOf(m460a));
            }
            intent.putExtra("notification_click_button", i2);
            intent.putExtra("messageId", m460a);
            intent.putExtra("eventMessageType", i3);
            if (!m724a && z) {
                Intent intent3 = new Intent();
                intent3.setComponent(a(str));
                intent3.addFlags(276824064);
                intent3.putExtra("mipush_serviceIntent", intent);
                intent3.putExtra("messageId", m460a);
                intent3.putExtra("mipush_notified", true);
                intent3.addCategory(String.valueOf(i));
                intent3.addCategory(String.valueOf(m460a));
                intent3.addCategory(String.valueOf(i2));
                a(context, intent3, hcVar, m494a, m460a, i2, bundle);
                if (Build.VERSION.SDK_INT >= 31) {
                    return PendingIntent.getActivity(context, 0, intent3, 167772160);
                }
                return PendingIntent.getActivity(context, 0, intent3, 134217728);
            }
            a(context, intent, hcVar, m494a, m460a, i2, bundle);
            if (Build.VERSION.SDK_INT >= 31) {
                return PendingIntent.getService(context, 0, intent, 167772160);
            }
            return PendingIntent.getService(context, 0, intent, 134217728);
        }
    }

    private static void a(Context context, Intent intent, hc hcVar, gt gtVar, String str, int i, Bundle bundle) {
        ComponentName component;
        if (hcVar == null || gtVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        String a2 = a(gtVar.m461a(), i);
        if (TextUtils.isEmpty(a2)) {
            return;
        }
        if (an.a.equals(a2) || an.b.equals(a2) || an.c.equals(a2)) {
            intent.putExtra("messageId", str);
            intent.putExtra("local_paid", hcVar.f684a);
            if (!TextUtils.isEmpty(hcVar.f688b)) {
                intent.putExtra("target_package", hcVar.f688b);
            }
            intent.putExtra("job_key", a(gtVar.m461a(), "jobkey"));
            intent.putExtra(i + "_target_component", a(context, hcVar.f688b, gtVar.m461a(), i, bundle));
            if (!com.xiaomi.push.j.m591a(context) || bundle == null || (component = intent.getComponent()) == null) {
                return;
            }
            bundle.putString(a("xmsf.stat.transfCompo", i), component.flattenToString());
        }
    }

    private static boolean a(Context context, hc hcVar, String str) {
        if (hcVar != null && hcVar.m494a() != null && hcVar.m494a().m461a() != null && !TextUtils.isEmpty(str)) {
            return Boolean.parseBoolean(hcVar.m494a().m461a().get("use_clicked_activity")) && j.a(context, a(str));
        }
        com.xiaomi.channel.commonutils.logger.b.m14a("should clicked activity params are null.");
        return false;
    }

    public static ComponentName a(String str) {
        return new ComponentName(str, "com.xiaomi.mipush.sdk.NotificationClickedActivity");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x004e, code lost:
        if (android.text.TextUtils.isEmpty(r3) == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0070, code lost:
        if (android.text.TextUtils.isEmpty(r3) == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0072, code lost:
        r1 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String[] a(Context context, gt gtVar) {
        String str;
        String m468c = gtVar.m468c();
        String d = gtVar.d();
        Map<String, String> m461a = gtVar.m461a();
        if (m461a != null) {
            int intValue = Float.valueOf((context.getResources().getDisplayMetrics().widthPixels / context.getResources().getDisplayMetrics().density) + 0.5f).intValue();
            if (intValue <= 320) {
                String str2 = m461a.get("title_short");
                if (!TextUtils.isEmpty(str2)) {
                    m468c = str2;
                }
                str = m461a.get("description_short");
            } else if (intValue > 360) {
                String str3 = m461a.get("title_long");
                if (!TextUtils.isEmpty(str3)) {
                    m468c = str3;
                }
                str = m461a.get("description_long");
            }
        }
        return new String[]{m468c, d};
    }

    private static String a(Map<String, String> map, String str) {
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    private static int a(Context context, String str, Map<String, String> map, int i, Bundle bundle) {
        ComponentName a2;
        Intent b2 = b(context, str, map, i, bundle);
        if (b2 == null || (a2 = j.a(context, b2)) == null) {
            return 0;
        }
        if (com.xiaomi.push.j.m591a(context) && bundle != null) {
            bundle.putString(a("xmsf.stat.tgtCompo", i), a2.flattenToString());
        }
        return a2.hashCode();
    }

    public static String a(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str + "_" + i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0427 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x028b  */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static b a(Context context, hc hcVar, byte[] bArr, RemoteViews remoteViews, PendingIntent pendingIntent, int i) {
        dw dwVar;
        boolean z;
        Bitmap a2;
        boolean z2;
        String str;
        boolean z3;
        boolean z4;
        long currentTimeMillis;
        boolean z5;
        String str2;
        int i2;
        String str3;
        String str4;
        b bVar;
        Notification notification;
        String str5;
        int a3;
        String str6;
        Bitmap a4;
        int i3;
        Bitmap a5;
        b bVar2 = new b();
        gt m494a = hcVar.m494a();
        String a6 = a(hcVar);
        Map<String, String> m461a = m494a.m461a();
        String[] a7 = a(context, m494a);
        if (remoteViews != null) {
            dwVar = new dw(context);
            dwVar.setCustomContentView(remoteViews);
        } else if (m461a != null && m461a.containsKey("notification_style_type")) {
            dwVar = a(context, hcVar, bArr, a7[1], i);
        } else {
            dwVar = new dw(context);
        }
        dw dwVar2 = dwVar;
        a(dwVar2, context, hcVar.b(), hcVar, bArr, i);
        dwVar2.setContentTitle(a7[0]);
        dwVar2.setContentText(a7[1]);
        long currentTimeMillis2 = System.currentTimeMillis();
        dwVar2.setWhen(currentTimeMillis2);
        String a8 = a(m461a, "notification_show_when");
        if (TextUtils.isEmpty(a8)) {
            if (Build.VERSION.SDK_INT >= 24) {
                dwVar2.setShowWhen(true);
            }
        } else {
            dwVar2.setShowWhen(Boolean.parseBoolean(a8));
        }
        dwVar2.setContentIntent(pendingIntent);
        a(context, a6, dwVar2, m461a);
        if (Build.VERSION.SDK_INT >= 23) {
            if (m461a == null) {
                a5 = null;
                i3 = 1;
            } else {
                i3 = 1;
                a5 = a(context, m461a.get("notification_small_icon_uri"), true);
            }
            if (a5 != null) {
                Object[] objArr = new Object[i3];
                objArr[0] = a5;
                Object a9 = com.xiaomi.push.ax.a("android.graphics.drawable.Icon", "createWithBitmap", objArr);
                if (a9 != null) {
                    Object[] objArr2 = new Object[i3];
                    objArr2[0] = a9;
                    com.xiaomi.push.ax.a((Object) dwVar2, "setSmallIcon", objArr2);
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("miui.isGrayscaleIcon", i3);
                    dwVar2.addExtras(bundle);
                } else {
                    com.xiaomi.channel.commonutils.logger.b.m14a("failed te get small icon with url:" + m461a.get("notification_small_icon_uri"));
                }
            } else {
                com.xiaomi.channel.commonutils.logger.b.m14a("failed to get small icon url:" + a(m461a, "notification_small_icon_uri"));
            }
            dwVar2.mo328a(a(m461a, "notification_small_icon_color"));
        }
        String a10 = a(m461a, "__dynamic_icon_uri");
        boolean z6 = Boolean.parseBoolean(a(m461a, "__adiom")) || !com.xiaomi.push.j.m590a();
        if (!TextUtils.isEmpty(a10) && z6) {
            if (a10.startsWith("http")) {
                ae.b a11 = ae.a(context, a10, true);
                if (a11 != null) {
                    a4 = a11.f941a;
                    bVar2.a = a11.a;
                } else {
                    a4 = null;
                }
            } else {
                a4 = ae.a(context, a10);
            }
            if (a4 != null) {
                dwVar2.setLargeIcon(a4);
                z = true;
                a2 = m461a != null ? null : a(context, m461a.get("notification_large_icon_uri"), true);
                if (a2 != null) {
                    dwVar2.setLargeIcon(a2);
                }
                if (m461a != null || Build.VERSION.SDK_INT < 24) {
                    z2 = false;
                    str = null;
                    z3 = false;
                    z4 = true;
                } else {
                    String str7 = m461a.get("notification_group");
                    boolean parseBoolean = Boolean.parseBoolean(m461a.get("notification_is_summary"));
                    boolean parseBoolean2 = Boolean.parseBoolean(m461a.get("notification_group_disable_default"));
                    if (TextUtils.isEmpty(str7) && (com.xiaomi.push.j.m590a() || !parseBoolean2)) {
                        str7 = a(hcVar);
                    }
                    String str8 = str7;
                    com.xiaomi.push.ax.a((Object) dwVar2, "setGroupSummary", Boolean.valueOf(parseBoolean));
                    String str9 = m461a.get("notification_style_type");
                    if ("com.xiaomi.xmsf".equals(context.getPackageName()) && (ISMsgConstant.CHAT_TYPE_TEACHER_FREE.equals(str9) || ISMsgConstant.CHAT_TYPE_CHARGE_YES.equals(str9))) {
                        z3 = true;
                        z4 = true;
                        str = a(hcVar) + "_custom_" + currentTimeMillis2;
                        z2 = parseBoolean;
                    } else {
                        z2 = parseBoolean;
                        z3 = false;
                        z4 = true;
                        str = str8;
                    }
                }
                dwVar2.setAutoCancel(z4);
                currentTimeMillis = System.currentTimeMillis();
                if (m461a != null && m461a.containsKey("ticker")) {
                    dwVar2.setTicker(m461a.get("ticker"));
                }
                if (currentTimeMillis - a <= 10000) {
                    a = currentTimeMillis;
                    i2 = m494a.f592a;
                    if (m727b(context, a6)) {
                        i2 = a(context, a6);
                    }
                    dwVar2.setDefaults(i2);
                    if (m461a != null && (i2 & 1) != 0) {
                        String str10 = m461a.get("sound_uri");
                        if (!TextUtils.isEmpty(str10)) {
                            z5 = z;
                            StringBuilder sb = new StringBuilder();
                            str2 = "com.xiaomi.xmsf";
                            sb.append("android.resource://");
                            sb.append(a6);
                            if (str10.startsWith(sb.toString())) {
                                dwVar2.setDefaults(i2 ^ 1);
                                dwVar2.setSound(Uri.parse(str10));
                            }
                        }
                    }
                    z5 = z;
                    str2 = "com.xiaomi.xmsf";
                } else {
                    z5 = z;
                    str2 = "com.xiaomi.xmsf";
                    i2 = -100;
                }
                if (com.xiaomi.push.j.m591a(context)) {
                    str3 = str;
                } else if (f1051a != null) {
                    str3 = str;
                    bVar2.a += f1051a.a(context, dwVar2, m461a);
                } else {
                    str3 = str;
                    com.xiaomi.channel.commonutils.logger.b.d("Handle focus notification error, because the object of NotificationAgent is null.");
                }
                if (m461a == null && Build.VERSION.SDK_INT >= 26) {
                    af a12 = af.a(context, a6);
                    if (a(m461a) > 0) {
                        bVar = bVar2;
                        str6 = "0";
                        com.xiaomi.push.ax.a((Object) dwVar2, "setTimeoutAfter", Long.valueOf(a3 * 1000));
                    } else {
                        str6 = "0";
                        bVar = bVar2;
                    }
                    ac.a(m494a);
                    String str11 = m461a.get("channel_id");
                    if (!TextUtils.isEmpty(str11) || context.getApplicationInfo().targetSdkVersion >= 26) {
                        String a13 = a(context, a6, m461a);
                        int b2 = b(m461a);
                        int i4 = m494a.f592a;
                        bb.a(context, m461a, dwVar2, currentTimeMillis2);
                        com.xiaomi.push.ax.a((Object) dwVar2, "setChannelId", ac.a(a12, str11, a13, m461a.get("channel_description"), i4, b2, m461a.get("sound_uri"), m461a.get("channel_perm")));
                        if (i2 == -100 && ag.a(m461a)) {
                            ag.a(dwVar2, z2);
                        }
                        if ("pulldown".equals(ag.a((Object) m461a)) && ag.a(m461a)) {
                            str4 = str6;
                            if (Objects.equals(m461a.get("pull_down_pop_type"), str4)) {
                                ag.a(dwVar2, z2);
                            }
                        } else {
                            str4 = str6;
                        }
                        if ("tts".equals(ag.a((Object) m461a)) && ag.a(m461a)) {
                            ag.a(dwVar2, z2);
                        }
                    } else {
                        str4 = str6;
                    }
                    String str12 = m461a.get("background_color");
                    if (!TextUtils.isEmpty(str12)) {
                        try {
                            int parseInt = Integer.parseInt(str12);
                            dwVar2.setOngoing(true);
                            dwVar2.setColor(parseInt);
                            com.xiaomi.push.ax.a((Object) dwVar2, "setColorized", true);
                        } catch (Exception e) {
                            com.xiaomi.channel.commonutils.logger.b.a(e);
                        }
                    }
                } else {
                    str4 = "0";
                    bVar = bVar2;
                    if (m461a != null && Build.VERSION.SDK_INT < 26) {
                        com.xiaomi.push.ax.a((Object) dwVar2, "setPriority", Integer.valueOf(c(m461a)));
                    }
                }
                if (str3 != null) {
                    com.xiaomi.push.ax.a((Object) dwVar2, "setGroup", !z3 ? ad.a().a(context, dwVar2, str3) : str3);
                }
                if (com.xiaomi.push.j.m596c() && str2.equals(context.getPackageName())) {
                    com.xiaomi.push.ax.a("miui.util.NotificationHelper", "setTargetPkg", context, dwVar2, a(hcVar));
                }
                if (com.xiaomi.push.j.m591a(context) && C0114r.b(context) && m461a != null && m461a.containsKey("miui.fold.timeout")) {
                    str5 = m461a.get("miui.fold.timeout");
                    if (!TextUtils.isEmpty(str5)) {
                        try {
                            long longValue = Long.valueOf(str5).longValue() * 1000;
                            if (longValue > 0) {
                                Bundle bundle2 = new Bundle();
                                bundle2.putLong("miui.fold.timeout", longValue);
                                dwVar2.addExtras(bundle2);
                            } else {
                                com.xiaomi.channel.commonutils.logger.b.m14a("illegal history notification fold timeout value , time: " + str5);
                            }
                        } catch (Throwable th) {
                            com.xiaomi.channel.commonutils.logger.b.d("exception occurred in setting history notification fold timeout time, time: " + str5 + " exception: " + th);
                        }
                    }
                }
                notification = dwVar2.getNotification();
                if (z5 && com.xiaomi.push.j.m590a()) {
                    a(notification);
                }
                if (m461a != null) {
                    if (notification.extras == null) {
                        notification.extras = new Bundle();
                    }
                    if (!TextUtils.isEmpty(m461a.get("enable_keyguard"))) {
                        ag.b(notification, Boolean.parseBoolean(m461a.get("enable_keyguard")));
                    }
                    if (!TextUtils.isEmpty(m461a.get("enable_float"))) {
                        ag.a(notification, Boolean.parseBoolean(m461a.get("enable_float")));
                    }
                    if (!TextUtils.isEmpty(m461a.get("float_small_win")) && str4.equals(m461a.get("float_small_win")) && com.xiaomi.push.g.d(context, a6)) {
                        ag.a(notification, false);
                    }
                    int a14 = com.xiaomi.push.t.a(m461a.get("section_is_prr"), -1);
                    int a15 = com.xiaomi.push.t.a(m461a.get("section_prr_cl"), -1);
                    if (a14 >= 0 && a15 >= 0) {
                        ag.a(notification, a14, a15);
                    }
                }
                b bVar3 = bVar;
                bVar3.f1058a = notification;
                return bVar3;
            }
        }
        z = false;
        if (m461a != null) {
        }
        if (a2 != null) {
        }
        if (m461a != null) {
        }
        z2 = false;
        str = null;
        z3 = false;
        z4 = true;
        dwVar2.setAutoCancel(z4);
        currentTimeMillis = System.currentTimeMillis();
        if (m461a != null) {
            dwVar2.setTicker(m461a.get("ticker"));
        }
        if (currentTimeMillis - a <= 10000) {
        }
        if (com.xiaomi.push.j.m591a(context)) {
        }
        if (m461a == null) {
        }
        str4 = "0";
        bVar = bVar2;
        if (m461a != null) {
            com.xiaomi.push.ax.a((Object) dwVar2, "setPriority", Integer.valueOf(c(m461a)));
        }
        if (str3 != null) {
        }
        if (com.xiaomi.push.j.m596c()) {
            com.xiaomi.push.ax.a("miui.util.NotificationHelper", "setTargetPkg", context, dwVar2, a(hcVar));
        }
        if (com.xiaomi.push.j.m591a(context)) {
            str5 = m461a.get("miui.fold.timeout");
            if (!TextUtils.isEmpty(str5)) {
            }
        }
        notification = dwVar2.getNotification();
        if (z5) {
            a(notification);
        }
        if (m461a != null) {
        }
        b bVar32 = bVar;
        bVar32.f1058a = notification;
        return bVar32;
    }

    /* renamed from: b  reason: collision with other method in class */
    private static boolean m729b(Map<String, String> map) {
        if (map == null) {
            com.xiaomi.channel.commonutils.logger.b.m14a("meta extra is null");
            return false;
        }
        return "6".equals(map.get("notification_style_type"));
    }

    private static void a(dw dwVar, Context context, String str, hc hcVar, byte[] bArr, int i) {
        PendingIntent a2;
        PendingIntent a3;
        PendingIntent a4;
        PendingIntent a5;
        Map<String, String> m461a = hcVar.m494a().m461a();
        if (TextUtils.equals(ISMsgConstant.CHAT_TYPE_CHARGE_YES, m461a.get("notification_style_type")) || TextUtils.equals(ISMsgConstant.CHAT_TYPE_TEACHER_FREE, m461a.get("notification_style_type"))) {
            return;
        }
        Bundle bundle = new Bundle();
        if (m729b(m461a)) {
            for (int i2 = 1; i2 <= 3; i2++) {
                String str2 = m461a.get(String.format("cust_btn_%s_n", Integer.valueOf(i2)));
                if (!TextUtils.isEmpty(str2) && (a5 = a(context, str, hcVar, bArr, i, i2, bundle)) != null) {
                    dwVar.addAction(0, str2, a5);
                }
            }
            dwVar.addExtras(bundle);
            return;
        }
        if (!TextUtils.isEmpty(m461a.get("notification_style_button_left_name")) && (a4 = a(context, str, hcVar, bArr, i, 1, bundle)) != null) {
            dwVar.addAction(0, m461a.get("notification_style_button_left_name"), a4);
        }
        if (!TextUtils.isEmpty(m461a.get("notification_style_button_mid_name")) && (a3 = a(context, str, hcVar, bArr, i, 2, bundle)) != null) {
            dwVar.addAction(0, m461a.get("notification_style_button_mid_name"), a3);
        }
        if (!TextUtils.isEmpty(m461a.get("notification_style_button_right_name")) && (a2 = a(context, str, hcVar, bArr, i, 3, bundle)) != null) {
            dwVar.addAction(0, m461a.get("notification_style_button_right_name"), a2);
        }
        dwVar.addExtras(bundle);
    }

    private static PendingIntent a(Context context, String str, hc hcVar, byte[] bArr, int i, int i2, Bundle bundle) {
        Map<String, String> m461a = hcVar.m494a().m461a();
        if (m461a == null) {
            return null;
        }
        boolean a2 = a(context, hcVar, str);
        if (a2) {
            return a(context, hcVar, str, bArr, i, i2, a2, bundle);
        }
        Intent m719a = m719a(context, str, m461a, i2, bundle);
        if (m719a != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                return PendingIntent.getActivity(context, 0, m719a, 167772160);
            }
            return PendingIntent.getActivity(context, 0, m719a, 134217728);
        }
        return null;
    }

    public static String a(Map<String, String> map, int i) {
        String format;
        if (i == 0) {
            format = "notify_effect";
        } else {
            format = m729b(map) ? String.format("cust_btn_%s_ne", Integer.valueOf(i)) : i == 1 ? "notification_style_button_left_notify_effect" : i == 2 ? "notification_style_button_mid_notify_effect" : i == 3 ? "notification_style_button_right_notify_effect" : i == 4 ? "notification_colorful_button_notify_effect" : null;
        }
        if (map == null || format == null) {
            return null;
        }
        return map.get(format);
    }

    /* renamed from: a  reason: collision with other method in class */
    public static Intent m719a(Context context, String str, Map<String, String> map, int i, Bundle bundle) {
        if (m729b(map)) {
            return a(context, str, map, String.format("cust_btn_%s_ne", Integer.valueOf(i)), String.format("cust_btn_%s_iu", Integer.valueOf(i)), String.format("cust_btn_%s_ic", Integer.valueOf(i)), String.format("cust_btn_%s_wu", Integer.valueOf(i)), i, bundle);
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return null;
                    }
                    return a(context, str, map, "notification_colorful_button_notify_effect", "notification_colorful_button_intent_uri", "notification_colorful_button_intent_class", "notification_colorful_button_web_uri", i, bundle);
                }
                return a(context, str, map, "notification_style_button_right_notify_effect", "notification_style_button_right_intent_uri", "notification_style_button_right_intent_class", "notification_style_button_right_web_uri", i, bundle);
            }
            return a(context, str, map, "notification_style_button_mid_notify_effect", "notification_style_button_mid_intent_uri", "notification_style_button_mid_intent_class", "notification_style_button_mid_web_uri", i, bundle);
        }
        return a(context, str, map, "notification_style_button_left_notify_effect", "notification_style_button_left_intent_uri", "notification_style_button_left_intent_class", "notification_style_button_left_web_uri", i, bundle);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:77|(1:100)(1:81)|(2:82|83)|(3:88|89|90)|91|92|93|89|90) */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0131, code lost:
        r5 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0135, code lost:
        com.xiaomi.channel.commonutils.logger.b.d("Cause: " + r5.getMessage());
        r5 = "11";
     */
    /* JADX WARN: Removed duplicated region for block: B:74:0x015c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0190  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Intent a(Context context, String str, Map<String, String> map, String str2, String str3, String str4, String str5, int i, Bundle bundle) {
        String str6;
        Intent launchIntentForPackage;
        String str7;
        String str8;
        Intent intent;
        String protocol;
        String str9;
        String str10;
        Intent intent2;
        String str11 = map.get(str2);
        if (TextUtils.isEmpty(str11)) {
            return null;
        }
        if (an.a.equals(str11)) {
            try {
                launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.d("Cause: " + e.getMessage());
                str6 = "9";
            }
        } else {
            if (an.b.equals(str11)) {
                if (map.containsKey(str3)) {
                    String str12 = map.get(str3);
                    if (TextUtils.isEmpty(str12)) {
                        str9 = ISMsgConstant.CHAT_TYPE_CHARGE_YES;
                    } else {
                        str9 = str12.indexOf("#") != str12.lastIndexOf("#") ? "7" : "0";
                    }
                    if (str12 != null) {
                        try {
                            intent2 = Intent.parseUri(str12, 1);
                        } catch (URISyntaxException e2) {
                            e = e2;
                            intent2 = null;
                        }
                        try {
                            intent2.setPackage(str);
                            str10 = str9;
                        } catch (URISyntaxException e3) {
                            e = e3;
                            com.xiaomi.channel.commonutils.logger.b.d("Cause: " + e.getMessage());
                            str10 = "10";
                            str7 = str10;
                            launchIntentForPackage = intent2;
                            if (com.xiaomi.push.j.m591a(context)) {
                            }
                            if (launchIntentForPackage != null) {
                            }
                            return null;
                        }
                    } else {
                        str10 = str9;
                        intent2 = null;
                    }
                    str7 = str10;
                    launchIntentForPackage = intent2;
                    if (com.xiaomi.push.j.m591a(context) && bundle != null) {
                        if (launchIntentForPackage != null) {
                            ComponentName component = launchIntentForPackage.getComponent();
                            if (component != null) {
                                if (str7 == "0") {
                                    str7 = "1";
                                }
                                bundle.putString(a("xmsf.stat.tgtCompo", i), component.flattenToString());
                            } else if (str7 == "0") {
                                str7 = ISMsgConstant.CHAT_TYPE_CHARGE_NO;
                            }
                        }
                        bundle.putString(a("xmsf.stat.notifyEffect", i), str11);
                        bundle.putString(a("xmsf.stat.uriParse", i), str7);
                    }
                    if (launchIntentForPackage != null) {
                        launchIntentForPackage.addFlags(ITbsReader.READER_MENU_ID_FILE_SEND);
                        try {
                            if (context.getPackageManager().resolveActivity(launchIntentForPackage, WXMediaMessage.THUMB_LENGTH_LIMIT) != null) {
                                return launchIntentForPackage;
                            }
                            if (Build.VERSION.SDK_INT >= 30 && !com.xiaomi.push.j.m591a(context) && an.c.equals(str11)) {
                                return launchIntentForPackage;
                            }
                            com.xiaomi.channel.commonutils.logger.b.m14a("not resolve activity:" + launchIntentForPackage + "for buttons");
                        } catch (Exception e4) {
                            com.xiaomi.channel.commonutils.logger.b.d("Cause: " + e4.getMessage());
                        }
                    }
                    return null;
                } else if (map.containsKey(str4)) {
                    String str13 = map.get(str4);
                    str7 = TextUtils.isEmpty(str13) ? ISMsgConstant.CHAT_TYPE_TEACHER_FREE : "0";
                    intent = new Intent();
                    intent.setComponent(new ComponentName(str, str13));
                } else {
                    str6 = "5";
                    str7 = str6;
                    launchIntentForPackage = null;
                    if (com.xiaomi.push.j.m591a(context)) {
                        if (launchIntentForPackage != null) {
                        }
                        bundle.putString(a("xmsf.stat.notifyEffect", i), str11);
                        bundle.putString(a("xmsf.stat.uriParse", i), str7);
                    }
                    if (launchIntentForPackage != null) {
                    }
                    return null;
                }
            } else if (an.c.equals(str11)) {
                String str14 = map.get(str5);
                if (!TextUtils.isEmpty(str14)) {
                    String trim = str14.trim();
                    if (trim.startsWith("http://") || trim.startsWith("https://")) {
                        str8 = "0";
                    } else {
                        trim = "http://" + trim;
                        str8 = "8";
                    }
                    try {
                        protocol = new URL(trim).getProtocol();
                    } catch (MalformedURLException e5) {
                        e = e5;
                        intent = null;
                    }
                    if (!"http".equals(protocol) && !"https".equals(protocol)) {
                        intent = null;
                        String str15 = str8;
                        str7 = str15;
                    }
                    intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse(trim));
                    ag.a(context, str, intent);
                    String str152 = str8;
                    str7 = str152;
                } else {
                    str6 = "6";
                    str7 = str6;
                    launchIntentForPackage = null;
                    if (com.xiaomi.push.j.m591a(context)) {
                    }
                    if (launchIntentForPackage != null) {
                    }
                    return null;
                }
            } else {
                launchIntentForPackage = null;
            }
            launchIntentForPackage = intent;
            if (com.xiaomi.push.j.m591a(context)) {
            }
            if (launchIntentForPackage != null) {
            }
            return null;
        }
        str7 = "0";
        if (com.xiaomi.push.j.m591a(context)) {
        }
        if (launchIntentForPackage != null) {
        }
        return null;
    }

    private static dw a(Context context, hc hcVar, byte[] bArr, String str, int i) {
        String a2 = a(hcVar);
        Map<String, String> m461a = hcVar.m494a().m461a();
        String str2 = m461a.get("notification_style_type");
        dw a3 = (!com.xiaomi.push.j.m591a(context) || f1051a == null) ? null : f1051a.a(context, i, a2, m461a);
        if (a3 != null) {
            a3.a(m461a);
            return a3;
        } else if (ISMsgConstant.CHAT_TYPE_CHARGE_NO.equals(str2)) {
            dw dwVar = new dw(context);
            Bitmap a4 = TextUtils.isEmpty(m461a.get("notification_bigPic_uri")) ? null : a(context, m461a.get("notification_bigPic_uri"), false);
            if (a4 == null) {
                com.xiaomi.channel.commonutils.logger.b.m14a("can not get big picture.");
                return dwVar;
            }
            Notification.BigPictureStyle bigPictureStyle = new Notification.BigPictureStyle(dwVar);
            bigPictureStyle.bigPicture(a4);
            bigPictureStyle.setSummaryText(str);
            bigPictureStyle.bigLargeIcon((Bitmap) null);
            dwVar.setStyle(bigPictureStyle);
            return dwVar;
        } else if ("1".equals(str2)) {
            dw dwVar2 = new dw(context);
            dwVar2.setStyle(new Notification.BigTextStyle().bigText(str));
            return dwVar2;
        } else if (ISMsgConstant.CHAT_TYPE_TEACHER_FREE.equals(str2) && com.xiaomi.push.j.m590a()) {
            dv dvVar = new dv(context, a2);
            if (!TextUtils.isEmpty(m461a.get("notification_banner_image_uri"))) {
                dvVar.a(a(context, m461a.get("notification_banner_image_uri"), false));
            }
            if (!TextUtils.isEmpty(m461a.get("notification_banner_icon_uri"))) {
                dvVar.b(a(context, m461a.get("notification_banner_icon_uri"), false));
            }
            dvVar.a(m461a);
            return dvVar;
        } else if (ISMsgConstant.CHAT_TYPE_CHARGE_YES.equals(str2) && com.xiaomi.push.j.m590a()) {
            dx dxVar = new dx(context, i, a2);
            if (!TextUtils.isEmpty(m461a.get("notification_colorful_button_text"))) {
                Bundle bundle = new Bundle();
                PendingIntent a5 = a(context, a2, hcVar, bArr, i, 4, bundle);
                if (a5 != null) {
                    dxVar.a(m461a.get("notification_colorful_button_text"), a5).mo328a(m461a.get("notification_colorful_button_bg_color"));
                }
                dxVar.addExtras(bundle);
            }
            if (!TextUtils.isEmpty(m461a.get("notification_colorful_bg_color"))) {
                dxVar.b(m461a.get("notification_colorful_bg_color"));
            } else if (!TextUtils.isEmpty(m461a.get("notification_colorful_bg_image_uri"))) {
                dxVar.a(a(context, m461a.get("notification_colorful_bg_image_uri"), false));
            }
            dxVar.a(m461a);
            return dxVar;
        } else {
            return new dw(context);
        }
    }

    private static int a(Map<String, String> map) {
        String str = map == null ? null : map.get("timeout");
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return 0;
        }
    }

    private static RemoteViews a(Context context, hc hcVar, byte[] bArr) {
        gt m494a = hcVar.m494a();
        String a2 = a(hcVar);
        if (m494a != null && m494a.m461a() != null) {
            Map<String, String> m461a = m494a.m461a();
            String str = m461a.get("layout_name");
            String str2 = m461a.get("layout_value");
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                try {
                    Resources resourcesForApplication = context.getPackageManager().getResourcesForApplication(a2);
                    int identifier = resourcesForApplication.getIdentifier(str, "layout", a2);
                    if (identifier == 0) {
                        return null;
                    }
                    RemoteViews remoteViews = new RemoteViews(a2, identifier);
                    try {
                        JSONObject jSONObject = new JSONObject(str2);
                        if (jSONObject.has(ISKeyConstant.KEY_HTTP_SEND_MESSAGE_TO_IS_CONTEXT)) {
                            JSONObject jSONObject2 = jSONObject.getJSONObject(ISKeyConstant.KEY_HTTP_SEND_MESSAGE_TO_IS_CONTEXT);
                            Iterator<String> keys = jSONObject2.keys();
                            while (keys.hasNext()) {
                                String next = keys.next();
                                String string = jSONObject2.getString(next);
                                int identifier2 = resourcesForApplication.getIdentifier(next, "id", a2);
                                if (identifier2 > 0) {
                                    remoteViews.setTextViewText(identifier2, string);
                                }
                            }
                        }
                        if (jSONObject.has("image")) {
                            JSONObject jSONObject3 = jSONObject.getJSONObject("image");
                            Iterator<String> keys2 = jSONObject3.keys();
                            while (keys2.hasNext()) {
                                String next2 = keys2.next();
                                String string2 = jSONObject3.getString(next2);
                                int identifier3 = resourcesForApplication.getIdentifier(next2, "id", a2);
                                int identifier4 = resourcesForApplication.getIdentifier(string2, "drawable", a2);
                                if (identifier3 > 0) {
                                    remoteViews.setImageViewResource(identifier3, identifier4);
                                }
                            }
                        }
                        if (jSONObject.has("time")) {
                            JSONObject jSONObject4 = jSONObject.getJSONObject("time");
                            Iterator<String> keys3 = jSONObject4.keys();
                            while (keys3.hasNext()) {
                                String next3 = keys3.next();
                                String string3 = jSONObject4.getString(next3);
                                if (string3.length() == 0) {
                                    string3 = "yy-MM-dd hh:mm";
                                }
                                int identifier5 = resourcesForApplication.getIdentifier(next3, "id", a2);
                                if (identifier5 > 0) {
                                    remoteViews.setTextViewText(identifier5, new SimpleDateFormat(string3).format(new Date(System.currentTimeMillis())));
                                }
                            }
                        }
                        return remoteViews;
                    } catch (JSONException e) {
                        com.xiaomi.channel.commonutils.logger.b.a(e);
                        return null;
                    }
                } catch (PackageManager.NameNotFoundException e2) {
                    com.xiaomi.channel.commonutils.logger.b.a(e2);
                }
            }
        }
        return null;
    }

    private static Bitmap a(Context context, int i) {
        return a(context.getResources().getDrawable(i));
    }

    private static int b(Context context, String str) {
        int a2 = a(context, str, "mipush_notification");
        int a3 = a(context, str, "mipush_small_notification");
        if (a2 <= 0) {
            a2 = a3 > 0 ? a3 : context.getApplicationInfo().icon;
        }
        return a2 == 0 ? context.getApplicationInfo().logo : a2;
    }

    private static int a(Context context, String str, String str2) {
        if (str.equals(context.getPackageName())) {
            return context.getResources().getIdentifier(str2, "drawable", str);
        }
        return 0;
    }

    public static Bitmap a(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (intrinsicWidth <= 0) {
            intrinsicWidth = 1;
        }
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight > 0 ? intrinsicHeight : 1, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return createBitmap;
    }

    private static Notification a(Notification notification) {
        Object a2 = com.xiaomi.push.ax.a(notification, "extraNotification");
        if (a2 != null) {
            com.xiaomi.push.ax.a(a2, "setCustomizedIcon", true);
        }
        return notification;
    }

    public static String a(hc hcVar) {
        gt m494a;
        if ("com.xiaomi.xmsf".equals(hcVar.f688b) && (m494a = hcVar.m494a()) != null && m494a.m461a() != null) {
            String str = m494a.m461a().get("miui_package_name");
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return hcVar.f688b;
    }

    /* renamed from: a  reason: collision with other method in class */
    public static void m721a(Context context, String str) {
        a(context, str, -1);
    }

    public static void a(Context context, String str, int i) {
        a(context, str, i, -1);
    }

    public static void a(Context context, String str, int i, int i2) {
        int hashCode;
        if (context == null || TextUtils.isEmpty(str) || i < -1) {
            return;
        }
        af a2 = af.a(context, str);
        List<StatusBarNotification> m654b = a2.m654b();
        if (com.xiaomi.push.t.a(m654b)) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        boolean z = false;
        if (i == -1) {
            hashCode = 0;
            z = true;
        } else {
            hashCode = ((str.hashCode() / 10) * 10) + i;
        }
        Iterator<StatusBarNotification> it = m654b.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            StatusBarNotification next = it.next();
            if (!TextUtils.isEmpty(String.valueOf(next.getId()))) {
                int id = next.getId();
                if (z) {
                    linkedList.add(next);
                    a2.a(id);
                } else if (hashCode == id) {
                    d.a(context, next, i2);
                    linkedList.add(next);
                    a2.a(id);
                    break;
                }
            }
        }
        a(context, linkedList);
    }

    /* renamed from: b  reason: collision with other method in class */
    public static void m726b(Context context, String str) {
        if (!com.xiaomi.push.j.m591a(context) || f1051a == null || TextUtils.isEmpty(str)) {
            return;
        }
        f1051a.a(str);
    }

    public static void a(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        af a2 = af.a(context, str);
        List<StatusBarNotification> m654b = a2.m654b();
        if (com.xiaomi.push.t.a(m654b)) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        for (StatusBarNotification statusBarNotification : m654b) {
            Notification notification = statusBarNotification.getNotification();
            if (notification != null && !TextUtils.isEmpty(String.valueOf(statusBarNotification.getId()))) {
                int id = statusBarNotification.getId();
                String a3 = ag.a(notification);
                String b2 = ag.b(notification);
                if (!TextUtils.isEmpty(a3) && !TextUtils.isEmpty(b2) && a(a3, str2) && a(b2, str3)) {
                    linkedList.add(statusBarNotification);
                    a2.a(id);
                }
            }
        }
        a(context, linkedList);
    }

    private static boolean a(String str, String str2) {
        return TextUtils.isEmpty(str) || str2.contains(str);
    }

    public static void a(Context context, LinkedList<? extends Object> linkedList) {
        if (linkedList == null || linkedList.size() <= 0) {
            return;
        }
        az.a(context, "category_clear_notification", "clear_notification", linkedList.size(), "");
    }

    static int a(Context context, String str) {
        return context.getSharedPreferences("pref_notify_type", 0).getInt(str, Integer.MAX_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(Context context, String str) {
        context.getSharedPreferences("pref_notify_type", 0).edit().remove(str).commit();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b  reason: collision with other method in class */
    public static boolean m727b(Context context, String str) {
        return context.getSharedPreferences("pref_notify_type", 0).contains(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(Context context, String str, int i) {
        context.getSharedPreferences("pref_notify_type", 0).edit().putInt(str, i).commit();
    }

    /* renamed from: a  reason: collision with other method in class */
    public static boolean m725a(Map<String, String> map) {
        if (map == null || !map.containsKey("notify_foreground")) {
            return true;
        }
        return "1".equals(map.get("notify_foreground"));
    }

    private static boolean a(gt gtVar) {
        if (gtVar != null) {
            String m460a = gtVar.m460a();
            return !TextUtils.isEmpty(m460a) && m460a.length() == 22 && "satuigmo".indexOf(m460a.charAt(0)) >= 0;
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public static boolean m724a(hc hcVar) {
        gt m494a = hcVar.m494a();
        return a(m494a) && m494a.l();
    }

    /* renamed from: b  reason: collision with other method in class */
    public static boolean m728b(hc hcVar) {
        gt m494a = hcVar.m494a();
        return a(m494a) && m494a.f598b == 1 && !m724a(hcVar);
    }

    public static boolean c(hc hcVar) {
        gt m494a = hcVar.m494a();
        return a(m494a) && m494a.f598b == 0 && !m724a(hcVar);
    }

    public static boolean d(hc hcVar) {
        return hcVar.a() == gg.Registration;
    }

    public static boolean e(hc hcVar) {
        return m724a(hcVar) || c(hcVar) || m728b(hcVar);
    }

    public static String b(hc hcVar) {
        return m724a(hcVar) ? "E100002" : c(hcVar) ? "E100000" : m728b(hcVar) ? "E100001" : d(hcVar) ? "E100003" : "";
    }

    private static Bitmap a(Context context, String str, boolean z) {
        Future submit = f1053a.submit(new a(str, context, z));
        try {
            try {
                try {
                    Bitmap bitmap = (Bitmap) submit.get(180L, TimeUnit.SECONDS);
                    return bitmap == null ? bitmap : bitmap;
                } catch (ExecutionException e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    submit.cancel(true);
                    return null;
                }
            } catch (InterruptedException e2) {
                com.xiaomi.channel.commonutils.logger.b.a(e2);
                submit.cancel(true);
                return null;
            } catch (TimeoutException e3) {
                com.xiaomi.channel.commonutils.logger.b.a(e3);
                submit.cancel(true);
                return null;
            }
        } finally {
            submit.cancel(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class a implements Callable<Bitmap> {
        private Context a;

        /* renamed from: a  reason: collision with other field name */
        private String f1056a;

        /* renamed from: a  reason: collision with other field name */
        private boolean f1057a;

        public a(String str, Context context, boolean z) {
            this.a = context;
            this.f1056a = str;
            this.f1057a = z;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Bitmap call() {
            if (!TextUtils.isEmpty(this.f1056a)) {
                if (this.f1056a.startsWith("http")) {
                    ae.b a = ae.a(this.a, this.f1056a, this.f1057a);
                    if (a != null) {
                        return a.f941a;
                    }
                    com.xiaomi.channel.commonutils.logger.b.m14a("Failed get online picture/icon resource");
                    return null;
                }
                Bitmap a2 = ae.a(this.a, this.f1056a);
                if (a2 == null) {
                    com.xiaomi.channel.commonutils.logger.b.m14a("Failed get online picture/icon resource");
                    return a2;
                }
                return a2;
            }
            com.xiaomi.channel.commonutils.logger.b.m14a("Failed get online picture/icon resource cause picUrl is empty");
            return null;
        }
    }

    private static String a(Context context, String str, Map<String, String> map) {
        if (map != null && !TextUtils.isEmpty(map.get("channel_name"))) {
            return map.get("channel_name");
        }
        return com.xiaomi.push.g.m415b(context, str);
    }

    private static int b(Map<String, String> map) {
        if (map != null) {
            String str = map.get("channel_importance");
            if (TextUtils.isEmpty(str)) {
                return 3;
            }
            try {
                com.xiaomi.channel.commonutils.logger.b.c("importance=" + str);
                return Integer.parseInt(str);
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.d("parsing channel importance error: " + e);
                return 3;
            }
        }
        return 3;
    }

    private static int c(Map<String, String> map) {
        if (map != null) {
            String str = map.get("notification_priority");
            if (TextUtils.isEmpty(str)) {
                return 0;
            }
            try {
                com.xiaomi.channel.commonutils.logger.b.c("priority=" + str);
                return Integer.parseInt(str);
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.d("parsing notification priority error: " + e);
                return 0;
            }
        }
        return 0;
    }

    public static Intent a(Context context, String str, Map<String, String> map, int i) {
        return b(context, str, map, i, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0196 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Intent b(Context context, String str, Map<String, String> map, int i, Bundle bundle) {
        String str2;
        Intent launchIntentForPackage;
        String str3;
        Intent intent;
        String str4;
        Intent intent2;
        String str5;
        if (map == null) {
            return null;
        }
        if (i != 0) {
            return m719a(context, str, map, i, bundle);
        }
        if (map.containsKey("notify_effect")) {
            String str6 = map.get("notify_effect");
            int i2 = -1;
            String str7 = map.get("intent_flag");
            try {
                if (!TextUtils.isEmpty(str7)) {
                    i2 = Integer.parseInt(str7);
                }
            } catch (NumberFormatException e) {
                com.xiaomi.channel.commonutils.logger.b.d("Cause by intent_flag: " + e.getMessage());
            }
            if (an.a.equals(str6)) {
                try {
                    launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
                } catch (Exception e2) {
                    com.xiaomi.channel.commonutils.logger.b.d("Cause: " + e2.getMessage());
                    str2 = "9";
                }
            } else {
                if (an.b.equals(str6)) {
                    if (map.containsKey("intent_uri")) {
                        String str8 = map.get("intent_uri");
                        if (TextUtils.isEmpty(str8)) {
                            str4 = ISMsgConstant.CHAT_TYPE_CHARGE_YES;
                        } else {
                            str4 = str8.indexOf("#") != str8.lastIndexOf("#") ? "7" : "0";
                        }
                        if (str8 != null) {
                            try {
                                intent2 = Intent.parseUri(str8, 1);
                                try {
                                    intent2.setPackage(str);
                                } catch (URISyntaxException e3) {
                                    e = e3;
                                    com.xiaomi.channel.commonutils.logger.b.d("Cause: " + e.getMessage());
                                    str5 = "10";
                                    str3 = str5;
                                    launchIntentForPackage = intent2;
                                    if (com.xiaomi.push.j.m591a(context)) {
                                    }
                                    if (launchIntentForPackage != null) {
                                    }
                                    return null;
                                }
                            } catch (URISyntaxException e4) {
                                e = e4;
                                intent2 = null;
                            }
                        } else {
                            intent2 = null;
                        }
                        str5 = str4;
                        str3 = str5;
                        launchIntentForPackage = intent2;
                        if (com.xiaomi.push.j.m591a(context) && bundle != null) {
                            if (launchIntentForPackage != null) {
                                ComponentName component = launchIntentForPackage.getComponent();
                                if (component != null) {
                                    if (str3 == "0") {
                                        str3 = "1";
                                    }
                                    bundle.putString(a("xmsf.stat.tgtCompo", i), component.flattenToString());
                                } else if (str3 == "0") {
                                    str3 = ISMsgConstant.CHAT_TYPE_CHARGE_NO;
                                }
                            }
                            bundle.putString(a("xmsf.stat.notifyEffect", i), str6);
                            bundle.putString(a("xmsf.stat.uriParse", i), str3);
                        }
                        if (launchIntentForPackage != null) {
                            if (i2 >= 0) {
                                launchIntentForPackage.setFlags(i2);
                            }
                            a(launchIntentForPackage);
                            launchIntentForPackage.addFlags(ITbsReader.READER_MENU_ID_FILE_SEND);
                            try {
                                if (context.getPackageManager().resolveActivity(launchIntentForPackage, WXMediaMessage.THUMB_LENGTH_LIMIT) != null) {
                                    return launchIntentForPackage;
                                }
                                if (Build.VERSION.SDK_INT >= 30 && !com.xiaomi.push.j.m591a(context) && an.c.equals(str6)) {
                                    return launchIntentForPackage;
                                }
                                com.xiaomi.channel.commonutils.logger.b.m14a("not resolve activity:" + launchIntentForPackage);
                            } catch (Exception e5) {
                                com.xiaomi.channel.commonutils.logger.b.d("Cause: " + e5.getMessage());
                            }
                        }
                        return null;
                    } else if (map.containsKey("class_name")) {
                        String str9 = map.get("class_name");
                        str3 = TextUtils.isEmpty(str9) ? ISMsgConstant.CHAT_TYPE_TEACHER_FREE : "0";
                        intent = new Intent();
                        intent.setComponent(new ComponentName(str, str9));
                    } else {
                        str2 = "5";
                        str3 = str2;
                        launchIntentForPackage = null;
                        if (com.xiaomi.push.j.m591a(context)) {
                            if (launchIntentForPackage != null) {
                            }
                            bundle.putString(a("xmsf.stat.notifyEffect", i), str6);
                            bundle.putString(a("xmsf.stat.uriParse", i), str3);
                        }
                        if (launchIntentForPackage != null) {
                        }
                        return null;
                    }
                } else if (an.c.equals(str6)) {
                    String str10 = map.get("web_uri");
                    str3 = TextUtils.isEmpty(str10) ? "6" : "0";
                    if (str10 != null) {
                        String trim = str10.trim();
                        if (!trim.startsWith("http://") && !trim.startsWith("https://")) {
                            trim = "http://" + trim;
                            str3 = "8";
                        }
                        try {
                            String protocol = new URL(trim).getProtocol();
                            if ("http".equals(protocol) || "https".equals(protocol)) {
                                intent = new Intent("android.intent.action.VIEW");
                                try {
                                    intent.setData(Uri.parse(trim));
                                    ag.a(context, str, intent);
                                } catch (MalformedURLException e6) {
                                    e = e6;
                                    com.xiaomi.channel.commonutils.logger.b.d("Cause: " + e.getMessage());
                                    str3 = "11";
                                    launchIntentForPackage = intent;
                                    if (com.xiaomi.push.j.m591a(context)) {
                                    }
                                    if (launchIntentForPackage != null) {
                                    }
                                    return null;
                                }
                            }
                        } catch (MalformedURLException e7) {
                            e = e7;
                            intent = null;
                        }
                    }
                    launchIntentForPackage = null;
                    if (com.xiaomi.push.j.m591a(context)) {
                    }
                    if (launchIntentForPackage != null) {
                    }
                    return null;
                } else {
                    launchIntentForPackage = null;
                }
                launchIntentForPackage = intent;
                if (com.xiaomi.push.j.m591a(context)) {
                }
                if (launchIntentForPackage != null) {
                }
                return null;
            }
            str3 = "0";
            if (com.xiaomi.push.j.m591a(context)) {
            }
            if (launchIntentForPackage != null) {
            }
            return null;
        }
        return null;
    }

    private static void a(Intent intent) {
        if (intent == null) {
            return;
        }
        int flags = intent.getFlags() & (-2) & (-3) & (-65);
        if (Build.VERSION.SDK_INT >= 21) {
            flags &= -129;
        }
        intent.setFlags(flags);
    }

    private static void a(Context context, String str, dw dwVar, Map<String, String> map) {
        int a2 = a(context, str, "mipush_small_notification");
        int a3 = a(context, str, "mipush_notification");
        if (com.xiaomi.push.j.m591a(context)) {
            if (a2 > 0 && a3 > 0) {
                dwVar.setSmallIcon(a2);
                dwVar.setLargeIcon(a(context, a3));
                return;
            }
            b(context, str, dwVar, map);
            return;
        }
        if (a2 > 0) {
            dwVar.setSmallIcon(a2);
        } else {
            b(context, str, dwVar, map);
        }
        if (a3 > 0) {
            dwVar.setLargeIcon(a(context, a3));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void b(Context context, String str, dw dwVar, Map<String, String> map) {
        boolean z;
        int a2;
        if (!com.xiaomi.push.j.m591a(context)) {
            String a3 = a(map, "fcm_icon_uri");
            String a4 = a(map, "fcm_icon_color");
            if (!TextUtils.isEmpty(a3) && !TextUtils.isEmpty(a4) && (a2 = a(context, str, a3)) > 0) {
                z = true;
                dwVar.setSmallIcon(a2);
                dwVar.mo328a(a4);
                if (z) {
                    if (Build.VERSION.SDK_INT >= 23) {
                        dwVar.setSmallIcon(Icon.createWithResource(str, ag.a(context, str)));
                        return;
                    } else {
                        dwVar.setSmallIcon(b(context, str));
                        return;
                    }
                }
                return;
            }
        }
        z = false;
        if (z) {
        }
    }
}