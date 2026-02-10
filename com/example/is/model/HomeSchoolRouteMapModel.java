package com.example.is.model;

import com.example.is.bean.jsonbean.HomeSchoolRouteDatasJsonBean;
import com.example.is.bean.jsonbean.SuccessJsonBean;
import com.example.is.model.IHomeSchoolRouteMapModel;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.gson.Gson;
import com.xckj.base.base.IBaseModel;
import com.xckj.httplibrary.CommonHttpCallback;
import java.util.Map;

public class HomeSchoolRouteMapModel implements IHomeSchoolRouteMapModel {
    @Override // com.example.is.model.IHomeSchoolRouteMapModel
    public void requestFenceData(String str, Map<String, Object> map, final IHomeSchoolRouteMapModel.IRequestFenceDataCallBack iRequestFenceDataCallBack) {
        ISHttpUtils.post(str, null, map, new CommonHttpCallback<String>() { // from class: com.example.is.model.HomeSchoolRouteMapModel.1
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                HomeSchoolRouteDatasJsonBean homeSchoolRouteDatasJsonBean = (HomeSchoolRouteDatasJsonBean) new Gson().fromJson(str2, HomeSchoolRouteDatasJsonBean.class);
                if (homeSchoolRouteDatasJsonBean.isSuccess() && homeSchoolRouteDatasJsonBean.getData() != null && homeSchoolRouteDatasJsonBean.getData().size() > 0) {
                    iRequestFenceDataCallBack.onSuccess(homeSchoolRouteDatasJsonBean.getData().get(0));
                } else {
                    iRequestFenceDataCallBack.onFail(homeSchoolRouteDatasJsonBean.getMessage());
                }
            }

            public void onFail(String str2, String str3) {
                iRequestFenceDataCallBack.onFail(str2);
            }

            public void onFail(int i, String str2) {
                iRequestFenceDataCallBack.onFail(i);
            }
        }, new Object[0]);
    }

    @Override // com.example.is.model.IHomeSchoolRouteMapModel
    public void setFenceItem(String str, Map<String, Object> map, final IBaseModel.IBaseCallBackWithStringResultAndToastMsg iBaseCallBackWithStringResultAndToastMsg) {
        ISHttpUtils.post(str, null, map, new CommonHttpCallback<String>() { // from class: com.example.is.model.HomeSchoolRouteMapModel.2
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                SuccessJsonBean successJsonBean = (SuccessJsonBean) new Gson().fromJson(str2, SuccessJsonBean.class);
                if (successJsonBean != null && successJsonBean.isSuccess()) {
                    iBaseCallBackWithStringResultAndToastMsg.onSuccess(successJsonBean.getMessage());
                } else {
                    iBaseCallBackWithStringResultAndToastMsg.onFail(2131821470);
                }
            }

            public void onFail(String str2, String str3) {
                iBaseCallBackWithStringResultAndToastMsg.onFail(str2);
            }

            public void onFail(int i, String str2) {
                iBaseCallBackWithStringResultAndToastMsg.onFail(i);
            }
        }, new Object[0]);
    }
}