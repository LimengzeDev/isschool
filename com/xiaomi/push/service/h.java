package com.xiaomi.push.service;

import android.content.Context;
import android.content.Intent;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.tbs.reader.ITbsReader;
import com.xckj.base.Constant.ISMsgConstant;
import com.xiaomi.push.es;
import com.xiaomi.push.fn;
import com.xiaomi.push.fo;
import com.xiaomi.push.fp;
import com.xiaomi.push.fr;
import com.xiaomi.push.service.am;
import java.util.Collection;
import java.util.Iterator;

public class h {
    private u a = new u();

    public void a(Context context) {
        if ("com.xiaomi.xmsf".equals(context.getPackageName())) {
            Intent intent = new Intent();
            intent.setAction("com.xiaomi.push.service_started");
            if (com.xiaomi.push.j.m596c()) {
                intent.addFlags(ITbsReader.READER_MENU_ID_OPEN_THIRDPARTY);
            }
            com.xiaomi.channel.commonutils.logger.b.m14a("[Bcst] send ***.push.service_started broadcast to inform push service has started.");
            intent.setPackage("com.android.mms");
            context.sendBroadcast(intent);
        }
    }

    public void a(Context context, am.b bVar, boolean z, int i, String str) {
        if ("5".equalsIgnoreCase(bVar.g)) {
            this.a.a(context, bVar, z, i, str);
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.channel_opened");
        intent.setPackage(bVar.f962a);
        intent.putExtra("ext_succeeded", z);
        if (!z) {
            intent.putExtra("ext_reason", i);
        }
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("ext_reason_msg", str);
        }
        intent.putExtra("ext_chid", bVar.g);
        intent.putExtra(an.t, bVar.f965b);
        intent.putExtra(an.K, bVar.i);
        com.xiaomi.channel.commonutils.logger.b.m14a(String.format("[Bcst] notify channel open result. %s,%s,%b,%d", bVar.g, bVar.f962a, Boolean.valueOf(z), Integer.valueOf(i)));
        a(context, intent, bVar);
    }

    public void a(Context context, am.b bVar, int i) {
        if ("5".equalsIgnoreCase(bVar.g)) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.channel_closed");
        intent.setPackage(bVar.f962a);
        intent.putExtra(an.w, bVar.g);
        intent.putExtra("ext_reason", i);
        intent.putExtra(an.t, bVar.f965b);
        intent.putExtra(an.K, bVar.i);
        if (bVar.f956a != null && "9".equals(bVar.g)) {
            try {
                bVar.f956a.send(Message.obtain(null, 17, intent));
                return;
            } catch (RemoteException unused) {
                bVar.f956a = null;
                com.xiaomi.channel.commonutils.logger.b.m14a("peer may died: " + bVar.f965b.substring(bVar.f965b.lastIndexOf(64)));
                return;
            }
        }
        com.xiaomi.channel.commonutils.logger.b.m14a(String.format("[Bcst] notify channel closed. %s,%s,%d", bVar.g, bVar.f962a, Integer.valueOf(i)));
        a(context, intent, bVar);
    }

    public void a(XMPushService xMPushService, String str, fp fpVar) {
        String str2;
        am.b a = a(fpVar);
        if (a == null) {
            com.xiaomi.channel.commonutils.logger.b.d("error while notify channel closed! channel " + str + " not registered");
        } else if ("5".equalsIgnoreCase(str)) {
            this.a.a(xMPushService, fpVar, a);
        } else {
            String str3 = a.f962a;
            if (fpVar instanceof fo) {
                str2 = "com.xiaomi.push.new_msg";
            } else if (fpVar instanceof fn) {
                str2 = "com.xiaomi.push.new_iq";
            } else if (!(fpVar instanceof fr)) {
                com.xiaomi.channel.commonutils.logger.b.d("unknown packet type, drop it");
                return;
            } else {
                str2 = "com.xiaomi.push.new_pres";
            }
            Intent intent = new Intent();
            intent.setAction(str2);
            intent.setPackage(str3);
            intent.putExtra("ext_chid", str);
            intent.putExtra("ext_packet", fpVar.a());
            intent.putExtra(an.K, a.i);
            intent.putExtra(an.C, a.h);
            com.xiaomi.channel.commonutils.logger.b.m14a(String.format("[Bcst] notify packet arrival. %s,%s,%s", a.g, a.f962a, fpVar.j()));
            if (ISMsgConstant.CHAT_TYPE_CHARGE_YES.equalsIgnoreCase(str)) {
                intent.putExtra(an.x, fpVar.f493a);
                intent.putExtra(an.y, System.currentTimeMillis());
            }
            a(xMPushService, intent, a);
        }
    }

    public void a(XMPushService xMPushService, String str, es esVar) {
        am.b a = a(esVar);
        if (a == null) {
            com.xiaomi.channel.commonutils.logger.b.d("error while notify channel closed! channel " + str + " not registered");
        } else if ("5".equalsIgnoreCase(str)) {
            this.a.a(xMPushService, esVar, a);
        } else {
            String str2 = a.f962a;
            Intent intent = new Intent();
            intent.setAction("com.xiaomi.push.new_msg");
            intent.setPackage(str2);
            intent.putExtra("ext_rcv_timestamp", SystemClock.elapsedRealtime());
            intent.putExtra("ext_chid", str);
            intent.putExtra("ext_raw_packet", esVar.m361a(a.h));
            intent.putExtra(an.K, a.i);
            intent.putExtra(an.C, a.h);
            if (e.a(esVar)) {
                intent.putExtra("ext_downward_pkt_id", esVar.e());
            }
            if (a.f956a != null) {
                try {
                    a.f956a.send(Message.obtain(null, 17, intent));
                    com.xiaomi.channel.commonutils.logger.b.m14a("message was sent by messenger for chid=" + str);
                    return;
                } catch (RemoteException unused) {
                    a.f956a = null;
                    com.xiaomi.channel.commonutils.logger.b.m14a("peer may died: " + a.f965b.substring(a.f965b.lastIndexOf(64)));
                }
            }
            if ("com.xiaomi.xmsf".equals(str2)) {
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.m14a(String.format("[Bcst] notify packet(blob) arrival. %s,%s,%s", a.g, a.f962a, esVar.e()));
            if (e.a(esVar)) {
                at.a().a(esVar.e(), SystemClock.elapsedRealtime());
            }
            a(xMPushService, intent, a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    am.b a(fp fpVar) {
        Collection<am.b> m660a = am.a().m660a(fpVar.k());
        if (m660a.isEmpty()) {
            return null;
        }
        Iterator<am.b> it = m660a.iterator();
        if (m660a.size() == 1) {
            return it.next();
        }
        String m = fpVar.m();
        String l = fpVar.l();
        while (it.hasNext()) {
            am.b next = it.next();
            if (TextUtils.equals(m, next.f965b) || TextUtils.equals(l, next.f965b)) {
                return next;
            }
            while (it.hasNext()) {
            }
        }
        return null;
    }

    am.b a(es esVar) {
        Collection<am.b> m660a = am.a().m660a(Integer.toString(esVar.a()));
        if (m660a.isEmpty()) {
            return null;
        }
        Iterator<am.b> it = m660a.iterator();
        if (m660a.size() == 1) {
            return it.next();
        }
        String g = esVar.g();
        while (it.hasNext()) {
            am.b next = it.next();
            if (TextUtils.equals(g, next.f965b)) {
                return next;
            }
        }
        return null;
    }

    public void a(Context context, am.b bVar, String str, String str2) {
        if (bVar == null) {
            com.xiaomi.channel.commonutils.logger.b.d("error while notify kick by server!");
        } else if ("5".equalsIgnoreCase(bVar.g)) {
            com.xiaomi.channel.commonutils.logger.b.d("mipush kicked by server");
        } else {
            Intent intent = new Intent();
            intent.setAction("com.xiaomi.push.kicked");
            intent.setPackage(bVar.f962a);
            intent.putExtra("ext_kick_type", str);
            intent.putExtra("ext_kick_reason", str2);
            intent.putExtra("ext_chid", bVar.g);
            intent.putExtra(an.t, bVar.f965b);
            intent.putExtra(an.K, bVar.i);
            com.xiaomi.channel.commonutils.logger.b.m14a(String.format("[Bcst] notify packet(blob) arrival. %s,%s,%s", bVar.g, bVar.f962a, str2));
            a(context, intent, bVar);
        }
    }

    private static void a(Context context, Intent intent, am.b bVar) {
        if ("com.xiaomi.xmsf".equals(context.getPackageName())) {
            context.sendBroadcast(intent);
        } else {
            context.sendBroadcast(intent, a(bVar));
        }
    }

    public static String a(am.b bVar) {
        if (!"9".equals(bVar.g)) {
            return bVar.f962a + ".permission.MIPUSH_RECEIVE";
        }
        return bVar.f962a + ".permission.MIMC_RECEIVE";
    }
}