package com.example.is.model;

import com.example.is.bean.jsonbean.HomeSchoolRouteDataItem;
import com.xckj.base.base.IBaseModel;
import java.util.Map;

public interface IHomeSchoolRouteMapModel extends IBaseModel {

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface IRequestFenceDataCallBack {
        void onFail(int i);

        void onFail(String str);

        void onSuccess(HomeSchoolRouteDataItem homeSchoolRouteDataItem);
    }

    void requestFenceData(String str, Map<String, Object> map, IRequestFenceDataCallBack iRequestFenceDataCallBack);

    void setFenceItem(String str, Map<String, Object> map, IBaseModel.IBaseCallBackWithStringResultAndToastMsg iBaseCallBackWithStringResultAndToastMsg);
}