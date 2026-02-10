package com.google.android.gms.internal;

import com.google.common.net.HttpHeaders;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.net.ssl.SSLSocketFactory;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.ProtocolVersion;
import org.apache.http.entity.BasicHttpEntity;
import org.apache.http.message.BasicHeader;
import org.apache.http.message.BasicHttpResponse;
import org.apache.http.message.BasicStatusLine;

public final class zzao implements zzan {
    private final zzap zzcb;
    private final SSLSocketFactory zzcc;

    public zzao() {
        this(null);
    }

    private zzao(zzap zzapVar) {
        this(null, null);
    }

    private zzao(zzap zzapVar, SSLSocketFactory sSLSocketFactory) {
        this.zzcb = null;
        this.zzcc = null;
    }

    private static HttpEntity zza(HttpURLConnection httpURLConnection) {
        InputStream errorStream;
        BasicHttpEntity basicHttpEntity = new BasicHttpEntity();
        try {
            errorStream = httpURLConnection.getInputStream();
        } catch (IOException unused) {
            errorStream = httpURLConnection.getErrorStream();
        }
        basicHttpEntity.setContent(errorStream);
        basicHttpEntity.setContentLength(httpURLConnection.getContentLength());
        basicHttpEntity.setContentEncoding(httpURLConnection.getContentEncoding());
        basicHttpEntity.setContentType(httpURLConnection.getContentType());
        return basicHttpEntity;
    }

    private static void zza(HttpURLConnection httpURLConnection, zzp<?> zzpVar) throws IOException, zza {
        byte[] zzg = zzpVar.zzg();
        if (zzg != null) {
            httpURLConnection.setDoOutput(true);
            httpURLConnection.addRequestProperty(HttpHeaders.CONTENT_TYPE, zzp.zzf());
            DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
            dataOutputStream.write(zzg);
            dataOutputStream.close();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0135  */
    @Override // com.google.android.gms.internal.zzan
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final HttpResponse zza(zzp<?> zzpVar, Map<String, String> map) throws IOException, zza {
        String str;
        String str2;
        String url = zzpVar.getUrl();
        HashMap hashMap = new HashMap();
        hashMap.putAll(zzpVar.getHeaders());
        hashMap.putAll(map);
        zzap zzapVar = this.zzcb;
        if (zzapVar != null) {
            String zzg = zzapVar.zzg(url);
            if (zzg == null) {
                String valueOf = String.valueOf(url);
                throw new IOException(valueOf.length() != 0 ? "URL blocked by rewriter: ".concat(valueOf) : new String("URL blocked by rewriter: "));
            }
            url = zzg;
        }
        URL url2 = new URL(url);
        HttpURLConnection httpURLConnection = (HttpURLConnection) url2.openConnection();
        httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        int zzi = zzpVar.zzi();
        httpURLConnection.setConnectTimeout(zzi);
        httpURLConnection.setReadTimeout(zzi);
        httpURLConnection.setUseCaches(false);
        boolean z = true;
        httpURLConnection.setDoInput(true);
        "https".equals(url2.getProtocol());
        for (String str3 : hashMap.keySet()) {
            httpURLConnection.addRequestProperty(str3, (String) hashMap.get(str3));
        }
        switch (zzpVar.getMethod()) {
            case -1:
                ProtocolVersion protocolVersion = new ProtocolVersion("HTTP", 1, 1);
                if (httpURLConnection.getResponseCode() != -1) {
                    BasicStatusLine basicStatusLine = new BasicStatusLine(protocolVersion, httpURLConnection.getResponseCode(), httpURLConnection.getResponseMessage());
                    BasicHttpResponse basicHttpResponse = new BasicHttpResponse(basicStatusLine);
                    int method = zzpVar.getMethod();
                    int statusCode = basicStatusLine.getStatusCode();
                    if ((method == 4 || (100 <= statusCode && statusCode < 200) || statusCode == 204 || statusCode == 304) ? false : false) {
                        basicHttpResponse.setEntity(zza(httpURLConnection));
                    }
                    for (Map.Entry<String, List<String>> entry : httpURLConnection.getHeaderFields().entrySet()) {
                        if (entry.getKey() != null) {
                            basicHttpResponse.addHeader(new BasicHeader(entry.getKey(), entry.getValue().get(0)));
                        }
                    }
                    return basicHttpResponse;
                }
                throw new IOException("Could not retrieve response code from HttpUrlConnection.");
            case 0:
                str = "GET";
                httpURLConnection.setRequestMethod(str);
                ProtocolVersion protocolVersion2 = new ProtocolVersion("HTTP", 1, 1);
                if (httpURLConnection.getResponseCode() != -1) {
                }
                break;
            case 1:
                str2 = "POST";
                httpURLConnection.setRequestMethod(str2);
                zza(httpURLConnection, zzpVar);
                ProtocolVersion protocolVersion22 = new ProtocolVersion("HTTP", 1, 1);
                if (httpURLConnection.getResponseCode() != -1) {
                }
                break;
            case 2:
                str2 = "PUT";
                httpURLConnection.setRequestMethod(str2);
                zza(httpURLConnection, zzpVar);
                ProtocolVersion protocolVersion222 = new ProtocolVersion("HTTP", 1, 1);
                if (httpURLConnection.getResponseCode() != -1) {
                }
                break;
            case 3:
                str = "DELETE";
                httpURLConnection.setRequestMethod(str);
                ProtocolVersion protocolVersion2222 = new ProtocolVersion("HTTP", 1, 1);
                if (httpURLConnection.getResponseCode() != -1) {
                }
                break;
            case 4:
                str = "HEAD";
                httpURLConnection.setRequestMethod(str);
                ProtocolVersion protocolVersion22222 = new ProtocolVersion("HTTP", 1, 1);
                if (httpURLConnection.getResponseCode() != -1) {
                }
                break;
            case 5:
                str = "OPTIONS";
                httpURLConnection.setRequestMethod(str);
                ProtocolVersion protocolVersion222222 = new ProtocolVersion("HTTP", 1, 1);
                if (httpURLConnection.getResponseCode() != -1) {
                }
                break;
            case 6:
                str = "TRACE";
                httpURLConnection.setRequestMethod(str);
                ProtocolVersion protocolVersion2222222 = new ProtocolVersion("HTTP", 1, 1);
                if (httpURLConnection.getResponseCode() != -1) {
                }
                break;
            case 7:
                str2 = "PATCH";
                httpURLConnection.setRequestMethod(str2);
                zza(httpURLConnection, zzpVar);
                ProtocolVersion protocolVersion22222222 = new ProtocolVersion("HTTP", 1, 1);
                if (httpURLConnection.getResponseCode() != -1) {
                }
                break;
            default:
                throw new IllegalStateException("Unknown method type.");
        }
    }
}