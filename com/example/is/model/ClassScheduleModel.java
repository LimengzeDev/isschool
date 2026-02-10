package com.example.is.model;

import com.example.is.bean.jsonbean.ClassScheduleJsonBean;
import com.example.is.model.IClassScheduleModel;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.gson.Gson;
import com.xckj.httplibrary.CommonHttpCallback;
import java.util.HashMap;
import java.util.Map;

public class ClassScheduleModel implements IClassScheduleModel {
    @Override // com.example.is.model.IClassScheduleModel
    public void getClassSchedule(String str, Map<String, String> map, final IClassScheduleModel.ICallBackWithClassScheduleListResult iCallBackWithClassScheduleListResult) {
        HashMap hashMap = new HashMap();
        hashMap.put("imei", "110");
        ISHttpUtils.post(str, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.model.ClassScheduleModel.1
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                try {
                    ClassScheduleJsonBean classScheduleJsonBean = (ClassScheduleJsonBean) new Gson().fromJson(str2, ClassScheduleJsonBean.class);
                    if (classScheduleJsonBean != null) {
                        iCallBackWithClassScheduleListResult.onSuccess(classScheduleJsonBean);
                    } else {
                        iCallBackWithClassScheduleListResult.onFail();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    iCallBackWithClassScheduleListResult.onFail();
                }
            }

            public void onFail(String str2, String str3) {
                iCallBackWithClassScheduleListResult.onFail();
            }

            public void onFail(int i, String str2) {
                iCallBackWithClassScheduleListResult.onFail();
            }
        }, new Object[0]);
    }
}