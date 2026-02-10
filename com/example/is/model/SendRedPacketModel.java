package com.example.is.model;

import com.alipay.sdk.util.l;
import com.example.is.utils.net.http.ISHttpUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xckj.base.base.IBaseModel;
import com.xckj.httplibrary.CommonHttpCallback;
import com.xckj.httplibrary.RequestConfig;
import java.util.HashMap;
import java.util.Map;

public class SendRedPacketModel implements ISendRedPacketModel {
    @Override // com.example.is.model.ISendRedPacketModel
    public void sendRedPacket(String str, Map<String, Object> map, final IBaseModel.IBaseCallBackWithMapResult iBaseCallBackWithMapResult) {
        RequestConfig requestConfig = new RequestConfig();
        requestConfig.setCacheTime(10000);
        ISHttpUtils.post(str, null, map, new CommonHttpCallback<String>() { // from class: com.example.is.model.SendRedPacketModel.1
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [com.example.is.model.SendRedPacketModel$1$1] */
            /* JADX WARN: Type inference failed for: r2v0, types: [com.example.is.model.SendRedPacketModel$1$2] */
            public void onSuccess(String str2) {
                Gson gson = new Gson();
                Map map2 = (Map) gson.fromJson(str2, new TypeToken<Map<String, String>>() { // from class: com.example.is.model.SendRedPacketModel.1.1
                }.getType());
                if (map2 == null) {
                    iBaseCallBackWithMapResult.onFail();
                    return;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("payresult", map2.get(l.c));
                hashMap.put("rp_id", (String) ((Map) gson.fromJson((String) map2.get("attach"), new TypeToken<Map<String, String>>() { // from class: com.example.is.model.SendRedPacketModel.1.2
                }.getType())).get("tradeno"));
                iBaseCallBackWithMapResult.onSuccess(hashMap);
            }

            public void onFail(String str2, String str3) {
                iBaseCallBackWithMapResult.onFail();
            }

            public void onFail(int i, String str2) {
                iBaseCallBackWithMapResult.onFail();
            }
        }, requestConfig);
    }
}