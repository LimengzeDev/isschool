package com.example.is.model;

import android.app.Activity;
import android.os.Build;
import com.example.is.R;
import com.example.is.bean.jsonbean.GetKaoqinAllGroupsJsonBean;
import com.example.is.bean.jsonbean.GetKaoqinGroupsJsonBean;
import com.example.is.bean.jsonbean.IntFlagJsonBean;
import com.example.is.bean.jsonbean.UpdatePhoneIdJsonBean;
import com.example.is.model.IGetKaoqinGroupsModel;
import com.example.is.utils.net.http.ISHttpCallback;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xckj.base.base.IBaseModel;
import com.xckj.httplibrary.CommonHttpCallback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class GetKaoqinGroupsModel implements IGetKaoqinGroupsModel {
    private Activity mActivity;

    public GetKaoqinGroupsModel(Activity activity) {
        this.mActivity = activity;
    }

    @Override // com.example.is.model.IGetKaoqinGroupsModel
    public void requestGetKaoqinGroups(String str, Map<String, Object> map, final IBaseModel.IBaseCallBackWithMapResultAndToastMsg iBaseCallBackWithMapResultAndToastMsg) {
        HashMap hashMap = new HashMap();
        hashMap.put("userid", String.valueOf(map.get("userid")));
        hashMap.put("sl_id", String.valueOf(map.get("sl_id")));
        ISHttpUtils.HttpStatusPostRequest(str, hashMap, new ISHttpCallback() { // from class: com.example.is.model.GetKaoqinGroupsModel.1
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
                GetKaoqinGroupsJsonBean getKaoqinGroupsJsonBean = (GetKaoqinGroupsJsonBean) new Gson().fromJson(str2, GetKaoqinGroupsJsonBean.class);
                HashMap hashMap2 = new HashMap();
                hashMap2.put("isadmin", getKaoqinGroupsJsonBean.getIsadmin());
                hashMap2.put("group_list", getKaoqinGroupsJsonBean.getList());
                iBaseCallBackWithMapResultAndToastMsg.onSuccess(hashMap2);
            }
        });
    }

    @Override // com.example.is.model.IGetKaoqinGroupsModel
    public void requestGetAllKaoqinGroups(String str, Map<String, Object> map, final IBaseModel.IBaseCallBackWithListResultAndToastMsg<GetKaoqinAllGroupsJsonBean> iBaseCallBackWithListResultAndToastMsg) {
        HashMap hashMap = new HashMap();
        hashMap.put("userid", String.valueOf(map.get("userid")));
        hashMap.put("sl_id", String.valueOf(map.get("sl_id")));
        ISHttpUtils.HttpStatusPostRequest(str, hashMap, new ISHttpCallback() { // from class: com.example.is.model.GetKaoqinGroupsModel.2
            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onFailure(String str2) {
                iBaseCallBackWithListResultAndToastMsg.onFail(str2);
            }

            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onFailure(int i) {
                iBaseCallBackWithListResultAndToastMsg.onFail(i);
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [com.example.is.model.GetKaoqinGroupsModel$2$1] */
            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onSuccess(String str2) {
                iBaseCallBackWithListResultAndToastMsg.onSuccess((ArrayList) new Gson().fromJson(str2, new TypeToken<ArrayList<GetKaoqinAllGroupsJsonBean>>() { // from class: com.example.is.model.GetKaoqinGroupsModel.2.1
                }.getType()));
            }
        });
    }

    @Override // com.example.is.model.IGetKaoqinGroupsModel
    public void checkPhoneId(String str, Map<String, Object> map, final IGetKaoqinGroupsModel.CheckPhoneIdCallBack checkPhoneIdCallBack) {
        ISHttpUtils.post(str, null, map, new CommonHttpCallback<String>() { // from class: com.example.is.model.GetKaoqinGroupsModel.3
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                checkPhoneIdCallBack.onSuccess((UpdatePhoneIdJsonBean) new Gson().fromJson(str2, UpdatePhoneIdJsonBean.class));
            }

            public void onFail(String str2, String str3) {
                checkPhoneIdCallBack.onFail();
            }

            public void onFail(int i, String str2) {
                checkPhoneIdCallBack.onFail();
            }
        }, new Object[0]);
    }

    @Override // com.example.is.model.IGetKaoqinGroupsModel
    public void updatePhoneId(String str, Map<String, Object> map, final IBaseModel.IBaseCallBackToastMsg iBaseCallBackToastMsg) {
        ISHttpUtils.post(str, null, map, new CommonHttpCallback<String>() { // from class: com.example.is.model.GetKaoqinGroupsModel.4
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                UpdatePhoneIdJsonBean updatePhoneIdJsonBean = (UpdatePhoneIdJsonBean) new Gson().fromJson(str2, UpdatePhoneIdJsonBean.class);
                iBaseCallBackToastMsg.onSuccess();
            }

            public void onFail(String str2, String str3) {
                iBaseCallBackToastMsg.onFail(str2);
            }

            public void onFail(int i, String str2) {
                iBaseCallBackToastMsg.onFail(i);
            }
        }, new Object[0]);
    }

    @Override // com.example.is.model.IGetKaoqinGroupsModel
    public void requestPhoneId(String str, Map<String, Object> map, final IBaseModel.IBaseCallBackToastMsg iBaseCallBackToastMsg) {
        String str2;
        if (Build.MODEL == null) {
            str2 = this.mActivity.getString(R.string.unknown_device);
        } else if (Build.MANUFACTURER == null) {
            str2 = Build.MODEL;
        } else if (Build.MODEL.contains(Build.MANUFACTURER)) {
            str2 = Build.MODEL;
        } else {
            str2 = Build.MANUFACTURER + " " + Build.MODEL;
        }
        map.put("phoneType", str2);
        ISHttpUtils.post(str, null, map, new CommonHttpCallback<String>() { // from class: com.example.is.model.GetKaoqinGroupsModel.5
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str3) {
                IntFlagJsonBean intFlagJsonBean = (IntFlagJsonBean) new Gson().fromJson(str3, IntFlagJsonBean.class);
                if ("1".equals(intFlagJsonBean.getFlag())) {
                    iBaseCallBackToastMsg.onSuccess();
                } else {
                    iBaseCallBackToastMsg.onFail(intFlagJsonBean.getMsg());
                }
            }

            public void onFail(String str3, String str4) {
                iBaseCallBackToastMsg.onFail(str3);
            }

            public void onFail(int i, String str3) {
                iBaseCallBackToastMsg.onFail(i);
            }
        }, new Object[0]);
    }
}