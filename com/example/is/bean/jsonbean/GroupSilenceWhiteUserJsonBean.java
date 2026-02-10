package com.example.is.bean.jsonbean;

import com.example.is.bean.jsonbean.ChatGroupDetailsJsonBean;
import com.google.gson.annotations.SerializedName;
import com.xckj.base.Utils.BaseStringUtil;

public class GroupSilenceWhiteUserJsonBean {
    @SerializedName("badgeColor")
    private int badgeColor;
    @SerializedName("badgeText")
    private String badgeText;
    @SerializedName("chatroomid")
    private String chatroomid;
    private String initialLetter;
    @SerializedName("isSelect")
    private boolean isSelect;
    @SerializedName("nickname")
    private String nickname;
    @SerializedName("photo")
    private String photo;
    private String pinyin;
    @SerializedName("reguserid")
    private String reguserid;

    public GroupSilenceWhiteUserJsonBean() {
    }

    public GroupSilenceWhiteUserJsonBean(ChatGroupDetailsJsonBean.GroupUserJsonBean groupUserJsonBean) {
        this.badgeColor = BaseStringUtil.getColorByString(groupUserJsonBean.getBadgeColor());
        this.chatroomid = groupUserJsonBean.getChatroomid();
        this.reguserid = groupUserJsonBean.getReguserid();
        this.nickname = groupUserJsonBean.getNickname();
        this.photo = groupUserJsonBean.getPhoto();
        this.badgeText = groupUserJsonBean.getBadgeText();
        this.isSelect = groupUserJsonBean.getWhiteList() == 1;
    }

    public String getChatroomid() {
        return this.chatroomid;
    }

    public void setChatroomid(String str) {
        this.chatroomid = str;
    }

    public String getReguserid() {
        return this.reguserid;
    }

    public void setReguserid(String str) {
        this.reguserid = str;
    }

    public String getNickname() {
        return this.nickname;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public String getPhoto() {
        return this.photo;
    }

    public void setPhoto(String str) {
        this.photo = str;
    }

    public String getBadgeText() {
        return this.badgeText;
    }

    public void setBadgeText(String str) {
        this.badgeText = str;
    }

    public int getBadgeColor() {
        return this.badgeColor;
    }

    public void setBadgeColor(int i) {
        this.badgeColor = i;
    }

    public boolean getIsSelect() {
        return this.isSelect;
    }

    public void setIsSelect(boolean z) {
        this.isSelect = z;
    }

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setSelect(boolean z) {
        this.isSelect = z;
    }

    public String getPinyin() {
        return this.pinyin;
    }

    public void setPinyin(String str) {
        this.pinyin = str;
    }

    public String getInitialLetter() {
        return this.initialLetter;
    }

    public void setInitialLetter(String str) {
        this.initialLetter = str;
    }
}