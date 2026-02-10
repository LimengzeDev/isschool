package com.example.is.model;

import android.content.Context;
import com.example.is.bean.jsonbean.FlagJsonBean;
import com.example.is.bean.jsonbean.IntFlagJsonBean;
import com.example.is.model.IChangePsdModel;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.gson.Gson;
import com.xckj.httplibrary.CommonHttpCallback;
import java.util.HashMap;

public class ChangePsdModel implements IChangePsdModel {
    private Context context;

    public ChangePsdModel(Context context) {
        this.context = context;
    }

    @Override // com.example.is.model.IChangePsdModel
    public void getPwdRule(String str, String str2, String str3, final IChangePsdModel.IGetPwdRuleCallback iGetPwdRuleCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", str2);
        hashMap.put("userID", str3);
        ISHttpUtils.post(str, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.model.ChangePsdModel.1
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str4) {
                FlagJsonBean flagJsonBean = (FlagJsonBean) new Gson().fromJson(str4, FlagJsonBean.class);
                if (flagJsonBean.isFlag()) {
                    iGetPwdRuleCallback.onSuccess(flagJsonBean);
                } else {
                    iGetPwdRuleCallback.onFail(flagJsonBean.getMsg());
                }
            }

            public void onFail(String str4, String str5) {
                iGetPwdRuleCallback.onFail(str4);
            }

            public void onFail(int i, String str4) {
                iGetPwdRuleCallback.onFail(ChangePsdModel.this.context.getString(i));
            }
        }, new Object[0]);
    }

    @Override // com.example.is.model.IChangePsdModel
    public void changePsd(String str, String str2, String str3, String str4, String str5, final IChangePsdModel.IChangePsdCallback iChangePsdCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", str2);
        hashMap.put("userID", str3);
        hashMap.put("oldpwd", str4);
        hashMap.put("newpwd", str5);
        ISHttpUtils.post(str, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.model.ChangePsdModel.2
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str6) {
                IntFlagJsonBean intFlagJsonBean = (IntFlagJsonBean) new Gson().fromJson(str6, IntFlagJsonBean.class);
                if ("1".equals(intFlagJsonBean.getFlag())) {
                    iChangePsdCallback.onSuccess(intFlagJsonBean.getMsg());
                } else {
                    iChangePsdCallback.onFail(intFlagJsonBean.getMsg());
                }
            }

            public void onFail(String str6, String str7) {
                iChangePsdCallback.onFail(str6);
            }

            public void onFail(int i, String str6) {
                iChangePsdCallback.onFail(ChangePsdModel.this.context.getString(i));
            }
        }, new Object[0]);
    }
}