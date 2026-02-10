package com.alipay.sdk.app;

import com.amap.api.services.core.AMapException;
import com.company.NetSDK.NET_EM_CFG_OPERATE_TYPE;

public enum k {
    SUCCEEDED(9000, "处理成功"),
    FAILED(AMapException.CODE_AMAP_SHARE_LICENSE_IS_EXPIRED, "系统繁忙，请稍后再试"),
    CANCELED(6001, "用户取消"),
    NETWORK_ERROR(6002, "网络连接异常"),
    PARAMS_ERROR(AMapException.CODE_AMAP_SHARE_FAILURE, "参数错误"),
    DOUBLE_REQUEST(5000, "重复请求"),
    PAY_WAITTING(NET_EM_CFG_OPERATE_TYPE.NET_EM_CFG_CASCADE_LIGHT, "支付结果确认中");
    
    private int h;
    private String i;

    k(int i, String str) {
        this.h = i;
        this.i = str;
    }

    public void a(int i) {
        this.h = i;
    }

    public int a() {
        return this.h;
    }

    public void a(String str) {
        this.i = str;
    }

    public String b() {
        return this.i;
    }

    public static k b(int i) {
        if (i != 4001) {
            if (i != 5000) {
                if (i != 8000) {
                    if (i != 9000) {
                        if (i != 6001) {
                            if (i == 6002) {
                                return NETWORK_ERROR;
                            }
                            return FAILED;
                        }
                        return CANCELED;
                    }
                    return SUCCEEDED;
                }
                return PAY_WAITTING;
            }
            return DOUBLE_REQUEST;
        }
        return PARAMS_ERROR;
    }
}