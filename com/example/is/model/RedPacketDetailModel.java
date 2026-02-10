package com.example.is.model;

import com.example.is.bean.jsonbean.RedPacketDetailJsonBean;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.gson.Gson;
import com.xckj.base.base.IBaseModel;
import com.xckj.httplibrary.CommonHttpCallback;
import java.util.HashMap;
import java.util.Map;

public class RedPacketDetailModel implements IRedPacketDetailModel {
    @Override // com.example.is.model.IRedPacketDetailModel
    public void getRedPacketDetail(String str, Map<String, Object> map, final IBaseModel.IBaseCallBackWithMapResult iBaseCallBackWithMapResult) {
        ISHttpUtils.post(str, null, map, new CommonHttpCallback<String>() { // from class: com.example.is.model.RedPacketDetailModel.1
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                try {
                    RedPacketDetailJsonBean redPacketDetailJsonBean = (RedPacketDetailJsonBean) new Gson().fromJson(str2.replaceAll("\"redPacketDetail\":\"\"", "\"redPacketDetail\":null"), RedPacketDetailJsonBean.class);
                    HashMap hashMap = new HashMap();
                    hashMap.put("grab_list", redPacketDetailJsonBean.getList());
                    hashMap.put("all_detail", redPacketDetailJsonBean.getRedPacket());
                    hashMap.put("grab_detail", redPacketDetailJsonBean.getRedPacketDetail());
                    iBaseCallBackWithMapResult.onSuccess(hashMap);
                } catch (Exception e) {
                    e.printStackTrace();
                    iBaseCallBackWithMapResult.onFail();
                }
            }

            public void onFail(String str2, String str3) {
                iBaseCallBackWithMapResult.onFail();
            }

            public void onFail(int i, String str2) {
                iBaseCallBackWithMapResult.onFail();
            }
        }, new Object[0]);
    }
}