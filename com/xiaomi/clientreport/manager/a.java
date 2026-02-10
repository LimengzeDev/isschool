package com.xiaomi.clientreport.manager;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.b;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.clientreport.data.EventClientReport;
import com.xiaomi.clientreport.data.PerfClientReport;
import com.xiaomi.clientreport.processor.IEventProcessor;
import com.xiaomi.clientreport.processor.IPerfProcessor;
import com.xiaomi.push.af;
import com.xiaomi.push.bc;
import com.xiaomi.push.bj;
import com.xiaomi.push.bk;
import com.xiaomi.push.bl;
import com.xiaomi.push.bm;
import com.xiaomi.push.bn;
import com.xiaomi.push.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class a {
    private static final int a;

    /* renamed from: a  reason: collision with other field name */
    private static volatile a f31a;

    /* renamed from: a  reason: collision with other field name */
    private Context f32a;

    /* renamed from: a  reason: collision with other field name */
    private Config f33a;

    /* renamed from: a  reason: collision with other field name */
    private IEventProcessor f34a;

    /* renamed from: a  reason: collision with other field name */
    private IPerfProcessor f35a;

    /* renamed from: a  reason: collision with other field name */
    private String f36a;

    /* renamed from: a  reason: collision with other field name */
    private ExecutorService f38a = Executors.newSingleThreadExecutor();

    /* renamed from: a  reason: collision with other field name */
    private HashMap<String, HashMap<String, com.xiaomi.clientreport.data.a>> f37a = new HashMap<>();
    private HashMap<String, ArrayList<com.xiaomi.clientreport.data.a>> b = new HashMap<>();

    static {
        a = j.m590a() ? 30 : 10;
    }

    private a(Context context) {
        this.f32a = context;
    }

    public static a a(Context context) {
        if (f31a == null) {
            synchronized (a.class) {
                if (f31a == null) {
                    f31a = new a(context);
                }
            }
        }
        return f31a;
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized Config m23a() {
        if (this.f33a == null) {
            this.f33a = Config.defaultConfig(this.f32a);
        }
        return this.f33a;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m24a() {
        a(this.f32a).f();
        a(this.f32a).g();
    }

    public void a(String str) {
        this.f36a = str;
    }

    public void a(Config config, IEventProcessor iEventProcessor, IPerfProcessor iPerfProcessor) {
        this.f33a = config;
        this.f34a = iEventProcessor;
        this.f35a = iPerfProcessor;
        iEventProcessor.setEventMap(this.b);
        this.f35a.setPerfMap(this.f37a);
    }

    public void a(boolean z, boolean z2, long j, long j2) {
        Config config = this.f33a;
        if (config != null) {
            if (z == config.isEventUploadSwitchOpen() && z2 == this.f33a.isPerfUploadSwitchOpen() && j == this.f33a.getEventUploadFrequency() && j2 == this.f33a.getPerfUploadFrequency()) {
                return;
            }
            long eventUploadFrequency = this.f33a.getEventUploadFrequency();
            long perfUploadFrequency = this.f33a.getPerfUploadFrequency();
            Config build = Config.getBuilder().setAESKey(bm.a(this.f32a)).setEventEncrypted(this.f33a.isEventEncrypted()).setEventUploadSwitchOpen(z).setEventUploadFrequency(j).setPerfUploadSwitchOpen(z2).setPerfUploadFrequency(j2).build(this.f32a);
            this.f33a = build;
            if (!build.isEventUploadSwitchOpen()) {
                af.a(this.f32a).m97a("100886");
            } else if (eventUploadFrequency != build.getEventUploadFrequency()) {
                b.c(this.f32a.getPackageName() + "reset event job " + build.getEventUploadFrequency());
                f();
            }
            if (!this.f33a.isPerfUploadSwitchOpen()) {
                af.a(this.f32a).m97a("100887");
            } else if (perfUploadFrequency != build.getPerfUploadFrequency()) {
                b.c(this.f32a.getPackageName() + " reset perf job " + build.getPerfUploadFrequency());
                g();
            }
        }
    }

    private void a(af.a aVar, int i) {
        af.a(this.f32a).b(aVar, i);
    }

    public void a(final EventClientReport eventClientReport) {
        if (m23a().isEventUploadSwitchOpen()) {
            this.f38a.execute(new Runnable() { // from class: com.xiaomi.clientreport.manager.a.1
                @Override // java.lang.Runnable
                public void run() {
                    a.this.b(eventClientReport);
                }
            });
        }
    }

    public void a(final PerfClientReport perfClientReport) {
        if (m23a().isPerfUploadSwitchOpen()) {
            this.f38a.execute(new Runnable() { // from class: com.xiaomi.clientreport.manager.a.2
                @Override // java.lang.Runnable
                public void run() {
                    a.this.b(perfClientReport);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(EventClientReport eventClientReport) {
        IEventProcessor iEventProcessor = this.f34a;
        if (iEventProcessor != null) {
            iEventProcessor.mo26a(eventClientReport);
            if (a() >= 10) {
                d();
                af.a(this.f32a).m97a("100888");
                return;
            }
            a(new af.a() { // from class: com.xiaomi.clientreport.manager.a.3
                @Override // com.xiaomi.push.af.a
                /* renamed from: a */
                public String mo149a() {
                    return "100888";
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (a.this.a() > 0) {
                        a.this.f38a.execute(new Runnable() { // from class: com.xiaomi.clientreport.manager.a.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                a.this.d();
                            }
                        });
                    }
                }
            }, a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(PerfClientReport perfClientReport) {
        IPerfProcessor iPerfProcessor = this.f35a;
        if (iPerfProcessor != null) {
            iPerfProcessor.mo26a(perfClientReport);
            if (b() >= 10) {
                e();
                af.a(this.f32a).m97a("100889");
                return;
            }
            a(new af.a() { // from class: com.xiaomi.clientreport.manager.a.4
                @Override // com.xiaomi.push.af.a
                /* renamed from: a */
                public String mo149a() {
                    return "100889";
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (a.this.b() > 0) {
                        a.this.f38a.execute(new Runnable() { // from class: com.xiaomi.clientreport.manager.a.4.1
                            @Override // java.lang.Runnable
                            public void run() {
                                a.this.e();
                            }
                        });
                    }
                }
            }, a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        try {
            this.f34a.b();
        } catch (Exception e) {
            b.d("we: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        try {
            this.f35a.b();
        } catch (Exception e) {
            b.d("wp: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a() {
        HashMap<String, ArrayList<com.xiaomi.clientreport.data.a>> hashMap = this.b;
        if (hashMap != null) {
            int i = 0;
            for (String str : hashMap.keySet()) {
                ArrayList<com.xiaomi.clientreport.data.a> arrayList = this.b.get(str);
                i += arrayList != null ? arrayList.size() : 0;
            }
            return i;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int b() {
        HashMap<String, HashMap<String, com.xiaomi.clientreport.data.a>> hashMap = this.f37a;
        int i = 0;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                HashMap<String, com.xiaomi.clientreport.data.a> hashMap2 = this.f37a.get(str);
                if (hashMap2 != null) {
                    for (String str2 : hashMap2.keySet()) {
                        com.xiaomi.clientreport.data.a aVar = hashMap2.get(str2);
                        if (aVar instanceof PerfClientReport) {
                            i = (int) (i + ((PerfClientReport) aVar).perfCounts);
                        }
                    }
                }
            }
        }
        return i;
    }

    /* renamed from: b  reason: collision with other method in class */
    public void m25b() {
        if (m23a().isEventUploadSwitchOpen()) {
            bl blVar = new bl();
            blVar.a(this.f32a);
            blVar.a(this.f34a);
            this.f38a.execute(blVar);
        }
    }

    public void c() {
        if (m23a().isPerfUploadSwitchOpen()) {
            bl blVar = new bl();
            blVar.a(this.f35a);
            blVar.a(this.f32a);
            this.f38a.execute(blVar);
        }
    }

    private void f() {
        if (a(this.f32a).m23a().isEventUploadSwitchOpen()) {
            final bj bjVar = new bj(this.f32a);
            int eventUploadFrequency = (int) a(this.f32a).m23a().getEventUploadFrequency();
            if (eventUploadFrequency < 1800) {
                eventUploadFrequency = 1800;
            }
            if (System.currentTimeMillis() - bn.a(this.f32a).a("sp_client_report_status", "event_last_upload_time", 0L) > eventUploadFrequency * 1000) {
                af.a(this.f32a).a(new Runnable() { // from class: com.xiaomi.clientreport.manager.a.5
                    @Override // java.lang.Runnable
                    public void run() {
                        bjVar.run();
                    }
                }, 10);
            }
            synchronized (a.class) {
                if (!af.a(this.f32a).a((af.a) bjVar, eventUploadFrequency)) {
                    af.a(this.f32a).m97a("100886");
                    af.a(this.f32a).a((af.a) bjVar, eventUploadFrequency);
                }
            }
        }
    }

    private void g() {
        if (a(this.f32a).m23a().isPerfUploadSwitchOpen()) {
            final bk bkVar = new bk(this.f32a);
            int perfUploadFrequency = (int) a(this.f32a).m23a().getPerfUploadFrequency();
            if (perfUploadFrequency < 1800) {
                perfUploadFrequency = 1800;
            }
            if (System.currentTimeMillis() - bn.a(this.f32a).a("sp_client_report_status", "perf_last_upload_time", 0L) > perfUploadFrequency * 1000) {
                af.a(this.f32a).a(new Runnable() { // from class: com.xiaomi.clientreport.manager.a.6
                    @Override // java.lang.Runnable
                    public void run() {
                        bkVar.run();
                    }
                }, 15);
            }
            synchronized (a.class) {
                if (!af.a(this.f32a).a((af.a) bkVar, perfUploadFrequency)) {
                    af.a(this.f32a).m97a("100887");
                    af.a(this.f32a).a((af.a) bkVar, perfUploadFrequency);
                }
            }
        }
    }

    public EventClientReport a(int i, String str) {
        EventClientReport eventClientReport = new EventClientReport();
        eventClientReport.eventContent = str;
        eventClientReport.eventTime = System.currentTimeMillis();
        eventClientReport.eventType = i;
        eventClientReport.eventId = bc.a(6);
        eventClientReport.production = 1000;
        eventClientReport.reportType = 1001;
        eventClientReport.clientInterfaceId = "E100004";
        eventClientReport.setAppPackageName(this.f32a.getPackageName());
        eventClientReport.setSdkVersion(this.f36a);
        return eventClientReport;
    }
}