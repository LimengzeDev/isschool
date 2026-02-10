package com.xiaomi.push.service;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.dz;
import com.xiaomi.push.fm;
import com.xiaomi.push.fn;
import com.xiaomi.push.fo;
import com.xiaomi.push.fr;
import com.xiaomi.push.fy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.http.NameValuePair;

public class ServiceClient {

    /* renamed from: a  reason: collision with other field name */
    private static ServiceClient f885a;

    /* renamed from: a  reason: collision with other field name */
    private static String f886a;

    /* renamed from: a  reason: collision with other field name */
    private Context f888a;

    /* renamed from: a  reason: collision with other field name */
    private boolean f891a;

    /* renamed from: b  reason: collision with other field name */
    private Messenger f892b;
    private static String b = fy.a(5) + Constants.ACCEPT_TIME_SEPARATOR_SERVER;
    private static long a = 0;

    /* renamed from: a  reason: collision with other field name */
    private Messenger f889a = null;

    /* renamed from: a  reason: collision with other field name */
    private final BroadcastReceiver f887a = new BroadcastReceiver() { // from class: com.xiaomi.push.service.ServiceClient.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            com.xiaomi.push.av.m116a();
        }
    };

    /* renamed from: a  reason: collision with other field name */
    private List<Message> f890a = new ArrayList();

    /* renamed from: b  reason: collision with other field name */
    private boolean f893b = false;

    public static ServiceClient getInstance(Context context) {
        if (f885a == null) {
            f885a = new ServiceClient(context);
        }
        return f885a;
    }

    public boolean isMiuiPushServiceEnabled() {
        return this.f891a;
    }

    private ServiceClient(Context context) {
        this.f891a = false;
        Context applicationContext = context.getApplicationContext();
        this.f888a = applicationContext;
        com.xiaomi.push.s.a(applicationContext);
        a(this.f888a);
        if (m612a()) {
            com.xiaomi.channel.commonutils.logger.b.c("use miui push service");
            this.f891a = true;
        }
    }

    private void a(Context context) {
        try {
            if (Build.VERSION.SDK_INT >= 21) {
                com.xiaomi.push.av.m112a(context);
            } else {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                intentFilter.addCategory("android.intent.category.DEFAULT");
                com.xiaomi.push.m.a(context.getApplicationContext(), this.f887a, intentFilter, 2);
            }
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.m14a("add network status listener failed:" + th);
        }
    }

    public void setMessenger(Messenger messenger) {
        this.f889a = messenger;
    }

    private Map<String, String> a(List<NameValuePair> list) {
        HashMap hashMap = new HashMap();
        if (list != null && list.size() > 0) {
            for (NameValuePair nameValuePair : list) {
                if (nameValuePair != null) {
                    hashMap.put(nameValuePair.getName(), nameValuePair.getValue());
                }
            }
        }
        return hashMap;
    }

    @Deprecated
    public int openChannel(String str, String str2, String str3, String str4, String str5, boolean z, List<NameValuePair> list, List<NameValuePair> list2) {
        return openChannel(str, str2, str3, str4, str5, a(list), a(list2), z);
    }

    public int openChannel(String str, String str2, String str3, String str4, String str5, Map<String, String> map, Map<String, String> map2, boolean z) {
        Intent a2 = a();
        a2.setAction(an.d);
        a(a2, str, str2, str3, str4, str5, z, map, map2);
        startServiceSafely(a2);
        return 0;
    }

    public boolean sendMessage(fo foVar, boolean z) {
        if (com.xiaomi.push.av.m117a(this.f888a)) {
            Intent a2 = a();
            String a3 = dz.a();
            if (!TextUtils.isEmpty(a3)) {
                fm fmVar = new fm("pf", null, null, null);
                fm fmVar2 = new fm("sent", null, null, null);
                fmVar2.m395a(a3);
                fmVar.a(fmVar2);
                foVar.a(fmVar);
            }
            Bundle a4 = foVar.a();
            if (a4 != null) {
                com.xiaomi.channel.commonutils.logger.b.c("SEND:" + foVar.mo397a());
                a2.setAction(an.e);
                a2.putExtra(an.K, f886a);
                a2.putExtra("ext_packet", a4);
                a2.putExtra("ext_encrypt", z);
                return startServiceSafely(a2);
            }
            return false;
        }
        return false;
    }

    public boolean notifyMessage(Bundle bundle, String str, String str2) {
        if (bundle == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            com.xiaomi.channel.commonutils.logger.b.m14a("Failed to notify message: bundle|userId|chid may be empty");
            return false;
        }
        Intent a2 = a();
        if (bundle != null) {
            a2.setAction(an.o);
            a2.putExtras(bundle);
            com.xiaomi.channel.commonutils.logger.b.e("notify: chid=" + str2 + " bundle:" + bundle);
            return startServiceSafely(a2);
        }
        return false;
    }

    public boolean sendMessage(byte[] bArr, String str, String str2) {
        String str3;
        if (!com.xiaomi.push.av.m117a(this.f888a) || bArr == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            com.xiaomi.channel.commonutils.logger.b.m14a("Failed to send message: message|userId|chid may be empty, or the network is unavailable.");
            return false;
        }
        Intent a2 = a();
        if (bArr != null) {
            a2.setAction(an.e);
            a2.putExtra(an.K, f886a);
            a2.putExtra("ext_raw_packet", bArr);
            int indexOf = str.indexOf("@");
            String str4 = null;
            String substring = indexOf != -1 ? str.substring(0, indexOf) : null;
            int lastIndexOf = str.lastIndexOf("/");
            if (lastIndexOf != -1) {
                str4 = str.substring(indexOf + 1, lastIndexOf);
                str3 = str.substring(lastIndexOf + 1);
            } else {
                str3 = null;
            }
            a2.putExtra(an.t, substring);
            a2.putExtra(an.u, str4);
            a2.putExtra(an.v, str3);
            StringBuilder sb = new StringBuilder();
            sb.append(b);
            long j = a;
            a = 1 + j;
            sb.append(j);
            String sb2 = sb.toString();
            a2.putExtra("ext_pkt_id", sb2);
            a2.putExtra("ext_chid", str2);
            com.xiaomi.channel.commonutils.logger.b.e("SEND: chid=" + str2 + ", packetId=" + sb2);
            return startServiceSafely(a2);
        }
        return false;
    }

    public boolean batchSendMessage(fo[] foVarArr, boolean z) {
        if (com.xiaomi.push.av.m117a(this.f888a)) {
            Intent a2 = a();
            int length = foVarArr.length;
            Bundle[] bundleArr = new Bundle[length];
            for (int i = 0; i < foVarArr.length; i++) {
                String a3 = dz.a();
                if (!TextUtils.isEmpty(a3)) {
                    fm fmVar = new fm("pf", null, null, null);
                    fm fmVar2 = new fm("sent", null, null, null);
                    fmVar2.m395a(a3);
                    fmVar.a(fmVar2);
                    foVarArr[i].a(fmVar);
                }
                com.xiaomi.channel.commonutils.logger.b.c("SEND:" + foVarArr[i].mo397a());
                bundleArr[i] = foVarArr[i].a();
            }
            if (length > 0) {
                a2.setAction(an.g);
                a2.putExtra(an.K, f886a);
                a2.putExtra("ext_packets", bundleArr);
                a2.putExtra("ext_encrypt", z);
                return startServiceSafely(a2);
            }
            return false;
        }
        return false;
    }

    public boolean sendIQ(fn fnVar) {
        if (com.xiaomi.push.av.m117a(this.f888a)) {
            Intent a2 = a();
            Bundle a3 = fnVar.a();
            if (a3 != null) {
                com.xiaomi.channel.commonutils.logger.b.c("SEND:" + fnVar.mo397a());
                a2.setAction(an.f);
                a2.putExtra(an.K, f886a);
                a2.putExtra("ext_packet", a3);
                return startServiceSafely(a2);
            }
            return false;
        }
        return false;
    }

    public boolean sendPresence(fr frVar) {
        if (com.xiaomi.push.av.m117a(this.f888a)) {
            Intent a2 = a();
            Bundle a3 = frVar.a();
            if (a3 != null) {
                com.xiaomi.channel.commonutils.logger.b.c("SEND:" + frVar.mo397a());
                a2.setAction(an.h);
                a2.putExtra(an.K, f886a);
                a2.putExtra("ext_packet", a3);
                return startServiceSafely(a2);
            }
            return false;
        }
        return false;
    }

    public boolean closeChannel() {
        Intent a2 = a();
        a2.setAction(an.i);
        return startServiceSafely(a2);
    }

    public boolean closeChannel(String str) {
        Intent a2 = a();
        a2.setAction(an.i);
        a2.putExtra(an.w, str);
        return startServiceSafely(a2);
    }

    public boolean closeChannel(String str, String str2) {
        Intent a2 = a();
        a2.setAction(an.i);
        a2.putExtra(an.w, str);
        a2.putExtra(an.t, str2);
        return startServiceSafely(a2);
    }

    @Deprecated
    public boolean forceReconnection(String str, String str2, String str3, String str4, String str5, boolean z, List<NameValuePair> list, List<NameValuePair> list2) {
        return forceReconnection(str, str2, str3, str4, str5, z, a(list), a(list2));
    }

    public boolean forceReconnection(String str, String str2, String str3, String str4, String str5, boolean z, Map<String, String> map, Map<String, String> map2) {
        Intent a2 = a();
        a2.setAction(an.j);
        a(a2, str, str2, str3, str4, str5, z, map, map2);
        return startServiceSafely(a2);
    }

    @Deprecated
    public void resetConnection(String str, String str2, String str3, String str4, String str5, boolean z, List<NameValuePair> list, List<NameValuePair> list2) {
        resetConnection(str, str2, str3, str4, str5, z, a(list), a(list2));
    }

    public void resetConnection(String str, String str2, String str3, String str4, String str5, boolean z, Map<String, String> map, Map<String, String> map2) {
        Intent a2 = a();
        a2.setAction(an.k);
        a(a2, str, str2, str3, str4, str5, z, map, map2);
        startServiceSafely(a2);
    }

    @Deprecated
    public void updateChannelInfo(String str, List<NameValuePair> list, List<NameValuePair> list2) {
        updateChannelInfo(str, a(list), a(list2));
    }

    public void updateChannelInfo(String str, Map<String, String> map, Map<String, String> map2) {
        Intent a2 = a();
        a2.setAction(an.l);
        if (map != null) {
            String a3 = a(map);
            if (!TextUtils.isEmpty(a3)) {
                a2.putExtra(an.E, a3);
            }
        }
        if (map2 != null) {
            String a4 = a(map2);
            if (!TextUtils.isEmpty(a4)) {
                a2.putExtra(an.F, a4);
            }
        }
        a2.putExtra(an.w, str);
        startServiceSafely(a2);
    }

    private void a(Intent intent, String str, String str2, String str3, String str4, String str5, boolean z, Map<String, String> map, Map<String, String> map2) {
        intent.putExtra(an.t, str);
        intent.putExtra(an.w, str2);
        intent.putExtra(an.A, str3);
        intent.putExtra(an.C, str5);
        intent.putExtra(an.B, str4);
        intent.putExtra(an.D, z);
        intent.putExtra(an.K, f886a);
        intent.putExtra(an.O, this.f889a);
        if (map != null && map.size() > 0) {
            String a2 = a(map);
            if (!TextUtils.isEmpty(a2)) {
                intent.putExtra(an.E, a2);
            }
        }
        if (map2 == null || map2.size() <= 0) {
            return;
        }
        String a3 = a(map2);
        if (TextUtils.isEmpty(a3)) {
            return;
        }
        intent.putExtra(an.F, a3);
    }

    private String a(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        int i = 1;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append(entry.getKey());
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(entry.getValue());
            if (i < map.size()) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            i++;
        }
        return sb.toString();
    }

    /* renamed from: a  reason: collision with other method in class */
    private boolean m612a() {
        if (com.xiaomi.push.y.f1073a) {
            return false;
        }
        try {
            PackageInfo packageInfo = this.f888a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4);
            if (packageInfo == null) {
                return false;
            }
            return packageInfo.versionCode >= 104;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    private String m608a() {
        try {
            return this.f888a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4).versionCode >= 106 ? "com.xiaomi.push.service.XMPushService" : "com.xiaomi.xmsf.push.service.XMPushService";
        } catch (Exception unused) {
            return "com.xiaomi.xmsf.push.service.XMPushService";
        }
    }

    private Intent a() {
        if (isMiuiPushServiceEnabled()) {
            Intent intent = new Intent();
            intent.setPackage("com.xiaomi.xmsf");
            intent.setClassName("com.xiaomi.xmsf", m608a());
            intent.putExtra(an.G, this.f888a.getPackageName());
            m610a();
            return intent;
        }
        Intent intent2 = new Intent(this.f888a, XMPushService.class);
        intent2.putExtra(an.G, this.f888a.getPackageName());
        b();
        return intent2;
    }

    public static String getSession() {
        return f886a;
    }

    public static void setSession(String str) {
        f886a = str;
    }

    /* renamed from: a  reason: collision with other method in class */
    private void m610a() {
        this.f888a.getPackageManager().setComponentEnabledSetting(new ComponentName(this.f888a, XMPushService.class), 2, 1);
    }

    private void b() {
        this.f888a.getPackageManager().setComponentEnabledSetting(new ComponentName(this.f888a, XMPushService.class), 1, 1);
    }

    public void checkAlive() {
        Intent a2 = a();
        a2.setAction("com.xiaomi.push.check_alive");
        startServiceSafely(a2);
    }

    public boolean startServiceSafely(Intent intent) {
        try {
            if (!com.xiaomi.push.j.m590a() && Build.VERSION.SDK_INT >= 26) {
                m611a(intent);
                return true;
            }
            this.f888a.startService(intent);
            return true;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return false;
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    private synchronized void m611a(Intent intent) {
        if (this.f893b) {
            Message a2 = a(intent);
            if (this.f890a.size() >= 50) {
                this.f890a.remove(0);
            }
            this.f890a.add(a2);
            return;
        }
        if (this.f892b == null) {
            this.f888a.bindService(intent, new ServiceConnection() { // from class: com.xiaomi.push.service.ServiceClient.2
                @Override // android.content.ServiceConnection
                public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                    synchronized (ServiceClient.this) {
                        ServiceClient.this.f892b = new Messenger(iBinder);
                        ServiceClient.this.f893b = false;
                        for (Message message : ServiceClient.this.f890a) {
                            try {
                                ServiceClient.this.f892b.send(message);
                            } catch (RemoteException e) {
                                com.xiaomi.channel.commonutils.logger.b.a(e);
                            }
                        }
                        ServiceClient.this.f890a.clear();
                    }
                }

                @Override // android.content.ServiceConnection
                public void onServiceDisconnected(ComponentName componentName) {
                    ServiceClient.this.f892b = null;
                    ServiceClient.this.f893b = false;
                }
            }, 1);
            this.f893b = true;
            this.f890a.clear();
            this.f890a.add(a(intent));
        } else {
            try {
                this.f892b.send(a(intent));
            } catch (RemoteException unused) {
                this.f892b = null;
                this.f893b = false;
            }
        }
    }

    private Message a(Intent intent) {
        Message obtain = Message.obtain();
        obtain.what = 17;
        obtain.obj = intent;
        return obtain;
    }
}