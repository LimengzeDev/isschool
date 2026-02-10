package com.example.is.model;

import com.example.is.bean.jsonbean.KaoqinHistoryBean;
import com.example.is.model.IKaoqinHistoryModel;
import com.example.is.utils.net.http.ISHttpCallback;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.gson.Gson;
import com.xckj.base.bean.jsonbean.ISBaseJsonBean;
import com.xckj.httplibrary.CommonHttpCallback;
import java.util.HashMap;
import java.util.Map;

public class KaoqinHistoryModel implements IKaoqinHistoryModel {
    @Override // com.example.is.model.IKaoqinHistoryModel
    public void requestGetKaoqinHistory(String str, Map<String, Object> map, final IKaoqinHistoryModel.ICallBackWithBeanResultAndToastMsg iCallBackWithBeanResultAndToastMsg) {
        HashMap hashMap = new HashMap();
        hashMap.put("userid", String.valueOf(map.get("userid")));
        hashMap.put("sl_id", String.valueOf(map.get("sl_id")));
        hashMap.put("ap_group", String.valueOf(map.get("ap_group")));
        ISHttpUtils.HttpStatusPostRequest(str, hashMap, new ISHttpCallback() { // from class: com.example.is.model.KaoqinHistoryModel.1
            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onFailure(String str2) {
                iCallBackWithBeanResultAndToastMsg.onFail(str2);
            }

            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onFailure(int i) {
                iCallBackWithBeanResultAndToastMsg.onFail(i);
            }

            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onSuccess(String str2) {
                iCallBackWithBeanResultAndToastMsg.onSuccess((KaoqinHistoryBean) new Gson().fromJson(str2, KaoqinHistoryBean.class));
            }
        });
    }

    @Override // com.example.is.model.IKaoqinHistoryModel
    public void requestGetKaoqinUUID(String str, Map<String, Object> map, final IKaoqinHistoryModel.IGetUUIDCallBack iGetUUIDCallBack) {
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", String.valueOf(map.get("sl_id")));
        hashMap.put("userid", String.valueOf(map.get("userid")));
        hashMap.put("phoneNum", String.valueOf(map.get("phoneNum")));
        hashMap.put("phoneType", String.valueOf(map.get("phoneType")));
        ISHttpUtils.post(str, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.model.KaoqinHistoryModel.2
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                ISBaseJsonBean iSBaseJsonBean = (ISBaseJsonBean) new Gson().fromJson(str2, ISBaseJsonBean.class);
                if (iSBaseJsonBean != null) {
                    if (iSBaseJsonBean.getStatus() == 200) {
                        iGetUUIDCallBack.onSuccess(String.valueOf(iSBaseJsonBean.getData()));
                        return;
                    } else {
                        iGetUUIDCallBack.onFail(iSBaseJsonBean.getMsg(), String.valueOf(iSBaseJsonBean.getData()));
                        return;
                    }
                }
                iGetUUIDCallBack.onFail(2131821470, "");
            }

            public void onFail(String str2, String str3) {
                iGetUUIDCallBack.onFail(str2, "");
            }

            public void onFail(int i, String str2) {
                iGetUUIDCallBack.onFail(i, "");
            }
        }, new Object[0]);
    }
}