package com.tencent.tbs.one.impl.d;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.tbs.one.impl.a.b;
import com.tencent.tbs.one.impl.a.d;
import com.tencent.tbs.one.impl.a.e;
import com.tencent.tbs.one.impl.a.g;
import com.tencent.tbs.one.impl.a.o;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

public final class a extends b<Integer> {
    String b;
    String c;
    Map<String, String> d;
    byte[] e;
    public InterfaceC0049a f;
    public boolean g;
    private Context h;
    private int i;
    private int j;

    /* renamed from: com.tencent.tbs.one.impl.d.a$a  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface InterfaceC0049a {
        void a(int i, Map<String, List<String>> map, InputStream inputStream);
    }

    public a(Context context, String str) {
        this(context, str, "GET");
    }

    private a(Context context, String str, String str2) {
        this(context, str, str2, (byte) 0);
    }

    private a(Context context, String str, String str2, byte b) {
        this(context, str, str2, null, null);
    }

    public a(Context context, String str, String str2, Map<String, String> map, byte[] bArr) {
        this.h = context;
        this.b = str;
        this.c = str2;
        this.d = map;
        this.e = bArr;
    }

    private HttpURLConnection a(String str) {
        String str2;
        int i;
        a(5);
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setDoInput(true);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setConnectTimeout(20000);
            httpURLConnection.setRequestProperty("Connection", "close");
            return httpURLConnection;
        } catch (MalformedURLException e) {
            e = e;
            str2 = "Failed to parse url " + str;
            i = 202;
            a(i, str2, e);
            return null;
        } catch (IOException e2) {
            e = e2;
            str2 = "Failed to open connection, url: " + str;
            i = 203;
            a(i, str2, e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ void a(a aVar, String str, String str2, Map map, byte[] bArr) {
        InputStream inflaterInputStream;
        InterfaceC0049a interfaceC0049a;
        InputStream inputStream = null;
        if (aVar.g && !e.f(aVar.h)) {
            aVar.a(201, "Network unavailable, current network is not wifi", null);
            return;
        }
        HttpURLConnection a = aVar.a(str);
        if (a != null) {
            if (aVar.c() && aVar.a(a, str, str2, map, bArr) && aVar.c()) {
                aVar.a(50);
                try {
                    int responseCode = a.getResponseCode();
                    Map<String, List<String>> headerFields = a.getHeaderFields();
                    if (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303) {
                        final String headerField = a.getHeaderField("Location");
                        int i = aVar.j + 1;
                        aVar.j = i;
                        if (i > 5) {
                            aVar.a(207, "Too many redirects, url: " + str + ", statusCode: " + responseCode + ", location: " + headerField, null);
                        } else {
                            g.a("Redirecting from %s to %s", str, headerField);
                            o.d(new Runnable() { // from class: com.tencent.tbs.one.impl.d.a.2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    a aVar2 = a.this;
                                    a.a(aVar2, headerField, aVar2.c, aVar2.d, aVar2.e);
                                }
                            });
                        }
                    } else {
                        if (responseCode < 400) {
                            try {
                                inputStream = a.getInputStream();
                                if (inputStream != null) {
                                    String contentEncoding = a.getContentEncoding();
                                    if (contentEncoding != null && contentEncoding.equalsIgnoreCase("gzip")) {
                                        inflaterInputStream = new GZIPInputStream(inputStream);
                                    } else if (contentEncoding != null && contentEncoding.equalsIgnoreCase("deflate")) {
                                        inflaterInputStream = new InflaterInputStream(inputStream, new Inflater(true));
                                    }
                                    interfaceC0049a = aVar.f;
                                    if (interfaceC0049a != null) {
                                        interfaceC0049a.a(responseCode, headerFields, inflaterInputStream);
                                    }
                                    d.a(inflaterInputStream);
                                    aVar.a((a) Integer.valueOf(responseCode));
                                } else {
                                    g.a("No response stream from %s, statusCode: %d", str, Integer.valueOf(responseCode));
                                }
                            } catch (IOException e) {
                                d.a((Closeable) null);
                                aVar.a(208, "Failed to read response data, url: " + str + ", statusCode: " + responseCode, e);
                            }
                        }
                        inflaterInputStream = inputStream;
                        interfaceC0049a = aVar.f;
                        if (interfaceC0049a != null) {
                        }
                        d.a(inflaterInputStream);
                        aVar.a((a) Integer.valueOf(responseCode));
                    }
                } catch (Exception e2) {
                    if (!aVar.b(str)) {
                        aVar.a(206, "Failed to read response code, url: " + str, e2);
                    }
                }
            }
            a.disconnect();
        }
    }

    private boolean a(HttpURLConnection httpURLConnection, String str, String str2, Map<String, String> map, byte[] bArr) {
        a(10);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        OutputStream outputStream = null;
        try {
            try {
                try {
                    httpURLConnection.setRequestMethod(str2);
                    if (str2.equals("POST") && bArr != null) {
                        outputStream = httpURLConnection.getOutputStream();
                        if (map != null) {
                            String str3 = map.get("Content-Encoding");
                            if (!TextUtils.isEmpty(str3) && str3.equals("gzip")) {
                                outputStream = new GZIPOutputStream(new BufferedOutputStream(outputStream, 204800));
                            }
                        }
                        outputStream.write(bArr);
                        outputStream.flush();
                    }
                    d.a(outputStream);
                    return true;
                } catch (ProtocolException e) {
                    a(204, "Failed to parse http method " + str2 + ", url: " + str, e);
                    d.a(outputStream);
                    return false;
                }
            } catch (Exception e2) {
                if (!b(str)) {
                    a(205, "Failed to send request, url: " + str, e2);
                }
                d.a(outputStream);
                return false;
            }
        } catch (Throwable th) {
            d.a(outputStream);
            throw th;
        }
    }

    private boolean b(final String str) {
        int i = this.i + 1;
        this.i = i;
        if (i > 3) {
            return false;
        }
        o.d(new Runnable() { // from class: com.tencent.tbs.one.impl.d.a.3
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                a.a(aVar, str, aVar.c, aVar.d, aVar.e);
            }
        });
        return true;
    }

    private boolean c() {
        if (this.a) {
            a(104, "Aborted", null);
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tencent.tbs.one.impl.a.b
    public final void a() {
        o.d(new Runnable() { // from class: com.tencent.tbs.one.impl.d.a.1
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                a.a(aVar, aVar.b, aVar.c, aVar.d, aVar.e);
            }
        });
    }
}