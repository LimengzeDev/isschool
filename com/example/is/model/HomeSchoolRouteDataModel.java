package com.example.is.model;

import com.example.is.bean.jsonbean.HomeSchoolRouteDataItem;
import com.example.is.bean.jsonbean.HomeSchoolRouteDatasJsonBean;
import com.example.is.bean.jsonbean.HomeSchoolRouteGroupsBean;
import com.example.is.bean.jsonbean.SuccessJsonBean;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xckj.base.base.IBaseModel;
import com.xckj.httplibrary.CommonHttpCallback;
import java.util.ArrayList;
import java.util.Map;

public class HomeSchoolRouteDataModel implements IHomeSchoolRouteDataModel {
    @Override // com.example.is.model.IHomeSchoolRouteDataModel
    public void requestGroups(String str, Map<String, Object> map, final IBaseModel.IBaseCallBackWithListResultAndToastMsg<HomeSchoolRouteGroupsBean> iBaseCallBackWithListResultAndToastMsg) {
        ISHttpUtils.post(str, null, map, new CommonHttpCallback<String>() { // from class: com.example.is.model.HomeSchoolRouteDataModel.1
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [com.example.is.model.HomeSchoolRouteDataModel$1$1] */
            public void onSuccess(String str2) {
                iBaseCallBackWithListResultAndToastMsg.onSuccess((ArrayList) new Gson().fromJson(str2, new TypeToken<ArrayList<HomeSchoolRouteGroupsBean>>() { // from class: com.example.is.model.HomeSchoolRouteDataModel.1.1
                }.getType()));
            }

            public void onFail(String str2, String str3) {
                iBaseCallBackWithListResultAndToastMsg.onFail(str2);
            }

            public void onFail(int i, String str2) {
                iBaseCallBackWithListResultAndToastMsg.onFail(i);
            }
        }, new Object[0]);
    }

    @Override // com.example.is.model.IHomeSchoolRouteDataModel
    public void requestFenceData(String str, Map<String, Object> map, final IBaseModel.IBaseCallBackWithListResultAndToastMsg<HomeSchoolRouteDataItem> iBaseCallBackWithListResultAndToastMsg) {
        ISHttpUtils.post(str, null, map, new CommonHttpCallback<String>() { // from class: com.example.is.model.HomeSchoolRouteDataModel.2
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                HomeSchoolRouteDatasJsonBean homeSchoolRouteDatasJsonBean = (HomeSchoolRouteDatasJsonBean) new Gson().fromJson(str2, HomeSchoolRouteDatasJsonBean.class);
                if (homeSchoolRouteDatasJsonBean.isSuccess()) {
                    iBaseCallBackWithListResultAndToastMsg.onSuccess(homeSchoolRouteDatasJsonBean.getData());
                } else {
                    iBaseCallBackWithListResultAndToastMsg.onFail(homeSchoolRouteDatasJsonBean.getMessage());
                }
            }

            public void onFail(String str2, String str3) {
                iBaseCallBackWithListResultAndToastMsg.onFail(str2);
            }

            public void onFail(int i, String str2) {
                iBaseCallBackWithListResultAndToastMsg.onFail(i);
            }
        }, new Object[0]);
    }

    @Override // com.example.is.model.IHomeSchoolRouteDataModel
    public void deleteFenceItem(String str, Map<String, Object> map, final IBaseModel.IBaseCallBackWithStringResultAndToastMsg iBaseCallBackWithStringResultAndToastMsg) {
        ISHttpUtils.post(str, null, map, new CommonHttpCallback<String>() { // from class: com.example.is.model.HomeSchoolRouteDataModel.3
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