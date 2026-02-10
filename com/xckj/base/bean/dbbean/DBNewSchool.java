package com.xckj.base.bean.dbbean;

public class DBNewSchool {
    private String cs_name;
    private String sl_id;

    public DBNewSchool(String str, String str2) {
        this.sl_id = str;
        this.cs_name = str2;
    }

    public String getCs_name() {
        return this.cs_name;
    }

    public void setCs_name(String str) {
        this.cs_name = str;
    }

    public String getSl_id() {
        return this.sl_id;
    }

    public void setSl_id(String str) {
        this.sl_id = str;
    }

    public String toString() {
        return this.cs_name;
    }
}