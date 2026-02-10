package com.alipay.android.phone.mrpc.core;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Proxy;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.NoHttpResponseException;
import org.apache.http.client.CookieStore;
import org.apache.http.client.HttpRequestRetryHandler;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.conn.ConnectTimeoutException;
import org.apache.http.conn.ConnectionPoolTimeoutException;
import org.apache.http.conn.HttpHostConnectException;
import org.apache.http.cookie.Cookie;
import org.apache.http.entity.AbstractHttpEntity;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.client.BasicCookieStore;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.BasicHttpContext;
import org.apache.http.protocol.HttpContext;

public final class q implements Callable<u> {
    private static final HttpRequestRetryHandler e = new ad();
    protected l a;
    protected Context b;
    protected o c;
    String d;
    private HttpUriRequest f;
    private CookieManager i;
    private AbstractHttpEntity j;
    private HttpHost k;
    private URL l;
    private String q;
    private HttpContext g = new BasicHttpContext();
    private CookieStore h = new BasicCookieStore();
    private int m = 0;
    private boolean n = false;
    private boolean o = false;
    private String p = null;

    public q(l lVar, o oVar) {
        this.a = lVar;
        this.b = lVar.a;
        this.c = oVar;
    }

    private static long a(String[] strArr) {
        for (int i = 0; i < strArr.length; i++) {
            if ("max-age".equalsIgnoreCase(strArr[i])) {
                int i2 = i + 1;
                if (strArr[i2] != null) {
                    try {
                        return Long.parseLong(strArr[i2]);
                    } catch (Exception unused) {
                        continue;
                    }
                } else {
                    continue;
                }
            }
        }
        return 0L;
    }

    private static HttpUrlHeader a(HttpResponse httpResponse) {
        Header[] allHeaders;
        HttpUrlHeader httpUrlHeader = new HttpUrlHeader();
        for (Header header : httpResponse.getAllHeaders()) {
            httpUrlHeader.setHead(header.getName(), header.getValue());
        }
        return httpUrlHeader;
    }

    private u a(HttpResponse httpResponse, int i, String str) {
        ByteArrayOutputStream byteArrayOutputStream;
        String str2;
        Thread.currentThread().getId();
        HttpEntity entity = httpResponse.getEntity();
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        String str3 = null;
        if (entity == null || httpResponse.getStatusLine().getStatusCode() != 200) {
            if (entity == null) {
                httpResponse.getStatusLine().getStatusCode();
                return null;
            }
            return null;
        }
        Thread.currentThread().getId();
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
        } catch (Throwable th) {
            th = th;
        }
        try {
            long currentTimeMillis = System.currentTimeMillis();
            a(entity, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            this.o = false;
            this.a.c(System.currentTimeMillis() - currentTimeMillis);
            this.a.a(byteArray.length);
            int length = byteArray.length;
            p pVar = new p(a(httpResponse), i, str, byteArray);
            long b = b(httpResponse);
            Header contentType = httpResponse.getEntity().getContentType();
            if (contentType != null) {
                HashMap<String, String> a = a(contentType.getValue());
                str3 = a.get("Content-Type");
                str2 = a.get("charset");
            } else {
                str2 = null;
            }
            pVar.b(str3);
            pVar.a(str2);
            pVar.a(System.currentTimeMillis());
            pVar.b(b);
            try {
                byteArrayOutputStream.close();
                return pVar;
            } catch (IOException e2) {
                throw new RuntimeException("ArrayOutputStream close error!", e2.getCause());
            }
        } catch (Throwable th2) {
            th = th2;
            byteArrayOutputStream2 = byteArrayOutputStream;
            if (byteArrayOutputStream2 != null) {
                try {
                    byteArrayOutputStream2.close();
                } catch (IOException e3) {
                    throw new RuntimeException("ArrayOutputStream close error!", e3.getCause());
                }
            }
            throw th;
        }
    }

    private static HashMap<String, String> a(String str) {
        String[] split;
        HashMap<String, String> hashMap = new HashMap<>();
        for (String str2 : str.split(com.alipay.sdk.util.i.b)) {
            String[] split2 = str2.indexOf(61) == -1 ? new String[]{"Content-Type", str2} : str2.split("=");
            hashMap.put(split2[0], split2[1]);
        }
        return hashMap;
    }

    private void a(HttpEntity httpEntity, OutputStream outputStream) {
        InputStream a = b.a(httpEntity);
        httpEntity.getContentLength();
        try {
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int read = a.read(bArr);
                    if (read == -1 || this.c.h()) {
                        break;
                    }
                    outputStream.write(bArr, 0, read);
                    this.c.f();
                }
                outputStream.flush();
            } catch (Exception e2) {
                e2.getCause();
                throw new IOException("HttpWorker Request Error!" + e2.getLocalizedMessage());
            }
        } finally {
            r.a(a);
        }
    }

    private static long b(HttpResponse httpResponse) {
        Header firstHeader = httpResponse.getFirstHeader("Cache-Control");
        if (firstHeader != null) {
            String[] split = firstHeader.getValue().split("=");
            if (split.length >= 2) {
                try {
                    return a(split);
                } catch (NumberFormatException unused) {
                }
            }
        }
        Header firstHeader2 = httpResponse.getFirstHeader("Expires");
        if (firstHeader2 != null) {
            return b.b(firstHeader2.getValue()) - System.currentTimeMillis();
        }
        return 0L;
    }

    private URI b() {
        String a = this.c.a();
        String str = this.d;
        if (str != null) {
            a = str;
        }
        if (a != null) {
            return new URI(a);
        }
        throw new RuntimeException("url should not be null");
    }

    private HttpUriRequest c() {
        HttpUriRequest httpUriRequest = this.f;
        if (httpUriRequest != null) {
            return httpUriRequest;
        }
        if (this.j == null) {
            byte[] b = this.c.b();
            String b2 = this.c.b("gzip");
            if (b != null) {
                if (TextUtils.equals(b2, "true")) {
                    this.j = b.a(b);
                } else {
                    this.j = new ByteArrayEntity(b);
                }
                this.j.setContentType(this.c.c());
            }
        }
        AbstractHttpEntity abstractHttpEntity = this.j;
        if (abstractHttpEntity != null) {
            HttpPost httpPost = new HttpPost(b());
            httpPost.setEntity(abstractHttpEntity);
            this.f = httpPost;
        } else {
            this.f = new HttpGet(b());
        }
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f3 A[Catch: Exception -> 0x023b, NullPointerException -> 0x0258, IOException -> 0x0277, UnknownHostException -> 0x0297, HttpHostConnectException -> 0x02b9, NoHttpResponseException -> 0x02d8, SocketTimeoutException -> 0x02f9, ConnectTimeoutException -> 0x031a, ConnectionPoolTimeoutException -> 0x033a, SSLException -> 0x035a, SSLPeerUnverifiedException -> 0x037a, SSLHandshakeException -> 0x039a, URISyntaxException -> 0x03ba, HttpException -> 0x03c7, TryCatch #10 {ConnectionPoolTimeoutException -> 0x033a, HttpHostConnectException -> 0x02b9, NoHttpResponseException -> 0x02d8, blocks: (B:4:0x0006, B:18:0x0032, B:20:0x003a, B:22:0x0040, B:23:0x0044, B:25:0x004a, B:26:0x0058, B:28:0x00bc, B:30:0x00c2, B:32:0x00cc, B:35:0x00d5, B:37:0x00e1, B:41:0x00eb, B:45:0x010b, B:47:0x0113, B:48:0x0120, B:50:0x0146, B:51:0x014d, B:53:0x0153, B:54:0x0157, B:56:0x015d, B:58:0x0169, B:62:0x0198, B:63:0x01b4, B:71:0x01d1, B:72:0x01ea, B:73:0x01eb, B:75:0x01f3, B:77:0x01f9, B:81:0x0205, B:83:0x0209, B:84:0x020c, B:85:0x0219, B:87:0x0221, B:89:0x022b, B:44:0x00f3, B:91:0x022f, B:92:0x023a, B:7:0x0017, B:9:0x001b, B:11:0x001f, B:13:0x0025, B:16:0x002d), top: B:177:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0113 A[Catch: Exception -> 0x023b, NullPointerException -> 0x0258, IOException -> 0x0277, UnknownHostException -> 0x0297, HttpHostConnectException -> 0x02b9, NoHttpResponseException -> 0x02d8, SocketTimeoutException -> 0x02f9, ConnectTimeoutException -> 0x031a, ConnectionPoolTimeoutException -> 0x033a, SSLException -> 0x035a, SSLPeerUnverifiedException -> 0x037a, SSLHandshakeException -> 0x039a, URISyntaxException -> 0x03ba, HttpException -> 0x03c7, TryCatch #10 {ConnectionPoolTimeoutException -> 0x033a, HttpHostConnectException -> 0x02b9, NoHttpResponseException -> 0x02d8, blocks: (B:4:0x0006, B:18:0x0032, B:20:0x003a, B:22:0x0040, B:23:0x0044, B:25:0x004a, B:26:0x0058, B:28:0x00bc, B:30:0x00c2, B:32:0x00cc, B:35:0x00d5, B:37:0x00e1, B:41:0x00eb, B:45:0x010b, B:47:0x0113, B:48:0x0120, B:50:0x0146, B:51:0x014d, B:53:0x0153, B:54:0x0157, B:56:0x015d, B:58:0x0169, B:62:0x0198, B:63:0x01b4, B:71:0x01d1, B:72:0x01ea, B:73:0x01eb, B:75:0x01f3, B:77:0x01f9, B:81:0x0205, B:83:0x0209, B:84:0x020c, B:85:0x0219, B:87:0x0221, B:89:0x022b, B:44:0x00f3, B:91:0x022f, B:92:0x023a, B:7:0x0017, B:9:0x001b, B:11:0x001f, B:13:0x0025, B:16:0x002d), top: B:177:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0146 A[Catch: Exception -> 0x023b, NullPointerException -> 0x0258, IOException -> 0x0277, UnknownHostException -> 0x0297, HttpHostConnectException -> 0x02b9, NoHttpResponseException -> 0x02d8, SocketTimeoutException -> 0x02f9, ConnectTimeoutException -> 0x031a, ConnectionPoolTimeoutException -> 0x033a, SSLException -> 0x035a, SSLPeerUnverifiedException -> 0x037a, SSLHandshakeException -> 0x039a, URISyntaxException -> 0x03ba, HttpException -> 0x03c7, TryCatch #10 {ConnectionPoolTimeoutException -> 0x033a, HttpHostConnectException -> 0x02b9, NoHttpResponseException -> 0x02d8, blocks: (B:4:0x0006, B:18:0x0032, B:20:0x003a, B:22:0x0040, B:23:0x0044, B:25:0x004a, B:26:0x0058, B:28:0x00bc, B:30:0x00c2, B:32:0x00cc, B:35:0x00d5, B:37:0x00e1, B:41:0x00eb, B:45:0x010b, B:47:0x0113, B:48:0x0120, B:50:0x0146, B:51:0x014d, B:53:0x0153, B:54:0x0157, B:56:0x015d, B:58:0x0169, B:62:0x0198, B:63:0x01b4, B:71:0x01d1, B:72:0x01ea, B:73:0x01eb, B:75:0x01f3, B:77:0x01f9, B:81:0x0205, B:83:0x0209, B:84:0x020c, B:85:0x0219, B:87:0x0221, B:89:0x022b, B:44:0x00f3, B:91:0x022f, B:92:0x023a, B:7:0x0017, B:9:0x001b, B:11:0x001f, B:13:0x0025, B:16:0x002d), top: B:177:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0153 A[Catch: Exception -> 0x023b, NullPointerException -> 0x0258, IOException -> 0x0277, UnknownHostException -> 0x0297, HttpHostConnectException -> 0x02b9, NoHttpResponseException -> 0x02d8, SocketTimeoutException -> 0x02f9, ConnectTimeoutException -> 0x031a, ConnectionPoolTimeoutException -> 0x033a, SSLException -> 0x035a, SSLPeerUnverifiedException -> 0x037a, SSLHandshakeException -> 0x039a, URISyntaxException -> 0x03ba, HttpException -> 0x03c7, TryCatch #10 {ConnectionPoolTimeoutException -> 0x033a, HttpHostConnectException -> 0x02b9, NoHttpResponseException -> 0x02d8, blocks: (B:4:0x0006, B:18:0x0032, B:20:0x003a, B:22:0x0040, B:23:0x0044, B:25:0x004a, B:26:0x0058, B:28:0x00bc, B:30:0x00c2, B:32:0x00cc, B:35:0x00d5, B:37:0x00e1, B:41:0x00eb, B:45:0x010b, B:47:0x0113, B:48:0x0120, B:50:0x0146, B:51:0x014d, B:53:0x0153, B:54:0x0157, B:56:0x015d, B:58:0x0169, B:62:0x0198, B:63:0x01b4, B:71:0x01d1, B:72:0x01ea, B:73:0x01eb, B:75:0x01f3, B:77:0x01f9, B:81:0x0205, B:83:0x0209, B:84:0x020c, B:85:0x0219, B:87:0x0221, B:89:0x022b, B:44:0x00f3, B:91:0x022f, B:92:0x023a, B:7:0x0017, B:9:0x001b, B:11:0x001f, B:13:0x0025, B:16:0x002d), top: B:177:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01c8  */
    @Override // java.util.concurrent.Callable
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public u call() {
        boolean z;
        HttpHost httpHost;
        HttpHost httpHost2;
        List<Cookie> cookies;
        int statusCode;
        u a;
        while (true) {
            try {
                try {
                    NetworkInfo[] allNetworkInfo = ((ConnectivityManager) this.b.getSystemService("connectivity")).getAllNetworkInfo();
                    boolean z2 = true;
                    if (allNetworkInfo != null) {
                        for (NetworkInfo networkInfo : allNetworkInfo) {
                            if (networkInfo != null && networkInfo.isAvailable() && networkInfo.isConnectedOrConnecting()) {
                                z = true;
                                break;
                            }
                        }
                    }
                    z = false;
                    if (z) {
                        ArrayList<Header> d = this.c.d();
                        if (d != null && !d.isEmpty()) {
                            Iterator<Header> it = d.iterator();
                            while (it.hasNext()) {
                                c().addHeader(it.next());
                            }
                        }
                        b.a((HttpRequest) c());
                        b.b((HttpRequest) c());
                        c().addHeader("cookie", i().getCookie(this.c.a()));
                        this.g.setAttribute("http.cookie-store", this.h);
                        this.a.a().a(e);
                        long currentTimeMillis = System.currentTimeMillis();
                        f();
                        this.f.getURI().toString();
                        HttpParams params = this.a.a().getParams();
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.b.getSystemService("connectivity")).getActiveNetworkInfo();
                        HttpHost httpHost3 = null;
                        if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                            String defaultHost = Proxy.getDefaultHost();
                            int defaultPort = Proxy.getDefaultPort();
                            if (defaultHost != null) {
                                httpHost = new HttpHost(defaultHost, defaultPort);
                                if (httpHost != null || !TextUtils.equals(httpHost.getHostName(), "127.0.0.1") || httpHost.getPort() != 8087) {
                                    httpHost3 = httpHost;
                                }
                                params.setParameter("http.route.default-proxy", httpHost3);
                                httpHost2 = this.k;
                                if (httpHost2 != null) {
                                    URL h = h();
                                    HttpHost httpHost4 = new HttpHost(h.getHost(), g(), h.getProtocol());
                                    this.k = httpHost4;
                                    httpHost2 = httpHost4;
                                }
                                if (g() == 80) {
                                    httpHost2 = new HttpHost(h().getHost());
                                }
                                HttpResponse execute = this.a.a().execute(httpHost2, (HttpRequest) this.f, this.g);
                                this.a.b(System.currentTimeMillis() - currentTimeMillis);
                                cookies = this.h.getCookies();
                                if (this.c.e()) {
                                    i().removeAllCookie();
                                }
                                if (!cookies.isEmpty()) {
                                    for (Cookie cookie : cookies) {
                                        if (cookie.getDomain() != null) {
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(cookie.getName());
                                            sb.append("=");
                                            sb.append(cookie.getValue());
                                            sb.append("; domain=");
                                            sb.append(cookie.getDomain());
                                            sb.append(cookie.isSecure() ? "; Secure" : "");
                                            i().setCookie(this.c.a(), sb.toString());
                                            CookieSyncManager.getInstance().sync();
                                        }
                                    }
                                }
                                statusCode = execute.getStatusLine().getStatusCode();
                                String reasonPhrase = execute.getStatusLine().getReasonPhrase();
                                if (statusCode != 200) {
                                    if (statusCode != 304) {
                                        z2 = false;
                                    }
                                    if (!z2) {
                                        throw new HttpException(Integer.valueOf(execute.getStatusLine().getStatusCode()), execute.getStatusLine().getReasonPhrase());
                                    }
                                }
                                a = a(execute, statusCode, reasonPhrase);
                                if (((a != null || a.b() == null) ? -1L : a.b().length) == -1 && (a instanceof p)) {
                                    try {
                                        Long.parseLong(((p) a).a().getHead("Content-Length"));
                                    } catch (Exception unused) {
                                    }
                                }
                                if (this.c.a() != null && !TextUtils.isEmpty(f())) {
                                    f();
                                }
                                return a;
                            }
                        }
                        httpHost = null;
                        if (httpHost != null) {
                        }
                        httpHost3 = httpHost;
                        params.setParameter("http.route.default-proxy", httpHost3);
                        httpHost2 = this.k;
                        if (httpHost2 != null) {
                        }
                        if (g() == 80) {
                        }
                        HttpResponse execute2 = this.a.a().execute(httpHost2, (HttpRequest) this.f, this.g);
                        this.a.b(System.currentTimeMillis() - currentTimeMillis);
                        cookies = this.h.getCookies();
                        if (this.c.e()) {
                        }
                        if (!cookies.isEmpty()) {
                        }
                        statusCode = execute2.getStatusLine().getStatusCode();
                        String reasonPhrase2 = execute2.getStatusLine().getReasonPhrase();
                        if (statusCode != 200) {
                        }
                        a = a(execute2, statusCode, reasonPhrase2);
                        if (((a != null || a.b() == null) ? -1L : a.b().length) == -1) {
                            Long.parseLong(((p) a).a().getHead("Content-Length"));
                        }
                        if (this.c.a() != null) {
                            f();
                        }
                        return a;
                    }
                    throw new HttpException(1, "The network is not available");
                } catch (ConnectionPoolTimeoutException e2) {
                    e();
                    if (this.c.f() != null) {
                        e2.toString();
                    }
                    e2.toString();
                    throw new HttpException(3, String.valueOf(e2));
                } catch (HttpHostConnectException e3) {
                    e();
                    if (this.c.f() != null) {
                        e3.toString();
                    }
                    throw new HttpException(8, String.valueOf(e3));
                } catch (NoHttpResponseException e4) {
                    e();
                    if (this.c.f() != null) {
                        e4.toString();
                    }
                    e4.toString();
                    throw new HttpException(5, String.valueOf(e4));
                }
            } catch (HttpException e5) {
                e();
                if (this.c.f() != null) {
                    e5.getCode();
                    e5.getMsg();
                }
                e5.toString();
                throw e5;
            } catch (NullPointerException e6) {
                e();
                int i = this.m;
                if (i > 0) {
                    e6.toString();
                    throw new HttpException(0, String.valueOf(e6));
                }
                this.m = i + 1;
            } catch (SocketTimeoutException e7) {
                e();
                if (this.c.f() != null) {
                    e7.toString();
                }
                e7.toString();
                throw new HttpException(4, String.valueOf(e7));
            } catch (UnknownHostException e8) {
                e();
                if (this.c.f() != null) {
                    e8.toString();
                }
                e8.toString();
                throw new HttpException(9, String.valueOf(e8));
            } catch (SSLPeerUnverifiedException e9) {
                e();
                if (this.c.f() != null) {
                    e9.toString();
                }
                e9.toString();
                throw new HttpException(2, String.valueOf(e9));
            } catch (ConnectTimeoutException e10) {
                e();
                if (this.c.f() != null) {
                    e10.toString();
                }
                e10.toString();
                throw new HttpException(3, String.valueOf(e10));
            } catch (IOException e11) {
                e();
                if (this.c.f() != null) {
                    e11.toString();
                }
                e11.toString();
                throw new HttpException(6, String.valueOf(e11));
            } catch (URISyntaxException e12) {
                throw new RuntimeException("Url parser error!", e12.getCause());
            } catch (SSLHandshakeException e13) {
                e();
                if (this.c.f() != null) {
                    e13.toString();
                }
                e13.toString();
                throw new HttpException(2, String.valueOf(e13));
            } catch (SSLException e14) {
                e();
                if (this.c.f() != null) {
                    e14.toString();
                }
                e14.toString();
                throw new HttpException(6, String.valueOf(e14));
            } catch (Exception e15) {
                e();
                if (this.c.f() != null) {
                    e15.toString();
                }
                throw new HttpException(0, String.valueOf(e15));
            }
        }
    }

    private void e() {
        HttpUriRequest httpUriRequest = this.f;
        if (httpUriRequest != null) {
            httpUriRequest.abort();
        }
    }

    private String f() {
        if (TextUtils.isEmpty(this.q)) {
            String b = this.c.b("operationType");
            this.q = b;
            return b;
        }
        return this.q;
    }

    private int g() {
        URL h = h();
        return h.getPort() == -1 ? h.getDefaultPort() : h.getPort();
    }

    private URL h() {
        URL url = this.l;
        if (url != null) {
            return url;
        }
        URL url2 = new URL(this.c.a());
        this.l = url2;
        return url2;
    }

    private CookieManager i() {
        CookieManager cookieManager = this.i;
        if (cookieManager != null) {
            return cookieManager;
        }
        CookieManager cookieManager2 = CookieManager.getInstance();
        this.i = cookieManager2;
        return cookieManager2;
    }

    public final o a() {
        return this.c;
    }
}