package com.example.is.model;

import com.example.is.bean.jsonbean.GetKaoqinAllGroupsJsonBean;
import com.example.is.bean.jsonbean.UpdatePhoneIdJsonBean;
import com.xckj.base.base.IBaseModel;
import java.util.Map;

public interface IGetKaoqinGroupsModel extends IBaseModel {

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface CheckPhoneIdCallBack {
        void onFail();

        void onSuccess(UpdatePhoneIdJsonBean updatePhoneIdJsonBean);
    }

    void checkPhoneId(String str, Map<String, Object> map, CheckPhoneIdCallBack checkPhoneIdCallBack);

    void requestGetAllKaoqinGroups(String str, Map<String, Object> map, IBaseModel.IBaseCallBackWithListResultAndToastMsg<GetKaoqinAllGroupsJsonBean> iBaseCallBackWithListResultAndToastMsg);

    void requestGetKaoqinGroups(String str, Map<String, Object> map, IBaseModel.IBaseCallBackWithMapResultAndToastMsg iBaseCallBackWithMapResultAndToastMsg);

    void requestPhoneId(String str, Map<String, Object> map, IBaseModel.IBaseCallBackToastMsg iBaseCallBackToastMsg);

    void updatePhoneId(String str, Map<String, Object> map, IBaseModel.IBaseCallBackToastMsg iBaseCallBackToastMsg);
}