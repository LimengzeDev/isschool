package com.amap.api.col.s;

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.amap.api.col.s.bj;
import com.amap.api.col.s.cx;
import com.amap.api.col.s.dd;
import com.amap.api.maps2d.AMapException;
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
public final class da {
    private static SoftReference<SSLContext> k;
    private static SoftReference<db> t;
    private boolean a;
    private SSLContext b;
    private Proxy c;
    private String g;
    private cx.a h;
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

    public static void a() {
    }

    private void c(dd ddVar) throws bh {
        this.i = new d((byte) 0);
        this.p = ddVar.x();
        this.c = ddVar.n();
        this.h = ddVar.s();
        this.l = ddVar.p();
        this.j = ddVar.y();
        this.a = bo.a().b(ddVar.r());
        String l = ddVar.t().b() ? ddVar.l() : ddVar.k();
        this.m = l;
        this.m = cz.a(l, this.j);
        this.n = ddVar.i();
        if ("loc".equals(this.j)) {
            String k2 = ddVar.k();
            String l2 = ddVar.l();
            if (!TextUtils.isEmpty(k2)) {
                try {
                    this.r = new URL(k2).getHost();
                } catch (Exception unused) {
                }
            }
            if (TextUtils.isEmpty(l2)) {
                return;
            }
            try {
                if (!TextUtils.isEmpty(this.n)) {
                    this.q = this.n;
                } else {
                    this.q = new URL(l2).getHost();
                }
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public da() {
        bj.d();
        try {
            this.g = UUID.randomUUID().toString().replaceAll("-", "").toLowerCase();
        } catch (Throwable th) {
            cg.a(th, "ht", "ic");
        }
    }

    private static String a(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (cx.e != null) {
            if (map != null) {
                map.putAll(cx.e);
            } else {
                map = cx.e;
            }
        }
        if (map == null || map.size() <= 0) {
            return str;
        }
        int indexOf = str.indexOf("?");
        if (indexOf >= 0) {
            HashMap hashMap = new HashMap();
            String substring = str.substring(indexOf);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (value == null) {
                    value = "";
                }
                String encode = URLEncoder.encode(key);
                if (!substring.matches(".*[\\?\\&]" + encode + "=.*")) {
                    hashMap.put(key, value);
                }
            }
            map = hashMap;
        }
        if (map.size() == 0) {
            return str;
        }
        String a2 = a(map);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        if (indexOf >= 0) {
            if (!str.endsWith("?") && !str.endsWith(com.alipay.sdk.sys.a.b)) {
                stringBuffer.append(com.alipay.sdk.sys.a.b);
            }
        } else {
            stringBuffer.append("?");
        }
        if (a2 != null) {
            stringBuffer.append(a2);
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final de a(dd ddVar) throws bh {
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    c(ddVar);
                                    String a2 = a(this.m, ddVar.e());
                                    this.m = a2;
                                    de b2 = cz.b(a2, this.j);
                                    if (b2 == null) {
                                        b a3 = a(ddVar, false);
                                        HttpURLConnection httpURLConnection = a3.a;
                                        this.u.b = SystemClock.elapsedRealtime();
                                        httpURLConnection.connect();
                                        this.u.a();
                                        de a4 = a(a3);
                                        this.u.a(a4);
                                        if (httpURLConnection != null) {
                                            try {
                                                httpURLConnection.disconnect();
                                            } catch (Throwable th) {
                                                cg.a(th, "ht", "mgr");
                                            }
                                        }
                                        this.u.d();
                                        return a4;
                                    }
                                    this.u.d();
                                    return b2;
                                } catch (IOException unused) {
                                    this.u.a(7);
                                    throw new bh("IO 操作异常 - IOException");
                                }
                            } catch (ConnectException e2) {
                                this.u.b(a(e2));
                                this.u.a(6);
                                throw new bh(AMapException.ERROR_CONNECTION);
                            }
                        } catch (SocketTimeoutException e3) {
                            this.u.b(a(e3));
                            this.u.a(2);
                            throw new bh("socket 连接超时 - SocketTimeoutException");
                        } catch (SSLException e4) {
                            e4.printStackTrace();
                            this.u.b(a(e4));
                            this.u.a(4);
                            throw new bh("IO 操作异常 - IOException");
                        }
                    } catch (InterruptedIOException unused2) {
                        this.u.b(7101);
                        this.u.a(7);
                        throw new bh(AMapException.ERROR_UNKNOWN);
                    } catch (UnknownHostException unused3) {
                        this.u.a(9);
                        throw new bh("未知主机 - UnKnowHostException");
                    }
                } catch (bh e5) {
                    if (!e5.i() && e5.g() != 10) {
                        this.u.a(e5.f());
                    }
                    throw e5;
                } catch (ConnectTimeoutException e6) {
                    e6.printStackTrace();
                    this.u.b(a(e6));
                    this.u.a(2);
                    throw new bh("IO 操作异常 - IOException");
                }
            } catch (MalformedURLException unused4) {
                this.u.a(8);
                throw new bh("url异常 - MalformedURLException");
            } catch (SocketException e7) {
                this.u.b(a(e7));
                this.u.a(6);
                throw new bh(AMapException.ERROR_SOCKET);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final de b(dd ddVar) throws bh {
        DataOutputStream dataOutputStream;
        Throwable th;
        OutputStream outputStream;
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                c(ddVar);
                de b2 = cz.b(this.m, this.j);
                if (b2 == null) {
                    b a2 = a(ddVar, true);
                    HttpURLConnection httpURLConnection2 = a2.a;
                    try {
                        this.u.b = SystemClock.elapsedRealtime();
                        httpURLConnection2.connect();
                        this.u.a();
                        byte[] g = ddVar.g();
                        if (g == null || g.length == 0) {
                            Map<String, String> e2 = ddVar.e();
                            if (cx.e != null) {
                                if (e2 != null) {
                                    e2.putAll(cx.e);
                                } else {
                                    e2 = cx.e;
                                }
                            }
                            String a3 = a(e2);
                            if (!TextUtils.isEmpty(a3)) {
                                g = bu.a(a3);
                            }
                        }
                        if (g != null && g.length > 0) {
                            try {
                                this.u.b = SystemClock.elapsedRealtime();
                                outputStream = httpURLConnection2.getOutputStream();
                                try {
                                    dataOutputStream = new DataOutputStream(outputStream);
                                    try {
                                        dataOutputStream.write(g);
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
                        de a4 = a(a2);
                        this.u.a(a4);
                        if (httpURLConnection2 != null) {
                            try {
                                httpURLConnection2.disconnect();
                            } catch (Throwable th5) {
                                cg.a(th5, "ht", "mPt");
                            }
                        }
                        this.u.d();
                        return a4;
                    } catch (bh e3) {
                        e = e3;
                        if (!e.i() && e.g() != 10) {
                            this.u.a(e.g());
                        }
                        cg.a(e, "ht", "mPt");
                        throw e;
                    } catch (ConnectTimeoutException e4) {
                        e = e4;
                        e.printStackTrace();
                        this.u.b(a(e));
                        this.u.a(2);
                        throw new bh("IO 操作异常 - IOException");
                    } catch (InterruptedIOException unused) {
                        this.u.b(7101);
                        this.u.a(7);
                        throw new bh(AMapException.ERROR_UNKNOWN);
                    } catch (ConnectException e5) {
                        e = e5;
                        e.printStackTrace();
                        this.u.b(a(e));
                        this.u.a(6);
                        throw new bh(AMapException.ERROR_CONNECTION);
                    } catch (MalformedURLException e6) {
                        e = e6;
                        e.printStackTrace();
                        this.u.a(8);
                        throw new bh("url异常 - MalformedURLException");
                    } catch (SocketException e7) {
                        e = e7;
                        e.printStackTrace();
                        this.u.b(a(e));
                        this.u.a(6);
                        throw new bh(AMapException.ERROR_SOCKET);
                    } catch (SocketTimeoutException e8) {
                        e = e8;
                        e.printStackTrace();
                        this.u.b(a(e));
                        this.u.a(2);
                        throw new bh("socket 连接超时 - SocketTimeoutException");
                    } catch (UnknownHostException e9) {
                        e = e9;
                        e.printStackTrace();
                        this.u.a(5);
                        throw new bh("未知主机 - UnKnowHostException");
                    } catch (SSLException e10) {
                        e = e10;
                        e.printStackTrace();
                        this.u.b(a(e));
                        this.u.a(4);
                        throw new bh("IO 操作异常 - IOException");
                    } catch (IOException e11) {
                        e = e11;
                        e.printStackTrace();
                        this.u.a(7);
                        throw new bh("IO 操作异常 - IOException");
                    } catch (Throwable th6) {
                        th = th6;
                        cg.a(th, "ht", "mPt");
                        this.u.a(9);
                        throw new bh(AMapException.ERROR_UNKNOWN);
                    }
                }
                this.u.d();
                return b2;
            } catch (Throwable th7) {
                if (0 != 0) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable th8) {
                        cg.a(th8, "ht", "mPt");
                    }
                }
                this.u.d();
                throw th7;
            }
        } catch (bh e12) {
            e = e12;
        } catch (ConnectException e13) {
            e = e13;
        } catch (MalformedURLException e14) {
            e = e14;
        } catch (SocketException e15) {
            e = e15;
        } catch (SocketTimeoutException e16) {
            e = e16;
        } catch (ConnectTimeoutException e17) {
            e = e17;
        } catch (InterruptedIOException unused2) {
        } catch (UnknownHostException e18) {
            e = e18;
        } catch (SSLException e19) {
            e = e19;
        } catch (IOException e20) {
            e = e20;
        } catch (Throwable th9) {
            th = th9;
        }
    }

    /* compiled from: HttpUrlUtil.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class b {
        public HttpURLConnection a;
        public int b = this.b;
        public int b = this.b;

        public b(HttpURLConnection httpURLConnection) {
            this.a = httpURLConnection;
        }
    }

    private db b() {
        try {
            SoftReference<db> softReference = t;
            if (softReference == null || softReference.get() == null) {
                t = new SoftReference<>(new db(bj.c, this.b));
            }
            db dbVar = k != null ? t.get() : null;
            return dbVar == null ? new db(bj.c, this.b) : dbVar;
        } catch (Throwable th) {
            cj.c(th, "ht", "gsf");
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0213 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0149 A[Catch: all -> 0x01b7, TryCatch #1 {all -> 0x01b7, blocks: (B:45:0x00d2, B:48:0x00ea, B:50:0x00ed, B:52:0x00f1, B:54:0x00f7, B:58:0x0100, B:61:0x010c, B:63:0x010f, B:65:0x0115, B:75:0x0143, B:77:0x0149, B:79:0x0153, B:81:0x0164, B:83:0x018c, B:85:0x01ad, B:86:0x01b0, B:66:0x012b, B:68:0x012f, B:70:0x0132, B:72:0x0138, B:73:0x013f), top: B:142:0x00d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private b a(dd ddVar, boolean z) throws IOException, bh {
        String str;
        boolean z2;
        URL url;
        URLConnection a2;
        SSLContext sSLContext;
        SoftReference<SSLContext> softReference;
        HttpsURLConnection httpsURLConnection;
        dd.b t2;
        String str2;
        InetAddress[] allByName;
        String str3;
        f fVar = this.u;
        dd.b t3 = ddVar.t();
        fVar.c.a = da.this.g;
        fVar.c.b = t3;
        fVar.a = SystemClock.elapsedRealtime();
        Map<String, String> f2 = ddVar.f();
        if (f2 == null) {
            f2 = new HashMap<>();
        }
        e a3 = this.i.a(this.n);
        int i = cx.a;
        String str4 = this.m;
        Uri parse = Uri.parse(str4);
        String host = parse.getHost();
        if (i == 1) {
            str = cx.b;
        } else if (i == 2) {
            str = cx.c != null ? cx.c.get(host) : "";
            z2 = false;
            if (!TextUtils.isEmpty(str)) {
                ddVar.v();
                str4 = parse.buildUpon().encodedAuthority(str).build().toString();
                if (z2 && f2 != null) {
                    f2.put("targetHost", host);
                    this.s = host;
                }
                if (z2 && this.a) {
                    a3.a(str);
                }
            }
            this.m = str4;
            url = new URL(this.m);
            this.u.a(ddVar, url);
            if (b(url.getHost()) && ddVar.b_()) {
                t2 = ddVar.t();
                str2 = this.u.c.e;
                if (!a(str2) && ((t2.b() && bj.g) || (t2.c() && bj.e(str2)))) {
                    try {
                        this.u.b = SystemClock.elapsedRealtime();
                        allByName = InetAddress.getAllByName(this.u.c.e);
                    } catch (Throwable unused) {
                    }
                    if (allByName == null || allByName.length <= 0 || allByName[0] == null) {
                        str3 = "";
                    } else {
                        boolean z3 = bj.a() && bj.b();
                        "---canUseIpv6---".concat(String.valueOf(z3));
                        if (z3) {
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
                        f2.put(com.alipay.sdk.cons.c.f, host2);
                        if (this.a) {
                            a3.b(host2);
                        }
                        this.m = build.toString();
                    }
                }
            }
            if (this.a) {
                this.m = bo.a(this.m);
            }
            Objects.toString(ddVar.t());
            URL url2 = new URL(this.m);
            cx.a aVar = this.h;
            a2 = aVar == null ? aVar.a() : null;
            if (a2 == null) {
                Proxy proxy = this.c;
                if (proxy != null) {
                    a2 = url2.openConnection(proxy);
                } else {
                    a2 = url2.openConnection();
                }
            }
            if (this.a) {
                httpsURLConnection = (HttpURLConnection) a2;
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
                            cg.a(th, "ht", "ne");
                        }
                    }
                    sSLContext.init(null, null, null);
                    this.b = sSLContext;
                    HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) a2;
                    if (bj.f.a) {
                        httpsURLConnection2.setSSLSocketFactory(this.b.getSocketFactory());
                    } else {
                        db b2 = b();
                        if (b2 != null) {
                            httpsURLConnection2.setSSLSocketFactory(b2);
                            b2.a();
                        } else {
                            httpsURLConnection2.setSSLSocketFactory(this.b.getSocketFactory());
                        }
                    }
                    httpsURLConnection2.setHostnameVerifier(a3);
                    httpsURLConnection = httpsURLConnection2;
                }
                sSLContext = null;
                if (sSLContext == null) {
                }
                sSLContext.init(null, null, null);
                this.b = sSLContext;
                HttpsURLConnection httpsURLConnection22 = (HttpsURLConnection) a2;
                if (bj.f.a) {
                }
                httpsURLConnection22.setHostnameVerifier(a3);
                httpsURLConnection = httpsURLConnection22;
            }
            if (Build.VERSION.SDK != null && Build.VERSION.SDK_INT > 13) {
                httpsURLConnection.setRequestProperty("Connection", "close");
            }
            int u = (int) (ddVar.u() - (this.u.c.g / 1000));
            a(f2, httpsURLConnection);
            httpsURLConnection.setConnectTimeout(u);
            httpsURLConnection.setReadTimeout(u);
            if (!z) {
                httpsURLConnection.setRequestMethod("POST");
                httpsURLConnection.setUseCaches(false);
                httpsURLConnection.setDoInput(true);
                httpsURLConnection.setDoOutput(true);
            } else {
                httpsURLConnection.setRequestMethod("GET");
                httpsURLConnection.setDoInput(true);
            }
            return new b(httpsURLConnection);
        } else {
            str = "";
        }
        z2 = true;
        if (!TextUtils.isEmpty(str)) {
        }
        this.m = str4;
        url = new URL(this.m);
        this.u.a(ddVar, url);
        if (b(url.getHost())) {
            t2 = ddVar.t();
            str2 = this.u.c.e;
            if (!a(str2) && ((t2.b() && bj.g) || (t2.c() && bj.e(str2)))) {
            }
        }
        if (this.a) {
        }
        Objects.toString(ddVar.t());
        URL url22 = new URL(this.m);
        cx.a aVar2 = this.h;
        if (aVar2 == null) {
        }
        if (a2 == null) {
        }
        if (this.a) {
        }
        if (Build.VERSION.SDK != null) {
            httpsURLConnection.setRequestProperty("Connection", "close");
        }
        int u2 = (int) (ddVar.u() - (this.u.c.g / 1000));
        a(f2, httpsURLConnection);
        httpsURLConnection.setConnectTimeout(u2);
        httpsURLConnection.setReadTimeout(u2);
        if (!z) {
        }
        return new b(httpsURLConnection);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x016f A[Catch: all -> 0x01bd, IOException -> 0x01c2, SocketTimeoutException -> 0x01f1, ConnectTimeoutException -> 0x01f6, TRY_ENTER, TryCatch #17 {SocketTimeoutException -> 0x01f1, ConnectTimeoutException -> 0x01f6, IOException -> 0x01c2, all -> 0x01bd, blocks: (B:3:0x0008, B:5:0x001a, B:7:0x0024, B:9:0x002a, B:10:0x0031, B:44:0x00a6, B:104:0x016f, B:105:0x01bc), top: B:161:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x021d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0209 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0213 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a6 A[Catch: all -> 0x01bd, IOException -> 0x01c2, SocketTimeoutException -> 0x01f1, ConnectTimeoutException -> 0x01f6, TRY_ENTER, TRY_LEAVE, TryCatch #17 {SocketTimeoutException -> 0x01f1, ConnectTimeoutException -> 0x01f6, IOException -> 0x01c2, all -> 0x01bd, blocks: (B:3:0x0008, B:5:0x001a, B:7:0x0024, B:9:0x002a, B:10:0x0031, B:44:0x00a6, B:104:0x016f, B:105:0x01bc), top: B:161:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private de a(b bVar) throws bh, IOException {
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
                cz.a();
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
                        if (this.o) {
                            if (headerFields.containsKey("sc")) {
                                z = a(headerFields, false);
                                c2 = 1;
                            } else {
                                bj.b(this.j);
                                z = false;
                                c2 = 0;
                            }
                        } else {
                            z = a(headerFields, true);
                            c2 = 2;
                        }
                        try {
                            if (z) {
                                if (this.j.equals("loc")) {
                                    String str2 = this.s;
                                    if (TextUtils.isEmpty(str2)) {
                                        str2 = httpURLConnection.getURL().getHost();
                                    }
                                    bj.a(this.j, c2 == 2, str2, str2, this.n);
                                } else {
                                    bj.b(this.j, c2 == 2);
                                }
                            } else if (c2 == 1) {
                                cz.a(false, this.j);
                            }
                        } catch (Throwable unused) {
                        }
                        if (responseCode == 200) {
                            bh bhVar = new bh("网络异常原因：" + httpURLConnection.getResponseMessage() + " 网络异常状态码：" + responseCode + "  " + str + " " + this.g, str, this.g);
                            bhVar.a(httpURLConnection.getResponseMessage());
                            bhVar.a(headerFields);
                            this.u.b(responseCode);
                            this.u.a(10);
                            bhVar.h();
                            throw bhVar;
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
                                    cj.b();
                                    de deVar = new de();
                                    deVar.a = byteArrayOutputStream2.toByteArray();
                                    deVar.b = headerFields;
                                    deVar.c = this.g;
                                    deVar.d = str;
                                    deVar.e = z;
                                    cz.a(httpURLConnection.getURL(), deVar);
                                    this.u.a(deVar.a.length);
                                    try {
                                        byteArrayOutputStream2.close();
                                    } catch (Throwable th) {
                                        cg.a(th, "ht", "par");
                                    }
                                    if (inputStream2 != null) {
                                        try {
                                            inputStream2.close();
                                        } catch (Throwable th2) {
                                            cg.a(th2, "ht", "par");
                                        }
                                    }
                                    try {
                                        pushbackInputStream.close();
                                    } catch (Throwable th3) {
                                        cg.a(th3, "ht", "par");
                                    }
                                    try {
                                        gZIPInputStream.close();
                                    } catch (Throwable th4) {
                                        cg.a(th4, "ht", "par");
                                    }
                                    return deVar;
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
                                            bh bhVar2 = new bh("IO 操作异常 - IOException", str, this.g);
                                            if (!TextUtils.isEmpty(e.getMessage()) && e.getMessage().equals("thread interrupted")) {
                                                bhVar2.j();
                                            }
                                            throw bhVar2;
                                        }
                                        throw e;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        if (byteArrayOutputStream != null) {
                                            try {
                                                byteArrayOutputStream.close();
                                            } catch (Throwable th6) {
                                                cg.a(th6, "ht", "par");
                                            }
                                        }
                                        if (inputStream2 != null) {
                                            try {
                                                inputStream2.close();
                                            } catch (Throwable th7) {
                                                cg.a(th7, "ht", "par");
                                            }
                                        }
                                        if (pushbackInputStream != null) {
                                            try {
                                                pushbackInputStream.close();
                                            } catch (Throwable th8) {
                                                cg.a(th8, "ht", "par");
                                            }
                                        }
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (Throwable th9) {
                                                cg.a(th9, "ht", "par");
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

    /* JADX WARN: Removed duplicated region for block: B:19:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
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
                    if (split.length > 1 && "1".equals(split[1])) {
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
                            return bj.a(this.j, Long.valueOf(str2).longValue());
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

    private void a(Map<String, String> map, HttpURLConnection httpURLConnection) {
        String str;
        c f2;
        if (map != null) {
            try {
                for (String str2 : map.keySet()) {
                    httpURLConnection.addRequestProperty(str2, map.get(str2));
                }
            } catch (Throwable th) {
                cg.a(th, "ht", "adh");
                return;
            }
        }
        if (cx.d != null) {
            for (String str3 : cx.d.keySet()) {
                httpURLConnection.addRequestProperty(str3, cx.d.get(str3));
            }
        }
        if (!this.m.contains("/v3/iasdkauth") && !TextUtils.isEmpty(this.j) && bj.a(this.j)) {
            this.o = true;
            httpURLConnection.addRequestProperty("lct", String.valueOf(bj.c(this.j)));
        }
        httpURLConnection.addRequestProperty("csid", this.g);
        if (a(this.u.c.e)) {
            f fVar = this.u;
            if (TextUtils.isEmpty(fVar.c.c)) {
                str = "";
            } else {
                String b2 = bn.b(ct.a(fVar.c.c.getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
                String str4 = fVar.c.c;
                str = b2;
            }
            if (!TextUtils.isEmpty(str)) {
                httpURLConnection.addRequestProperty("sip", str);
            }
            if (bj.j && (f2 = bj.f()) != null) {
                httpURLConnection.addRequestProperty("nls", f2.b());
                this.u.e = f2;
            }
            a e2 = bj.e();
            if (e2 != null) {
                httpURLConnection.addRequestProperty("nlf", e2.b());
                this.u.d = e2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HttpUrlUtil.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class e implements HostnameVerifier {
        private String a;
        private String b;

        private e() {
        }

        /* synthetic */ e(byte b) {
            this();
        }

        public final void a(String str) {
            String[] split;
            if (!TextUtils.isEmpty(this.a) && str.contains(":") && (split = str.split(":")) != null && split.length > 0) {
                this.a = split[0];
            } else {
                this.a = str;
            }
        }

        public final void b(String str) {
            this.b = str;
        }

        public final String a() {
            return this.b;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public final boolean verify(String str, SSLSession sSLSession) {
            HostnameVerifier defaultHostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();
            if (!TextUtils.isEmpty(this.a)) {
                return this.a.equals(str);
            }
            if (!TextUtils.isEmpty(this.b)) {
                return defaultHostnameVerifier.verify(this.b, sSLSession);
            }
            return defaultHostnameVerifier.verify(str, sSLSession);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HttpUrlUtil.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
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
                    sb.append(com.alipay.sdk.sys.a.b);
                }
                sb.append(URLEncoder.encode(key));
                sb.append("=");
                sb.append(URLEncoder.encode(value));
            }
            return sb.toString();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str) {
        if (this.l) {
            return true;
        }
        return (!TextUtils.isEmpty(this.n) && (this.n.contains("rest") || this.n.contains("apilocate"))) || b(str);
    }

    private static boolean b(String str) {
        return str.contains("rest") || str.contains("apilocate");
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
            return 4104;
        }
        if (exc instanceof ConnectException) {
            return 6101;
        }
        if (exc instanceof SocketException) {
            return 6102;
        }
        return exc instanceof ConnectTimeoutException ? com.amap.api.services.core.AMapException.CODE_AMAP_NEARBY_KEY_NOT_BIND : exc instanceof SocketTimeoutException ? 2102 : 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HttpUrlUtil.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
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

        public final void a(dd ddVar, URL url) {
            this.g = url;
            this.c.d = url.getPath();
            this.c.e = url.getHost();
            if (!TextUtils.isEmpty(da.this.n) && ddVar.t().b()) {
                c cVar = this.c;
                cVar.c = cVar.e.replace("[", "").replace("]", "");
                this.c.e = da.this.n;
            }
            if (ddVar.t().b()) {
                ddVar.d(this.c.e);
            }
            if (ddVar.t().d()) {
                this.f = ddVar.w();
            }
        }

        public final void a() {
            this.c.h = SystemClock.elapsedRealtime() - this.b;
        }

        public final void b() {
            this.c.i = SystemClock.elapsedRealtime() - this.b;
        }

        public final void c() {
            this.c.j = SystemClock.elapsedRealtime() - this.b;
        }

        public final void a(de deVar) {
            c clone;
            try {
                this.c.f = SystemClock.elapsedRealtime() - this.a;
                if (deVar != null) {
                    deVar.f = this.c.b.c();
                }
                if (this.c.b.b() && this.c.f > 10000) {
                    bj.a(false, this.c.e);
                }
                if (this.c.b.d()) {
                    bj.a(false, this.f);
                }
                boolean a = da.this.a(this.c.e);
                if (a) {
                    bj.c(this.c);
                    bj.a(true, this.d);
                    if (this.c.f > bj.e && (clone = this.c.clone()) != null) {
                        clone.m = 1;
                        bj.b(clone);
                        clone.toString();
                        da.a();
                    }
                }
                bj.a(this.g.toString(), this.c.b.c(), false, a);
                this.c.toString();
                da.a();
            } catch (Throwable unused) {
            }
        }

        public final void a(int i) {
            "----errorcode-----".concat(String.valueOf(i));
            da.a();
            try {
                this.c.f = SystemClock.elapsedRealtime() - this.a;
                this.c.m = i;
                if (this.c.b.e()) {
                    bj.a(false, this.c.e);
                }
                boolean a = da.this.a(this.c.e);
                if (a) {
                    if (da.this.p && !TextUtils.isEmpty(da.this.n) && this.c.b.b()) {
                        bj.c();
                    }
                    if (this.c.b.c()) {
                        bj.a(this.c.b.c(), this.c.e);
                    }
                    bj.c(this.e);
                    bj.a(false, this.d);
                    bj.b(this.c);
                }
                bj.a(this.g.toString(), this.c.b.c(), true, a);
                this.c.toString();
                da.a();
            } catch (Throwable unused) {
            }
        }

        public final void b(int i) {
            this.c.n = i;
        }

        public final void a(long j) {
            DecimalFormat decimalFormat = new DecimalFormat("0.00");
            this.c.l = decimalFormat.format(((float) j) / 1024.0f);
        }

        public final void d() {
            c clone = this.c.clone();
            if (this.c.f > bj.e) {
                clone.m = 1;
            }
            bj.a(clone);
        }
    }

    /* compiled from: HttpUrlUtil.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class c implements Cloneable {
        public String a = "";
        public dd.b b = dd.b.FIRST_NONDEGRADE;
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
            if (!TextUtils.isEmpty(this.d)) {
                str2 = str + this.d + "#";
            } else {
                str2 = str + "-#";
            }
            String b = bn.b(ct.a(((((str2 + this.b.a() + "#") + this.h + "#") + this.j + "#") + this.f).getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
            da.a();
            return b;
        }

        public final String toString() {
            return "RequestInfo{csid='" + this.a + "', degradeType=" + this.b + ", serverIp='" + this.c + "', path='" + this.d + "', hostname='" + this.e + "', totalTime=" + this.f + ", DNSTime=" + this.g + ", connectionTime=" + this.h + ", writeTime=" + this.i + ", readTime=" + this.j + ", serverTime='" + this.k + "', datasize='" + this.l + "', errorcode=" + this.m + ", errorcodeSub=" + this.n + '}';
        }
    }

    /* compiled from: HttpUrlUtil.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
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

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.a - ((a) obj).a;
        }

        public final String b() {
            String str;
            String str2;
            String str3;
            String str4;
            try {
                String str5 = this.f + "#";
                if (!TextUtils.isEmpty(this.e)) {
                    str = str5 + this.e + "#";
                } else {
                    str = str5 + "-#";
                }
                String str6 = (str + this.h + "#") + this.j + "#";
                if (!TextUtils.isEmpty(this.b)) {
                    str2 = str6 + this.b + "#";
                } else {
                    str2 = str6 + "-#";
                }
                if (this.f == 1) {
                    str3 = str2 + this.d + "#";
                } else {
                    str3 = str2 + "-#";
                }
                if (this.f == 1) {
                    str4 = str3 + this.i + "#";
                } else {
                    str4 = str3 + "-#";
                }
                String b = bn.b(ct.a(((str4 + this.c + "#") + this.g).getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
                da.a();
                return b;
            } catch (Exception unused) {
                return null;
            }
        }
    }
}