package com.example.is.model;

import com.example.is.bean.jsonbean.KaoqinHistoryBean;
import com.xckj.base.base.IBaseModel;
import java.util.Map;

public interface IKaoqinHistoryModel extends IBaseModel {

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface ICallBackWithBeanResultAndToastMsg {
        void onFail(int i);

        void onFail(String str);

        void onSuccess(KaoqinHistoryBean kaoqinHistoryBean);
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface IGetUUIDCallBack {
        void onFail(int i, String str);

        void onFail(String str, String str2);

        void onSuccess(String str);
    }

    void requestGetKaoqinHistory(String str, Map<String, Object> map, ICallBackWithBeanResultAndToastMsg iCallBackWithBeanResultAndToastMsg);

    void requestGetKaoqinUUID(String str, Map<String, Object> map, IGetUUIDCallBack iGetUUIDCallBack);
}