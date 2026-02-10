package com.example.is.bean.login;

import com.example.is.bean.jsonbean.ChangeSchoolJsonBean;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.tool.MDCodingUtil;
import java.util.ArrayList;

public class LoginResultInfoBean {
    private int advertId;
    private String advertshowUrl;
    private String autoLoginChat;
    private String btnColor;
    private ArrayList<ChangeSchoolJsonBean> changeSchoolList;
    private ArrayList<String> chatAd;
    private String chatAdStatus;
    private String chatID;
    private String chatName;
    private String chatPassword;
    private String chatPayMoney;
    private String chatPhoto;
    private String chatType;
    private String chatUserId;
    private String chatUserName;
    private boolean contactVisibility = true;
    private String encryptedPassword;
    private String groupId;
    private String homeUrl;
    private boolean isCompelUpdate;
    private boolean isNeedUpdate;
    private int isVip;
    private boolean loginFlag;
    private String loginInterfaceIP;
    private String logininputID;
    private String navicolor;
    private int needShowAdvert;
    private String password;
    private String phone;
    private String posname;
    private int repeatAdvert;
    private String schoolID;
    private String schoolIp;
    private String schoolName;
    private String token;
    private String updateUrl;
    private String userID;
    private String userImage;
    private String userName;
    private String userRight;
    private String userType;
    private String version;
    private long versionLastTime;
    private String versionPrompt;
    private String webServiceUrl;
    private String wxBindingImg;
    private String wxFlag;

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

    public String getLogininputID() {
        return this.logininputID;
    }

    public void setLogininputID(String str) {
        this.logininputID = str;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public String getEncryptedPassword() {
        if (IsStringUtil.isEmpty(this.encryptedPassword)) {
            if (IsStringUtil.isEmpty(this.password)) {
                return "";
            }
            return MDCodingUtil.md5Coding("isphone" + this.password);
        }
        return this.encryptedPassword;
    }

    public void setEncryptedPassword(String str) {
        this.encryptedPassword = str;
    }

    public String getPhone() {
        return this.phone;
    }

    public void setPhone(String str) {
        if (!IsStringUtil.isEmpty(str) && str.contains(",")) {
            this.phone = str.split(",")[0];
        } else {
            this.phone = str;
        }
    }

    public String getToken() {
        return this.token;
    }

    public void setToken(String str) {
        this.token = str;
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

    public String getUserType() {
        return this.userType;
    }

    public void setUserType(String str) {
        this.userType = str;
    }

    public String getUserImage() {
        return this.userImage;
    }

    public void setUserImage(String str) {
        this.userImage = str;
    }

    public String getSchoolName() {
        return this.schoolName;
    }

    public void setSchoolName(String str) {
        this.schoolName = str;
    }

    public String getSchoolIp() {
        return this.schoolIp;
    }

    public void setSchoolIp(String str) {
        this.schoolIp = str;
    }

    public String getLoginInterfaceIP() {
        return this.loginInterfaceIP;
    }

    public void setLoginInterfaceIP(String str) {
        this.loginInterfaceIP = str;
    }

    public String getUserRight() {
        return this.userRight;
    }

    public void setUserRight(String str) {
        this.userRight = str;
    }

    public String getWxBindingImg() {
        return this.wxBindingImg;
    }

    public void setWxBindingImg(String str) {
        this.wxBindingImg = str;
    }

    public String getWxFlag() {
        return this.wxFlag;
    }

    public void setWxFlag(String str) {
        this.wxFlag = str;
    }

    public String getNavicolor() {
        return this.navicolor;
    }

    public void setNavicolor(String str) {
        if ("0x1260a4".equals(str)) {
            this.navicolor = "0xc8dffc";
        } else if ("0x2C7BC5".equals(str)) {
            this.navicolor = "0xf2f6fe";
        } else if ("0x357ede".equals(str)) {
            this.navicolor = "0xc8dffc";
        } else if ("0x1260a4".equals(str)) {
            this.navicolor = "0xc8dffc";
        } else {
            this.navicolor = str;
        }
    }

    public String getBtnColor() {
        return this.btnColor;
    }

    public void setBtnColor(String str) {
        this.btnColor = str;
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
        return this.chatAdStatus;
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

    public String getChatID() {
        return this.chatID;
    }

    public void setChatID(String str) {
        this.chatID = str;
    }

    public String getChatName() {
        return this.chatName;
    }

    public void setChatName(String str) {
        this.chatName = str;
    }

    public String getVersion() {
        return this.version;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public String getVersionPrompt() {
        return this.versionPrompt;
    }

    public void setVersionPrompt(String str) {
        this.versionPrompt = str;
    }

    public String getUpdateUrl() {
        return this.updateUrl;
    }

    public void setUpdateUrl(String str) {
        this.updateUrl = str;
    }

    public boolean isNeedUpdate() {
        return this.isNeedUpdate;
    }

    public void setNeedUpdate(boolean z) {
        this.isNeedUpdate = z;
    }

    public boolean isCompelUpdate() {
        return this.isCompelUpdate;
    }

    public void setCompelUpdate(boolean z) {
        this.isCompelUpdate = z;
    }

    public String getChatUserName() {
        return this.chatUserName;
    }

    public void setChatUserName(String str) {
        this.chatUserName = str;
    }

    public String getChatUserId() {
        return this.chatUserId;
    }

    public void setChatUserId(String str) {
        this.chatUserId = str;
    }

    public String getChatPassword() {
        return this.chatPassword;
    }

    public void setChatPassword(String str) {
        this.chatPassword = str;
    }

    public String getChatPhoto() {
        return this.chatPhoto;
    }

    public void setChatPhoto(String str) {
        this.chatPhoto = str;
    }

    public boolean isLoginFlag() {
        return this.loginFlag;
    }

    public void setLoginFlag(boolean z) {
        this.loginFlag = z;
    }

    public int getIsVip() {
        return this.isVip;
    }

    public void setIsVip(int i) {
        this.isVip = i;
    }

    public String getWebServiceUrl() {
        return this.webServiceUrl;
    }

    public void setWebServiceUrl(String str) {
        this.webServiceUrl = str;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public void setGroupId(String str) {
        this.groupId = str;
    }

    public long getVersionLastTime() {
        return this.versionLastTime;
    }

    public void setVersionLastTime(long j) {
        this.versionLastTime = j;
    }

    public String getHomeUrl() {
        return this.homeUrl;
    }

    public void setHomeUrl(String str) {
        this.homeUrl = str;
    }

    public int getAdvertId() {
        return this.advertId;
    }

    public void setAdvertId(int i) {
        this.advertId = i;
    }

    public int isNeedShowAdvert() {
        return this.needShowAdvert;
    }

    public void setNeedShowAdvert(int i) {
        this.needShowAdvert = i;
    }

    public String getAdvertshowUrl() {
        return this.advertshowUrl;
    }

    public void setAdvertshowUrl(String str) {
        this.advertshowUrl = str;
    }

    public int isRepeatAdvert() {
        return this.repeatAdvert;
    }

    public void setRepeatAdvert(int i) {
        this.repeatAdvert = i;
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