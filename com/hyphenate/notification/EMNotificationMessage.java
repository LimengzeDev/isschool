package com.hyphenate.notification;

import android.os.Parcel;
import android.os.Parcelable;

public class EMNotificationMessage implements Parcelable {
    public static final Parcelable.Creator<EMNotificationMessage> CREATOR = new Parcelable.Creator<EMNotificationMessage>() { // from class: com.hyphenate.notification.EMNotificationMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EMNotificationMessage createFromParcel(Parcel parcel) {
            return new EMNotificationMessage(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EMNotificationMessage[] newArray(int i) {
            return new EMNotificationMessage[i];
        }
    };
    int badgeAdd;
    String badgeClass;
    int badgeSet;
    String extras;
    boolean needNotification;
    boolean notificationAutoClear;
    String notificationBigPicPath;
    String notificationBigText;
    long notificationCancelTime;
    String notificationChannelId;
    int notificationChannelLevel;
    String notificationChannelName;
    String notificationContent;
    long notificationExpiresTime;
    String notificationIconUrl;
    int notificationNotifyId;
    boolean notificationSound;
    int notificationStyle;
    String notificationTitle;
    boolean notificationVibrate;
    String openAction;
    String openActivity;
    int openType;
    String openUrl;

    public EMNotificationMessage() {
    }

    protected EMNotificationMessage(Parcel parcel) {
        this.notificationTitle = parcel.readString();
        this.notificationContent = parcel.readString();
        this.notificationStyle = parcel.readInt();
        this.notificationIconUrl = parcel.readString();
        this.notificationBigPicPath = parcel.readString();
        this.notificationBigText = parcel.readString();
        this.notificationChannelId = parcel.readString();
        this.notificationChannelName = parcel.readString();
        this.notificationChannelLevel = parcel.readInt();
        this.notificationNotifyId = parcel.readInt();
        this.notificationAutoClear = parcel.readByte() != 0;
        this.notificationSound = parcel.readByte() != 0;
        this.notificationVibrate = parcel.readByte() != 0;
        this.notificationExpiresTime = parcel.readLong();
        this.notificationCancelTime = parcel.readLong();
        this.openType = parcel.readInt();
        this.openUrl = parcel.readString();
        this.openAction = parcel.readString();
        this.openActivity = parcel.readString();
        this.extras = parcel.readString();
        this.badgeAdd = parcel.readInt();
        this.badgeSet = parcel.readInt();
        this.badgeClass = parcel.readString();
        this.needNotification = parcel.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getBadgeAdd() {
        return this.badgeAdd;
    }

    public String getBadgeClass() {
        return this.badgeClass;
    }

    public int getBadgeSet() {
        return this.badgeSet;
    }

    public String getExtras() {
        return this.extras;
    }

    public String getNotificationBigPicPath() {
        return this.notificationBigPicPath;
    }

    public String getNotificationBigText() {
        return this.notificationBigText;
    }

    public long getNotificationCancelTime() {
        return this.notificationCancelTime;
    }

    public String getNotificationChannelId() {
        return this.notificationChannelId;
    }

    public int getNotificationChannelLevel() {
        return this.notificationChannelLevel;
    }

    public String getNotificationChannelName() {
        return this.notificationChannelName;
    }

    public String getNotificationContent() {
        return this.notificationContent;
    }

    public long getNotificationExpiresTime() {
        return this.notificationExpiresTime;
    }

    public String getNotificationIconUrl() {
        return this.notificationIconUrl;
    }

    public int getNotificationNotifyId() {
        return this.notificationNotifyId;
    }

    public int getNotificationStyle() {
        return this.notificationStyle;
    }

    public String getNotificationTitle() {
        return this.notificationTitle;
    }

    public String getOpenAction() {
        return this.openAction;
    }

    public String getOpenActivity() {
        return this.openActivity;
    }

    public int getOpenType() {
        return this.openType;
    }

    public String getOpenUrl() {
        return this.openUrl;
    }

    public boolean isNeedNotification() {
        return this.needNotification;
    }

    public boolean isNotificationAutoClear() {
        return this.notificationAutoClear;
    }

    public boolean isNotificationSound() {
        return this.notificationSound;
    }

    public boolean isNotificationVibrate() {
        return this.notificationVibrate;
    }

    public void readFromParcel(Parcel parcel) {
        this.notificationTitle = parcel.readString();
        this.notificationContent = parcel.readString();
        this.notificationStyle = parcel.readInt();
        this.notificationIconUrl = parcel.readString();
        this.notificationBigPicPath = parcel.readString();
        this.notificationBigText = parcel.readString();
        this.notificationChannelId = parcel.readString();
        this.notificationChannelName = parcel.readString();
        this.notificationChannelLevel = parcel.readInt();
        this.notificationNotifyId = parcel.readInt();
        this.notificationAutoClear = parcel.readByte() != 0;
        this.notificationSound = parcel.readByte() != 0;
        this.notificationVibrate = parcel.readByte() != 0;
        this.notificationExpiresTime = parcel.readLong();
        this.notificationCancelTime = parcel.readLong();
        this.openType = parcel.readInt();
        this.openUrl = parcel.readString();
        this.openAction = parcel.readString();
        this.openActivity = parcel.readString();
        this.extras = parcel.readString();
        this.badgeAdd = parcel.readInt();
        this.badgeSet = parcel.readInt();
        this.badgeClass = parcel.readString();
        this.needNotification = parcel.readByte() != 0;
    }

    public void setBadgeAdd(int i) {
        this.badgeAdd = i;
    }

    public void setBadgeClass(String str) {
        this.badgeClass = str;
    }

    public void setBadgeSet(int i) {
        this.badgeSet = i;
    }

    public void setExtras(String str) {
        this.extras = str;
    }

    public void setNeedNotification(boolean z) {
        this.needNotification = z;
    }

    public void setNotificationAutoClear(boolean z) {
        this.notificationAutoClear = z;
    }

    public void setNotificationBigPicPath(String str) {
        this.notificationBigPicPath = str;
    }

    public void setNotificationBigText(String str) {
        this.notificationBigText = str;
    }

    public void setNotificationCancelTime(long j) {
        this.notificationCancelTime = j;
    }

    public void setNotificationChannelId(String str) {
        this.notificationChannelId = str;
    }

    public void setNotificationChannelLevel(int i) {
        this.notificationChannelLevel = i;
    }

    public void setNotificationChannelName(String str) {
        this.notificationChannelName = str;
    }

    public void setNotificationContent(String str) {
        this.notificationContent = str;
    }

    public void setNotificationExpiresTime(long j) {
        this.notificationExpiresTime = j;
    }

    public void setNotificationIconUrl(String str) {
        this.notificationIconUrl = str;
    }

    public void setNotificationNotifyId(int i) {
        this.notificationNotifyId = i;
    }

    public void setNotificationSound(boolean z) {
        this.notificationSound = z;
    }

    public void setNotificationStyle(int i) {
        this.notificationStyle = i;
    }

    public void setNotificationTitle(String str) {
        this.notificationTitle = str;
    }

    public void setNotificationVibrate(boolean z) {
        this.notificationVibrate = z;
    }

    public void setOpenAction(String str) {
        this.openAction = str;
    }

    public void setOpenActivity(String str) {
        this.openActivity = str;
    }

    public void setOpenType(int i) {
        this.openType = i;
    }

    public void setOpenUrl(String str) {
        this.openUrl = str;
    }

    public String toString() {
        return "EMNotificationMessage{notificationTitle='" + this.notificationTitle + "', notificationContent='" + this.notificationContent + "', notificationStyle=" + this.notificationStyle + ", notificationIconUrl='" + this.notificationIconUrl + "', notificationBigPicPath='" + this.notificationBigPicPath + "', notificationBigText='" + this.notificationBigText + "', notificationChannelId='" + this.notificationChannelId + "', notificationChannelName='" + this.notificationChannelName + "', notificationChannelLevel=" + this.notificationChannelLevel + ", notificationNotifyId=" + this.notificationNotifyId + ", notificationAutoClear=" + this.notificationAutoClear + ", notificationSound=" + this.notificationSound + ", notificationVibrate=" + this.notificationVibrate + ", notificationExpiresTime=" + this.notificationExpiresTime + ", notificationCancelTime=" + this.notificationCancelTime + ", openType=" + this.openType + ", openUrl='" + this.openUrl + "', openAction='" + this.openAction + "', openActivity='" + this.openActivity + "', extras='" + this.extras + "', badgeAdd=" + this.badgeAdd + ", badgeSet=" + this.badgeSet + ", badgeClass='" + this.badgeClass + "', needNotification=" + this.needNotification + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.notificationTitle);
        parcel.writeString(this.notificationContent);
        parcel.writeInt(this.notificationStyle);
        parcel.writeString(this.notificationIconUrl);
        parcel.writeString(this.notificationBigPicPath);
        parcel.writeString(this.notificationBigText);
        parcel.writeString(this.notificationChannelId);
        parcel.writeString(this.notificationChannelName);
        parcel.writeInt(this.notificationChannelLevel);
        parcel.writeInt(this.notificationNotifyId);
        parcel.writeByte(this.notificationAutoClear ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.notificationSound ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.notificationVibrate ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.notificationExpiresTime);
        parcel.writeLong(this.notificationCancelTime);
        parcel.writeInt(this.openType);
        parcel.writeString(this.openUrl);
        parcel.writeString(this.openAction);
        parcel.writeString(this.openActivity);
        parcel.writeString(this.extras);
        parcel.writeInt(this.badgeAdd);
        parcel.writeInt(this.badgeSet);
        parcel.writeString(this.badgeClass);
        parcel.writeByte(this.needNotification ? (byte) 1 : (byte) 0);
    }
}