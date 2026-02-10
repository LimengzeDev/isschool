package com.xiaomi.push;

import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.dq;
import com.xiaomi.push.fb;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

public class fa implements fk {
    public static boolean a = false;

    /* renamed from: a  reason: collision with other field name */
    private fb f452a;

    /* renamed from: a  reason: collision with other field name */
    private SimpleDateFormat f455a = new SimpleDateFormat("hh:mm:ss aaa");

    /* renamed from: a  reason: collision with other field name */
    private a f451a = null;
    private a b = null;

    /* renamed from: a  reason: collision with other field name */
    private fe f453a = null;

    /* renamed from: a  reason: collision with other field name */
    private final String f454a = "[Slim] ";

    public fa(fb fbVar) {
        this.f452a = fbVar;
        a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class a implements fg, fl {

        /* renamed from: a  reason: collision with other field name */
        String f456a;

        /* renamed from: a  reason: collision with other field name */
        private boolean f457a;

        @Override // com.xiaomi.push.fl
        /* renamed from: a */
        public boolean mo206a(fp fpVar) {
            return true;
        }

        a(boolean z) {
            this.f457a = z;
            this.f456a = z ? " RCV " : " Sent ";
        }

        @Override // com.xiaomi.push.fg
        public void a(fp fpVar) {
            if (fa.a) {
                com.xiaomi.channel.commonutils.logger.b.c("[Slim] " + fa.this.f455a.format(new Date()) + this.f456a + " PKT " + fpVar.mo397a());
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.c("[Slim] " + fa.this.f455a.format(new Date()) + this.f456a + " PKT [" + fpVar.k() + Constants.ACCEPT_TIME_SEPARATOR_SP + fpVar.j() + "]");
        }

        @Override // com.xiaomi.push.fg
        public void a(es esVar) {
            if (fa.a) {
                com.xiaomi.channel.commonutils.logger.b.c("[Slim] " + fa.this.f455a.format(new Date()) + this.f456a + esVar.toString());
            } else {
                com.xiaomi.channel.commonutils.logger.b.c("[Slim] " + fa.this.f455a.format(new Date()) + this.f456a + " Blob [" + esVar.m356a() + Constants.ACCEPT_TIME_SEPARATOR_SP + esVar.a() + Constants.ACCEPT_TIME_SEPARATOR_SP + com.xiaomi.push.service.aj.a(esVar.e()) + "]");
            }
            if (esVar == null || esVar.a() != 99999) {
                return;
            }
            String m356a = esVar.m356a();
            es esVar2 = null;
            if (!this.f457a) {
                if ("BIND".equals(m356a)) {
                    com.xiaomi.channel.commonutils.logger.b.m14a("build binded result for loopback.");
                    dq.d dVar = new dq.d();
                    dVar.a(true);
                    dVar.c("login success.");
                    dVar.b("success");
                    dVar.a("success");
                    es esVar3 = new es();
                    esVar3.a(dVar.a(), (String) null);
                    esVar3.a((short) 2);
                    esVar3.a(99999);
                    esVar3.a("BIND", (String) null);
                    esVar3.a(esVar.e());
                    esVar3.b((String) null);
                    esVar3.c(esVar.g());
                    esVar2 = esVar3;
                } else if (!"UBND".equals(m356a) && "SECMSG".equals(m356a)) {
                    es esVar4 = new es();
                    esVar4.a(99999);
                    esVar4.a("SECMSG", (String) null);
                    esVar4.c(esVar.g());
                    esVar4.a(esVar.e());
                    esVar4.a(esVar.m358a());
                    esVar4.b(esVar.f());
                    esVar4.a(esVar.m361a(com.xiaomi.push.service.am.a().a(String.valueOf(99999), esVar.g()).h), (String) null);
                    esVar2 = esVar4;
                }
            }
            if (esVar2 != null) {
                for (Map.Entry<fg, fb.a> entry : fa.this.f452a.m381a().entrySet()) {
                    if (fa.this.f451a != entry.getKey()) {
                        entry.getValue().a(esVar2);
                    }
                }
            }
        }
    }

    private void a() {
        this.f451a = new a(true);
        this.b = new a(false);
        fb fbVar = this.f452a;
        a aVar = this.f451a;
        fbVar.a(aVar, aVar);
        fb fbVar2 = this.f452a;
        a aVar2 = this.b;
        fbVar2.b(aVar2, aVar2);
        this.f453a = new fe() { // from class: com.xiaomi.push.fa.1
            @Override // com.xiaomi.push.fe
            public void a(fb fbVar3, int i, Exception exc) {
                com.xiaomi.channel.commonutils.logger.b.c("[Slim] " + fa.this.f455a.format(new Date()) + " Connection closed (" + fa.this.f452a.hashCode() + ")");
            }

            @Override // com.xiaomi.push.fe
            public void a(fb fbVar3, Exception exc) {
                com.xiaomi.channel.commonutils.logger.b.c("[Slim] " + fa.this.f455a.format(new Date()) + " Reconnection failed due to an exception (" + fa.this.f452a.hashCode() + ")");
                exc.printStackTrace();
            }

            @Override // com.xiaomi.push.fe
            public void b(fb fbVar3) {
                com.xiaomi.channel.commonutils.logger.b.c("[Slim] " + fa.this.f455a.format(new Date()) + " Connection reconnected (" + fa.this.f452a.hashCode() + ")");
            }

            @Override // com.xiaomi.push.fe
            public void a(fb fbVar3) {
                com.xiaomi.channel.commonutils.logger.b.c("[Slim] " + fa.this.f455a.format(new Date()) + " Connection started (" + fa.this.f452a.hashCode() + ")");
            }
        };
    }
}