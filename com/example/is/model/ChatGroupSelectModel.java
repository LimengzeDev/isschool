package com.example.is.model;

import com.example.is.bean.jsonbean.GeiFileFavoritesJsonBean;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.gson.Gson;
import com.xckj.base.base.IBaseModel;
import com.xckj.httplibrary.CommonHttpCallback;
import com.xckj.httplibrary.KeyValue;
import java.util.HashMap;
import java.util.List;

public class ChatGroupSelectModel implements IChatGroupSelectModel {
    @Override // com.example.is.model.IChatGroupSelectModel
    public void UploadFileToSelectGroup(String str, List<KeyValue> list, final IBaseModel.IBaseCallBackWithStringResult iBaseCallBackWithStringResult) {
        ISHttpUtils.post(str, null, new HashMap(), new CommonHttpCallback<String>() { // from class: com.example.is.model.ChatGroupSelectModel.1
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                if ("200".equals(((GeiFileFavoritesJsonBean) new Gson().fromJson(str2, GeiFileFavoritesJsonBean.class)).getFlag())) {
                    iBaseCallBackWithStringResult.onSuccess(str2);
                } else {
                    iBaseCallBackWithStringResult.onFail();
                }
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