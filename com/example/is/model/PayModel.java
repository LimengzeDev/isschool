package com.example.is.model;

import com.alipay.sdk.util.l;
import com.example.is.utils.net.http.ISHttpUtils;
import com.example.is.utils.thirdparty.pay.ISPayConstant;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xckj.base.base.IBaseModel;
import com.xckj.httplibrary.CommonHttpCallback;
import java.util.HashMap;
import java.util.Map;

public class PayModel implements IPayModel {
    @Override // com.example.is.model.IPayModel
    public void createOrder(String str, final Map<String, Object> map, final IBaseModel.IBaseCallBackWithMapResult iBaseCallBackWithMapResult) {
        HashMap hashMap = new HashMap();
        hashMap.put("payname", String.valueOf(map.get("payname")));
        hashMap.put("appname", String.valueOf(map.get("appname")));
        hashMap.put("sl_id", String.valueOf(map.get("sl_id")));
        hashMap.put("schoolname", String.valueOf(map.get("schoolname")));
        hashMap.put("userid", String.valueOf(map.get("userid")));
        hashMap.put("money", String.valueOf(map.get("money")));
        hashMap.put("version", String.valueOf(map.get("version")));
        hashMap.put("paytype", String.valueOf(map.get("paytype")));
        hashMap.put("payfor", String.valueOf(map.get("payfor")));
        hashMap.put("attach", String.valueOf(map.get("attach")));
        ISHttpUtils.post(str, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.model.PayModel.1
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [com.example.is.model.PayModel$1$1] */
            public void onSuccess(String str2) {
                String str3;
                Map map2 = (Map) new Gson().fromJson(str2, new TypeToken<Map<String, String>>() { // from class: com.example.is.model.PayModel.1.1
                }.getType());
                if (map2 == null) {
                    iBaseCallBackWithMapResult.onFail();
                    return;
                }
                HashMap hashMap2 = new HashMap();
                hashMap2.put("payresult", map2.get(l.c));
                String valueOf = String.valueOf(map.get("payfor"));
                int hashCode = valueOf.hashCode();
                if (hashCode != 84989) {
                    if (hashCode == 2187568) {
                        str3 = ISPayConstant.PAY_FOR_GIFT;
                    }
                    iBaseCallBackWithMapResult.onSuccess(hashMap2);
                }
                str3 = ISPayConstant.PAY_FOR_VIP;
                valueOf.equals(str3);
                iBaseCallBackWithMapResult.onSuccess(hashMap2);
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