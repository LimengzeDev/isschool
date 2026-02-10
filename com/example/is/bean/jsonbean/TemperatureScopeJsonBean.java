package com.example.is.bean.jsonbean;

import cn.jpush.android.api.JThirdPlatFormInterface;
import com.alipay.sdk.util.l;
import com.google.gson.annotations.SerializedName;

public class TemperatureScopeJsonBean {
    @SerializedName(JThirdPlatFormInterface.KEY_CODE)
    private String code;
    @SerializedName("msg")
    private String msg;
    @SerializedName(l.c)
    private TemperatureScopeJsonbean result;

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public TemperatureScopeJsonbean getResult() {
        return this.result;
    }

    public void setResult(TemperatureScopeJsonbean temperatureScopeJsonbean) {
        this.result = temperatureScopeJsonbean;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class TemperatureScopeJsonbean {
        @SerializedName("maxTemperatureRange")
        private String maxTemperatureRange;
        @SerializedName("minTemperatureRange")
        private String minTemperatureRange;
        @SerializedName("threshold")
        private String threshold;

        public TemperatureScopeJsonbean() {
        }

        public String getThreshold() {
            return this.threshold;
        }

        public void setThreshold(String str) {
            this.threshold = str;
        }

        public String getMinTemperatureRange() {
            return this.minTemperatureRange;
        }

        public void setMinTemperatureRange(String str) {
            this.minTemperatureRange = str;
        }

        public String getMaxTemperatureRange() {
            return this.maxTemperatureRange;
        }

        public void setMaxTemperatureRange(String str) {
            this.maxTemperatureRange = str;
        }
    }
}