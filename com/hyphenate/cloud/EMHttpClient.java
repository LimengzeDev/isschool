package com.hyphenate.cloud;

import android.util.Pair;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.a.b;
import com.hyphenate.exceptions.HyphenateException;
import com.hyphenate.util.EMLog;
import java.io.IOException;
import java.util.Map;

public class EMHttpClient {
    public static String DELETE = "DELETE";
    public static String GET = "GET";
    public static String POST = "POST";
    public static String PUT = "PUT";
    private static final String TAG = "EMHttpClient";
    private static EMHttpClient instance;
    private b configPrivate = null;

    private EMHttpClient() {
    }

    public static synchronized EMHttpClient getInstance() {
        EMHttpClient eMHttpClient;
        synchronized (EMHttpClient.class) {
            if (instance == null) {
                instance = new EMHttpClient();
            }
            eMHttpClient = instance;
        }
        return eMHttpClient;
    }

    public b chatConfig() {
        return this.configPrivate;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [com.hyphenate.cloud.EMHttpClient$1] */
    public void downloadFile(final String str, final String str2, final Map<String, String> map, final EMCloudOperationCallback eMCloudOperationCallback) {
        new Thread() { // from class: com.hyphenate.cloud.EMHttpClient.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                String str3;
                try {
                    new a().a(str, str2, map, eMCloudOperationCallback);
                } catch (Exception e) {
                    EMCloudOperationCallback eMCloudOperationCallback2 = eMCloudOperationCallback;
                    if (eMCloudOperationCallback2 != null) {
                        if (e.getMessage() != null) {
                            str3 = e.getMessage();
                        } else {
                            str3 = "failed to download the file : " + str;
                        }
                        eMCloudOperationCallback2.onError(str3);
                    }
                }
            }
        }.start();
    }

    public HttpResponse httpExecute(String str, Map<String, String> map, String str2, String str3) throws IOException {
        return HttpClientManager.httpExecute(str, map, str2, str3);
    }

    public void onInit(b bVar) {
        this.configPrivate = bVar;
    }

    public Pair<Integer, String> sendRequest(String str, Map<String, String> map, String str2, String str3) throws IOException, HyphenateException {
        return HttpClientManager.sendRequest(str, map, str2, str3);
    }

    public Pair<Integer, String> sendRequestWithToken(String str, String str2, String str3) throws HyphenateException {
        return HttpClientManager.sendRequestWithToken(str, str2, str3);
    }

    public void uploadFile(final String str, final String str2, final Map<String, String> map, final EMCloudOperationCallback eMCloudOperationCallback) {
        EMLog.d(TAG, "upload file :  localFilePath : " + str + " remoteUrl : " + str2);
        new Thread() { // from class: com.hyphenate.cloud.EMHttpClient.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                String str3;
                try {
                    EMLog.d(EMHttpClient.TAG, "run HttpFileManager().uploadFile");
                    new a().a(str, str2, EMClient.getInstance().getOptions().getAppKey(), EMClient.getInstance().getCurrentUser(), map, eMCloudOperationCallback);
                } catch (Exception e) {
                    EMCloudOperationCallback eMCloudOperationCallback2 = eMCloudOperationCallback;
                    if (eMCloudOperationCallback2 != null) {
                        if (e.getMessage() != null) {
                            str3 = e.getMessage();
                        } else {
                            str3 = "failed to upload the file : " + str2;
                        }
                        eMCloudOperationCallback2.onError(str3);
                    }
                }
            }
        }.start();
    }
}