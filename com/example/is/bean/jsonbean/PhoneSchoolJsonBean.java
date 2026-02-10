package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class PhoneSchoolJsonBean {
    @SerializedName("sl_id")
    private String schoolId;
    @SerializedName("cs_name")
    private String schoolName;

    public PhoneSchoolJsonBean() {
    }

    public PhoneSchoolJsonBean(String str, String str2) {
        this.schoolName = str;
        this.schoolId = str2;
    }

    public String getSchoolName() {
        return this.schoolName;
    }

    public void setSchoolName(String str) {
        this.schoolName = str;
    }

    public String getSchoolId() {
        return this.schoolId;
    }

    public void setSchoolId(String str) {
        this.schoolId = str;
    }

    public String toString() {
        return this.schoolName;
    }
}