package com.example.is.model;

import android.content.Context;
import com.example.is.bean.jsonbean.TianqiJsonBean;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.gson.Gson;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.base.IBaseModel;
import com.xckj.httplibrary.CommonHttpCallback;

public class HomeNewsModel implements IHomeNewsModel {
    public HomeNewsModel(Context context) {
    }

    @Override // com.example.is.model.IHomeNewsModel
    public void getWeather(String str, final IBaseModel.IBaseCallBackWithStringResult iBaseCallBackWithStringResult) {
        ISHttpUtils.post(str, null, null, new CommonHttpCallback<String>() { // from class: com.example.is.model.HomeNewsModel.1
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                TianqiJsonBean tianqiJsonBean = (TianqiJsonBean) new Gson().fromJson(str2, TianqiJsonBean.class);
                String type = tianqiJsonBean.getType();
                String wendu = tianqiJsonBean.getWendu();
                if (IsStringUtil.isEmpty(type) || IsStringUtil.isEmpty(wendu)) {
                    return;
                }
                iBaseCallBackWithStringResult.onSuccess(type + " " + wendu);
            }

            public void onFail(String str2, String str3) {
                iBaseCallBackWithStringResult.onFail();
            }

            public void onFail(int i, String str2) {
                iBaseCallBackWithStringResult.onFail();
            }
        }, new Object[0]);
    }
}