package com.xiaomi.push;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.SystemClock;
import com.xiaomi.push.ea;
import com.xiaomi.push.service.XMJobService;

public class ec implements ea.a {
    JobScheduler a;

    /* renamed from: a  reason: collision with other field name */
    Context f385a;

    /* renamed from: a  reason: collision with other field name */
    private boolean f386a = false;

    ec(Context context) {
        this.f385a = context;
        this.a = (JobScheduler) context.getSystemService("jobscheduler");
    }

    void a(long j) {
        JobInfo.Builder builder = new JobInfo.Builder(1, new ComponentName(this.f385a.getPackageName(), XMJobService.class.getName()));
        builder.setMinimumLatency(j);
        builder.setOverrideDeadline(j);
        builder.setRequiredNetworkType(1);
        JobInfo build = builder.build();
        com.xiaomi.channel.commonutils.logger.b.c("schedule Job = " + build.getId() + " in " + j);
        this.a.schedule(builder.build());
    }

    @Override // com.xiaomi.push.ea.a
    public void a(boolean z) {
        if (z || this.f386a) {
            long b = fh.b();
            if (z) {
                a();
                b -= SystemClock.elapsedRealtime() % b;
            }
            this.f386a = true;
            a(b);
        }
    }

    @Override // com.xiaomi.push.ea.a
    public void a() {
        this.f386a = false;
        this.a.cancel(1);
    }

    @Override // com.xiaomi.push.ea.a
    /* renamed from: a */
    public boolean mo340a() {
        return this.f386a;
    }
}