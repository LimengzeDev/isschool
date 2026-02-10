package com.xckj.base.bean.dbbean;

public class DBAccount {
    private String encryptedPassword;
    private String ext;
    private String localHuanxinID;
    private String loginInputID;
    private String loginInterfaceIP;
    private String loginStyle;
    private String phoneNo;
    private String schoolID;
    private String schoolName;
    private String userHead;
    private String userID;
    private String userName;
    private String userPassword;
    private String userType;

    public DBAccount(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.localHuanxinID = str;
        this.userID = str2;
        this.schoolID = str3;
        this.userPassword = str4;
        this.schoolName = str5;
        this.userName = str6;
        this.userHead = str7;
        this.phoneNo = str8;
        this.userType = str9;
        this.loginStyle = str10;
        this.ext = str11;
        this.loginInputID = str12;
        this.loginInterfaceIP = str13;
        this.encryptedPassword = str14;
    }

    public DBAccount() {
    }

    public String getSchoolID() {
        return this.schoolID;
    }

    public void setSchoolID(String str) {
        this.schoolID = str;
    }

    public String getUserID() {
        return this.userID;
    }

    public void setUserID(String str) {
        this.userID = str;
    }

    public String getUserPassword() {
        return this.userPassword;
    }

    public void setUserPassword(String str) {
        this.userPassword = str;
    }

    public String getSchoolName() {
        return this.schoolName;
    }

    public void setSchoolName(String str) {
        this.schoolName = str;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public String getUserHead() {
        return this.userHead;
    }

    public void setUserHead(String str) {
        this.userHead = str;
    }

    public String getPhoneNo() {
        return this.phoneNo;
    }

    public void setPhoneNo(String str) {
        this.phoneNo = str;
    }

    public String getUserType() {
        return this.userType;
    }

    public void setUserType(String str) {
        this.userType = str;
    }

    public String getExt() {
        return this.ext;
    }

    public void setExt(String str) {
        this.ext = str;
    }

    public String getLocalHuanxinID() {
        return this.localHuanxinID;
    }

    public void setLocalHuanxinID(String str) {
        this.localHuanxinID = str;
    }

    public String getLoginStyle() {
        return this.loginStyle;
    }

    public void setLoginStyle(String str) {
        this.loginStyle = str;
    }

    public String getLoginInputID() {
        return this.loginInputID;
    }

    public void setLoginInputID(String str) {
        this.loginInputID = str;
    }

    public String getLoginInterfaceIP() {
        return this.loginInterfaceIP;
    }

    public void setLoginInterfaceIP(String str) {
        this.loginInterfaceIP = str;
    }

    public String getEncryptedPassword() {
        return this.encryptedPassword;
    }

    public void setEncryptedPassword(String str) {
        this.encryptedPassword = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            DBAccount dBAccount = (DBAccount) obj;
            return this.schoolID.equals(dBAccount.getSchoolID()) && this.userID.equals(dBAccount.getUserID());
        }
        return false;
    }
}