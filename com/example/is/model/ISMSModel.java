package com.example.is.model;

import com.example.is.bean.login.InputLoginInfoBean;
import com.xckj.base.base.IBaseModel;

public interface ISMSModel extends IBaseModel {

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface GetSmsCallBack {
        void onFail(int i);

        void onFail(String str);

        void onSuccess(String str, String str2);
    }

    void getSMS(String str, InputLoginInfoBean inputLoginInfoBean, GetSmsCallBack getSmsCallBack);
}