package cn.jpush.android.data;

import java.io.Serializable;

public class JPushConfig implements Serializable {
    private static final long serialVersionUID = -3135447319267244288L;
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;

    public String getMzAppId() {
        return this.e;
    }

    public String getMzAppKey() {
        return this.f;
    }

    public String getOppoAppId() {
        return this.c;
    }

    public String getOppoAppKey() {
        return this.b;
    }

    public String getOppoAppSecret() {
        return this.d;
    }

    public String getXmAppId() {
        return this.g;
    }

    public String getXmAppKey() {
        return this.h;
    }

    public String getjAppKey() {
        return this.a;
    }

    public void setMzAppId(String str) {
        this.e = str;
    }

    public void setMzAppKey(String str) {
        this.f = str;
    }

    public void setOppoAppId(String str) {
        this.c = str;
    }

    public void setOppoAppKey(String str) {
        this.b = str;
    }

    public void setOppoAppSecret(String str) {
        this.d = str;
    }

    public void setXmAppId(String str) {
        this.g = str;
    }

    public void setXmAppKey(String str) {
        this.h = str;
    }

    public void setjAppKey(String str) {
        this.a = str;
    }
}