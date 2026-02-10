package cn.jpush.android.api;

import java.io.Serializable;
import java.util.Map;
import java.util.Set;

public class JPushMessage implements Serializable {
    private static final long serialVersionUID = 1;
    private String a;
    private Set<String> b;
    private Map<String, Object> c;
    private String d;
    private int e;
    private boolean f;
    private boolean g;
    private int h;
    private String i;

    public String getAlias() {
        return this.a;
    }

    public String getCheckTag() {
        return this.d;
    }

    public int getErrorCode() {
        return this.e;
    }

    public String getMobileNumber() {
        return this.i;
    }

    public Map<String, Object> getPros() {
        return this.c;
    }

    public int getSequence() {
        return this.h;
    }

    public boolean getTagCheckStateResult() {
        return this.f;
    }

    public Set<String> getTags() {
        return this.b;
    }

    public boolean isTagCheckOperator() {
        return this.g;
    }

    public void setAlias(String str) {
        this.a = str;
    }

    public void setCheckTag(String str) {
        this.d = str;
    }

    public void setErrorCode(int i) {
        this.e = i;
    }

    public void setMobileNumber(String str) {
        this.i = str;
    }

    public void setPros(Map<String, Object> map) {
        this.c = map;
    }

    public void setSequence(int i) {
        this.h = i;
    }

    public void setTagCheckOperator(boolean z) {
        this.g = z;
    }

    public void setTagCheckStateResult(boolean z) {
        this.f = z;
    }

    public void setTags(Set<String> set) {
        this.b = set;
    }

    public String toString() {
        return "JPushMessage{alias='" + this.a + "', tags=" + this.b + ", pros=" + this.c + ", checkTag='" + this.d + "', errorCode=" + this.e + ", tagCheckStateResult=" + this.f + ", isTagCheckOperator=" + this.g + ", sequence=" + this.h + ", mobileNumber=" + this.i + '}';
    }
}