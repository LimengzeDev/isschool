package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

public class LoginConfigJsonBean {
    @SerializedName("adList")
    private ArrayList<AdvertJsonBean> adList;
    @SerializedName("autoLoginChat")
    private String autoLoginChat;
    @SerializedName("btnColor")
    private String btnColor;
    @SerializedName("userSwitch")
    private ArrayList<ChangeSchoolJsonBean> changeSchoolList;
    @SerializedName("chatAd")
    private ArrayList<String> chatAd;
    @SerializedName("chatAdStatus")
    private String chatAdStatus;
    @SerializedName("chatPayMoney")
    private String chatPayMoney;
    @SerializedName("appphoto")
    private String chatPhoto;
    @SerializedName("chatType")
    private String chatType;
    @SerializedName("installtype")
    private int compelUpdate;
    @SerializedName("phoneFlag")
    private boolean contactVisibility = true;
    @SerializedName("webserverhttp")
    private String everySchoolIp;
    @SerializedName("groupid")
    private String groupid;
    @SerializedName("mainUrl")
    private String homeUrl;
    @SerializedName("vip")
    private String isVip;
    @SerializedName("language")
    private String language;
    @SerializedName("yearColor")
    private String naviColor;
    @SerializedName("phone")
    private String phone;
    @SerializedName("photo")
    private String photo;
    @SerializedName("posname")
    private String posname;
    @SerializedName("flag")
    private String resultFlag;
    @SerializedName("rigthid")
    private String rightId;
    @SerializedName("sl_name")
    private String schoolName;
    @SerializedName("testversion")
    private String testVersion;
    @SerializedName("username")
    private String userName;
    @SerializedName("usertype")
    private String userType;
    @SerializedName("version")
    private String version;
    @SerializedName("wxheadimgurl")
    private String wxHeadImageUrl;
    @SerializedName("wxflag")
    private String wxflag;

    public String getResultFlag() {
        return this.resultFlag;
    }

    public void setResultFlag(String str) {
        this.resultFlag = str;
    }

    public String getIsVip() {
        return this.isVip;
    }

    public void setIsVip(String str) {
        this.isVip = str;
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

    public String getPosname() {
        return this.posname;
    }

    public void setPosname(String str) {
        this.posname = str;
    }

    public String getWxHeadImageUrl() {
        return this.wxHeadImageUrl;
    }

    public void setWxHeadImageUrl(String str) {
        this.wxHeadImageUrl = str;
    }

    public String getWxflag() {
        return this.wxflag;
    }

    public void setWxflag(String str) {
        this.wxflag = str;
    }

    public String getRightId() {
        return this.rightId;
    }

    public void setRightId(String str) {
        this.rightId = str;
    }

    public String getNaviColor() {
        return this.naviColor;
    }

    public void setNaviColor(String str) {
        this.naviColor = str;
    }

    public String getBtnColor() {
        return this.btnColor;
    }

    public void setBtnColor(String str) {
        this.btnColor = str;
    }

    public String getEverySchoolIp() {
        return this.everySchoolIp;
    }

    public void setEverySchoolIp(String str) {
        this.everySchoolIp = str;
    }

    public String getUserType() {
        return this.userType;
    }

    public void setUserType(String str) {
        this.userType = str;
    }

    public String getPhoto() {
        return this.photo;
    }

    public void setPhoto(String str) {
        this.photo = str;
    }

    public String getVersion() {
        return this.version;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public String getTestVersion() {
        return this.testVersion;
    }

    public void setTestVersion(String str) {
        this.testVersion = str;
    }

    public String getChatPhoto() {
        return this.chatPhoto;
    }

    public int getCompelUpdate() {
        return this.compelUpdate;
    }

    public void setCompelUpdate(int i) {
        this.compelUpdate = i;
    }

    public void setChatPhoto(String str) {
        this.chatPhoto = str;
    }

    public String getGroupid() {
        return this.groupid;
    }

    public void setGroupid(String str) {
        this.groupid = str;
    }

    public String getLanguage() {
        return this.language;
    }

    public void setLanguage(String str) {
        this.language = str;
    }

    public String getPhone() {
        return this.phone;
    }

    public void setPhone(String str) {
        this.phone = str;
    }

    public String getChatType() {
        return this.chatType;
    }

    public void setChatType(String str) {
        this.chatType = str;
    }

    public ArrayList<String> getChatAd() {
        return this.chatAd;
    }

    public void setChatAd(ArrayList<String> arrayList) {
        this.chatAd = arrayList;
    }

    public String getChatAdStatus() {
        String str = this.chatAdStatus;
        return str == null ? "" : str;
    }

    public void setChatAdStatus(String str) {
        this.chatAdStatus = str;
    }

    public String getAutoLoginChat() {
        return this.autoLoginChat;
    }

    public void setAutoLoginChat(String str) {
        this.autoLoginChat = str;
    }

    public String getChatPayMoney() {
        return this.chatPayMoney;
    }

    public void setChatPayMoney(String str) {
        this.chatPayMoney = str;
    }

    public String getHomeUrl() {
        return this.homeUrl;
    }

    public void setHomeUrl(String str) {
        this.homeUrl = str;
    }

    public ArrayList<AdvertJsonBean> getAdList() {
        return this.adList;
    }

    public void setAdList(ArrayList<AdvertJsonBean> arrayList) {
        this.adList = arrayList;
    }

    public boolean getContactVisibility() {
        return this.contactVisibility;
    }

    public void setContactVisibility(boolean z) {
        this.contactVisibility = z;
    }

    public ArrayList<ChangeSchoolJsonBean> getChangeSchoolList() {
        return this.changeSchoolList;
    }

    public void setChangeSchoolList(ArrayList<ChangeSchoolJsonBean> arrayList) {
        this.changeSchoolList = arrayList;
    }
}