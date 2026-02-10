package com.hyphenate.chat.adapter;

import android.text.TextUtils;
import com.hyphenate.cloud.HttpClientManager;
import com.hyphenate.cloud.HttpResponse;
import com.hyphenate.util.EMLog;
import java.io.IOException;
import java.util.Map;
import org.apache.http.conn.ConnectTimeoutException;

public class EMARHttpAPI {
    public static int REQUEST_FAILED_CODE = 408;
    public static final String TAG = "EMARHttpAPI";

    private static HttpResponse _httpExecute(String str, Map<String, String> map, String str2, String str3, int i) throws IOException {
        return HttpClientManager.httpExecute(str, i, map, str2, str3);
    }

    public static int download(String str, String str2, Map<String, String> map, int i, StringBuilder sb, EMARHttpCallback eMARHttpCallback) {
        if (TextUtils.isEmpty(str2)) {
            return 400;
        }
        return HttpClientManager.downloadFile(str, i, str2, map, sb, eMARHttpCallback);
    }

    public static int download(String str, String str2, Map<String, String> map, EMARHttpCallback eMARHttpCallback) {
        if (TextUtils.isEmpty(str2)) {
            return 400;
        }
        return HttpClientManager.downloadFile(str, str2, map, eMARHttpCallback);
    }

    public static int httpExecute(String str, Map<String, String> map, String str2, String str3, int i, StringBuilder sb) {
        int i2 = REQUEST_FAILED_CODE;
        try {
            HttpResponse _httpExecute = _httpExecute(str, map, str2, str3, i);
            sb.append(_httpExecute.content);
            i2 = _httpExecute.code;
            EMLog.d(TAG, "httpExecute code: " + i2);
            return i2;
        } catch (ConnectTimeoutException unused) {
            EMLog.e(TAG, "ConnectTimeoutException");
            EMLog.e(TAG, "can't catch exceptions");
            return i2;
        } catch (Exception e) {
            EMLog.e(TAG, e.getClass().getSimpleName() + ": " + e.getMessage());
            e.printStackTrace();
            EMLog.e(TAG, "can't catch exceptions");
            return i2;
        }
    }

    public static int upload(String str, String str2, String str3, Map<String, String> map, int i, StringBuilder sb, EMARHttpCallback eMARHttpCallback) {
        if (TextUtils.isEmpty(str)) {
            return 400;
        }
        EMLog.d(TAG, "upload uri = " + str + " remoteFilePath = " + str2);
        return HttpClientManager.uploadFile(str, str2, i, str3, map, sb, eMARHttpCallback);
    }
}