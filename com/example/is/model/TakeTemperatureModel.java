package com.example.is.model;

import com.example.is.bean.jsonbean.IntFlagJsonBean;
import com.example.is.bean.jsonbean.TemperatureScopeJsonBean;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.gson.Gson;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.base.IBaseModel;
import com.xckj.httplibrary.CommonHttpCallback;
import java.util.HashMap;
import java.util.Map;

public class TakeTemperatureModel implements ITakeTemperatureModel {
    @Override // com.example.is.model.ITakeTemperatureModel
    public void getTemperatureScope(String str, Map<String, Object> map, final IBaseModel.IBaseCallBackWithMapResultAndToastMsg iBaseCallBackWithMapResultAndToastMsg) {
        ISHttpUtils.post(str, null, map, new CommonHttpCallback<String>() { // from class: com.example.is.model.TakeTemperatureModel.1
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                TemperatureScopeJsonBean temperatureScopeJsonBean = (TemperatureScopeJsonBean) new Gson().fromJson(str2, TemperatureScopeJsonBean.class);
                if (temperatureScopeJsonBean != null) {
                    if (!IsStringUtil.isEmpty(temperatureScopeJsonBean.getCode()) && "1".equals(temperatureScopeJsonBean.getCode())) {
                        HashMap hashMap = new HashMap();
                        hashMap.put("AbnormalHighTemperature", temperatureScopeJsonBean.getResult().getThreshold());
                        iBaseCallBackWithMapResultAndToastMsg.onSuccess(hashMap);
                        return;
                    }
                    iBaseCallBackWithMapResultAndToastMsg.onFail(temperatureScopeJsonBean.getMsg());
                    return;
                }
                iBaseCallBackWithMapResultAndToastMsg.onFail(2131821503);
            }

            public void onFail(String str2, String str3) {
                iBaseCallBackWithMapResultAndToastMsg.onFail(str2);
            }

            public void onFail(int i, String str2) {
                iBaseCallBackWithMapResultAndToastMsg.onFail(i);
            }
        }, new Object[0]);
    }

    @Override // com.example.is.model.ITakeTemperatureModel
    public void updateTemperatureData(String str, Map<String, Object> map, final IBaseModel.IBaseCallBackWithStringResultAndToastMsg iBaseCallBackWithStringResultAndToastMsg) {
        ISHttpUtils.post(str, null, map, new CommonHttpCallback<String>() { // from class: com.example.is.model.TakeTemperatureModel.2
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                IntFlagJsonBean intFlagJsonBean = (IntFlagJsonBean) new Gson().fromJson(str2, IntFlagJsonBean.class);
                if (intFlagJsonBean != null) {
                    if (!IsStringUtil.isEmpty(intFlagJsonBean.getFlag()) && "1".equals(intFlagJsonBean.getFlag())) {
                        iBaseCallBackWithStringResultAndToastMsg.onSuccess(intFlagJsonBean.getMsg());
                        return;
                    } else {
                        iBaseCallBackWithStringResultAndToastMsg.onFail(intFlagJsonBean.getMsg());
                        return;
                    }
                }
                iBaseCallBackWithStringResultAndToastMsg.onFail(2131821503);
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