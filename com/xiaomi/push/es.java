package com.xiaomi.push;

import android.text.TextUtils;
import com.sun.jna.Native;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.dq;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

public class es {

    /* renamed from: a  reason: collision with other field name */
    int f426a;

    /* renamed from: a  reason: collision with other field name */
    private dq.a f427a;

    /* renamed from: a  reason: collision with other field name */
    String f428a;

    /* renamed from: a  reason: collision with other field name */
    private short f429a;

    /* renamed from: b  reason: collision with other field name */
    private final long f430b;

    /* renamed from: b  reason: collision with other field name */
    private byte[] f431b;
    private static String b = fy.a(5) + Constants.ACCEPT_TIME_SEPARATOR_SERVER;
    private static long a = 0;

    /* renamed from: a  reason: collision with other field name */
    private static final byte[] f425a = new byte[0];

    public es() {
        this.f429a = (short) 2;
        this.f431b = f425a;
        this.f428a = null;
        this.f430b = System.currentTimeMillis();
        this.f427a = new dq.a();
        this.f426a = 1;
    }

    es(dq.a aVar, short s, byte[] bArr) {
        this.f429a = (short) 2;
        this.f431b = f425a;
        this.f428a = null;
        this.f430b = System.currentTimeMillis();
        this.f427a = aVar;
        this.f429a = s;
        this.f431b = bArr;
        this.f426a = 2;
    }

    /* renamed from: a  reason: collision with other method in class */
    public long m355a() {
        return this.f430b;
    }

    public void a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("command should not be empty");
        }
        this.f427a.c(str);
        this.f427a.m248a();
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        this.f427a.d(str2);
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m356a() {
        return this.f427a.m255c();
    }

    /* renamed from: b  reason: collision with other method in class */
    public String m363b() {
        return this.f427a.m257d();
    }

    public void a(int i) {
        this.f427a.a(i);
    }

    public int a() {
        return this.f427a.c();
    }

    public void a(String str) {
        this.f427a.e(str);
    }

    public void a(long j) {
        this.f427a.a(j);
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m359a() {
        return this.f427a.j();
    }

    public int b() {
        return this.f427a.f();
    }

    /* renamed from: c  reason: collision with other method in class */
    public String m366c() {
        return this.f427a.m261f();
    }

    /* renamed from: b  reason: collision with other method in class */
    public boolean m364b() {
        return this.f427a.l();
    }

    public void b(long j) {
        this.f427a.b(j);
    }

    public void c(long j) {
        this.f427a.c(j);
    }

    /* renamed from: b  reason: collision with other method in class */
    public long m362b() {
        return this.f427a.m251b();
    }

    /* renamed from: c  reason: collision with other method in class */
    public long m365c() {
        return this.f427a.m247a();
    }

    public static synchronized String d() {
        String sb;
        synchronized (es.class) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(b);
            long j = a;
            a = 1 + j;
            sb2.append(Long.toString(j));
            sb = sb2.toString();
        }
        return sb;
    }

    public String e() {
        String m259e = this.f427a.m259e();
        if ("ID_NOT_AVAILABLE".equals(m259e)) {
            return null;
        }
        if (this.f427a.g()) {
            return m259e;
        }
        String d = d();
        this.f427a.e(d);
        return d;
    }

    public void b(String str) {
        this.f428a = str;
    }

    public String f() {
        return this.f428a;
    }

    public void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int indexOf = str.indexOf("@");
        try {
            long parseLong = Long.parseLong(str.substring(0, indexOf));
            int indexOf2 = str.indexOf("/", indexOf);
            String substring = str.substring(indexOf + 1, indexOf2);
            String substring2 = str.substring(indexOf2 + 1);
            this.f427a.a(parseLong);
            this.f427a.a(substring);
            this.f427a.b(substring2);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m14a("Blob parse user err " + e.getMessage());
        }
    }

    public void a(long j, String str, String str2) {
        if (j != 0) {
            this.f427a.a(j);
        }
        if (!TextUtils.isEmpty(str)) {
            this.f427a.a(str);
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        this.f427a.b(str2);
    }

    public String g() {
        if (this.f427a.m253b()) {
            return Long.toString(this.f427a.m247a()) + "@" + this.f427a.m249a() + "/" + this.f427a.m252b();
        }
        return null;
    }

    public void a(byte[] bArr, String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f427a.c(1);
            this.f431b = com.xiaomi.push.service.ar.a(com.xiaomi.push.service.ar.a(str, e()), bArr);
            return;
        }
        this.f427a.c(0);
        this.f431b = bArr;
    }

    /* renamed from: a  reason: collision with other method in class */
    public byte[] m360a() {
        return et.a(this, this.f431b);
    }

    /* renamed from: a  reason: collision with other method in class */
    public byte[] m361a(String str) {
        if (this.f427a.e() == 1) {
            return et.a(this, com.xiaomi.push.service.ar.a(com.xiaomi.push.service.ar.a(str, e()), this.f431b));
        }
        if (this.f427a.e() == 0) {
            return et.a(this, this.f431b);
        }
        com.xiaomi.channel.commonutils.logger.b.m14a("unknow cipher = " + this.f427a.e());
        return et.a(this, this.f431b);
    }

    @Deprecated
    public static es a(fp fpVar, String str) {
        int i;
        es esVar = new es();
        try {
            i = Integer.parseInt(fpVar.k());
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m14a("Blob parse chid err " + e.getMessage());
            i = 1;
        }
        esVar.a(i);
        esVar.a(fpVar.j());
        esVar.c(fpVar.m());
        esVar.b(fpVar.n());
        esVar.a("XMLMSG", (String) null);
        try {
            esVar.a(fpVar.mo397a().getBytes(Native.DEFAULT_ENCODING), str);
            if (TextUtils.isEmpty(str)) {
                esVar.a((short) 3);
            } else {
                esVar.a((short) 2);
                esVar.a("SECMSG", (String) null);
            }
        } catch (UnsupportedEncodingException e2) {
            com.xiaomi.channel.commonutils.logger.b.m14a("Blob setPayload err： " + e2.getMessage());
        }
        return esVar;
    }

    public int c() {
        return this.f427a.b() + 8 + this.f431b.length;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a  reason: collision with other method in class */
    public ByteBuffer mo357a(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            byteBuffer = ByteBuffer.allocate(c());
        }
        byteBuffer.putShort(this.f429a);
        byteBuffer.putShort((short) this.f427a.a());
        byteBuffer.putInt(this.f431b.length);
        int position = byteBuffer.position();
        this.f427a.a(byteBuffer.array(), byteBuffer.arrayOffset() + position, this.f427a.a());
        byteBuffer.position(position + this.f427a.a());
        byteBuffer.put(this.f431b);
        return byteBuffer;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static es a(ByteBuffer byteBuffer) {
        try {
            ByteBuffer slice = byteBuffer.slice();
            short s = slice.getShort(0);
            short s2 = slice.getShort(2);
            int i = slice.getInt(4);
            dq.a aVar = new dq.a();
            aVar.a(slice.array(), slice.arrayOffset() + 8, (int) s2);
            byte[] bArr = new byte[i];
            slice.position(s2 + 8);
            slice.get(bArr, 0, i);
            return new es(aVar, s, bArr);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m14a("read Blob err :" + e.getMessage());
            throw new IOException("Malformed Input");
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public short m358a() {
        return this.f429a;
    }

    public void a(short s) {
        this.f429a = s;
    }

    public String toString() {
        return "Blob [chid=" + a() + "; Id=" + com.xiaomi.push.service.aj.a(e()) + "; cmd=" + m356a() + "; type=" + ((int) m358a()) + "; from=" + g() + " ]";
    }
}