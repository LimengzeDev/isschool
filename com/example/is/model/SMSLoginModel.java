package com.example.is.model;

import android.app.Activity;
import com.example.is.bean.jsonbean.GetSmsCodeJsonBean;
import com.example.is.bean.login.InputLoginInfoBean;
import com.example.is.model.ISMSModel;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.gson.Gson;
import com.xckj.httplibrary.CommonHttpCallback;
import java.util.HashMap;

public class SMSLoginModel extends LoginNewModel implements ISMSModel {
    public SMSLoginModel(Activity activity) {
        super(activity);
    }

    @Override // com.example.is.model.ISMSModel
    public void getSMS(String str, InputLoginInfoBean inputLoginInfoBean, final ISMSModel.GetSmsCallBack getSmsCallBack) {
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", inputLoginInfoBean.getSchoolId());
        hashMap.put("userNo", inputLoginInfoBean.getUserId());
        ISHttpUtils.post(str, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.model.SMSLoginModel.1
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                GetSmsCodeJsonBean getSmsCodeJsonBean = (GetSmsCodeJsonBean) new Gson().fromJson(str2, GetSmsCodeJsonBean.class);
                getSmsCallBack.onSuccess(getSmsCodeJsonBean.getToken(), getSmsCodeJsonBean.getMsg());
            }

            public void onFail(String str2, String str3) {
                getSmsCallBack.onFail(2131821470);
            }

            public void onFail(int i, String str2) {
                getSmsCallBack.onFail(2131821470);
            }
        }, new Object[0]);
    }
}