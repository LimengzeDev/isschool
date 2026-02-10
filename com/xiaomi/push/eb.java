package com.xiaomi.push;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;
import com.tencent.tbs.reader.ITbsReader;
import com.xiaomi.push.ea;

class eb implements ea.a {

    /* renamed from: a  reason: collision with other field name */
    protected Context f384a;

    /* renamed from: a  reason: collision with other field name */
    private PendingIntent f383a = null;
    private volatile long a = 0;

    public eb(Context context) {
        this.f384a = null;
        this.f384a = context;
    }

    public void a(Intent intent, long j) {
        AlarmManager alarmManager = (AlarmManager) this.f384a.getSystemService("alarm");
        if (Build.VERSION.SDK_INT >= 31) {
            this.f383a = PendingIntent.getBroadcast(this.f384a, 0, intent, ITbsReader.READER_MENU_ID_OPEN_THIRDPARTY_CANCEL_DEFAULT);
        } else {
            this.f383a = PendingIntent.getBroadcast(this.f384a, 0, intent, 0);
        }
        if (Build.VERSION.SDK_INT >= 31 && !j.m591a(this.f384a)) {
            alarmManager.set(2, j, this.f383a);
        } else if (Build.VERSION.SDK_INT >= 23) {
            ax.a((Object) alarmManager, "setExactAndAllowWhileIdle", 2, Long.valueOf(j), this.f383a);
        } else {
            a(alarmManager, j, this.f383a);
        }
        com.xiaomi.channel.commonutils.logger.b.c("[Alarm] register timer " + j);
    }

    private void a(AlarmManager alarmManager, long j, PendingIntent pendingIntent) {
        try {
            AlarmManager.class.getMethod("setExact", Integer.TYPE, Long.TYPE, PendingIntent.class).invoke(alarmManager, 2, Long.valueOf(j), pendingIntent);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.d("[Alarm] invoke setExact method meet error. " + e);
        }
    }

    @Override // com.xiaomi.push.ea.a
    public void a(boolean z) {
        long m690a = com.xiaomi.push.service.m.a(this.f384a).m690a();
        if (z || this.a != 0) {
            if (z) {
                a();
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (z || this.a == 0) {
                this.a = elapsedRealtime + (m690a - (elapsedRealtime % m690a));
            } else if (this.a <= elapsedRealtime) {
                this.a += m690a;
                if (this.a < elapsedRealtime) {
                    this.a = elapsedRealtime + m690a;
                }
            }
            Intent intent = new Intent(com.xiaomi.push.service.an.r);
            intent.setPackage(this.f384a.getPackageName());
            a(intent, this.a);
        }
    }

    @Override // com.xiaomi.push.ea.a
    public void a() {
        if (this.f383a != null) {
            try {
                ((AlarmManager) this.f384a.getSystemService("alarm")).cancel(this.f383a);
            } catch (Exception unused) {
            } catch (Throwable th) {
                this.f383a = null;
                com.xiaomi.channel.commonutils.logger.b.c("[Alarm] unregister timer");
                this.a = 0L;
                throw th;
            }
            this.f383a = null;
            com.xiaomi.channel.commonutils.logger.b.c("[Alarm] unregister timer");
            this.a = 0L;
        }
        this.a = 0L;
    }

    @Override // com.xiaomi.push.ea.a
    /* renamed from: a */
    public boolean mo340a() {
        return this.a != 0;
    }
}