package com.example.is.bean.jsonbean;

import com.alipay.sdk.cons.c;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

public class JpushActivityJsonBean {
    @SerializedName("module")
    private String module;
    @SerializedName("params")
    private ArrayList<ParamsJsonBean> params;

    public String getModule() {
        return this.module;
    }

    public void setModule(String str) {
        this.module = str;
    }

    public ArrayList<ParamsJsonBean> getParams() {
        return this.params;
    }

    public void setParams(ArrayList<ParamsJsonBean> arrayList) {
        this.params = arrayList;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class ParamsJsonBean {
        @SerializedName(c.e)
        private String name;
        @SerializedName("param")
        private String param;

        public ParamsJsonBean() {
        }

        public String getName() {
            String str = this.name;
            return str == null ? "" : str;
        }

        public void setName(String str) {
            this.name = str;
        }

        public String getParam() {
            String str = this.param;
            return str == null ? "" : str;
        }

        public void setParam(String str) {
            this.param = str;
        }
    }
}