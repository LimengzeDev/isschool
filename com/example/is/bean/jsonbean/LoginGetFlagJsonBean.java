package com.example.is.bean.jsonbean;

import cn.jpush.android.api.JThirdPlatFormInterface;
import com.alipay.sdk.util.l;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

public class LoginGetFlagJsonBean {
    @SerializedName("flag")
    private String flag;
    @SerializedName("msg")
    private String msg;
    @SerializedName(l.c)
    private ArrayList<LoginUserInfoBean> result;
    @SerializedName(JThirdPlatFormInterface.KEY_TOKEN)
    private String token;

    public String getFlag() {
        return this.flag;
    }

    public void setFlag(String str) {
        this.flag = str;
    }

    public String getToken() {
        return this.token;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public ArrayList<LoginUserInfoBean> getResult() {
        return this.result;
    }

    public void setResult(ArrayList<LoginUserInfoBean> arrayList) {
        this.result = arrayList;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class LoginUserInfoBean {
        @SerializedName("mixPassword")
        private String mixPassword;
        @SerializedName("schoolid")
        private String schoolid;
        @SerializedName("schoolname")
        private String schoolname;
        @SerializedName("tel")
        private String tel;
        @SerializedName("userid")
        private String userid;
        @SerializedName("username")
        private String username;
        @SerializedName("usertype")
        private String usertype;
        @SerializedName("webServerHttp")
        private String webServerHttp;

        public LoginUserInfoBean() {
        }

        public String getSchoolid() {
            return this.schoolid;
        }

        public void setSchoolid(String str) {
            this.schoolid = str;
        }

        public String getSchoolname() {
            return this.schoolname;
        }

        public void setSchoolname(String str) {
            this.schoolname = str;
        }

        public String getUserid() {
            return this.userid;
        }

        public void setUserid(String str) {
            this.userid = str;
        }

        public String getUsername() {
            return this.username;
        }

        public void setUsername(String str) {
            this.username = str;
        }

        public String getUsertype() {
            return this.usertype;
        }

        public void setUsertype(String str) {
            this.usertype = str;
        }

        public String getTel() {
            return this.tel;
        }

        public void setTel(String str) {
            this.tel = str;
        }

        public String getWebServerHttp() {
            return this.webServerHttp;
        }

        public void setWebServerHttp(String str) {
            this.webServerHttp = str;
        }

        public String getMixPassword() {
            return this.mixPassword;
        }

        public void setMixPassword(String str) {
            this.mixPassword = str;
        }
    }
}