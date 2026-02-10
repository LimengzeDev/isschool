package com.loc;

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.common.net.HttpHeaders;
import com.hcnetsdk.jna.HCNetSDKByJNA;
import com.heytap.mcssdk.constant.Constants;
import com.hikvision.netsdk.NET_DVR_LOG_TYPE;
import com.huawei.hms.framework.common.ContainerUtils;
import com.hyphenate.util.HanziToPinyin;
import com.loc.bg;
import com.loc.bl;
import com.loc.m;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.io.PushbackInputStream;
import java.lang.ref.SoftReference;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLKeyException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import javax.net.ssl.SSLSession;
import org.apache.http.conn.ConnectTimeoutException;

/* compiled from: HttpUrlUtil.java */
public final class bj {
    private static SoftReference<SSLContext> k;
    private static SoftReference<bk> t;
    private boolean a;
    private SSLContext b;
    private Proxy c;
    private String g;
    private bg.a h;
    private d i;
    private boolean l;
    private String m;
    private String n;
    private volatile boolean d = false;
    private long e = -1;
    private long f = 0;
    private String j = "";
    private boolean o = false;
    private boolean p = false;
    private String q = "";
    private String r = "";
    private String s = "";
    private f u = new f();

    /* compiled from: HttpUrlUtil.java */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class a implements Cloneable, Comparable {
        public int a;
        public String b;
        public String c;
        public String d;
        public String e;
        public int f;
        public int g;
        public int h;
        public long i;
        public volatile AtomicInteger j = new AtomicInteger(1);

        public a(c cVar) {
            this.b = cVar.c;
            this.c = cVar.e;
            this.e = cVar.d;
            this.f = cVar.m;
            this.g = cVar.n;
            this.h = cVar.b.a();
            this.d = cVar.a;
            this.i = cVar.f;
            if (this.f == 10) {
                this.a = 0;
            }
        }

        /* renamed from: a */
        public final a clone() {
            try {
                return (a) super.clone();
            } catch (CloneNotSupportedException unused) {
                return null;
            }
        }

        public final String b() {
            StringBuilder sb;
            StringBuilder sb2;
            StringBuilder sb3;
            StringBuilder sb4;
            try {
                String str = this.f + "#";
                if (TextUtils.isEmpty(this.e)) {
                    sb = new StringBuilder();
                    sb.append(str);
                    sb.append("-#");
                } else {
                    sb = new StringBuilder();
                    sb.append(str);
                    sb.append(this.e);
                    sb.append("#");
                }
                String str2 = (sb.toString() + this.h + "#") + this.j + "#";
                if (TextUtils.isEmpty(this.b)) {
                    sb2 = new StringBuilder();
                    sb2.append(str2);
                    sb2.append("-#");
                } else {
                    sb2 = new StringBuilder();
                    sb2.append(str2);
                    sb2.append(this.b);
                    sb2.append("#");
                }
                String sb5 = sb2.toString();
                if (this.f == 1) {
                    sb3 = new StringBuilder();
                    sb3.append(sb5);
                    sb3.append(this.d);
                    sb3.append("#");
                } else {
                    sb3 = new StringBuilder();
                    sb3.append(sb5);
                    sb3.append("-#");
                }
                String sb6 = sb3.toString();
                if (this.f == 1) {
                    sb4 = new StringBuilder();
                    sb4.append(sb6);
                    sb4.append(this.i);
                    sb4.append("#");
                } else {
                    sb4 = new StringBuilder();
                    sb4.append(sb6);
                    sb4.append("-#");
                }
                String b = p.b(bc.a(((sb4.toString() + this.c + "#") + this.g).getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
                bj.a();
                return b;
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.a - ((a) obj).a;
        }
    }

    /* compiled from: HttpUrlUtil.java */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class b {
        public HttpURLConnection a;
        public int b = this.b;
        public int b = this.b;

        public b(HttpURLConnection httpURLConnection) {
            this.a = httpURLConnection;
        }
    }

    /* compiled from: HttpUrlUtil.java */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class c implements Cloneable {
        public String a = "";
        public bl.b b = bl.b.FIRST_NONDEGRADE;
        public String c = "";
        public String d = "";
        public String e = "";
        public long f = 0;
        public long g = 0;
        public long h = 0;
        public long i = 0;
        public long j = 0;
        public String k = "-";
        public String l = "-";
        public int m = 0;
        public int n = 0;

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public final c clone() {
            try {
                return (c) super.clone();
            } catch (CloneNotSupportedException unused) {
                return null;
            }
        }

        protected final String b() {
            String str;
            String str2;
            if (TextUtils.isEmpty(this.c)) {
                str = "-#";
            } else {
                str = this.c + "#";
            }
            if (TextUtils.isEmpty(this.d)) {
                str2 = str + "-#";
            } else {
                str2 = str + this.d + "#";
            }
            String b = p.b(bc.a(((((str2 + this.b.a() + "#") + this.h + "#") + this.j + "#") + this.f).getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
            bj.a();
            return b;
        }

        public final String toString() {
            return "RequestInfo{csid='" + this.a + "', degradeType=" + this.b + ", serverIp='" + this.c + "', path='" + this.d + "', hostname='" + this.e + "', totalTime=" + this.f + ", DNSTime=" + this.g + ", connectionTime=" + this.h + ", writeTime=" + this.i + ", readTime=" + this.j + ", serverTime='" + this.k + "', datasize='" + this.l + "', errorcode=" + this.m + ", errorcodeSub=" + this.n + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HttpUrlUtil.java */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class d {
        private Vector<e> a;
        private volatile e b;

        private d() {
            this.a = new Vector<>();
            this.b = new e((byte) 0);
        }

        /* synthetic */ d(byte b) {
            this();
        }

        public final e a(String str) {
            if (TextUtils.isEmpty(str)) {
                return this.b;
            }
            for (int i = 0; i < this.a.size(); i++) {
                e eVar = this.a.get(i);
                if (eVar != null && eVar.a().equals(str)) {
                    return eVar;
                }
            }
            e eVar2 = new e((byte) 0);
            eVar2.b(str);
            this.a.add(eVar2);
            return eVar2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HttpUrlUtil.java */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class e implements HostnameVerifier {
        private String a;
        private String b;

        private e() {
        }

        /* synthetic */ e(byte b) {
            this();
        }

        public final String a() {
            return this.b;
        }

        public final void a(String str) {
            String[] split;
            if (TextUtils.isEmpty(this.a) || !str.contains(":") || (split = str.split(":")) == null || split.length <= 0) {
                this.a = str;
            } else {
                this.a = split[0];
            }
        }

        public final void b(String str) {
            this.b = str;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public final boolean verify(String str, SSLSession sSLSession) {
            HostnameVerifier defaultHostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();
            return !TextUtils.isEmpty(this.a) ? this.a.equals(str) : !TextUtils.isEmpty(this.b) ? defaultHostnameVerifier.verify(this.b, sSLSession) : defaultHostnameVerifier.verify(str, sSLSession);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HttpUrlUtil.java */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public class f {
        long a = 0;
        long b = 0;
        c c = new c();
        a d;
        c e;
        String f;
        URL g;

        f() {
        }

        public final void a() {
            this.c.h = SystemClock.elapsedRealtime() - this.b;
        }

        public final void a(int i) {
            "----errorcode-----".concat(String.valueOf(i));
            bj.a();
            try {
                this.c.f = SystemClock.elapsedRealtime() - this.a;
                this.c.m = i;
                if (this.c.b.e()) {
                    m.a(false, this.c.e);
                }
                boolean a = bj.this.a(this.c.e);
                if (a) {
                    if (bj.this.p && !TextUtils.isEmpty(bj.this.n) && this.c.b.b()) {
                        m.d();
                    }
                    if (this.c.b.c()) {
                        m.a(this.c.b.c(), this.c.e);
                    }
                    m.c(this.e);
                    m.a(false, this.d);
                    m.b(this.c);
                }
                m.a(this.g.toString(), this.c.b.c(), true, a);
                this.c.toString();
                bj.a();
            } catch (Throwable unused) {
            }
        }

        public final void a(long j) {
            DecimalFormat decimalFormat = new DecimalFormat("0.00");
            this.c.l = decimalFormat.format(((float) j) / 1024.0f);
        }

        public final void a(bl blVar, URL url) {
            this.g = url;
            this.c.d = url.getPath();
            this.c.e = url.getHost();
            if (!TextUtils.isEmpty(bj.this.n) && blVar.u().b()) {
                c cVar = this.c;
                cVar.c = cVar.e.replace("[", "").replace("]", "");
                this.c.e = bj.this.n;
            }
            if (blVar.u().b()) {
                blVar.a(this.c.e);
            }
            if (blVar.u().d()) {
                this.f = blVar.x();
            }
        }

        public final void a(bm bmVar) {
            c clone;
            try {
                this.c.f = SystemClock.elapsedRealtime() - this.a;
                if (bmVar != null) {
                    bmVar.f = this.c.b.c();
                }
                if (this.c.b.b() && this.c.f > Constants.MILLS_OF_EXCEPTION_TIME) {
                    m.a(false, this.c.e);
                }
                if (this.c.b.d()) {
                    m.a(false, this.f);
                }
                boolean a = bj.this.a(this.c.e);
                if (a) {
                    m.c(this.c);
                    m.a(true, this.d);
                    if (this.c.f > m.e && (clone = this.c.clone()) != null) {
                        clone.m = 1;
                        m.b(clone);
                        clone.toString();
                        bj.a();
                    }
                }
                m.a(this.g.toString(), this.c.b.c(), false, a);
                this.c.toString();
                bj.a();
            } catch (Throwable unused) {
            }
        }

        public final void b() {
            this.c.i = SystemClock.elapsedRealtime() - this.b;
        }

        public final void b(int i) {
            this.c.n = i;
        }

        public final void c() {
            this.c.j = SystemClock.elapsedRealtime() - this.b;
        }

        public final void d() {
            c clone = this.c.clone();
            if (this.c.f > m.e) {
                clone.m = 1;
            }
            m.a(clone);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public bj() {
        m.e();
        try {
            this.g = UUID.randomUUID().toString().replaceAll("-", "").toLowerCase();
        } catch (Throwable th) {
            ak.a(th, "ht", "ic");
        }
    }

    private static int a(Exception exc) {
        if (exc instanceof SSLHandshakeException) {
            return 4101;
        }
        if (exc instanceof SSLKeyException) {
            return 4102;
        }
        if (exc instanceof SSLProtocolException) {
            return 4103;
        }
        if (exc instanceof SSLPeerUnverifiedException) {
            return NET_DVR_LOG_TYPE.MINOR_GET_STATUS_DETECT_CFG;
        }
        if (exc instanceof ConnectException) {
            return 6101;
        }
        if (exc instanceof SocketException) {
            return 6102;
        }
        if (exc instanceof ConnectTimeoutException) {
            return HCNetSDKByJNA.NET_DVR_SET_WEEK_PLAN_CFG;
        }
        if (exc instanceof SocketTimeoutException) {
            return HCNetSDKByJNA.NET_DVR_GET_DOOR_STATUS_HOLIDAY_PLAN;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x016d A[Catch: all -> 0x01bb, IOException -> 0x01c0, SocketTimeoutException -> 0x01ee, ConnectTimeoutException -> 0x01f3, TRY_ENTER, TryCatch #18 {SocketTimeoutException -> 0x01ee, ConnectTimeoutException -> 0x01f3, IOException -> 0x01c0, all -> 0x01bb, blocks: (B:3:0x0007, B:5:0x0019, B:7:0x0023, B:9:0x0029, B:10:0x0030, B:44:0x00a4, B:104:0x016d, B:105:0x01ba), top: B:158:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0206 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0210 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x021a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a4 A[Catch: all -> 0x01bb, IOException -> 0x01c0, SocketTimeoutException -> 0x01ee, ConnectTimeoutException -> 0x01f3, TRY_ENTER, TRY_LEAVE, TryCatch #18 {SocketTimeoutException -> 0x01ee, ConnectTimeoutException -> 0x01f3, IOException -> 0x01c0, all -> 0x01bb, blocks: (B:3:0x0007, B:5:0x0019, B:7:0x0023, B:9:0x0029, B:10:0x0030, B:44:0x00a4, B:104:0x016d, B:105:0x01ba), top: B:158:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private bm a(b bVar) throws k, IOException {
        InputStream inputStream;
        InputStream inputStream2;
        PushbackInputStream pushbackInputStream;
        boolean z;
        char c2;
        String str = "";
        ByteArrayOutputStream byteArrayOutputStream = null;
        r3 = null;
        r3 = null;
        r3 = null;
        GZIPInputStream gZIPInputStream = null;
        byteArrayOutputStream = null;
        byteArrayOutputStream = null;
        try {
            try {
                bi.a();
                HttpURLConnection httpURLConnection = bVar.a;
                Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                int responseCode = httpURLConnection.getResponseCode();
                if (headerFields != null) {
                    List<String> list = headerFields.get("gsid");
                    if (list != null && list.size() > 0) {
                        str = list.get(0);
                    }
                    this.u.c.k = b(headerFields);
                    if (!TextUtils.isEmpty(this.j)) {
                        if (!this.o) {
                            z = a(headerFields, true);
                            c2 = 2;
                        } else if (headerFields.containsKey("sc")) {
                            z = a(headerFields, false);
                            c2 = 1;
                        } else {
                            m.b(this.j);
                            z = false;
                            c2 = 0;
                        }
                        try {
                            if (z) {
                                if (this.j.equals("loc")) {
                                    String str2 = this.s;
                                    if (TextUtils.isEmpty(str2)) {
                                        str2 = httpURLConnection.getURL().getHost();
                                    }
                                    m.a(this.j, c2 == 2, str2, str2, this.n);
                                } else {
                                    m.b(this.j, c2 == 2);
                                }
                            } else if (c2 == 1) {
                                bi.a(false, this.j);
                            }
                        } catch (Throwable unused) {
                        }
                        if (responseCode == 200) {
                            k kVar = new k("网络异常原因：" + httpURLConnection.getResponseMessage() + " 网络异常状态码：" + responseCode + "  " + str + HanziToPinyin.Token.SEPARATOR + this.g, str, this.g);
                            kVar.a(httpURLConnection.getResponseMessage());
                            kVar.a(headerFields);
                            this.u.b(responseCode);
                            this.u.a(10);
                            kVar.h();
                            throw kVar;
                        }
                        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                        try {
                            this.u.b = SystemClock.elapsedRealtime();
                            inputStream2 = httpURLConnection.getInputStream();
                            try {
                                pushbackInputStream = new PushbackInputStream(inputStream2, 2);
                                try {
                                    byte[] bArr = new byte[2];
                                    pushbackInputStream.read(bArr);
                                    pushbackInputStream.unread(bArr);
                                    gZIPInputStream = (bArr[0] == 31 && bArr[1] == -117) ? new GZIPInputStream(pushbackInputStream) : pushbackInputStream;
                                    byte[] bArr2 = new byte[1024];
                                    while (true) {
                                        int read = gZIPInputStream.read(bArr2);
                                        if (read == -1) {
                                            break;
                                        }
                                        byteArrayOutputStream2.write(bArr2, 0, read);
                                    }
                                    this.u.c();
                                    an.c();
                                    bm bmVar = new bm();
                                    bmVar.a = byteArrayOutputStream2.toByteArray();
                                    bmVar.b = headerFields;
                                    bmVar.c = this.g;
                                    bmVar.d = str;
                                    bmVar.e = z;
                                    bi.a(httpURLConnection.getURL(), bmVar);
                                    this.u.a(bmVar.a.length);
                                    try {
                                        byteArrayOutputStream2.close();
                                    } catch (Throwable th) {
                                        ak.a(th, "ht", "par");
                                    }
                                    if (inputStream2 != null) {
                                        try {
                                            inputStream2.close();
                                        } catch (Throwable th2) {
                                            ak.a(th2, "ht", "par");
                                        }
                                    }
                                    try {
                                        pushbackInputStream.close();
                                    } catch (Throwable th3) {
                                        ak.a(th3, "ht", "par");
                                    }
                                    try {
                                        gZIPInputStream.close();
                                    } catch (Throwable th4) {
                                        ak.a(th4, "ht", "par");
                                    }
                                    return bmVar;
                                } catch (SocketTimeoutException e2) {
                                    e = e2;
                                    throw e;
                                } catch (ConnectTimeoutException e3) {
                                    e = e3;
                                    throw e;
                                } catch (IOException e4) {
                                    e = e4;
                                    inputStream = gZIPInputStream;
                                    byteArrayOutputStream = byteArrayOutputStream2;
                                    try {
                                        if (e instanceof InterruptedIOException) {
                                            k kVar2 = new k("IO 操作异常 - IOException", str, this.g);
                                            if (!TextUtils.isEmpty(e.getMessage()) && e.getMessage().equals("thread interrupted")) {
                                                kVar2.j();
                                            }
                                            throw kVar2;
                                        }
                                        throw e;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        if (byteArrayOutputStream != null) {
                                            try {
                                                byteArrayOutputStream.close();
                                            } catch (Throwable th6) {
                                                ak.a(th6, "ht", "par");
                                            }
                                        }
                                        if (inputStream2 != null) {
                                            try {
                                                inputStream2.close();
                                            } catch (Throwable th7) {
                                                ak.a(th7, "ht", "par");
                                            }
                                        }
                                        if (pushbackInputStream != null) {
                                            try {
                                                pushbackInputStream.close();
                                            } catch (Throwable th8) {
                                                ak.a(th8, "ht", "par");
                                            }
                                        }
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (Throwable th9) {
                                                ak.a(th9, "ht", "par");
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th10) {
                                    th = th10;
                                    inputStream = gZIPInputStream;
                                    byteArrayOutputStream = byteArrayOutputStream2;
                                    if (byteArrayOutputStream != null) {
                                    }
                                    if (inputStream2 != null) {
                                    }
                                    if (pushbackInputStream != null) {
                                    }
                                    if (inputStream != null) {
                                    }
                                    throw th;
                                }
                            } catch (SocketTimeoutException e5) {
                                e = e5;
                            } catch (ConnectTimeoutException e6) {
                                e = e6;
                            } catch (IOException e7) {
                                e = e7;
                                inputStream = null;
                                pushbackInputStream = null;
                            } catch (Throwable th11) {
                                th = th11;
                                inputStream = null;
                                pushbackInputStream = null;
                            }
                        } catch (SocketTimeoutException e8) {
                            e = e8;
                        } catch (ConnectTimeoutException e9) {
                            e = e9;
                        } catch (IOException e10) {
                            e = e10;
                            inputStream = null;
                            inputStream2 = null;
                            pushbackInputStream = null;
                        } catch (Throwable th12) {
                            th = th12;
                            inputStream = null;
                            inputStream2 = null;
                            pushbackInputStream = null;
                        }
                    }
                }
                z = false;
                if (responseCode == 200) {
                }
            } catch (Throwable th13) {
                th = th13;
                inputStream = "";
            }
        } catch (SocketTimeoutException e11) {
            e = e11;
        } catch (ConnectTimeoutException e12) {
            e = e12;
        } catch (IOException e13) {
            e = e13;
            inputStream = null;
            inputStream2 = null;
            pushbackInputStream = null;
        } catch (Throwable th14) {
            th = th14;
            inputStream = null;
            inputStream2 = null;
            pushbackInputStream = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(Map<String, String> map) {
        if (map != null) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (value == null) {
                    value = "";
                }
                if (sb.length() > 0) {
                    sb.append(ContainerUtils.FIELD_DELIMITER);
                }
                sb.append(URLEncoder.encode(key));
                sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
                sb.append(URLEncoder.encode(value));
            }
            return sb.toString();
        }
        return null;
    }

    public static void a() {
    }

    private void a(Map<String, String> map, HttpURLConnection httpURLConnection) {
        String str;
        c g;
        if (map != null) {
            try {
                for (String str2 : map.keySet()) {
                    httpURLConnection.addRequestProperty(str2, map.get(str2));
                }
            } catch (Throwable th) {
                ak.a(th, "ht", "adh");
                return;
            }
        }
        if (bg.d != null) {
            for (String str3 : bg.d.keySet()) {
                httpURLConnection.addRequestProperty(str3, bg.d.get(str3));
            }
        }
        if (!this.m.contains("/v3/iasdkauth") && !TextUtils.isEmpty(this.j) && m.a(this.j)) {
            this.o = true;
            httpURLConnection.addRequestProperty("lct", String.valueOf(m.c(this.j)));
        }
        httpURLConnection.addRequestProperty("csid", this.g);
        if (a(this.u.c.e)) {
            f fVar = this.u;
            if (TextUtils.isEmpty(fVar.c.c)) {
                str = "";
            } else {
                String b2 = p.b(bc.a(fVar.c.c.getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
                String str4 = fVar.c.c;
                str = b2;
            }
            if (!TextUtils.isEmpty(str)) {
                httpURLConnection.addRequestProperty("sip", str);
            }
            if (m.j && (g = m.g()) != null) {
                httpURLConnection.addRequestProperty("nls", g.b());
                this.u.e = g;
            }
            a f2 = m.f();
            if (f2 != null) {
                httpURLConnection.addRequestProperty("nlf", f2.b());
                this.u.d = f2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str) {
        if (this.l) {
            return true;
        }
        return (!TextUtils.isEmpty(this.n) && (this.n.contains("rest") || this.n.contains("apilocate"))) || b(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean a(Map<String, List<String>> map, boolean z) {
        List<String> list;
        boolean z2;
        List<String> list2;
        try {
            list = map.get("sc");
        } catch (Throwable unused) {
        }
        if (list != null && list.size() > 0) {
            String str = list.get(0);
            if (!TextUtils.isEmpty(str)) {
                if (str.contains("#")) {
                    String[] split = str.split("#");
                    if (split.length > 1 && IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(split[1])) {
                    }
                }
                z2 = true;
                if (z2) {
                    return false;
                }
                if (z) {
                    if (map.containsKey("lct") && (list2 = map.get("lct")) != null && list2.size() > 0) {
                        String str2 = list2.get(0);
                        if (!TextUtils.isEmpty(str2)) {
                            return m.a(this.j, Long.valueOf(str2).longValue());
                        }
                    }
                    return false;
                }
                return true;
            }
        }
        z2 = false;
        if (z2) {
        }
    }

    private bk b() {
        try {
            SoftReference<bk> softReference = t;
            if (softReference == null || softReference.get() == null) {
                t = new SoftReference<>(new bk(m.c, this.b));
            }
            bk bkVar = k != null ? t.get() : null;
            return bkVar == null ? new bk(m.c, this.b) : bkVar;
        } catch (Throwable th) {
            an.b(th, "ht", "gsf");
            return null;
        }
    }

    private static String b(Map<String, List<String>> map) {
        try {
            List<String> list = map.get("sc");
            if (list == null || list.size() <= 0) {
                return "";
            }
            String str = list.get(0);
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            if (str.contains("#")) {
                String[] split = str.split("#");
                if (split.length <= 1) {
                    return "";
                }
                str = split[0];
            }
            return str;
        } catch (Throwable unused) {
            return "";
        }
    }

    private void b(bl blVar) throws k {
        this.i = new d((byte) 0);
        this.p = blVar.y();
        this.c = blVar.o();
        this.h = blVar.t();
        this.l = blVar.q();
        this.j = blVar.z();
        this.a = q.a().a(blVar.s());
        String m = blVar.u().b() ? blVar.m() : blVar.l();
        this.m = m;
        this.m = bi.a(m, this.j);
        this.n = blVar.g();
        if ("loc".equals(this.j)) {
            String l = blVar.l();
            String m2 = blVar.m();
            if (!TextUtils.isEmpty(l)) {
                try {
                    this.r = new URL(l).getHost();
                } catch (Exception unused) {
                }
            }
            if (TextUtils.isEmpty(m2)) {
                return;
            }
            try {
                if (TextUtils.isEmpty(this.n)) {
                    this.q = new URL(m2).getHost();
                } else {
                    this.q = this.n;
                }
            } catch (Exception unused2) {
            }
        }
    }

    private static boolean b(String str) {
        return str.contains("rest") || str.contains("apilocate");
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0210 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0146 A[Catch: all -> 0x01b4, TryCatch #0 {all -> 0x01b4, blocks: (B:45:0x00cf, B:48:0x00e7, B:50:0x00ea, B:52:0x00ee, B:54:0x00f4, B:58:0x00fd, B:61:0x0109, B:63:0x010c, B:65:0x0112, B:75:0x0140, B:77:0x0146, B:79:0x0150, B:81:0x0161, B:83:0x0189, B:85:0x01aa, B:86:0x01ad, B:66:0x0128, B:68:0x012c, B:70:0x012f, B:72:0x0135, B:73:0x013c), top: B:135:0x00cf }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private b c(bl blVar) throws IOException, k {
        String str;
        boolean z;
        URL url;
        URLConnection a2;
        SSLContext sSLContext;
        HttpsURLConnection httpsURLConnection;
        bk b2;
        SoftReference<SSLContext> softReference;
        HttpsURLConnection httpsURLConnection2;
        bl.b u;
        String str2;
        InetAddress[] allByName;
        String str3;
        f fVar = this.u;
        bl.b u2 = blVar.u();
        fVar.c.a = bj.this.g;
        fVar.c.b = u2;
        fVar.a = SystemClock.elapsedRealtime();
        Map<String, String> a3 = blVar.a();
        if (a3 == null) {
            a3 = new HashMap<>();
        }
        e a4 = this.i.a(this.n);
        int i = bg.a;
        String str4 = this.m;
        Uri parse = Uri.parse(str4);
        String host = parse.getHost();
        if (i == 1) {
            str = bg.b;
        } else if (i == 2) {
            str = bg.c != null ? bg.c.get(host) : "";
            z = false;
            if (!TextUtils.isEmpty(str)) {
                blVar.w();
                str4 = parse.buildUpon().encodedAuthority(str).build().toString();
                if (z && a3 != null) {
                    a3.put("targetHost", host);
                    this.s = host;
                }
                if (z && this.a) {
                    a4.a(str);
                }
            }
            this.m = str4;
            url = new URL(this.m);
            this.u.a(blVar, url);
            if (b(url.getHost()) && blVar.c_()) {
                u = blVar.u();
                str2 = this.u.c.e;
                if (!a(str2) && ((u.b() && m.g) || (u.c() && m.e(str2)))) {
                    try {
                        this.u.b = SystemClock.elapsedRealtime();
                        allByName = InetAddress.getAllByName(this.u.c.e);
                    } catch (Throwable unused) {
                    }
                    if (allByName == null || allByName.length <= 0 || allByName[0] == null) {
                        str3 = "";
                    } else {
                        boolean z2 = m.a() && m.c();
                        "---canUseIpv6---".concat(String.valueOf(z2));
                        if (z2) {
                            for (int i2 = 0; i2 < allByName.length; i2++) {
                                if (allByName[i2] instanceof Inet6Address) {
                                    str3 = "[" + allByName[i2].getHostAddress() + "]";
                                    break;
                                }
                            }
                            str3 = "";
                            if (TextUtils.isEmpty(str3)) {
                                InetAddress inetAddress = allByName[0];
                                str3 = inetAddress.getHostAddress();
                                if (inetAddress instanceof Inet6Address) {
                                    str3 = "[" + str3 + "]";
                                }
                            }
                        } else {
                            for (int i3 = 0; i3 < allByName.length; i3++) {
                                if (allByName[i3] instanceof Inet4Address) {
                                    str3 = allByName[i3].getHostAddress();
                                    break;
                                }
                            }
                            str3 = "";
                            if (TextUtils.isEmpty(str3)) {
                            }
                        }
                    }
                    f fVar2 = this.u;
                    "---onDNSEnd---ip=".concat(String.valueOf(str3));
                    fVar2.c.c = str3.replace("[", "").replace("]", "");
                    fVar2.c.g = SystemClock.elapsedRealtime() - fVar2.b;
                    if (!TextUtils.isEmpty(str3)) {
                        Uri parse2 = Uri.parse(this.m);
                        String host2 = parse2.getHost();
                        Uri build = parse2.buildUpon().encodedAuthority(str3).build();
                        this.n = host2;
                        a3.put("host", host2);
                        if (this.a) {
                            a4.b(host2);
                        }
                        this.m = build.toString();
                    }
                }
            }
            if (this.a) {
                this.m = q.a(this.m);
            }
            Objects.toString(blVar.u());
            URL url2 = new URL(this.m);
            bg.a aVar = this.h;
            a2 = aVar == null ? aVar.a() : null;
            if (a2 == null) {
                Proxy proxy = this.c;
                a2 = proxy != null ? url2.openConnection(proxy) : url2.openConnection();
            }
            if (this.a) {
                httpsURLConnection2 = (HttpURLConnection) a2;
            } else {
                try {
                    SoftReference<SSLContext> softReference2 = k;
                    if (softReference2 == null || softReference2.get() == null) {
                        k = new SoftReference<>(SSLContext.getInstance("TLS"));
                    }
                    softReference = k;
                } catch (Throwable unused2) {
                }
                if (softReference != null) {
                    sSLContext = softReference.get();
                    if (sSLContext == null) {
                        try {
                            sSLContext = SSLContext.getInstance("TLS");
                        } catch (Throwable th) {
                            ak.a(th, "ht", "ne");
                        }
                    }
                    sSLContext.init(null, null, null);
                    this.b = sSLContext;
                    httpsURLConnection = (HttpsURLConnection) a2;
                    if (m.f.a || (b2 = b()) == null) {
                        httpsURLConnection.setSSLSocketFactory(this.b.getSocketFactory());
                    } else {
                        httpsURLConnection.setSSLSocketFactory(b2);
                        b2.a();
                    }
                    httpsURLConnection.setHostnameVerifier(a4);
                    httpsURLConnection2 = httpsURLConnection;
                }
                sSLContext = null;
                if (sSLContext == null) {
                }
                sSLContext.init(null, null, null);
                this.b = sSLContext;
                httpsURLConnection = (HttpsURLConnection) a2;
                if (m.f.a) {
                }
                httpsURLConnection.setSSLSocketFactory(this.b.getSocketFactory());
                httpsURLConnection.setHostnameVerifier(a4);
                httpsURLConnection2 = httpsURLConnection;
            }
            if (Build.VERSION.SDK != null && Build.VERSION.SDK_INT > 13) {
                httpsURLConnection2.setRequestProperty(HttpHeaders.CONNECTION, "close");
            }
            int v = (int) (blVar.v() - (this.u.c.g / 1000));
            a(a3, httpsURLConnection2);
            httpsURLConnection2.setConnectTimeout(v);
            httpsURLConnection2.setReadTimeout(v);
            httpsURLConnection2.setRequestMethod("POST");
            httpsURLConnection2.setUseCaches(false);
            httpsURLConnection2.setDoInput(true);
            httpsURLConnection2.setDoOutput(true);
            return new b(httpsURLConnection2);
        } else {
            str = "";
        }
        z = true;
        if (!TextUtils.isEmpty(str)) {
        }
        this.m = str4;
        url = new URL(this.m);
        this.u.a(blVar, url);
        if (b(url.getHost())) {
            u = blVar.u();
            str2 = this.u.c.e;
            if (!a(str2) && ((u.b() && m.g) || (u.c() && m.e(str2)))) {
            }
        }
        if (this.a) {
        }
        Objects.toString(blVar.u());
        URL url22 = new URL(this.m);
        bg.a aVar2 = this.h;
        if (aVar2 == null) {
        }
        if (a2 == null) {
        }
        if (this.a) {
        }
        if (Build.VERSION.SDK != null) {
            httpsURLConnection2.setRequestProperty(HttpHeaders.CONNECTION, "close");
        }
        int v2 = (int) (blVar.v() - (this.u.c.g / 1000));
        a(a3, httpsURLConnection2);
        httpsURLConnection2.setConnectTimeout(v2);
        httpsURLConnection2.setReadTimeout(v2);
        httpsURLConnection2.setRequestMethod("POST");
        httpsURLConnection2.setUseCaches(false);
        httpsURLConnection2.setDoInput(true);
        httpsURLConnection2.setDoOutput(true);
        return new b(httpsURLConnection2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final bm a(bl blVar) throws k {
        DataOutputStream dataOutputStream;
        Throwable th;
        OutputStream outputStream;
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                b(blVar);
                bm b2 = bi.b(this.m, this.j);
                if (b2 != null) {
                    this.u.d();
                    return b2;
                }
                b c2 = c(blVar);
                HttpURLConnection httpURLConnection2 = c2.a;
                try {
                    this.u.b = SystemClock.elapsedRealtime();
                    httpURLConnection2.connect();
                    this.u.a();
                    byte[] e2 = blVar.e();
                    if (e2 == null || e2.length == 0) {
                        Map<String, String> d2 = blVar.d();
                        if (bg.e != null) {
                            if (d2 != null) {
                                d2.putAll(bg.e);
                            } else {
                                d2 = bg.e;
                            }
                        }
                        String a2 = a(d2);
                        if (!TextUtils.isEmpty(a2)) {
                            e2 = x.a(a2);
                        }
                    }
                    if (e2 != null && e2.length > 0) {
                        try {
                            this.u.b = SystemClock.elapsedRealtime();
                            outputStream = httpURLConnection2.getOutputStream();
                            try {
                                dataOutputStream = new DataOutputStream(outputStream);
                                try {
                                    dataOutputStream.write(e2);
                                    dataOutputStream.close();
                                    if (outputStream != null) {
                                        outputStream.close();
                                    }
                                    this.u.b();
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (dataOutputStream != null) {
                                        dataOutputStream.close();
                                    }
                                    if (outputStream != null) {
                                        outputStream.close();
                                    }
                                    this.u.b();
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                dataOutputStream = null;
                                th = th3;
                            }
                        } catch (Throwable th4) {
                            dataOutputStream = null;
                            th = th4;
                            outputStream = null;
                        }
                    }
                    bm a3 = a(c2);
                    this.u.a(a3);
                    if (httpURLConnection2 != null) {
                        try {
                            httpURLConnection2.disconnect();
                        } catch (Throwable th5) {
                            ak.a(th5, "ht", "mPt");
                        }
                    }
                    this.u.d();
                    return a3;
                } catch (k e3) {
                    e = e3;
                    if (!e.i() && e.g() != 10) {
                        this.u.a(e.g());
                    }
                    ak.a(e, "ht", "mPt");
                    throw e;
                } catch (InterruptedIOException unused) {
                    this.u.b(7101);
                    this.u.a(7);
                    throw new k("未知的错误");
                } catch (ConnectException e4) {
                    e = e4;
                    e.printStackTrace();
                    this.u.b(a(e));
                    this.u.a(6);
                    throw new k("http连接失败 - ConnectionException");
                } catch (MalformedURLException e5) {
                    e = e5;
                    e.printStackTrace();
                    this.u.a(8);
                    throw new k("url异常 - MalformedURLException");
                } catch (SocketException e6) {
                    e = e6;
                    e.printStackTrace();
                    this.u.b(a(e));
                    this.u.a(6);
                    throw new k("socket 连接异常 - SocketException");
                } catch (SocketTimeoutException e7) {
                    e = e7;
                    e.printStackTrace();
                    this.u.b(a(e));
                    this.u.a(2);
                    throw new k("socket 连接超时 - SocketTimeoutException");
                } catch (UnknownHostException e8) {
                    e = e8;
                    e.printStackTrace();
                    this.u.a(5);
                    throw new k("未知主机 - UnKnowHostException");
                } catch (SSLException e9) {
                    e = e9;
                    e.printStackTrace();
                    this.u.b(a(e));
                    this.u.a(4);
                    throw new k("IO 操作异常 - IOException");
                } catch (ConnectTimeoutException e10) {
                    e = e10;
                    e.printStackTrace();
                    this.u.b(a(e));
                    this.u.a(2);
                    throw new k("IO 操作异常 - IOException");
                } catch (IOException e11) {
                    e = e11;
                    e.printStackTrace();
                    this.u.a(7);
                    throw new k("IO 操作异常 - IOException");
                } catch (Throwable th6) {
                    th = th6;
                    ak.a(th, "ht", "mPt");
                    this.u.a(9);
                    throw new k("未知的错误");
                }
            } catch (Throwable th7) {
                if (0 != 0) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable th8) {
                        ak.a(th8, "ht", "mPt");
                    }
                }
                this.u.d();
                throw th7;
            }
        } catch (k e12) {
            e = e12;
        } catch (MalformedURLException e13) {
            e = e13;
        } catch (SocketTimeoutException e14) {
            e = e14;
        } catch (InterruptedIOException unused2) {
        } catch (ConnectException e15) {
            e = e15;
        } catch (SocketException e16) {
            e = e16;
        } catch (UnknownHostException e17) {
            e = e17;
        } catch (SSLException e18) {
            e = e18;
        } catch (ConnectTimeoutException e19) {
            e = e19;
        } catch (IOException e20) {
            e = e20;
        } catch (Throwable th9) {
            th = th9;
        }
    }
}