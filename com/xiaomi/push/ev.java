package com.xiaomi.push;

import android.os.Build;
import com.neutral.netsdk.HCNetSDK;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.dq;
import java.io.BufferedOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.TimeZone;
import java.util.zip.Adler32;

public class ev {
    private int a;

    /* renamed from: a  reason: collision with other field name */
    private ez f438a;

    /* renamed from: a  reason: collision with other field name */
    private OutputStream f439a;

    /* renamed from: a  reason: collision with other field name */
    private byte[] f442a;
    private int b;

    /* renamed from: a  reason: collision with other field name */
    ByteBuffer f440a = ByteBuffer.allocate(2048);

    /* renamed from: b  reason: collision with other field name */
    private ByteBuffer f443b = ByteBuffer.allocate(4);

    /* renamed from: a  reason: collision with other field name */
    private Adler32 f441a = new Adler32();

    /* JADX INFO: Access modifiers changed from: package-private */
    public ev(OutputStream outputStream, ez ezVar) {
        this.f439a = new BufferedOutputStream(outputStream);
        this.f438a = ezVar;
        TimeZone timeZone = TimeZone.getDefault();
        this.a = timeZone.getRawOffset() / 3600000;
        this.b = timeZone.useDaylightTime() ? 1 : 0;
    }

    public int a(es esVar) {
        int c = esVar.c();
        if (c > 32768) {
            com.xiaomi.channel.commonutils.logger.b.m14a("Blob size=" + c + " should be less than " + HCNetSDK.EXCEPTION_EXCHANGE + " Drop blob chid=" + esVar.a() + " id=" + esVar.e());
            return 0;
        }
        this.f440a.clear();
        int i = c + 8 + 4;
        if (i > this.f440a.capacity() || this.f440a.capacity() > 4096) {
            this.f440a = ByteBuffer.allocate(i);
        }
        this.f440a.putShort((short) -15618);
        this.f440a.putShort((short) 5);
        this.f440a.putInt(c);
        int position = this.f440a.position();
        this.f440a = esVar.mo357a(this.f440a);
        if (!"CONN".equals(esVar.m356a())) {
            if (this.f442a == null) {
                this.f442a = this.f438a.m374a();
            }
            com.xiaomi.push.service.ar.a(this.f442a, this.f440a.array(), true, position, c);
        }
        this.f441a.reset();
        this.f441a.update(this.f440a.array(), 0, this.f440a.position());
        this.f443b.putInt(0, (int) this.f441a.getValue());
        this.f439a.write(this.f440a.array(), 0, this.f440a.position());
        this.f439a.write(this.f443b.array(), 0, 4);
        this.f439a.flush();
        int position2 = this.f440a.position() + 4;
        com.xiaomi.channel.commonutils.logger.b.c("[Slim] Wrote {cmd=" + esVar.m356a() + ";chid=" + esVar.a() + ";len=" + position2 + "}");
        return position2;
    }

    public void a() {
        dq.e eVar = new dq.e();
        eVar.a(106);
        eVar.a(k.a());
        eVar.b(s.m604a());
        eVar.c(com.xiaomi.push.service.ax.m672a());
        eVar.b(48);
        eVar.d(this.f438a.b());
        eVar.e(this.f438a.mo392a());
        eVar.f(Locale.getDefault().toString());
        eVar.c(Build.VERSION.SDK_INT);
        eVar.d(g.a(this.f438a.mo392a(), "com.xiaomi.xmsf"));
        byte[] mo388a = this.f438a.mo392a().mo388a();
        if (mo388a != null) {
            eVar.a(dq.b.a(mo388a));
        }
        es esVar = new es();
        esVar.a(0);
        esVar.a("CONN", (String) null);
        esVar.a(0L, "xiaomi.com", null);
        esVar.a(eVar.a(), (String) null);
        a(esVar);
        com.xiaomi.channel.commonutils.logger.b.m14a("[slim] open conn: andver=" + Build.VERSION.SDK_INT + " sdk=48 tz=" + this.a + Constants.COLON_SEPARATOR + this.b + " Model=" + k.a() + " os=" + j.e());
    }

    public void b() {
        es esVar = new es();
        esVar.a("CLOSE", (String) null);
        a(esVar);
        this.f439a.close();
    }
}