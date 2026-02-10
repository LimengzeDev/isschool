package cn.jiguang.net;

import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import cn.jiguang.cn.d;
import cn.jiguang.f.i;
import com.amap.api.services.core.AMapException;
import com.company.NetSDK.CFG_SPLITMODE;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.TrustManager;

public class HttpUtils {
    public static final String a = d.b(new byte[]{32, 0, 14, 41, 38, 38, 63, 1, 23, 43});

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static abstract class HttpListener {
        protected void a() {
        }

        protected void a(HttpResponse httpResponse) {
        }
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private static class a extends AsyncTask<HttpRequest, Void, HttpResponse> {
        private HttpListener a;
        private Context b;

        public a(Context context, HttpListener httpListener) {
            this.a = httpListener;
            this.b = context;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: a */
        public HttpResponse doInBackground(HttpRequest... httpRequestArr) {
            if (httpRequestArr == null || httpRequestArr.length == 0) {
                return null;
            }
            return HttpUtils.httpGet(this.b, httpRequestArr[0]);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: a */
        public void onPostExecute(HttpResponse httpResponse) {
            HttpListener httpListener = this.a;
            if (httpListener != null) {
                httpListener.a(httpResponse);
            }
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            HttpListener httpListener = this.a;
            if (httpListener != null) {
                httpListener.a();
            }
        }
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    private static class b extends AsyncTask<String, Void, HttpResponse> {
        private HttpListener a;
        private Context b;

        public b(HttpListener httpListener, Context context) {
            this.a = httpListener;
            this.b = context;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: a */
        public HttpResponse doInBackground(String... strArr) {
            if (strArr == null || strArr.length == 0) {
                return null;
            }
            return HttpUtils.httpGet(this.b, strArr[0]);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: a */
        public void onPostExecute(HttpResponse httpResponse) {
            HttpListener httpListener = this.a;
            if (httpListener != null) {
                httpListener.a(httpResponse);
            }
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            HttpListener httpListener = this.a;
            if (httpListener != null) {
                httpListener.a();
            }
        }
    }

    private static void a(HttpRequest httpRequest, HttpURLConnection httpURLConnection) {
        if (httpRequest == null || httpURLConnection == null) {
            return;
        }
        setURLConnection(httpRequest.getRequestProperties(), httpURLConnection);
        if (httpRequest.getConnectTimeout() >= 0) {
            httpURLConnection.setConnectTimeout(httpRequest.getConnectTimeout());
        }
        if (httpRequest.getReadTimeout() >= 0) {
            httpURLConnection.setReadTimeout(httpRequest.getReadTimeout());
        }
    }

    private static void a(HttpURLConnection httpURLConnection, HttpResponse httpResponse) {
        if (httpResponse == null || httpURLConnection == null) {
            return;
        }
        httpResponse.setResponseCode(httpURLConnection.getResponseCode());
        httpResponse.setStatusCode(httpURLConnection.getResponseCode());
        httpResponse.setResponseHeader("expires", httpURLConnection.getHeaderField("Expires"));
        httpResponse.setResponseHeader("cache-control", httpURLConnection.getHeaderField("Cache-Control"));
    }

    public static String appendParaToUrl(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        if (str.contains("?")) {
            sb.append(com.alipay.sdk.sys.a.b);
        } else {
            sb.append("?");
        }
        sb.append(str2);
        sb.append("=");
        sb.append(str3);
        return sb.toString();
    }

    public static HttpURLConnection getHttpURLConnectionWithProxy(Context context, String str) {
        return (HttpURLConnection) new URL(str).openConnection();
    }

    public static String getUrlWithParas(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        StringBuilder sb = new StringBuilder(str);
        String joinParas = joinParas(map);
        if (!TextUtils.isEmpty(joinParas)) {
            sb.append("?");
            sb.append(joinParas);
        }
        return sb.toString();
    }

    public static String getUrlWithValueEncodeParas(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        StringBuilder sb = new StringBuilder(str);
        String joinParasWithEncodedValue = joinParasWithEncodedValue(map);
        if (!TextUtils.isEmpty(joinParasWithEncodedValue)) {
            sb.append("?");
            sb.append(joinParasWithEncodedValue);
        }
        return sb.toString();
    }

    public static HttpResponse httpGet(Context context, HttpRequest httpRequest) {
        return httpResponse(context, httpRequest, false);
    }

    public static HttpResponse httpGet(Context context, String str) {
        return httpGet(context, new HttpRequest(str));
    }

    public static void httpGet(Context context, HttpRequest httpRequest, HttpListener httpListener) {
        new a(context, httpListener).execute(httpRequest);
    }

    public static void httpGet(Context context, String str, HttpListener httpListener) {
        new b(httpListener, context).execute(str);
    }

    public static String httpGetString(Context context, HttpRequest httpRequest) {
        HttpResponse httpGet = httpGet(context, httpRequest);
        if (httpGet == null) {
            return null;
        }
        return httpGet.getResponseBody();
    }

    public static String httpGetString(Context context, String str) {
        HttpResponse httpGet = httpGet(context, new HttpRequest(str));
        if (httpGet == null) {
            return null;
        }
        return httpGet.getResponseBody();
    }

    public static HttpResponse httpPost(Context context, HttpRequest httpRequest) {
        return httpResponse(context, httpRequest, true, false);
    }

    public static HttpResponse httpPost(Context context, String str) {
        return httpPost(context, new HttpRequest(str));
    }

    public static String httpPostString(Context context, String str) {
        HttpResponse httpPost = httpPost(context, new HttpRequest(str));
        if (httpPost == null) {
            return null;
        }
        return httpPost.getResponseBody();
    }

    public static String httpPostString(Context context, String str, Map<String, String> map) {
        HttpResponse httpPost = httpPost(context, new HttpRequest(str, map));
        if (httpPost == null) {
            return null;
        }
        return httpPost.getResponseBody();
    }

    public static HttpResponse httpResponse(Context context, HttpRequest httpRequest, boolean z) {
        return httpResponse(context, httpRequest, z, false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:13|14|15|(6:112|113|(2:115|(1:117))|118|(1:120)(1:123)|121)|(9:(3:(1:104)(1:111)|105|(14:107|108|109|20|21|22|24|25|(7:28|29|(3:48|49|(1:51))|(1:36)|(1:38)|39|40)|56|(3:32|34|36)|(0)|39|40))|24|25|(7:28|29|(0)|(0)|(0)|39|40)|56|(0)|(0)|39|40)|19|20|21|22) */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x025a, code lost:
        if (r5 != null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x025c, code lost:
        r5.disconnect();
        r13 = r13;
        r14 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00fc, code lost:
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00fd, code lost:
        cn.jiguang.bq.d.c("HttpUtils", "get input stream error:" + r6.getMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0115, code lost:
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x015e, code lost:
        if (r5 == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01c4, code lost:
        if (r5 != null) goto L42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0124 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0148 A[Catch: all -> 0x0162, IOException -> 0x0166, MalformedURLException -> 0x0169, TryCatch #13 {MalformedURLException -> 0x0169, IOException -> 0x0166, all -> 0x0162, blocks: (B:43:0x0116, B:57:0x0138, B:59:0x013e, B:61:0x0148, B:62:0x0152), top: B:138:0x0116 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01db A[Catch: all -> 0x0227, TryCatch #3 {all -> 0x0227, blocks: (B:94:0x01ce, B:96:0x01db, B:97:0x01e3, B:104:0x0200, B:98:0x01e7, B:100:0x01eb, B:101:0x01f4, B:103:0x01f8), top: B:124:0x01ce }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01e7 A[Catch: all -> 0x0227, TryCatch #3 {all -> 0x0227, blocks: (B:94:0x01ce, B:96:0x01db, B:97:0x01e3, B:104:0x0200, B:98:0x01e7, B:100:0x01eb, B:101:0x01f4, B:103:0x01f8), top: B:124:0x01ce }] */
    /* JADX WARN: Type inference failed for: r12v15, types: [cn.jiguang.cf.b] */
    /* JADX WARN: Type inference failed for: r13v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v23, types: [int] */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r14v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [cn.jiguang.net.HttpResponse] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static HttpResponse httpResponse(Context context, HttpRequest httpRequest, boolean z, boolean z2) {
        InputStream inputStream;
        OutputStream outputStream;
        HttpURLConnection httpURLConnection;
        InputStream inputStream2;
        InputStream inputStream3;
        OutputStream outputStream2;
        String str;
        OutputStream outputStream3;
        InputStream inputStream4;
        InputStream inputStream5;
        OutputStream outputStream4;
        URL url;
        HttpsURLConnection httpsURLConnection;
        HostnameVerifier defaultHostVerifier;
        OutputStream outputStream5;
        byte[] bArr;
        InputStream inputStream6 = null;
        inputStream6 = null;
        inputStream6 = null;
        inputStream6 = null;
        inputStream6 = null;
        inputStream6 = null;
        inputStream6 = null;
        inputStream6 = null;
        inputStream6 = null;
        inputStream6 = null;
        inputStream6 = null;
        inputStream6 = null;
        HttpURLConnection httpURLConnection2 = null;
        inputStream6 = null;
        if (httpRequest == null) {
            return null;
        }
        ?? httpResponse = new HttpResponse(httpRequest.getUrl());
        if (!cn.jiguang.cn.a.a()) {
            httpResponse.setResponseCode(3006);
            httpResponse.setResponseBody("user not auth!!!");
            return httpResponse;
        }
        String a2 = cn.jiguang.cf.b.a().a(context, httpRequest, (boolean) z);
        try {
            try {
                httpURLConnection = getHttpURLConnectionWithProxy(context, httpRequest.getUrl());
                try {
                    cn.jiguang.bq.d.a("HttpUtils", "host:" + url.getHost() + ",port:" + httpURLConnection.getURL().getPort());
                    a(httpRequest, httpURLConnection);
                    if (httpURLConnection instanceof HttpsURLConnection) {
                        try {
                            if (httpRequest.getSslTrustManager() != null) {
                                SSLContext sSLContext = SSLContext.getInstance("TLS");
                                sSLContext.init(null, new TrustManager[]{httpRequest.getSslTrustManager()}, new SecureRandom());
                                if (sSLContext != null) {
                                    ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sSLContext.getSocketFactory());
                                }
                            }
                            if (httpRequest.getHostnameVerifier() != null) {
                                httpsURLConnection = (HttpsURLConnection) httpURLConnection;
                                defaultHostVerifier = httpRequest.getHostnameVerifier();
                            } else {
                                httpsURLConnection = (HttpsURLConnection) httpURLConnection;
                                defaultHostVerifier = new DefaultHostVerifier(httpURLConnection.getURL().getHost());
                            }
                            httpsURLConnection.setHostnameVerifier(defaultHostVerifier);
                        } catch (Throwable th) {
                            cn.jiguang.bq.d.j("HttpUtils", "set ssl config error:" + th.getMessage());
                        }
                    }
                    try {
                        if (z != 0 || z2 != 0) {
                            httpURLConnection.setRequestMethod(z2 != 0 ? "PUT" : "POST");
                            httpURLConnection.setDoOutput(true);
                            httpURLConnection.setDoInput(true);
                            httpURLConnection.setUseCaches(httpRequest.isUseCaches());
                            byte[] paras = httpRequest.getParas();
                            if (paras != null) {
                                OutputStream outputStream6 = httpURLConnection.getOutputStream();
                                try {
                                    outputStream6.write(paras);
                                    outputStream5 = outputStream6;
                                    ?? responseCode = httpURLConnection.getResponseCode();
                                    httpResponse.setResponseCode(responseCode);
                                    inputStream2 = httpURLConnection.getInputStream();
                                    if (httpRequest.isHaveRspData() && inputStream2 != null) {
                                        try {
                                            bArr = readInputStream(inputStream2);
                                            if (bArr != null) {
                                                try {
                                                    if (httpRequest.isRspDatazip()) {
                                                        bArr = i.b(bArr);
                                                    }
                                                } catch (Throwable unused) {
                                                }
                                            }
                                        } catch (Throwable unused2) {
                                        }
                                        if (bArr == null && responseCode != 200 && httpRequest.isNeedErrorInput()) {
                                            inputStream6 = httpURLConnection.getErrorStream();
                                            bArr = readInputStream(inputStream6);
                                        }
                                        if (bArr != null) {
                                            responseCode = "UTF-8";
                                            httpResponse.setResponseBody(new String(bArr, "UTF-8"));
                                        }
                                        a(httpURLConnection, (HttpResponse) httpResponse);
                                        i.a((Closeable) inputStream2);
                                        i.a((Closeable) inputStream6);
                                        i.a(outputStream5);
                                        inputStream4 = responseCode;
                                        outputStream3 = outputStream5;
                                    }
                                    bArr = null;
                                    if (bArr == null) {
                                        inputStream6 = httpURLConnection.getErrorStream();
                                        bArr = readInputStream(inputStream6);
                                    }
                                    if (bArr != null) {
                                    }
                                    a(httpURLConnection, (HttpResponse) httpResponse);
                                    i.a((Closeable) inputStream2);
                                    i.a((Closeable) inputStream6);
                                    i.a(outputStream5);
                                    inputStream4 = responseCode;
                                    outputStream3 = outputStream5;
                                } catch (MalformedURLException e) {
                                    e = e;
                                    inputStream3 = null;
                                    outputStream2 = outputStream5;
                                    cn.jiguang.bq.d.i("HttpUtils", "http post  error:" + e.getMessage());
                                    httpResponse.setResponseCode(3004);
                                    httpResponse.setResponseBody("MalformedURLException");
                                    i.a((Closeable) inputStream6);
                                    i.a((Closeable) inputStream3);
                                    i.a(outputStream2);
                                    inputStream4 = inputStream3;
                                    outputStream3 = outputStream2;
                                    z = inputStream3;
                                    z2 = outputStream2;
                                } catch (IOException e2) {
                                    e = e2;
                                    inputStream5 = null;
                                    inputStream2 = null;
                                    outputStream4 = outputStream5;
                                    httpURLConnection2 = httpURLConnection;
                                    z = inputStream5;
                                    z2 = outputStream4;
                                    try {
                                        httpResponse.setResponseCode(2998);
                                        httpResponse.setResponseBody("网络错误");
                                        if (!(e instanceof SocketTimeoutException)) {
                                        }
                                        httpResponse.setResponseBody(str);
                                        cn.jiguang.bq.d.i("HttpUtils", "http post IOException error:" + e.getMessage());
                                        i.a((Closeable) inputStream2);
                                        i.a((Closeable) z);
                                        i.a((Closeable) z2);
                                        if (httpURLConnection2 != null) {
                                        }
                                        cn.jiguang.cf.b.a().a(context, a2, httpResponse);
                                        return httpResponse;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        httpURLConnection = httpURLConnection2;
                                        inputStream6 = inputStream2;
                                        i.a((Closeable) inputStream6);
                                        i.a((Closeable) z);
                                        i.a((Closeable) z2);
                                        if (httpURLConnection != null) {
                                            httpURLConnection.disconnect();
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    inputStream = null;
                                    outputStream = outputStream5;
                                    cn.jiguang.bq.d.i("HttpUtils", "http post Exception error:" + th);
                                    httpResponse.setResponseCode(3006);
                                    httpResponse.setResponseBody("UNKnow execption" + th.getMessage());
                                    i.a((Closeable) inputStream6);
                                    i.a((Closeable) inputStream);
                                    i.a(outputStream);
                                    inputStream4 = inputStream;
                                    outputStream3 = outputStream;
                                    z = inputStream;
                                    z2 = outputStream;
                                }
                            }
                        }
                        if (httpRequest.isHaveRspData()) {
                            bArr = readInputStream(inputStream2);
                            if (bArr != null) {
                            }
                            if (bArr == null) {
                            }
                            if (bArr != null) {
                            }
                            a(httpURLConnection, (HttpResponse) httpResponse);
                            i.a((Closeable) inputStream2);
                            i.a((Closeable) inputStream6);
                            i.a(outputStream5);
                            inputStream4 = responseCode;
                            outputStream3 = outputStream5;
                        }
                        bArr = null;
                        if (bArr == null) {
                        }
                        if (bArr != null) {
                        }
                        a(httpURLConnection, (HttpResponse) httpResponse);
                        i.a((Closeable) inputStream2);
                        i.a((Closeable) inputStream6);
                        i.a(outputStream5);
                        inputStream4 = responseCode;
                        outputStream3 = outputStream5;
                    } catch (MalformedURLException e3) {
                        e = e3;
                        inputStream3 = inputStream6;
                        inputStream6 = inputStream2;
                        outputStream2 = outputStream5;
                        cn.jiguang.bq.d.i("HttpUtils", "http post  error:" + e.getMessage());
                        httpResponse.setResponseCode(3004);
                        httpResponse.setResponseBody("MalformedURLException");
                        i.a((Closeable) inputStream6);
                        i.a((Closeable) inputStream3);
                        i.a(outputStream2);
                        inputStream4 = inputStream3;
                        outputStream3 = outputStream2;
                        z = inputStream3;
                        z2 = outputStream2;
                    } catch (IOException e4) {
                        e = e4;
                        inputStream5 = inputStream6;
                        outputStream4 = outputStream5;
                        httpURLConnection2 = httpURLConnection;
                        z = inputStream5;
                        z2 = outputStream4;
                        httpResponse.setResponseCode(2998);
                        httpResponse.setResponseBody("网络错误");
                        if (!(e instanceof SocketTimeoutException)) {
                            httpResponse.setResponseCode(3001);
                            str = "请求超时";
                        } else if (!(e instanceof UnknownHostException)) {
                            if (e instanceof SSLHandshakeException) {
                                httpResponse.setResponseCode(CFG_SPLITMODE.SPLITMODE_EOF);
                                str = "SSL失败";
                            }
                            cn.jiguang.bq.d.i("HttpUtils", "http post IOException error:" + e.getMessage());
                            i.a((Closeable) inputStream2);
                            i.a((Closeable) z);
                            i.a((Closeable) z2);
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                            cn.jiguang.cf.b.a().a(context, a2, httpResponse);
                            return httpResponse;
                        } else {
                            httpResponse.setResponseCode(AMapException.CODE_AMAP_OVER_DIRECTION_RANGE);
                            str = "域名无效";
                        }
                        httpResponse.setResponseBody(str);
                        cn.jiguang.bq.d.i("HttpUtils", "http post IOException error:" + e.getMessage());
                        i.a((Closeable) inputStream2);
                        i.a((Closeable) z);
                        i.a((Closeable) z2);
                        if (httpURLConnection2 != null) {
                        }
                        cn.jiguang.cf.b.a().a(context, a2, httpResponse);
                        return httpResponse;
                    } catch (Throwable th4) {
                        th = th4;
                        inputStream = inputStream6;
                        inputStream6 = inputStream2;
                        outputStream = outputStream5;
                        cn.jiguang.bq.d.i("HttpUtils", "http post Exception error:" + th);
                        httpResponse.setResponseCode(3006);
                        httpResponse.setResponseBody("UNKnow execption" + th.getMessage());
                        i.a((Closeable) inputStream6);
                        i.a((Closeable) inputStream);
                        i.a(outputStream);
                        inputStream4 = inputStream;
                        outputStream3 = outputStream;
                        z = inputStream;
                        z2 = outputStream;
                    }
                    outputStream5 = null;
                    ?? responseCode2 = httpURLConnection.getResponseCode();
                    httpResponse.setResponseCode(responseCode2);
                    inputStream2 = httpURLConnection.getInputStream();
                } catch (MalformedURLException e5) {
                    e = e5;
                    inputStream3 = null;
                    outputStream2 = null;
                } catch (IOException e6) {
                    e = e6;
                    inputStream5 = null;
                    outputStream4 = null;
                    inputStream2 = null;
                } catch (Throwable th5) {
                    th = th5;
                    inputStream = null;
                    outputStream = null;
                }
            } catch (Throwable th6) {
                th = th6;
                i.a((Closeable) inputStream6);
                i.a((Closeable) z);
                i.a((Closeable) z2);
                if (httpURLConnection != null) {
                }
                throw th;
            }
        } catch (MalformedURLException e7) {
            e = e7;
            inputStream3 = null;
            outputStream2 = null;
            httpURLConnection = null;
        } catch (IOException e8) {
            e = e8;
            z = null;
            z2 = null;
            inputStream2 = null;
        } catch (Throwable th7) {
            th = th7;
            inputStream = null;
            outputStream = null;
            httpURLConnection = null;
        }
    }

    public static String joinParas(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            sb.append(next.getKey());
            sb.append("=");
            sb.append(next.getValue());
            if (it.hasNext()) {
                sb.append(com.alipay.sdk.sys.a.b);
            }
        }
        return sb.toString();
    }

    public static String joinParasWithEncodedValue(Map<String, String> map) {
        StringBuilder sb = new StringBuilder("");
        if (map != null && map.size() > 0) {
            Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                try {
                    Map.Entry<String, String> next = it.next();
                    sb.append(next.getKey());
                    sb.append("=");
                    sb.append(URLEncoder.encode(next.getValue(), "UTF-8"));
                    if (it.hasNext()) {
                        sb.append(com.alipay.sdk.sys.a.b);
                    }
                } catch (Exception unused) {
                }
            }
        }
        return sb.toString();
    }

    public static long parseGmtTime(String str) {
        try {
            return cn.jiguang.f.b.a("EEE, d MMM yyyy HH:mm:ss z").parse(str).getTime();
        } catch (Exception unused) {
            return -1L;
        }
    }

    public static byte[] readInputStream(InputStream inputStream) {
        return i.b(inputStream);
    }

    public static void setURLConnection(Map<String, String> map, HttpURLConnection httpURLConnection) {
        if (map == null || map.size() == 0 || httpURLConnection == null) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!TextUtils.isEmpty(entry.getKey())) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
    }
}