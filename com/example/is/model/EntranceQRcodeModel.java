package com.example.is.model;

import com.example.is.R;
import com.example.is.bean.jsonbean.EntranceQRcodeJsonBean;
import com.example.is.model.IEntranceQRcodeModel;
import com.example.is.utils.net.http.ISHttpCallback;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.gson.Gson;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import java.util.HashMap;
import java.util.Map;

public class EntranceQRcodeModel implements IEntranceQRcodeModel {
    @Override // com.example.is.model.IEntranceQRcodeModel
    public void getEntranceQRcode(String str, Map<String, String> map, final IEntranceQRcodeModel.getEntranceQRcodeCallBack getentranceqrcodecallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("sl_id", String.valueOf(map.get("sl_id")));
        hashMap.put("userid", String.valueOf(map.get("userid")));
        ISHttpUtils.HttpStatusPostRequest(str, hashMap, new ISHttpCallback() { // from class: com.example.is.model.EntranceQRcodeModel.1
            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onFailure(String str2) {
                getentranceqrcodecallback.onFail(str2);
            }

            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onFailure(int i) {
                getentranceqrcodecallback.onFail(i);
            }

            @Override // com.example.is.utils.net.http.ISHttpCallback
            public void onSuccess(String str2) {
                EntranceQRcodeJsonBean entranceQRcodeJsonBean = (EntranceQRcodeJsonBean) new Gson().fromJson(str2, EntranceQRcodeJsonBean.class);
                if (IsStringUtil.isEmpty(entranceQRcodeJsonBean.getImg()) || IsStringUtil.isEmpty(entranceQRcodeJsonBean.getImgType())) {
                    getentranceqrcodecallback.onFail(R.string.toast_no_data);
                } else if (IEntranceQRcodeModel.IMG_TYPE_BASE64.equals(entranceQRcodeJsonBean.getImgType())) {
                    getentranceqrcodecallback.onSuccessWithBase64(entranceQRcodeJsonBean.getImg());
                } else if ("url".equals(entranceQRcodeJsonBean.getImgType())) {
                    String formatEncode = BaseStringUtil.formatEncode(entranceQRcodeJsonBean.getImg());
                    if (IsStringUtil.isEmpty(formatEncode)) {
                        getentranceqrcodecallback.onFail(R.string.toast_no_data);
                    } else {
                        getentranceqrcodecallback.onSuccessWithUrl(formatEncode);
                    }
                } else {
                    getentranceqrcodecallback.onFail(2131821503);
                }
            }
        });
    }
}