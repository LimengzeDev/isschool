package com.amap.api.mapcore2d;

import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.amap.api.mapcore2d.er;
import com.amap.api.mapcore2d.et;
import com.amap.api.maps2d.AMapException;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.PushbackInputStream;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Vector;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;

/* compiled from: HttpUrlUtil.java */
public class eu {
    private int a;
    private int b;
    private boolean c;
    private SSLContext d;
    private Proxy e;
    private volatile boolean f;
    private long g;
    private long h;
    private String i;
    private a j;
    private er.a k;

    private void a() {
        try {
            this.i = UUID.randomUUID().toString().replaceAll("-", "").toLowerCase();
        } catch (Throwable th) {
            dl.a(th, "ht", "ic");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public eu(int i, int i2, Proxy proxy, boolean z) {
        this(i, i2, proxy, z, null);
    }

    eu(int i, int i2, Proxy proxy, boolean z, er.a aVar) {
        this.f = false;
        this.g = -1L;
        this.h = 0L;
        this.a = i;
        this.b = i2;
        this.e = proxy;
        this.c = cw.a().b(z);
        if (cw.c()) {
            this.c = false;
        }
        this.k = aVar;
        a();
        if (this.c) {
            try {
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, null, null);
                this.d = sSLContext;
            } catch (Throwable th) {
                dl.a(th, "ht", "ne");
            }
        }
        this.j = new a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j) {
        this.h = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(long j) {
        this.g = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, boolean z, String str2, Map<String, String> map, Map<String, String> map2, byte[] bArr, et.a aVar) {
        HttpURLConnection httpURLConnection;
        int read;
        if (aVar == null) {
            return;
        }
        InputStream inputStream = null;
        try {
            try {
                String a2 = a(map2);
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(str);
                if (a2 != null) {
                    stringBuffer.append("?");
                    stringBuffer.append(a2);
                }
                boolean z2 = true;
                boolean z3 = bArr != null && bArr.length > 0;
                httpURLConnection = a(stringBuffer.toString(), z, str2, map, z3);
                try {
                    httpURLConnection.setRequestProperty("RANGE", "bytes=" + this.h + "-");
                    if (z3) {
                        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                        dataOutputStream.write(bArr);
                        dataOutputStream.close();
                    }
                    httpURLConnection.connect();
                    int responseCode = httpURLConnection.getResponseCode();
                    boolean z4 = responseCode != 200;
                    if (responseCode == 206) {
                        z2 = false;
                    }
                    if (z4 & z2) {
                        aVar.a(new cp("网络异常原因：" + httpURLConnection.getResponseMessage() + " 网络异常状态码：" + responseCode));
                    }
                    InputStream inputStream2 = httpURLConnection.getInputStream();
                    byte[] bArr2 = new byte[1024];
                    while (!Thread.interrupted() && !this.f && (read = inputStream2.read(bArr2, 0, 1024)) > 0) {
                        long j = this.g;
                        if (j != -1 && this.h >= j) {
                            break;
                        }
                        if (read == 1024) {
                            aVar.a(bArr2, this.h);
                        } else {
                            byte[] bArr3 = new byte[read];
                            System.arraycopy(bArr2, 0, bArr3, 0, read);
                            aVar.a(bArr3, this.h);
                        }
                        this.h += read;
                    }
                    if (this.f) {
                        aVar.b();
                    } else {
                        aVar.c();
                    }
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException e) {
                            dl.a(e, "ht", "mdr");
                        } catch (Throwable th) {
                            dl.a(th, "ht", "mdr");
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        aVar.a(th);
                        if (0 != 0) {
                            try {
                                inputStream.close();
                            } catch (IOException e2) {
                                dl.a(e2, "ht", "mdr");
                            } catch (Throwable th3) {
                                dl.a(th3, "ht", "mdr");
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        return;
                    } catch (Throwable th4) {
                        if (0 != 0) {
                            try {
                                inputStream.close();
                            } catch (IOException e3) {
                                dl.a(e3, "ht", "mdr");
                            } catch (Throwable th5) {
                                dl.a(th5, "ht", "mdr");
                            }
                        }
                        if (httpURLConnection != null) {
                            try {
                                httpURLConnection.disconnect();
                            } catch (Throwable th6) {
                                dl.a(th6, "ht", "mdr");
                            }
                        }
                        throw th4;
                    }
                }
            } catch (Throwable th7) {
                dl.a(th7, "ht", "mdr");
                return;
            }
        } catch (Throwable th8) {
            th = th8;
            httpURLConnection = null;
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ey a(String str, boolean z, String str2, Map<String, String> map, Map<String, String> map2, boolean z2) throws cp {
        HttpURLConnection a2;
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                String a3 = a(map2);
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(str);
                if (a3 != null) {
                    stringBuffer.append("?");
                    stringBuffer.append(a3);
                }
                a2 = a(stringBuffer.toString(), z, str2, map, false);
            } catch (Throwable th) {
                if (0 != 0) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable th2) {
                        dl.a(th2, "ht", "mgr");
                    }
                }
                throw th;
            }
        } catch (cp e) {
            throw e;
        } catch (InterruptedIOException unused) {
        } catch (ConnectException unused2) {
        } catch (MalformedURLException unused3) {
        } catch (SocketException unused4) {
        } catch (SocketTimeoutException unused5) {
        } catch (UnknownHostException unused6) {
        } catch (IOException unused7) {
        } catch (Throwable th3) {
            th = th3;
        }
        try {
            ey a4 = a(a2, z2);
            if (a2 != null) {
                try {
                    a2.disconnect();
                } catch (Throwable th4) {
                    dl.a(th4, "ht", "mgr");
                }
            }
            return a4;
        } catch (cp e2) {
            throw e2;
        } catch (InterruptedIOException unused8) {
            throw new cp(AMapException.ERROR_UNKNOWN);
        } catch (ConnectException unused9) {
            throw new cp(AMapException.ERROR_CONNECTION);
        } catch (MalformedURLException unused10) {
            throw new cp("url异常 - MalformedURLException");
        } catch (SocketException unused11) {
            throw new cp(AMapException.ERROR_SOCKET);
        } catch (SocketTimeoutException unused12) {
            throw new cp("socket 连接超时 - SocketTimeoutException");
        } catch (UnknownHostException unused13) {
            throw new cp("未知主机 - UnKnowHostException");
        } catch (IOException unused14) {
            throw new cp("IO 操作异常 - IOException");
        } catch (Throwable th5) {
            th = th5;
            th.printStackTrace();
            throw new cp(AMapException.ERROR_UNKNOWN);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ey a(String str, boolean z, String str2, Map<String, String> map, byte[] bArr, boolean z2) throws cp {
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                HttpURLConnection a2 = a(str, z, str2, map, true);
                if (bArr != null && bArr.length > 0) {
                    DataOutputStream dataOutputStream = new DataOutputStream(a2.getOutputStream());
                    dataOutputStream.write(bArr);
                    dataOutputStream.close();
                }
                try {
                    ey a3 = a(a2, z2);
                    if (a2 != null) {
                        try {
                            a2.disconnect();
                        } catch (Throwable th) {
                            dl.a(th, "ht", "mPt");
                        }
                    }
                    return a3;
                } catch (cp e) {
                    e = e;
                    dl.a(e, "ht", "mPt");
                    throw e;
                } catch (SocketTimeoutException e2) {
                    e = e2;
                    e.printStackTrace();
                    throw new cp("socket 连接超时 - SocketTimeoutException");
                } catch (InterruptedIOException unused) {
                    throw new cp(AMapException.ERROR_UNKNOWN);
                } catch (ConnectException e3) {
                    e = e3;
                    e.printStackTrace();
                    throw new cp(AMapException.ERROR_CONNECTION);
                } catch (MalformedURLException e4) {
                    e = e4;
                    e.printStackTrace();
                    throw new cp("url异常 - MalformedURLException");
                } catch (SocketException e5) {
                    e = e5;
                    e.printStackTrace();
                    throw new cp(AMapException.ERROR_SOCKET);
                } catch (UnknownHostException e6) {
                    e = e6;
                    e.printStackTrace();
                    throw new cp("未知主机 - UnKnowHostException");
                } catch (IOException e7) {
                    e = e7;
                    e.printStackTrace();
                    throw new cp("IO 操作异常 - IOException");
                } catch (Throwable th2) {
                    th = th2;
                    dl.a(th, "ht", "mPt");
                    throw new cp(AMapException.ERROR_UNKNOWN);
                }
            } catch (Throwable th3) {
                if (0 != 0) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable th4) {
                        dl.a(th4, "ht", "mPt");
                    }
                }
                throw th3;
            }
        } catch (cp e8) {
            e = e8;
        } catch (InterruptedIOException unused2) {
        } catch (ConnectException e9) {
            e = e9;
        } catch (MalformedURLException e10) {
            e = e10;
        } catch (SocketException e11) {
            e = e11;
        } catch (SocketTimeoutException e12) {
            e = e12;
        } catch (UnknownHostException e13) {
            e = e13;
        } catch (IOException e14) {
            e = e14;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    private String a(int i, String str, Map<String, String> map) {
        String str2 = i != 1 ? "" : er.b;
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        Uri parse = Uri.parse(str);
        String host = parse.getHost();
        String uri = parse.buildUpon().encodedAuthority(str2).build().toString();
        if (map != null) {
            map.put("targetHost", host);
        }
        if (this.c) {
            this.j.b(str2);
        }
        return uri;
    }

    HttpURLConnection a(String str, boolean z, String str2, Map<String, String> map, boolean z2) throws IOException {
        HttpsURLConnection httpsURLConnection;
        cu.b();
        if (map == null) {
            map = new HashMap<>();
        }
        b a2 = this.j.a();
        if (z && !TextUtils.isEmpty(str2)) {
            a2 = this.j.a(str2);
        }
        String a3 = a(er.a, str, map);
        if (this.c) {
            a3 = cw.a(a3);
        }
        URL url = new URL(a3);
        er.a aVar = this.k;
        URLConnection a4 = aVar != null ? aVar.a(this.e, url) : null;
        if (a4 == null) {
            Proxy proxy = this.e;
            if (proxy != null) {
                a4 = url.openConnection(proxy);
            } else {
                a4 = url.openConnection();
            }
        }
        if (this.c) {
            HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) a4;
            httpsURLConnection2.setSSLSocketFactory(this.d.getSocketFactory());
            httpsURLConnection2.setHostnameVerifier(a2);
            httpsURLConnection = httpsURLConnection2;
        } else {
            httpsURLConnection = (HttpURLConnection) a4;
        }
        if (Build.VERSION.SDK != null && Build.VERSION.SDK_INT > 13) {
            httpsURLConnection.setRequestProperty("Connection", "close");
        }
        a(map, httpsURLConnection);
        if (z2) {
            httpsURLConnection.setRequestMethod("POST");
            httpsURLConnection.setUseCaches(false);
            httpsURLConnection.setDoInput(true);
            httpsURLConnection.setDoOutput(true);
        } else {
            httpsURLConnection.setRequestMethod("GET");
            httpsURLConnection.setDoInput(true);
        }
        return httpsURLConnection;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0112 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0126 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0130 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private ey a(HttpURLConnection httpURLConnection, boolean z) throws cp, IOException {
        InputStream inputStream;
        PushbackInputStream pushbackInputStream;
        PushbackInputStream pushbackInputStream2;
        InputStream inputStream2;
        PushbackInputStream pushbackInputStream3;
        PushbackInputStream pushbackInputStream4;
        PushbackInputStream pushbackInputStream5;
        PushbackInputStream pushbackInputStream6;
        PushbackInputStream pushbackInputStream7;
        List<String> list;
        String str = "";
        ByteArrayOutputStream byteArrayOutputStream = null;
        r3 = null;
        GZIPInputStream gZIPInputStream = null;
        byteArrayOutputStream = null;
        try {
            httpURLConnection.connect();
            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
            int responseCode = httpURLConnection.getResponseCode();
            if (headerFields != null && (list = headerFields.get("gsid")) != null && list.size() > 0) {
                str = list.get(0);
            }
            if (responseCode != 200) {
                cp cpVar = new cp("网络异常原因：" + httpURLConnection.getResponseMessage() + " 网络异常状态码：" + responseCode + "  " + str + " " + this.i, str);
                cpVar.a(responseCode);
                throw cpVar;
            }
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                inputStream2 = httpURLConnection.getInputStream();
                try {
                    pushbackInputStream7 = new PushbackInputStream(inputStream2, 2);
                } catch (IOException unused) {
                    pushbackInputStream3 = null;
                    pushbackInputStream5 = pushbackInputStream3;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    pushbackInputStream4 = pushbackInputStream5;
                    try {
                        throw new cp("IO 操作异常 - IOException", str);
                    } catch (Throwable th) {
                        PushbackInputStream pushbackInputStream8 = pushbackInputStream3;
                        inputStream = inputStream2;
                        th = th;
                        pushbackInputStream = pushbackInputStream8;
                        pushbackInputStream2 = pushbackInputStream4;
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable th2) {
                                dl.a(th2, "ht", "par");
                            }
                        }
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th3) {
                                dl.a(th3, "ht", "par");
                            }
                        }
                        if (pushbackInputStream2 != null) {
                            try {
                                pushbackInputStream2.close();
                            } catch (Throwable th4) {
                                dl.a(th4, "ht", "par");
                            }
                        }
                        if (pushbackInputStream != null) {
                            try {
                                pushbackInputStream.close();
                            } catch (Throwable th5) {
                                dl.a(th5, "ht", "par");
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    pushbackInputStream = null;
                    pushbackInputStream6 = null;
                }
                try {
                    byte[] bArr = new byte[2];
                    pushbackInputStream7.read(bArr);
                    pushbackInputStream7.unread(bArr);
                    gZIPInputStream = (bArr[0] == 31 && bArr[1] == -117 && !z) ? new GZIPInputStream(pushbackInputStream7) : pushbackInputStream7;
                    byte[] bArr2 = new byte[1024];
                    while (true) {
                        int read = gZIPInputStream.read(bArr2);
                        if (read == -1) {
                            break;
                        }
                        byteArrayOutputStream2.write(bArr2, 0, read);
                    }
                    Cdo.c();
                    ey eyVar = new ey();
                    eyVar.a = byteArrayOutputStream2.toByteArray();
                    eyVar.b = headerFields;
                    eyVar.c = this.i;
                    eyVar.d = str;
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Throwable th7) {
                        dl.a(th7, "ht", "par");
                    }
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (Throwable th8) {
                            dl.a(th8, "ht", "par");
                        }
                    }
                    try {
                        pushbackInputStream7.close();
                    } catch (Throwable th9) {
                        dl.a(th9, "ht", "par");
                    }
                    try {
                        gZIPInputStream.close();
                    } catch (Throwable th10) {
                        dl.a(th10, "ht", "par");
                    }
                    return eyVar;
                } catch (IOException unused2) {
                    pushbackInputStream3 = gZIPInputStream;
                    pushbackInputStream5 = pushbackInputStream7;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    pushbackInputStream4 = pushbackInputStream5;
                    throw new cp("IO 操作异常 - IOException", str);
                } catch (Throwable th11) {
                    th = th11;
                    pushbackInputStream = gZIPInputStream;
                    pushbackInputStream6 = pushbackInputStream7;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    Throwable th12 = th;
                    inputStream = inputStream2;
                    th = th12;
                    pushbackInputStream2 = pushbackInputStream6;
                    if (byteArrayOutputStream != null) {
                    }
                    if (inputStream != null) {
                    }
                    if (pushbackInputStream2 != null) {
                    }
                    if (pushbackInputStream != null) {
                    }
                    throw th;
                }
            } catch (IOException unused3) {
                inputStream2 = null;
                pushbackInputStream3 = null;
            } catch (Throwable th13) {
                th = th13;
                inputStream = null;
                pushbackInputStream = null;
                pushbackInputStream2 = null;
                byteArrayOutputStream = byteArrayOutputStream2;
            }
        } catch (IOException unused4) {
            inputStream2 = null;
            pushbackInputStream3 = null;
            pushbackInputStream4 = null;
        } catch (Throwable th14) {
            th = th14;
            inputStream = null;
            pushbackInputStream = null;
            pushbackInputStream2 = null;
        }
    }

    private void a(Map<String, String> map, HttpURLConnection httpURLConnection) {
        if (map != null) {
            for (String str : map.keySet()) {
                httpURLConnection.addRequestProperty(str, map.get(str));
            }
        }
        try {
            httpURLConnection.addRequestProperty("csid", this.i);
        } catch (Throwable th) {
            dl.a(th, "ht", "adh");
        }
        httpURLConnection.setConnectTimeout(this.a);
        httpURLConnection.setReadTimeout(this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HttpUrlUtil.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class b implements HostnameVerifier {
        private String a;
        private String b;

        private b() {
        }

        public void a(String str) {
            this.a = str;
        }

        public void b(String str) {
            this.b = str;
        }

        public String a() {
            return this.b;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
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
    public static class a {
        private Vector<b> a;
        private volatile b b;

        private a() {
            this.a = new Vector<>();
            this.b = new b();
        }

        public b a() {
            return this.b;
        }

        public b a(String str) {
            if (TextUtils.isEmpty(str)) {
                return this.b;
            }
            for (int i = 0; i < this.a.size(); i++) {
                b bVar = this.a.get(i);
                if (bVar != null && bVar.a().equals(str)) {
                    return bVar;
                }
            }
            b bVar2 = new b();
            bVar2.b(str);
            this.a.add(bVar2);
            return bVar2;
        }

        public void b(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.b.a(str);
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
}