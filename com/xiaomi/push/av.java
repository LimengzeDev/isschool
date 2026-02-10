package com.xiaomi.push;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.vivo.push.util.VivoPushException;
import com.xckj.base.Constant.ISKeyConstant;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;

public class av {
    private static final AtomicReference<a<aw>> a = new AtomicReference<>(a());

    /* renamed from: a  reason: collision with other field name */
    public static final Pattern f161a = Pattern.compile("([^\\s;]+)(.*)");
    public static final Pattern b = Pattern.compile("(.*?charset\\s*=[^a-zA-Z0-9]*)([-a-zA-Z0-9]+)(.*)", 2);
    public static final Pattern c = Pattern.compile("(\\<\\?xml\\s+.*?encoding\\s*=[^a-zA-Z0-9]*)([-a-zA-Z0-9]+)(.*)", 2);

    public static InputStream a(Context context, URL url, boolean z, String str, String str2) {
        return a(context, url, z, str, str2, null, null);
    }

    /* renamed from: a  reason: collision with other method in class */
    public static void m116a() {
        b();
    }

    public static void b() {
        a.set(a());
    }

    /* renamed from: a  reason: collision with other method in class */
    public static Object m112a(Context context) {
        if (context == null) {
            context = s.m603a();
        }
        ConnectivityManager.NetworkCallback networkCallback = null;
        if (context == null || j.m591a(context) || Build.VERSION.SDK_INT < 21) {
            return null;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkRequest build = new NetworkRequest.Builder().build();
            ConnectivityManager.NetworkCallback networkCallback2 = new ConnectivityManager.NetworkCallback() { // from class: com.xiaomi.push.av.1
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    super.onAvailable(network);
                    av.b();
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onLost(Network network) {
                    super.onLost(network);
                    av.b();
                }
            };
            try {
                ConnectivityManager.NetworkCallback networkCallback3 = networkCallback2;
                ConnectivityManager.NetworkCallback networkCallback4 = networkCallback3;
                connectivityManager.registerNetworkCallback(build, networkCallback3);
                return networkCallback2;
            } catch (Throwable th) {
                th = th;
                networkCallback = networkCallback2;
                com.xiaomi.channel.commonutils.logger.b.m14a("exception occurred in adding network callback :" + th);
                return networkCallback;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void a(Context context, Object obj) {
        if (Build.VERSION.SDK_INT < 21) {
            com.xiaomi.channel.commonutils.logger.b.b("less than LOLLIPOP(21) not support channel ");
        } else if (context == null || obj == null) {
        } else {
            try {
                if (obj instanceof ConnectivityManager.NetworkCallback) {
                    ((ConnectivityManager) context.getSystemService("connectivity")).unregisterNetworkCallback((ConnectivityManager.NetworkCallback) obj);
                }
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.m14a("exception occurred in removing network callback :" + th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class a<T> extends FutureTask<T> {
        private long a;

        public a(Callable<T> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask, java.util.concurrent.RunnableFuture, java.lang.Runnable
        public void run() {
            this.a = SystemClock.elapsedRealtime();
            super.run();
        }

        public boolean a() {
            return j.m591a(s.m603a()) || (isDone() && Math.abs(SystemClock.elapsedRealtime() - this.a) > 1800000);
        }
    }

    private static a<aw> a() {
        return new a<>(new Callable<aw>() { // from class: com.xiaomi.push.av.2
            @Override // java.util.concurrent.Callable
            /* renamed from: a */
            public aw call() {
                NetworkInfo activeNetworkInfo;
                Context m603a = s.m603a();
                if (m603a != null) {
                    try {
                        ConnectivityManager connectivityManager = (ConnectivityManager) m603a.getSystemService("connectivity");
                        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                            return null;
                        }
                        return new aw(activeNetworkInfo);
                    } catch (Exception unused) {
                        return null;
                    }
                }
                return null;
            }
        });
    }

    /* renamed from: a  reason: collision with other method in class */
    public static aw m110a() {
        AtomicReference<a<aw>> atomicReference = a;
        a<aw> aVar = atomicReference.get();
        if (aVar != null) {
            try {
                if (aVar.a()) {
                    aVar = a();
                    atomicReference.set(aVar);
                }
                if (!aVar.isDone()) {
                    aVar.run();
                }
                return aVar.get();
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static InputStream a(Context context, URL url, boolean z, String str, String str2, Map<String, String> map, c cVar) {
        if (context != null) {
            if (url == null) {
                throw new IllegalArgumentException(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
            }
            URL url2 = !z ? new URL(a(url.toString())) : url;
            try {
                HttpURLConnection.setFollowRedirects(true);
                HttpURLConnection m114a = m114a(context, url2);
                m114a.setConnectTimeout(VivoPushException.REASON_CODE_ACCESS);
                m114a.setReadTimeout(15000);
                if (!TextUtils.isEmpty(str)) {
                    m114a.setRequestProperty("User-Agent", str);
                }
                if (str2 != null) {
                    m114a.setRequestProperty("Cookie", str2);
                }
                if (map != null) {
                    for (String str3 : map.keySet()) {
                        m114a.setRequestProperty(str3, map.get(str3));
                    }
                }
                if (cVar != null && (url.getProtocol().equals("http") || url.getProtocol().equals("https"))) {
                    cVar.a = m114a.getResponseCode();
                    if (cVar.f162a == null) {
                        cVar.f162a = new HashMap();
                    }
                    int i = 0;
                    while (true) {
                        String headerFieldKey = m114a.getHeaderFieldKey(i);
                        String headerField = m114a.getHeaderField(i);
                        if (headerFieldKey == null && headerField == null) {
                            break;
                        }
                        if (!TextUtils.isEmpty(headerFieldKey) && !TextUtils.isEmpty(headerField)) {
                            cVar.f162a.put(headerFieldKey, headerField);
                        }
                        i++;
                    }
                }
                return new b(m114a.getInputStream());
            } catch (IOException e) {
                throw new IOException("IOException:" + e.getClass().getSimpleName());
            } catch (Throwable th) {
                throw new IOException(th.getMessage());
            }
        }
        throw new IllegalArgumentException(ISKeyConstant.KEY_HTTP_BLOCK_MESSAGE_CONTEXT);
    }

    public static String a(Context context, URL url) {
        return a(context, url, false, null, "UTF-8", null);
    }

    public static String a(Context context, URL url, boolean z, String str, String str2, String str3) {
        InputStream inputStream;
        try {
            inputStream = a(context, url, z, str, str3);
            try {
                StringBuilder sb = new StringBuilder(1024);
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, str2));
                char[] cArr = new char[4096];
                while (true) {
                    int read = bufferedReader.read(cArr);
                    if (-1 != read) {
                        sb.append(cArr, 0, read);
                    } else {
                        x.a((Closeable) inputStream);
                        return sb.toString();
                    }
                }
            } catch (Throwable th) {
                th = th;
                x.a((Closeable) inputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class c {
        public int a;

        /* renamed from: a  reason: collision with other field name */
        public Map<String, String> f162a;

        public String toString() {
            return String.format("resCode = %1$d, headers = %2$s", Integer.valueOf(this.a), this.f162a.toString());
        }
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        new String();
        return String.format("%s&key=%s", str, bb.a(String.format("%sbe988a6134bc8254465424e5a70ef037", str)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String a(String str, Map<String, String> map, File file, String str2) {
        if (!file.exists()) {
            return null;
        }
        String name = file.getName();
        try {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                httpURLConnection.setReadTimeout(15000);
                httpURLConnection.setConnectTimeout(VivoPushException.REASON_CODE_ACCESS);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
                httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data;boundary=*****");
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                httpURLConnection.setFixedLengthStreamingMode(name.length() + 77 + ((int) file.length()) + str2.length());
                DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                dataOutputStream.writeBytes("--*****\r\n");
                dataOutputStream.writeBytes("Content-Disposition: form-data; name=\"" + str2 + "\";filename=\"" + file.getName() + "\"\r\n");
                dataOutputStream.writeBytes("\r\n");
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = fileInputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        dataOutputStream.write(bArr, 0, read);
                        dataOutputStream.flush();
                    }
                    dataOutputStream.writeBytes("\r\n");
                    dataOutputStream.writeBytes("--");
                    dataOutputStream.writeBytes("*****");
                    dataOutputStream.writeBytes("--");
                    dataOutputStream.writeBytes("\r\n");
                    dataOutputStream.flush();
                    StringBuffer stringBuffer = new StringBuffer();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new b(httpURLConnection.getInputStream())));
                    while (true) {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                stringBuffer.append(readLine);
                            } else {
                                String stringBuffer2 = stringBuffer.toString();
                                x.a((Closeable) fileInputStream);
                                x.a(bufferedReader);
                                return stringBuffer2;
                            }
                        } catch (IOException e) {
                            e = e;
                            throw new IOException("IOException:" + e.getClass().getSimpleName());
                        } catch (Throwable th) {
                            th = th;
                            throw new IOException(th.getMessage());
                        }
                    }
                } catch (IOException e2) {
                    e = e2;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                x.a((Closeable) null);
                x.a((Closeable) file);
                throw th3;
            }
        } catch (IOException e3) {
            e = e3;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public static int a(Context context) {
        aw m110a = m110a();
        if (m110a == null) {
            return -1;
        }
        return m110a.a();
    }

    /* renamed from: a  reason: collision with other method in class */
    public static HttpURLConnection m114a(Context context, URL url) {
        return (HttpURLConnection) url.openConnection();
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static final class b extends FilterInputStream {
        private boolean a;

        public b(InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            int read;
            if (this.a || (read = super.read(bArr, i, i2)) == -1) {
                this.a = true;
                return -1;
            }
            return read;
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public static boolean m117a(Context context) {
        return a(context) >= 0;
    }

    public static boolean b(Context context) {
        boolean z;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null) {
            if (Build.VERSION.SDK_INT >= 23) {
                try {
                    NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                    if (networkCapabilities != null) {
                        z = networkCapabilities.hasCapability(16);
                    }
                } catch (Exception unused) {
                }
            } else {
                z = m117a(context);
            }
            return z && c(context);
        }
        z = false;
        if (z) {
            return false;
        }
    }

    public static boolean c(Context context) {
        aw m110a = m110a();
        return m110a != null && m110a.m121a();
    }

    public static boolean d(Context context) {
        aw m110a = m110a();
        return m110a != null && 1 == m110a.a();
    }

    public static boolean e(Context context) {
        aw m111a = m111a(context);
        return m111a != null && m111a.a() == 0 && 20 == m111a.b();
    }

    public static boolean f(Context context) {
        aw m111a = m111a(context);
        return m111a != null && m111a.a() == 0 && 13 == m111a.b();
    }

    public static boolean g(Context context) {
        aw m111a = m111a(context);
        if (m111a != null && m111a.a() == 0) {
            String m122b = m111a.m122b();
            if (!"TD-SCDMA".equalsIgnoreCase(m122b) && !"CDMA2000".equalsIgnoreCase(m122b) && !"WCDMA".equalsIgnoreCase(m122b)) {
                switch (m111a.b()) {
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        break;
                    case 4:
                    case 7:
                    case 11:
                    case 13:
                    default:
                        return false;
                }
            }
            return true;
        }
        return false;
    }

    public static boolean h(Context context) {
        aw m111a = m111a(context);
        if (m111a != null && m111a.a() == 0) {
            int b2 = m111a.b();
            return b2 == 1 || b2 == 2 || b2 == 4 || b2 == 7 || b2 == 11;
        }
        return false;
    }

    /* renamed from: a  reason: collision with other method in class */
    public static aw m111a(Context context) {
        return m110a();
    }

    /* renamed from: a  reason: collision with other method in class */
    public static String m113a(Context context) {
        if (d(context)) {
            return "wifi";
        }
        aw m110a = m110a();
        if (m110a == null) {
            return "";
        }
        return (m110a.m120a() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + m110a.m122b()).toLowerCase();
    }

    public static at a(Context context, String str, Map<String, String> map) {
        return a(context, str, "POST", (Map<String, String>) null, a(map));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static at a(Context context, String str, String str2, Map<String, String> map, String str3) {
        boolean z;
        BufferedReader bufferedReader;
        OutputStream outputStream;
        at atVar = new at();
        try {
            try {
                try {
                    HttpURLConnection m114a = m114a(context, m115a(str));
                    m114a.setConnectTimeout(VivoPushException.REASON_CODE_ACCESS);
                    m114a.setReadTimeout(15000);
                    String str4 = str2;
                    if (str2 == 0) {
                        str4 = "GET";
                    }
                    m114a.setRequestMethod(str4);
                    int i = 0;
                    if (map != null) {
                        z = "gzip".equalsIgnoreCase(map.get("Content-Encoding"));
                        for (String str5 : map.keySet()) {
                            m114a.setRequestProperty(str5, map.get(str5));
                        }
                    } else {
                        z = false;
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        m114a.setDoOutput(true);
                        byte[] bytes = str3.getBytes();
                        if (z) {
                            outputStream = new GZIPOutputStream(m114a.getOutputStream());
                        } else {
                            outputStream = m114a.getOutputStream();
                        }
                        try {
                            outputStream.write(bytes, 0, bytes.length);
                            outputStream.flush();
                            outputStream.close();
                        } catch (IOException e) {
                            e = e;
                            throw new IOException("err while request " + str + Constants.COLON_SEPARATOR + e.getClass().getSimpleName());
                        } catch (Throwable th) {
                            th = th;
                            throw new IOException(th.getMessage());
                        }
                    }
                    atVar.a = m114a.getResponseCode();
                    com.xiaomi.channel.commonutils.logger.b.m14a("Http POST Response Code: " + atVar.a);
                    while (true) {
                        String headerFieldKey = m114a.getHeaderFieldKey(i);
                        String headerField = m114a.getHeaderField(i);
                        if (headerFieldKey != null || headerField != null) {
                            atVar.f160a.put(headerFieldKey, headerField);
                            i = i + 1 + 1;
                        } else {
                            try {
                                break;
                            } catch (IOException unused) {
                                bufferedReader = new BufferedReader(new InputStreamReader(new b(m114a.getErrorStream())));
                            }
                        }
                    }
                    bufferedReader = new BufferedReader(new InputStreamReader(new b(m114a.getInputStream())));
                } catch (IOException e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                StringBuffer stringBuffer = new StringBuffer();
                String property = System.getProperty("line.separator");
                for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
                    stringBuffer.append(readLine);
                    stringBuffer.append(property);
                }
                atVar.f159a = stringBuffer.toString();
                bufferedReader.close();
                x.a((Closeable) null);
                x.a((Closeable) null);
                return atVar;
            } catch (IOException e3) {
                e = e3;
                throw new IOException("err while request " + str + Constants.COLON_SEPARATOR + e.getClass().getSimpleName());
            } catch (Throwable th3) {
                th = th3;
                throw new IOException(th.getMessage());
            }
        } catch (Throwable th4) {
            x.a((Closeable) null);
            x.a((Closeable) str2);
            throw th4;
        }
    }

    public static String a(Map<String, String> map) {
        if (map == null || map.size() <= 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                try {
                    stringBuffer.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
                    stringBuffer.append("=");
                    stringBuffer.append(URLEncoder.encode(entry.getValue(), "UTF-8"));
                    stringBuffer.append("&");
                } catch (UnsupportedEncodingException e) {
                    com.xiaomi.channel.commonutils.logger.b.m14a("Failed to convert from params map to string: " + e);
                    com.xiaomi.channel.commonutils.logger.b.m14a("map: " + map.toString());
                    return null;
                }
            }
        }
        if (stringBuffer.length() > 0) {
            stringBuffer = stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        }
        return stringBuffer.toString();
    }

    /* renamed from: a  reason: collision with other method in class */
    private static URL m115a(String str) {
        return new URL(str);
    }
}