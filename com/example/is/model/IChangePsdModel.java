package com.example.is.model;

import com.example.is.bean.jsonbean.FlagJsonBean;
import com.xckj.base.base.IBaseModel;

public interface IChangePsdModel extends IBaseModel {

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface IChangePsdCallback {
        void onFail(String str);

        void onSuccess(String str);
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface IGetPwdRuleCallback {
        void onFail(String str);

        void onSuccess(FlagJsonBean flagJsonBean);
    }

    void changePsd(String str, String str2, String str3, String str4, String str5, IChangePsdCallback iChangePsdCallback);

    void getPwdRule(String str, String str2, String str3, IGetPwdRuleCallback iGetPwdRuleCallback);
}