package com.example.is.model;

import com.example.is.bean.jsonbean.GeiFileFavoritesJsonBean;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.gson.Gson;
import com.xckj.base.base.IBaseModel;
import com.xckj.httplibrary.CommonHttpCallback;
import java.util.HashMap;
import java.util.Map;

public class FileFavoritesModel implements IFileFavoritesModel {
    @Override // com.example.is.model.IFileFavoritesModel
    public void getFavoritesList(String str, Map<String, Object> map, final IBaseModel.IBaseCallBackWithListResult<GeiFileFavoritesJsonBean.FileJsonBean> iBaseCallBackWithListResult) {
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", String.valueOf(map.get("sl_id")));
        hashMap.put("userid", String.valueOf(map.get("userid")));
        hashMap.put("pageNum", String.valueOf(map.get("pageNum")));
        ISHttpUtils.post(str, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.model.FileFavoritesModel.1
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                GeiFileFavoritesJsonBean geiFileFavoritesJsonBean = (GeiFileFavoritesJsonBean) new Gson().fromJson(str2, GeiFileFavoritesJsonBean.class);
                if ("200".equals(geiFileFavoritesJsonBean.getFlag())) {
                    iBaseCallBackWithListResult.onSuccess(geiFileFavoritesJsonBean.getList());
                } else {
                    iBaseCallBackWithListResult.onFail();
                }
            }

            public void onFail(String str2, String str3) {
                iBaseCallBackWithListResult.onFail();
            }

            public void onFail(int i, String str2) {
                iBaseCallBackWithListResult.onFail();
            }
        }, new Object[0]);
    }
}