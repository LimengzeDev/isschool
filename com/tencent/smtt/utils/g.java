package com.tencent.smtt.utils;

import android.os.Build;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

public class g {

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface a {
        void a(int i);
    }

    public static String a(String str, Map<String, String> map, byte[] bArr, a aVar, boolean z) {
        HttpURLConnection a2;
        if (bArr == null || (a2 = a(str, map)) == null) {
            return null;
        }
        if (z) {
            a(a2, bArr);
        } else {
            b(a2, bArr);
        }
        return a(a2, aVar, false);
    }

    public static String a(String str, byte[] bArr, a aVar, boolean z) {
        String str2;
        String str3;
        try {
            str3 = str + (z ? i.a().c() : h.a().b());
            try {
                bArr = z ? i.a().a(bArr) : h.a().a(bArr);
            } catch (Exception e) {
                e.printStackTrace();
                TbsLog.e("HttpUtils", "rsaKey exception #2: " + e);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            str2 = "rsaKey exception #1: " + e2;
        }
        if (bArr == null) {
            str2 = "postData is null";
            TbsLog.e("HttpUtils", str2);
            return null;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", "application/x-www-form-urlencoded");
        hashMap.put("Content-Length", String.valueOf(bArr.length));
        HttpURLConnection a2 = a(str3, hashMap);
        if (a2 != null) {
            b(a2, bArr);
            return a(a2, aVar, z);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004d A[Catch: all -> 0x0075, LOOP:0: B:22:0x0046->B:24:0x004d, LOOP_END, TryCatch #1 {all -> 0x0075, blocks: (B:21:0x0044, B:22:0x0046, B:24:0x004d, B:26:0x0054, B:28:0x0063), top: B:46:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0054 A[Catch: all -> 0x0075, TryCatch #1 {all -> 0x0075, blocks: (B:21:0x0044, B:22:0x0046, B:24:0x004d, B:26:0x0054, B:28:0x0063), top: B:46:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0063 A[Catch: all -> 0x0075, TRY_LEAVE, TryCatch #1 {all -> 0x0075, blocks: (B:21:0x0044, B:22:0x0046, B:24:0x004d, B:26:0x0054, B:28:0x0063), top: B:46:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0052 A[EDGE_INSN: B:50:0x0052->B:25:0x0052 ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String a(HttpURLConnection httpURLConnection, a aVar, boolean z) {
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2;
        String str;
        InputStream inflaterInputStream;
        byte[] bArr;
        int read;
        InputStream inputStream = null;
        try {
            int responseCode = httpURLConnection.getResponseCode();
            if (aVar != null) {
                aVar.a(responseCode);
            }
            if (responseCode == 200) {
                InputStream inputStream2 = httpURLConnection.getInputStream();
                String contentEncoding = httpURLConnection.getContentEncoding();
                try {
                    try {
                        if (contentEncoding == null || !contentEncoding.equalsIgnoreCase("gzip")) {
                            if (contentEncoding != null && contentEncoding.equalsIgnoreCase("deflate")) {
                                inflaterInputStream = new InflaterInputStream(inputStream2, new Inflater(true));
                            }
                            byteArrayOutputStream2 = new ByteArrayOutputStream();
                            bArr = new byte[128];
                            while (true) {
                                read = inputStream2.read(bArr);
                                if (read != -1) {
                                    break;
                                }
                                byteArrayOutputStream2.write(bArr, 0, read);
                            }
                            inputStream = inputStream2;
                            str = !z ? new String(byteArrayOutputStream2.toByteArray(), "utf-8") : new String(h.a().c(byteArrayOutputStream2.toByteArray()));
                        } else {
                            inflaterInputStream = new GZIPInputStream(inputStream2);
                        }
                        bArr = new byte[128];
                        while (true) {
                            read = inputStream2.read(bArr);
                            if (read != -1) {
                            }
                            byteArrayOutputStream2.write(bArr, 0, read);
                        }
                        inputStream = inputStream2;
                        str = !z ? new String(byteArrayOutputStream2.toByteArray(), "utf-8") : new String(h.a().c(byteArrayOutputStream2.toByteArray()));
                    } catch (Throwable th) {
                        inputStream = inputStream2;
                        byteArrayOutputStream = byteArrayOutputStream2;
                        th = th;
                        try {
                            th.printStackTrace();
                            TbsLog.e("HttpUtil", "httpPost exception: " + th);
                            return "[HttpError] " + th.getMessage();
                        } finally {
                            a(inputStream);
                            a(byteArrayOutputStream);
                        }
                    }
                    byteArrayOutputStream2 = new ByteArrayOutputStream();
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = inputStream2;
                    byteArrayOutputStream = null;
                }
                inputStream2 = inflaterInputStream;
            } else {
                byteArrayOutputStream2 = null;
                str = null;
            }
            a(inputStream);
            a(byteArrayOutputStream2);
            return str;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
        }
    }

    private static HttpURLConnection a(String str, Map<String, String> map) {
        HttpURLConnection httpURLConnection;
        String str2;
        String str3;
        HttpURLConnection httpURLConnection2 = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        } catch (Exception e) {
            e = e;
        }
        try {
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setConnectTimeout(20000);
            if (Build.VERSION.SDK_INT > 13) {
                str2 = "Connection";
                str3 = "close";
            } else {
                str2 = "http.keepAlive";
                str3 = "false";
            }
            httpURLConnection.setRequestProperty(str2, str3);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
            return httpURLConnection;
        } catch (Exception e2) {
            e = e2;
            httpURLConnection2 = httpURLConnection;
            TbsLog.e("HttpUtil", "initHttpPostURLConnection exception: " + e);
            return httpURLConnection2;
        }
    }

    private static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    private static void a(HttpURLConnection httpURLConnection, byte[] bArr) {
        GZIPOutputStream gZIPOutputStream;
        try {
            gZIPOutputStream = new GZIPOutputStream(new BufferedOutputStream(httpURLConnection.getOutputStream(), 204800));
            try {
                try {
                    gZIPOutputStream.write(bArr);
                    gZIPOutputStream.flush();
                } catch (Exception e) {
                    e = e;
                    e.printStackTrace();
                    a(null);
                    a(gZIPOutputStream);
                }
            } catch (Throwable th) {
                th = th;
                a(null);
                a(gZIPOutputStream);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            gZIPOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            gZIPOutputStream = null;
            a(null);
            a(gZIPOutputStream);
            throw th;
        }
        a(null);
        a(gZIPOutputStream);
    }

    private static void b(HttpURLConnection httpURLConnection, byte[] bArr) {
        OutputStream outputStream = null;
        try {
            try {
                outputStream = httpURLConnection.getOutputStream();
                outputStream.write(bArr);
                outputStream.flush();
            } catch (Exception e) {
                TbsLog.e("HttpUtil", "writePostData exception: " + e);
            }
        } finally {
            a(outputStream);
        }
    }
}