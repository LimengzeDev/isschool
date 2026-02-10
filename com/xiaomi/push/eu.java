package com.xiaomi.push;

import android.text.TextUtils;
import com.xiaomi.push.dq;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.zip.Adler32;

/* JADX INFO: Access modifiers changed from: package-private */
public class eu {

    /* renamed from: a  reason: collision with other field name */
    private ez f432a;

    /* renamed from: a  reason: collision with other field name */
    private InputStream f433a;

    /* renamed from: a  reason: collision with other field name */
    private volatile boolean f436a;

    /* renamed from: a  reason: collision with other field name */
    private byte[] f437a;

    /* renamed from: a  reason: collision with other field name */
    private ByteBuffer f434a = ByteBuffer.allocate(2048);
    private ByteBuffer b = ByteBuffer.allocate(4);

    /* renamed from: a  reason: collision with other field name */
    private Adler32 f435a = new Adler32();
    private ex a = new ex();

    /* JADX INFO: Access modifiers changed from: package-private */
    public eu(InputStream inputStream, ez ezVar) {
        this.f433a = new BufferedInputStream(inputStream);
        this.f432a = ezVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a  reason: collision with other method in class */
    public void m368a() {
        try {
            c();
        } catch (IOException e) {
            if (!this.f436a) {
                throw e;
            }
        }
    }

    private void c() {
        boolean z = false;
        this.f436a = false;
        es m367a = m367a();
        if ("CONN".equals(m367a.m356a())) {
            dq.f a = dq.f.a(m367a.m360a());
            if (a.m298a()) {
                this.f432a.a(a.m297a());
                z = true;
            }
            if (a.c()) {
                dq.b m296a = a.m296a();
                es esVar = new es();
                esVar.a("SYNC", "CONF");
                esVar.a(m296a.a(), (String) null);
                this.f432a.a(esVar);
            }
            com.xiaomi.channel.commonutils.logger.b.m14a("[Slim] CONN: host = " + a.m299b());
        }
        if (!z) {
            com.xiaomi.channel.commonutils.logger.b.m14a("[Slim] Invalid CONN");
            throw new IOException("Invalid Connection");
        }
        this.f437a = this.f432a.m374a();
        while (!this.f436a) {
            es m367a2 = m367a();
            long currentTimeMillis = System.currentTimeMillis();
            this.f432a.c();
            short m358a = m367a2.m358a();
            if (m358a == 1) {
                this.f432a.a(m367a2);
            } else if (m358a != 2) {
                if (m358a == 3) {
                    try {
                        this.f432a.b(this.a.a(m367a2.m360a(), this.f432a));
                    } catch (Exception e) {
                        com.xiaomi.channel.commonutils.logger.b.m14a("[Slim] Parse packet from Blob chid=" + m367a2.a() + "; Id=" + m367a2.e() + " failure:" + e.getMessage());
                    }
                } else {
                    com.xiaomi.channel.commonutils.logger.b.m14a("[Slim] unknow blob type " + ((int) m367a2.m358a()));
                }
            } else if ("SECMSG".equals(m367a2.m356a()) && ((m367a2.a() == 2 || m367a2.a() == 3) && TextUtils.isEmpty(m367a2.m363b()))) {
                try {
                    fp a2 = this.a.a(m367a2.m361a(com.xiaomi.push.service.am.a().a(Integer.valueOf(m367a2.a()).toString(), m367a2.g()).h), this.f432a);
                    a2.f493a = currentTimeMillis;
                    this.f432a.b(a2);
                } catch (Exception e2) {
                    com.xiaomi.channel.commonutils.logger.b.m14a("[Slim] Parse packet from Blob chid=" + m367a2.a() + "; Id=" + m367a2.e() + " failure:" + e2.getMessage());
                }
            } else {
                this.f432a.a(m367a2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        this.f436a = true;
    }

    private ByteBuffer a() {
        this.f434a.clear();
        a(this.f434a, 8);
        short s = this.f434a.getShort(0);
        short s2 = this.f434a.getShort(2);
        if (s != -15618 || s2 != 5) {
            throw new IOException("Malformed Input");
        }
        int i = this.f434a.getInt(4);
        int position = this.f434a.position();
        if (i > 32768) {
            throw new IOException("Blob size too large");
        }
        if (i + 4 > this.f434a.remaining()) {
            ByteBuffer allocate = ByteBuffer.allocate(i + 2048);
            allocate.put(this.f434a.array(), 0, this.f434a.arrayOffset() + this.f434a.position());
            this.f434a = allocate;
        } else if (this.f434a.capacity() > 4096 && i < 2048) {
            ByteBuffer allocate2 = ByteBuffer.allocate(2048);
            allocate2.put(this.f434a.array(), 0, this.f434a.arrayOffset() + this.f434a.position());
            this.f434a = allocate2;
        }
        a(this.f434a, i);
        this.b.clear();
        a(this.b, 4);
        this.b.position(0);
        int i2 = this.b.getInt();
        this.f435a.reset();
        this.f435a.update(this.f434a.array(), 0, this.f434a.position());
        if (i2 != ((int) this.f435a.getValue())) {
            com.xiaomi.channel.commonutils.logger.b.m14a("CRC = " + ((int) this.f435a.getValue()) + " and " + i2);
            throw new IOException("Corrupted Blob bad CRC");
        }
        byte[] bArr = this.f437a;
        if (bArr != null) {
            com.xiaomi.push.service.ar.a(bArr, this.f434a.array(), true, position, i);
        }
        return this.f434a;
    }

    /* renamed from: a  reason: collision with other method in class */
    es m367a() {
        int i;
        ByteBuffer a;
        es a2;
        try {
            a = a();
            i = a.position();
        } catch (IOException e) {
            e = e;
            i = 0;
        }
        try {
            a.flip();
            a.position(8);
            if (i == 8) {
                a2 = new ey();
            } else {
                a2 = es.a(a.slice());
            }
            com.xiaomi.channel.commonutils.logger.b.c("[Slim] Read {cmd=" + a2.m356a() + ";chid=" + a2.a() + ";len=" + i + "}");
            return a2;
        } catch (IOException e2) {
            e = e2;
            if (i == 0) {
                i = this.f434a.position();
            }
            StringBuilder sb = new StringBuilder();
            sb.append("[Slim] read Blob [");
            byte[] array = this.f434a.array();
            if (i > 128) {
                i = 128;
            }
            sb.append(ac.a(array, 0, i));
            sb.append("] Err:");
            sb.append(e.getMessage());
            com.xiaomi.channel.commonutils.logger.b.m14a(sb.toString());
            throw e;
        }
    }

    private void a(ByteBuffer byteBuffer, int i) {
        int position = byteBuffer.position();
        do {
            int read = this.f433a.read(byteBuffer.array(), position, i);
            if (read == -1) {
                throw new EOFException();
            }
            i -= read;
            position += read;
        } while (i > 0);
        byteBuffer.position(position);
    }
}