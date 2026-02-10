package com.example.is.bean.setting;

public class ContactSchool {
    private String schoolName;
    private String schoolid;

    public ContactSchool(String str, String str2) {
        this.schoolid = str;
        this.schoolName = str2;
    }

    public String getSchoolid() {
        return this.schoolid;
    }

    public void setSchoolid(String str) {
        this.schoolid = str;
    }

    public String getSchoolName() {
        return this.schoolName;
    }

    public void setSchoolName(String str) {
        this.schoolName = str;
    }
}