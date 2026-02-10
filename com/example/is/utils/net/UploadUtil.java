package com.example.is.utils.net;

import android.util.Log;
import com.example.is.utils.net.http.ISHttpUtils;
import com.xckj.httplibrary.CommonHttpCallback;
import com.xckj.httplibrary.KeyValue;
import java.io.File;
import java.util.ArrayList;

public class UploadUtil {
    private static final String TAG = "uploadFile";

    public static void uploadFile(File file, String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new KeyValue("file", file));
        ISHttpUtils.upload(str, null, arrayList, new CommonHttpCallback<String>() { // from class: com.example.is.utils.net.UploadUtil.1
            public void onCancelled() {
            }

            public void onFail(int i, String str2) {
            }

            public void onFail(String str2, String str3) {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                Log.e(UploadUtil.TAG, "result : " + str2);
            }
        }, new Object[0]);
    }
}