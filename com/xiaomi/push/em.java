package com.xiaomi.push;

import com.xiaomi.push.en;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.am;

/* JADX INFO: Access modifiers changed from: package-private */
public class em implements am.b.a {
    private int a;

    /* renamed from: a  reason: collision with other field name */
    private fb f408a;

    /* renamed from: a  reason: collision with other field name */
    private XMPushService f409a;

    /* renamed from: a  reason: collision with other field name */
    private am.b f410a;

    /* renamed from: a  reason: collision with other field name */
    private boolean f412a = false;

    /* renamed from: a  reason: collision with other field name */
    private am.c f411a = am.c.binding;

    /* JADX INFO: Access modifiers changed from: package-private */
    public em(XMPushService xMPushService, am.b bVar) {
        this.f409a = xMPushService;
        this.f410a = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.f410a.a(this);
        this.f408a = this.f409a.m627a();
    }

    @Override // com.xiaomi.push.service.am.b.a
    public void a(am.c cVar, am.c cVar2, int i) {
        if (!this.f412a && cVar == am.c.binding) {
            this.f411a = cVar2;
            this.a = i;
            this.f412a = true;
        }
        this.f409a.a(new XMPushService.j(4) { // from class: com.xiaomi.push.em.1
            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "Handling bind stats";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a  reason: collision with other method in class */
            public void mo345a() {
                em.this.c();
            }
        });
    }

    private void b() {
        this.f410a.b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        b();
        if (this.f412a && this.a != 11) {
            ek m350a = ep.m348a().m350a();
            int i = AnonymousClass2.a[this.f411a.ordinal()];
            if (i == 1) {
                int i2 = this.a;
                if (i2 == 17) {
                    m350a.f394a = ej.BIND_TCP_READ_TIMEOUT.a();
                } else if (i2 == 21) {
                    m350a.f394a = ej.BIND_TIMEOUT.a();
                } else {
                    try {
                        en.a c = en.c(ep.a().a());
                        m350a.f394a = c.a.a();
                        m350a.c(c.f413a);
                    } catch (NullPointerException unused) {
                        m350a = null;
                    }
                }
            } else if (i == 3) {
                m350a.f394a = ej.BIND_SUCCESS.a();
            }
            if (m350a != null) {
                m350a.b(this.f408a.mo380a());
                m350a.d(this.f410a.f965b);
                m350a.f397b = 1;
                try {
                    m350a.a((byte) Integer.parseInt(this.f410a.g));
                } catch (NumberFormatException unused2) {
                }
                ep.m348a().a(m350a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.em$2  reason: invalid class name */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[am.c.values().length];
            a = iArr;
            try {
                iArr[am.c.unbind.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[am.c.binding.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[am.c.binded.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }
}