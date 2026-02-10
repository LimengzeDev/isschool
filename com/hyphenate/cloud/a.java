package com.hyphenate.cloud;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.hyphenate.chat.EMClient;
import com.hyphenate.cloud.HttpClientManager;
import com.hyphenate.util.EMLog;
import java.io.File;
import java.util.Map;

class a extends CloudFileManager {
    private static final int b = 20;
    private Context a;

    public a() {
        this.a = EMClient.getInstance().getContext();
    }

    public a(Context context) {
        this.a = context.getApplicationContext();
    }

    public a(Context context, String str) {
        this.a = context.getApplicationContext();
    }

    private void a(String str, String str2, String str3, String str4, Map<String, String> map, final CloudOperationCallback cloudOperationCallback, int i, boolean z) {
        EMLog.d("CloudFileManager", "sendFileToServerHttpWithCountDown .....");
        if (new File(str).isFile()) {
            new HttpClientManager.Builder(this.a).uploadFile(str).setUrl(str2).setConnectTimeout(HttpClientConfig.getTimeout(map)).setParam("app", str3).setParam(TtmlNode.ATTR_ID, str4).setHeaders(map).setRetryTimes(i).execute(new HttpCallback() { // from class: com.hyphenate.cloud.a.1
                @Override // com.hyphenate.cloud.HttpCallback
                public void onError(int i2, String str5) {
                    CloudOperationCallback cloudOperationCallback2 = cloudOperationCallback;
                    if (cloudOperationCallback2 != null) {
                        cloudOperationCallback2.onError(str5);
                    }
                }

                @Override // com.hyphenate.cloud.HttpCallback
                public void onProgress(long j, long j2) {
                    CloudOperationCallback cloudOperationCallback2 = cloudOperationCallback;
                    if (cloudOperationCallback2 != null) {
                        cloudOperationCallback2.onProgress((int) ((j2 * 100) / j));
                    }
                }

                @Override // com.hyphenate.cloud.HttpCallback
                public void onSuccess(String str5) {
                    CloudOperationCallback cloudOperationCallback2 = cloudOperationCallback;
                    if (cloudOperationCallback2 != null) {
                        cloudOperationCallback2.onSuccess(str5);
                    }
                }
            });
            return;
        }
        EMLog.e("CloudFileManager", "Source file doesn't exist");
        cloudOperationCallback.onError("Source file doesn't exist");
    }

    private void a(String str, String str2, Map<String, String> map, final CloudOperationCallback cloudOperationCallback, int i) {
        if (str == null || str.length() <= 0) {
            cloudOperationCallback.onError("invalid remoteUrl");
            return;
        }
        int timeout = HttpClientConfig.getTimeout(map);
        String fileRemoteUrl = HttpClientConfig.getFileRemoteUrl(str);
        EMLog.d("CloudFileManager", "remoteUrl:" + fileRemoteUrl + " localFilePath:" + str2);
        new HttpClientManager.Builder(this.a).downloadFile(str2).setUrl(fileRemoteUrl).setConnectTimeout(timeout).setHeaders(map).setRetryTimes(i).execute(new HttpCallback() { // from class: com.hyphenate.cloud.a.3
            @Override // com.hyphenate.cloud.HttpCallback
            public void onError(int i2, String str3) {
                CloudOperationCallback cloudOperationCallback2 = cloudOperationCallback;
                if (cloudOperationCallback2 != null) {
                    cloudOperationCallback2.onError(str3);
                }
            }

            @Override // com.hyphenate.cloud.HttpCallback
            public void onProgress(long j, long j2) {
                CloudOperationCallback cloudOperationCallback2 = cloudOperationCallback;
                if (cloudOperationCallback2 != null) {
                    cloudOperationCallback2.onProgress((int) ((j2 * 100) / j));
                }
            }

            @Override // com.hyphenate.cloud.HttpCallback
            public void onSuccess(String str3) {
                CloudOperationCallback cloudOperationCallback2 = cloudOperationCallback;
                if (cloudOperationCallback2 != null) {
                    cloudOperationCallback2.onSuccess(str3);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, String str2, String str3, String str4, Map<String, String> map, CloudOperationCallback cloudOperationCallback) {
        a(str, str2, str3, str4, map, cloudOperationCallback, -1, false);
    }

    public void a(String str, String str2, String str3, String str4, Map<String, String> map, CloudOperationCallback cloudOperationCallback) {
        try {
            b(str, str2, str3, str4, map, cloudOperationCallback);
        } catch (Exception e) {
            EMLog.e("CloudFileManager", "uploadFile error:" + e.toString());
            cloudOperationCallback.onError(e.toString());
        }
    }

    public void a(String str, String str2, Map<String, String> map, CloudOperationCallback cloudOperationCallback) {
        try {
            a(str, str2, map, cloudOperationCallback, 20);
        } catch (Exception e) {
            String str3 = "failed to download file : " + str;
            if (e.toString() != null) {
                str3 = e.toString();
            }
            if (cloudOperationCallback != null) {
                cloudOperationCallback.onError(str3);
            }
        }
    }

    @Override // com.hyphenate.cloud.CloudFileManager
    public void downloadFile(String str, String str2, String str3, Map<String, String> map, CloudOperationCallback cloudOperationCallback) {
        if (!TextUtils.isEmpty(str)) {
            a(HttpClientConfig.getFileRemoteUrl(str), str2, map, cloudOperationCallback);
            return;
        }
        if (cloudOperationCallback != null) {
            cloudOperationCallback.onError("remote file path is null or empty");
        }
        EMLog.e("CloudFileManager", "remote file path is null or empty");
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [com.hyphenate.cloud.a$2] */
    @Override // com.hyphenate.cloud.CloudFileManager
    public void uploadFileInBackground(final String str, final String str2, final String str3, final String str4, final Map<String, String> map, final CloudOperationCallback cloudOperationCallback) {
        new Thread() { // from class: com.hyphenate.cloud.a.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    a.this.b(str, str2, str3, str4, map, cloudOperationCallback);
                } catch (Exception e) {
                    if (e.toString() != null) {
                        EMLog.e("CloudFileManager", e.toString());
                        cloudOperationCallback.onError(e.toString());
                        return;
                    }
                    CloudOperationCallback cloudOperationCallback2 = cloudOperationCallback;
                    cloudOperationCallback2.onError("failed to upload the file : " + str + " remote path : " + str2);
                }
            }
        }.start();
    }
}