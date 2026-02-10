package com.example.is.model;

import com.example.is.R;
import com.example.is.bean.jsonbean.DakaMapJsonBean;
import com.example.is.utils.net.http.ISHttpCallback;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.gson.Gson;
import com.xckj.base.base.IBaseModel;
import java.util.HashMap;
import java.util.Map;

public class SetKaoqinPlaceModel implements ISetKaoqinPlaceModel {
    private final String RESULT_SET_SUCC = "1";
    private final String RESULT_SET_OUTOF_NUM = "2";

    @Override // com.example.is.model.ISetKaoqinPlaceModel
    public void requestSetKaoqinPlace(String str, Map<String, Object> map, final IBaseModel.IBaseCallBackToastMsg iBaseCallBackToastMsg) {
        HashMap hashMap = new HashMap();
        hashMap.put("ap_group", String.valueOf(map.get("ap_group")));
        hashMap.put("ap_name", String.valueOf(map.get("ap_name")));
        hashMap.put("ap_scope", String.valueOf(map.get("ap_scope")));
        hashMap.put("ap_longitude", String.valueOf(map.get("ap_longitude")));
        hashMap.put("ap_latitude", String.valueOf(map.get("ap_latitude")));
        hashMap.put("ap_site", String.valueOf(map.get("ap_site")));
        hashMap.put("userid", String.valueOf(map.get("userid")));
        hashMap.put("sl_id", String.valueOf(map.get("sl_id")));
        ISHttpUtils.HttpStatusPostRequest(str, hashMap, new ISHttpCallback() { // from class: com.example.is.model.SetKaoqinPlaceModel.1
            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onFailure(String str2) {
                iBaseCallBackToastMsg.onFail(str2);
            }

            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onFailure(int i) {
                iBaseCallBackToastMsg.onFail(i);
            }

            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onSuccess(String str2) {
                if ("1".equals(str2)) {
                    iBaseCallBackToastMsg.onSuccess();
                } else if ("2".equals(str2)) {
                    iBaseCallBackToastMsg.onFail((int) R.string.kaoqin_place_is_yoo_more);
                } else {
                    iBaseCallBackToastMsg.onFail((int) R.string.kaoqin_upload_failed);
                }
            }
        });
    }

    @Override // com.example.is.model.ISetKaoqinPlaceModel
    public void getKaoqinPlaceInfo(String str, Map<String, Object> map, final IBaseModel.IBaseCallBackWithListResultAndToastMsg<DakaMapJsonBean.KaoqinPlaceBean> iBaseCallBackWithListResultAndToastMsg) {
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", String.valueOf(map.get("sl_id")));
        hashMap.put("userid", String.valueOf(map.get("userid")));
        hashMap.put("ap_group", String.valueOf(map.get("ap_group")));
        ISHttpUtils.HttpStatusPostRequest(str, hashMap, new ISHttpCallback() { // from class: com.example.is.model.SetKaoqinPlaceModel.2
            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onFailure(String str2) {
                iBaseCallBackWithListResultAndToastMsg.onFail(str2);
            }

            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onFailure(int i) {
                iBaseCallBackWithListResultAndToastMsg.onFail(i);
            }

            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onSuccess(String str2) {
                DakaMapJsonBean dakaMapJsonBean = (DakaMapJsonBean) new Gson().fromJson(str2, DakaMapJsonBean.class);
                if (dakaMapJsonBean == null || dakaMapJsonBean.getLplist() == null || dakaMapJsonBean.getLplist().size() <= 0) {
                    iBaseCallBackWithListResultAndToastMsg.onFail((int) R.string.toast_no_data);
                } else {
                    iBaseCallBackWithListResultAndToastMsg.onSuccess(dakaMapJsonBean.getLplist());
                }
            }
        });
    }
}