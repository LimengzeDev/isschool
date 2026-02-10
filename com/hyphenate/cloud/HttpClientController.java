package com.hyphenate.cloud;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.google.android.exoplayer2.C;
import com.google.common.net.HttpHeaders;
import com.hyphenate.chat.EMClient;
import com.hyphenate.util.EMFileHelper;
import com.hyphenate.util.EMLog;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: Access modifiers changed from: package-private */
public class HttpClientController {
    private static final String a = "HttpClientController";
    private static final String[] f = {"GET", "POST", "HEAD", "OPTIONS", "PUT", "DELETE", "TRACE"};
    private static int g = 60000;
    private static int h = 60000;
    private static final String i = UUID.randomUUID().toString();
    private static final String j = "--";
    private static final String k = "\r\n";
    private static final String l = "Android";
    private final Context b;
    private URL c;
    private HttpURLConnection d;
    private boolean e;

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class HttpParams {
        public boolean canRetry;
        public boolean isCheckSSL;
        public boolean isDefaultRetry;
        public boolean isDownloadFile;
        public boolean isNotUseToken;
        public boolean isTokenExceeded;
        public boolean isUploadFile;
        public int mConnectTimeout;
        public final Context mContext;
        public String mDownloadPath;
        public String mFileKey;
        public String mFilename;
        public String mLocalFileUri;
        public String mParamsString;
        public int mReadTimeout;
        public String mRequestMethod;
        public int mRetryTimes;
        public String mUrl;
        public int mPort = -1;
        public int fpaPort = 0;
        public boolean followRedirect = true;
        public Map<String, String> mHeaders = new HashMap();
        public Map<String, String> mParams = new HashMap();

        public HttpParams(Context context) {
            this.mContext = context;
        }

        public void addFile(HttpClientController httpClientController, OutputStream outputStream, HttpCallback httpCallback) throws IOException {
            if (this.isUploadFile) {
                httpClientController.a(this.mFileKey, EMFileHelper.getInstance().formatInUri(this.mLocalFileUri), this.mFilename, outputStream, httpCallback);
            }
        }

        public void apply(HttpClientController httpClientController) throws IOException {
            int i = this.fpaPort;
            if (i > 0) {
                httpClientController.a(this.mUrl, this.mPort, i);
            } else {
                int i2 = this.mPort;
                if (i2 != -1) {
                    httpClientController.a(this.mUrl, i2);
                } else {
                    httpClientController.a(this.mUrl);
                }
            }
            httpClientController.b(this.mRequestMethod);
            if ("GET".equalsIgnoreCase(this.mRequestMethod)) {
                httpClientController.e();
            } else if ("DELETE".equalsIgnoreCase(this.mRequestMethod)) {
                httpClientController.g();
            } else {
                httpClientController.f();
            }
            httpClientController.a(this.mConnectTimeout);
            httpClientController.b(this.mReadTimeout);
            httpClientController.b();
            if (!this.isNotUseToken) {
                httpClientController.a();
            }
            httpClientController.a(this.followRedirect);
            if (this.isUploadFile) {
                httpClientController.c();
                httpClientController.d();
            }
            if (this.isDownloadFile) {
                if (TextUtils.isEmpty(this.mDownloadPath)) {
                    throw new FileNotFoundException("file download path is empty");
                }
                checkDownloadProperty();
            }
            httpClientController.c(this.mUrl);
            checkToken();
            httpClientController.a(this.mHeaders);
        }

        public void checkDownloadProperty() {
            if (this.isDownloadFile) {
                Map<String, String> map = this.mHeaders;
                map.put(HttpHeaders.AUTHORIZATION, "Bearer " + EMClient.getInstance().getOptions().getAccessToken());
                this.mHeaders.put(HttpHeaders.ACCEPT, "application/octet-stream");
            }
        }

        public void checkToken() {
            if (this.mHeaders.keySet().contains(HttpHeaders.AUTHORIZATION) && TextUtils.isEmpty(this.mHeaders.get(HttpHeaders.AUTHORIZATION))) {
                Map<String, String> map = this.mHeaders;
                map.put(HttpHeaders.AUTHORIZATION, "Bearer " + EMClient.getInstance().getOptions().getAccessToken());
            }
        }

        public HttpResponse getExceptionResponse(HttpClientController httpClientController, IOException iOException) throws IOException {
            if (httpClientController != null) {
                return httpClientController.a(iOException);
            }
            return null;
        }

        public String getRedirectionUrl(HttpClientController httpClientController) {
            return httpClientController.l();
        }

        public HttpResponse getResponse(HttpClientController httpClientController) throws IOException {
            return this.isDownloadFile ? httpClientController.k() : httpClientController.j();
        }
    }

    public HttpClientController(Context context) {
        this.b = context;
    }

    private String a(InputStream inputStream) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, C.UTF8_NAME));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    return sb.toString();
                }
                sb.append(readLine + "\n");
            }
        } catch (Exception unused) {
            return null;
        }
    }

    private String a(String str, String str2, String str3, long j2) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(k);
        stringBuffer.append(j);
        stringBuffer.append(i);
        stringBuffer.append(k);
        stringBuffer.append("Content-Disposition: form-data; name=\"" + str + "\"; filename=\"" + str2 + "\"");
        stringBuffer.append(k);
        StringBuilder sb = new StringBuilder();
        sb.append("Content-Type: ");
        sb.append(str3);
        stringBuffer.append(sb.toString());
        stringBuffer.append(k);
        stringBuffer.append("Content-Length: " + j2);
        stringBuffer.append(k);
        stringBuffer.append(k);
        return stringBuffer.toString();
    }

    private void a(boolean z, HttpResponse httpResponse) {
        if (this.d == null || httpResponse == null || z) {
            return;
        }
        String str = a;
        EMLog.d(str, "response code: " + httpResponse.code);
        if (httpResponse.code != 200) {
            EMLog.d(str, "error message: " + httpResponse.content);
        }
    }

    private String b(Map<String, String> map) {
        if (map == null || map.size() <= 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (String str : map.keySet()) {
            stringBuffer.append(j);
            stringBuffer.append(i);
            stringBuffer.append(k);
            stringBuffer.append("Content-Disposition: form-data; name=\"" + str + "\"");
            stringBuffer.append(k);
            stringBuffer.append("Content-Type: text/plain");
            stringBuffer.append(k);
            stringBuffer.append("Content-Length: " + map.get(str).length());
            stringBuffer.append(k);
            stringBuffer.append(k);
            stringBuffer.append(map.get(str));
            stringBuffer.append(k);
        }
        return stringBuffer.toString();
    }

    private void b(boolean z) throws IllegalStateException {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        HttpClientConfig.checkAndProcessSSL(str, this.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String l() {
        return this.d.getHeaderField(HttpHeaders.LOCATION);
    }

    private String m() {
        return "\r\n--" + i + j + k;
    }

    public HttpResponse a(Exception exc) throws IOException {
        HttpResponse httpResponse = new HttpResponse();
        HttpURLConnection httpURLConnection = this.d;
        if (httpURLConnection != null) {
            httpResponse.code = httpURLConnection.getResponseCode();
            httpResponse.contentLength = this.d.getContentLength();
            httpResponse.errorStream = this.d.getErrorStream();
            this.d.disconnect();
        }
        httpResponse.exception = exc;
        return httpResponse;
    }

    public void a() {
        HttpURLConnection httpURLConnection = this.d;
        httpURLConnection.setRequestProperty(HttpHeaders.AUTHORIZATION, "Bearer " + EMClient.getInstance().getOptions().getAccessToken());
    }

    public void a(int i2) {
        if (i2 <= 0) {
            i2 = g;
        }
        this.d.setConnectTimeout(i2);
    }

    public void a(Uri uri, OutputStream outputStream, HttpCallback httpCallback) throws IOException {
        a("file", uri, null, outputStream, httpCallback);
    }

    public void a(String str) throws IOException {
        a(str, -1);
    }

    public void a(String str, int i2) throws IOException {
        a(str, i2, 0);
    }

    public void a(String str, int i2, int i3) throws IOException {
        URLConnection openConnection;
        String str2 = a;
        EMLog.d(str2, "setURL()-> fpaPort=" + i3);
        URL url = new URL(HttpClientConfig.processUrl(HttpClientConfig.getFileRemoteUrl(str)));
        String protocol = url.getProtocol();
        int port = url.getPort();
        if (port != -1) {
            i2 = port;
        }
        if (i3 > 0) {
            URL url2 = new URL(protocol, url.getHost(), url.getFile());
            this.c = url2;
            openConnection = url2.openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress("127.0.0.1", i3)));
        } else {
            URL url3 = new URL(protocol, url.getHost(), i2, url.getFile());
            this.c = url3;
            openConnection = url3.openConnection();
        }
        this.d = (HttpURLConnection) openConnection;
    }

    public void a(String str, Uri uri, String str2, OutputStream outputStream, HttpCallback httpCallback) throws IOException {
        if (TextUtils.isEmpty(str)) {
            str = "file";
        }
        String str3 = str;
        if (!EMFileHelper.getInstance().isFileExist(uri)) {
            throw new FileNotFoundException("file not exist");
        }
        String filename = EMFileHelper.getInstance().getFilename(uri);
        String fileMimeType = EMFileHelper.getInstance().getFileMimeType(uri);
        long fileLength = EMFileHelper.getInstance().getFileLength(uri);
        String str4 = !TextUtils.isEmpty(str2) ? str2 : filename;
        String filePath = EMFileHelper.getInstance().getFilePath(uri);
        FileInputStream fileInputStream = null;
        try {
            fileInputStream = (TextUtils.isEmpty(filePath) || !new File(filePath).exists()) ? this.b.getContentResolver().openInputStream(uri) : new FileInputStream(new File(filePath));
            long available = fileInputStream.available();
            if (available <= fileLength) {
                available = fileLength;
            }
            outputStream.write(a(str3, str4, fileMimeType, available).getBytes());
            byte[] bArr = new byte[2048];
            long j2 = 0;
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                outputStream.write(bArr, 0, read);
                j2 += read;
                if (j2 > available) {
                    j2 = available;
                }
                if (httpCallback != null) {
                    httpCallback.onProgress(available, j2);
                }
            }
            outputStream.write(m().getBytes());
            outputStream.flush();
        } finally {
            if (fileInputStream != null) {
                fileInputStream.close();
            }
        }
    }

    public void a(String str, OutputStream outputStream) throws IOException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        outputStream.write(str.getBytes());
        outputStream.flush();
    }

    public void a(Map<String, String> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            this.d.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    public void a(Map<String, String> map, OutputStream outputStream) throws IOException {
        if (map == null || map.size() <= 0) {
            return;
        }
        String b = b(map);
        if (TextUtils.isEmpty(b)) {
            return;
        }
        outputStream.write(b.getBytes());
        outputStream.flush();
    }

    public void a(boolean z) {
        this.d.setInstanceFollowRedirects(z);
    }

    public void b() {
        this.d.setRequestProperty("User-agent", HttpClientConfig.getDefaultUserAgent());
        this.d.setRequestProperty(HttpHeaders.CONNECTION, "Keep-Alive");
    }

    public void b(int i2) {
        if (i2 <= 0) {
            i2 = h;
        }
        this.d.setReadTimeout(i2);
    }

    public void b(String str) throws ProtocolException {
        this.d.setRequestMethod(str);
    }

    public void c() {
        this.d.setRequestProperty("Charset", C.UTF8_NAME);
        HttpURLConnection httpURLConnection = this.d;
        httpURLConnection.setRequestProperty(HttpHeaders.CONTENT_TYPE, "multipart/form-data; boundary=" + i);
    }

    public void d() {
        this.d.setChunkedStreamingMode(0);
    }

    public void e() {
        this.d.setDoInput(true);
    }

    public void f() {
        this.d.setDoOutput(true);
        this.d.setDoInput(true);
        this.d.setUseCaches(false);
    }

    public void g() {
        if (Build.VERSION.SDK_INT >= 21) {
            this.d.setDoOutput(true);
            this.d.setDoInput(true);
            this.d.setUseCaches(false);
        }
    }

    public HttpURLConnection h() {
        return this.d;
    }

    public HttpURLConnection i() throws IOException {
        b(false);
        this.d.connect();
        return this.d;
    }

    public HttpResponse j() throws IOException {
        InputStream inputStream;
        HttpResponse httpResponse = new HttpResponse();
        httpResponse.code = this.d.getResponseCode();
        if (httpResponse.code == 200) {
            httpResponse.contentLength = this.d.getContentLength();
            httpResponse.inputStream = this.d.getInputStream();
            inputStream = httpResponse.inputStream;
        } else {
            httpResponse.errorStream = this.d.getErrorStream();
            inputStream = httpResponse.errorStream;
        }
        httpResponse.content = a(inputStream);
        a(false, httpResponse);
        return httpResponse;
    }

    public HttpResponse k() throws IOException {
        HttpResponse httpResponse = new HttpResponse();
        httpResponse.code = this.d.getResponseCode();
        httpResponse.contentLength = this.d.getContentLength();
        httpResponse.inputStream = this.d.getInputStream();
        httpResponse.errorStream = this.d.getErrorStream();
        if (httpResponse.code != 200) {
            httpResponse.content = a(httpResponse.errorStream);
        }
        a(false, httpResponse);
        return httpResponse;
    }
}