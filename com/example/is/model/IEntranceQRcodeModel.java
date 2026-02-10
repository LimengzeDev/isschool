package com.example.is.model;

import com.xckj.base.base.IBaseModel;
import java.util.Map;

public interface IEntranceQRcodeModel extends IBaseModel {
    public static final String IMG_TYPE_BASE64 = "base64";
    public static final String IMG_TYPE_URL = "url";

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface getEntranceQRcodeCallBack {
        void onFail(int i);

        void onFail(String str);

        void onSuccessWithBase64(String str);

        void onSuccessWithUrl(String str);
    }

    void getEntranceQRcode(String str, Map<String, String> map, getEntranceQRcodeCallBack getentranceqrcodecallback);
}