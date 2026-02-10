package com.example.is.model;

import com.coremedia.iso.boxes.UserBox;
import com.example.is.R;
import com.example.is.bean.jsonbean.DakaMapJsonBean;
import com.example.is.bean.jsonbean.DakaResultJsonBean;
import com.example.is.model.IKaoqinHistoryModel;
import com.example.is.utils.net.http.ISHttpCallback;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.gson.Gson;
import com.xckj.base.base.IBaseModel;
import com.xckj.base.bean.jsonbean.ISBaseJsonBean;
import com.xckj.httplibrary.CommonHttpCallback;
import com.xckj.httplibrary.KeyValue;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MapDakaModel implements IMapDakaModel {
    private final String DAKA_FLAG_SUCC = "1";

    @Override // com.example.is.model.IMapDakaModel
    public void getKaoqinPlaceInfo(String str, Map<String, Object> map, final IBaseModel.IBaseCallBackWithMapResultAndToastMsg iBaseCallBackWithMapResultAndToastMsg) {
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", String.valueOf(map.get("sl_id")));
        hashMap.put("userid", String.valueOf(map.get("userid")));
        hashMap.put("ap_group", String.valueOf(map.get("ap_group")));
        ISHttpUtils.HttpStatusPostRequest(str, hashMap, new ISHttpCallback() { // from class: com.example.is.model.MapDakaModel.1
            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onFailure(String str2) {
                iBaseCallBackWithMapResultAndToastMsg.onFail(str2);
            }

            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onFailure(int i) {
                iBaseCallBackWithMapResultAndToastMsg.onFail(i);
            }

            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onSuccess(String str2) {
                DakaMapJsonBean dakaMapJsonBean = (DakaMapJsonBean) new Gson().fromJson(str2, DakaMapJsonBean.class);
                HashMap hashMap2 = new HashMap();
                hashMap2.put("kaoqinsetid", dakaMapJsonBean.getKaoqinsetid());
                hashMap2.put("dakaflag", dakaMapJsonBean.getDakaflag());
                hashMap2.put("lplist", dakaMapJsonBean.getLplist());
                hashMap2.put("kaoqinset", dakaMapJsonBean.getKaoqinset());
                hashMap2.put("photosFlag", dakaMapJsonBean.getPhotosFlag());
                iBaseCallBackWithMapResultAndToastMsg.onSuccess(hashMap2);
            }
        });
    }

    @Override // com.example.is.model.IMapDakaModel
    public void requestDaka(String str, List<KeyValue> list, final IBaseModel.IBaseCallBackWithStringResultAndToastMsg iBaseCallBackWithStringResultAndToastMsg) {
        ISHttpUtils.upload(str, null, list, new CommonHttpCallback<String>() { // from class: com.example.is.model.MapDakaModel.2
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                try {
                    DakaResultJsonBean dakaResultJsonBean = (DakaResultJsonBean) new Gson().fromJson(str2, DakaResultJsonBean.class);
                    if (dakaResultJsonBean.getStatus() == 200 && dakaResultJsonBean.getData() != null && "1".equals(dakaResultJsonBean.getData().getFlag())) {
                        iBaseCallBackWithStringResultAndToastMsg.onSuccess(dakaResultJsonBean.getData().getContinueflag());
                    } else {
                        iBaseCallBackWithStringResultAndToastMsg.onFail(dakaResultJsonBean.getMsg());
                    }
                } catch (Exception unused) {
                    iBaseCallBackWithStringResultAndToastMsg.onFail((int) R.string.kaoqin_daka_failed);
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

    @Override // com.example.is.model.IMapDakaModel
    public void requestUpdateKaoqinUUID(String str, Map<String, Object> map, final IKaoqinHistoryModel.IGetUUIDCallBack iGetUUIDCallBack) {
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", String.valueOf(map.get("sl_id")));
        hashMap.put("userid", String.valueOf(map.get("userid")));
        hashMap.put("phoneNum", String.valueOf(map.get("phoneNum")));
        hashMap.put("phoneType", String.valueOf(map.get("phoneType")));
        hashMap.put(UserBox.TYPE, String.valueOf(map.get(UserBox.TYPE)));
        ISHttpUtils.post(str, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.model.MapDakaModel.3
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