package com.example.is.model;

import com.alipay.sdk.util.l;
import com.example.is.bean.jsonbean.FlagJsonBean;
import com.example.is.utils.net.http.ISHttpUtils;
import com.example.is.utils.thirdparty.pay.ISPayConstant;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xckj.base.base.IBaseModel;
import com.xckj.httplibrary.CommonHttpCallback;
import java.util.HashMap;
import java.util.Map;

public class PayJifenModel implements IPayJifenModel {
    @Override // com.example.is.model.IPayJifenModel
    public void paySuccAndAddJifen(String str, Map<String, Object> map, final IBaseModel.IBaseCallBack iBaseCallBack) {
        HashMap hashMap = new HashMap();
        hashMap.put("u_uuid", String.valueOf(map.get("u_uuid")));
        hashMap.put("ir_price", String.valueOf(map.get("ir_price")));
        hashMap.put("ir_num", String.valueOf(map.get("ir_num")));
        hashMap.put("ir_type", String.valueOf(map.get("ir_type")));
        hashMap.put("appname", String.valueOf(map.get("appname")));
        ISHttpUtils.post(str, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.model.PayJifenModel.1
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            public void onSuccess(String str2) {
                if (((FlagJsonBean) new Gson().fromJson(str2, FlagJsonBean.class)).isFlag()) {
                    iBaseCallBack.onSuccess();
                } else {
                    iBaseCallBack.onFail();
                }
            }

            public void onFail(String str2, String str3) {
                iBaseCallBack.onFail();
            }

            public void onFail(int i, String str2) {
                iBaseCallBack.onFail();
            }
        }, new Object[0]);
    }

    @Override // com.example.is.model.IPayJifenModel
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
        ISHttpUtils.post(str, null, hashMap, new CommonHttpCallback<String>() { // from class: com.example.is.model.PayJifenModel.2
            public void onCancelled() {
            }

            public void onFinish() {
            }

            public void onProgress(double d) {
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [com.example.is.model.PayJifenModel$2$1] */
            /* JADX WARN: Type inference failed for: r2v0, types: [com.example.is.model.PayJifenModel$2$2] */
            public void onSuccess(String str2) {
                char c;
                Gson gson = new Gson();
                Map map2 = (Map) gson.fromJson(str2, new TypeToken<Map<String, String>>() { // from class: com.example.is.model.PayJifenModel.2.1
                }.getType());
                Map map3 = (Map) gson.fromJson((String) map2.get("attach"), new TypeToken<Map<String, String>>() { // from class: com.example.is.model.PayJifenModel.2.2
                }.getType());
                HashMap hashMap2 = new HashMap();
                hashMap2.put("payresult", map2.get(l.c));
                String valueOf = String.valueOf(map.get("payfor"));
                int hashCode = valueOf.hashCode();
                if (hashCode != 84989) {
                    if (hashCode == 2187568 && valueOf.equals(ISPayConstant.PAY_FOR_GIFT)) {
                        c = 1;
                    }
                    c = 65535;
                } else {
                    if (valueOf.equals(ISPayConstant.PAY_FOR_VIP)) {
                        c = 0;
                    }
                    c = 65535;
                }
                if (c == 0) {
                    hashMap2.put("rp_id", (String) map3.get("tradeno"));
                }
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