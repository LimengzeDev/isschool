package com.xiaomi.push.service;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.cd;
import com.xiaomi.push.cg;
import com.xiaomi.push.ch;
import com.xiaomi.push.dp;
import com.xiaomi.push.dq;
import com.xiaomi.push.ej;
import com.xiaomi.push.ep;
import com.xiaomi.push.eq;
import com.xiaomi.push.fb;
import com.xiaomi.push.fy;
import com.xiaomi.push.service.ax;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;

public class ao extends ax.a implements ch.a {
    private long a;

    /* renamed from: a  reason: collision with other field name */
    private XMPushService f971a;

    @Override // com.xiaomi.push.service.ax.a
    public void a(dp.a aVar) {
    }

    public static void a(XMPushService xMPushService) {
        ao aoVar = new ao(xMPushService);
        ax.a().a(aoVar);
        synchronized (ch.class) {
            ch.a(aoVar);
            ch.a(xMPushService, null, new a(), "0", "push", "2.2");
        }
    }

    ao(XMPushService xMPushService) {
        this.f971a = xMPushService;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class a implements ch.b {
        a() {
        }

        @Override // com.xiaomi.push.ch.b
        public String a(String str) {
            Uri.Builder buildUpon = Uri.parse(str).buildUpon();
            buildUpon.appendQueryParameter("sdkver", String.valueOf(48));
            buildUpon.appendQueryParameter("osver", String.valueOf(Build.VERSION.SDK_INT));
            buildUpon.appendQueryParameter("os", fy.a(com.xiaomi.push.j.e()));
            buildUpon.appendQueryParameter("mi", String.valueOf(com.xiaomi.push.s.a()));
            String builder = buildUpon.toString();
            com.xiaomi.channel.commonutils.logger.b.c("fetch bucket from : " + builder);
            URL url = new URL(builder);
            int port = url.getPort() == -1 ? 80 : url.getPort();
            try {
                long currentTimeMillis = System.currentTimeMillis();
                String a = com.xiaomi.push.av.a(com.xiaomi.push.s.m603a(), url);
                long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                eq.a(url.getHost() + Constants.COLON_SEPARATOR + port, (int) currentTimeMillis2, null);
                return a;
            } catch (IOException e) {
                eq.a(url.getHost() + Constants.COLON_SEPARATOR + port, -1, e);
                throw e;
            }
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    static class b extends ch {
        protected b(Context context, cg cgVar, ch.b bVar, String str) {
            super(context, cgVar, bVar, str);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.xiaomi.push.ch
        public String a(ArrayList<String> arrayList, String str, String str2, boolean z) {
            try {
                if (ep.m348a().m353a()) {
                    str2 = ax.m672a();
                }
                return super.a(arrayList, str, str2, z);
            } catch (IOException e) {
                eq.a(0, ej.GSLB_ERR.a(), 1, null, com.xiaomi.push.av.b(a) ? 1 : 0);
                throw e;
            }
        }
    }

    @Override // com.xiaomi.push.service.ax.a
    public void a(dq.b bVar) {
        cd b2;
        if (bVar.m264b() && bVar.m263a() && System.currentTimeMillis() - this.a > 3600000) {
            com.xiaomi.channel.commonutils.logger.b.m14a("fetch bucket :" + bVar.m263a());
            this.a = System.currentTimeMillis();
            ch a2 = ch.a();
            a2.m197a();
            a2.m200b();
            fb m627a = this.f971a.m627a();
            if (m627a == null || (b2 = a2.b(m627a.m379a().c())) == null) {
                return;
            }
            ArrayList<String> m184a = b2.m184a();
            boolean z = true;
            Iterator<String> it = m184a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (it.next().equals(m627a.mo380a())) {
                    z = false;
                    break;
                }
            }
            if (!z || m184a.isEmpty()) {
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.m14a("bucket changed, force reconnect");
            this.f971a.a(0, (Exception) null);
            this.f971a.a(false);
        }
    }

    @Override // com.xiaomi.push.ch.a
    public ch a(Context context, cg cgVar, ch.b bVar, String str) {
        return new b(context, cgVar, bVar, str);
    }
}