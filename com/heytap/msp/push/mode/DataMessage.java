package com.heytap.msp.push.mode;

public class DataMessage extends BaseMode {
    private String mAppId;
    private String mAppPackage;
    private String mBalanceTime;
    private String mContent;
    private String mDataExtra;
    private String mDescription;
    private String mDistinctContent;
    private String mEndDate;
    private String mEventId;
    private String mForcedDelivery;
    private String mGlobalId;
    private String mMessageID;
    private int mMessageType;
    private int mMsgCommand;
    private int mNotifyID;
    private String mRule;
    private String mStartDate;
    private String mStatisticsExtra;
    private String mTimeRanges;
    private String mTitle;
    private String mTaskID = "";
    private String mMiniProgramPkg = "";

    @Override // com.heytap.msp.push.mode.BaseMode
    public int getType() {
        return 4103;
    }

    public DataMessage() {
    }

    public DataMessage(String str, String str2) {
        this.mAppPackage = str;
        this.mGlobalId = str2;
    }

    public int getMsgCommand() {
        return this.mMsgCommand;
    }

    public void setMsgCommand(int i) {
        this.mMsgCommand = i;
    }

    public String getEventId() {
        return this.mEventId;
    }

    public void setEventId(String str) {
        this.mEventId = str;
    }

    public String getStatisticsExtra() {
        return this.mStatisticsExtra;
    }

    public void setStatisticsExtra(String str) {
        this.mStatisticsExtra = str;
    }

    public String getDataExtra() {
        return this.mDataExtra;
    }

    public void setDataExtra(String str) {
        this.mDataExtra = str;
    }

    public int getMessageType() {
        return this.mMessageType;
    }

    public void setMessageType(int i) {
        this.mMessageType = i;
    }

    public String getTaskID() {
        return this.mTaskID;
    }

    public void setTaskID(String str) {
        this.mTaskID = str;
    }

    public void setTaskID(int i) {
        this.mTaskID = i + "";
    }

    public String getAppPackage() {
        return this.mAppPackage;
    }

    public void setAppPackage(String str) {
        this.mAppPackage = str;
    }

    public String getMessageID() {
        return this.mMessageID;
    }

    public void setMessageID(String str) {
        this.mMessageID = str;
    }

    public int getNotifyID() {
        return this.mNotifyID;
    }

    public void setNotifyID(int i) {
        this.mNotifyID = i;
    }

    public String getContent() {
        return this.mContent;
    }

    public void setContent(String str) {
        this.mContent = str;
    }

    public String getDescription() {
        return this.mDescription;
    }

    public void setDescription(String str) {
        this.mDescription = str;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public void setTitle(String str) {
        this.mTitle = str;
    }

    public String getMiniProgramPkg() {
        return this.mMiniProgramPkg;
    }

    public void setMiniProgramPkg(String str) {
        this.mMiniProgramPkg = str;
    }

    public String getGlobalId() {
        return this.mGlobalId;
    }

    public void setGlobalId(String str) {
        this.mGlobalId = str;
    }

    public String getBalanceTime() {
        return this.mBalanceTime;
    }

    public void setBalanceTime(String str) {
        this.mBalanceTime = str;
    }

    public String getStartDate() {
        return this.mStartDate;
    }

    public void setStartDate(String str) {
        this.mStartDate = str;
    }

    public String getEndDate() {
        return this.mEndDate;
    }

    public void setEndDate(String str) {
        this.mEndDate = str;
    }

    public String getTimeRanges() {
        return this.mTimeRanges;
    }

    public void setTimeRanges(String str) {
        this.mTimeRanges = str;
    }

    public String getRule() {
        return this.mRule;
    }

    public void setRule(String str) {
        this.mRule = str;
    }

    public String getForcedDelivery() {
        return this.mForcedDelivery;
    }

    public void setForcedDelivery(String str) {
        this.mForcedDelivery = str;
    }

    public String getDistinctContent() {
        return this.mDistinctContent;
    }

    public void setDistinctContent(String str) {
        this.mDistinctContent = str;
    }

    public String getAppId() {
        return this.mAppId;
    }

    public void setAppId(String str) {
        this.mAppId = str;
    }

    public String toString() {
        return "DataMessage{mMessageID='" + this.mMessageID + "'mMessageType='" + this.mMessageType + "'mAppPackage='" + this.mAppPackage + "', mTaskID='" + this.mTaskID + "'mTitle='" + this.mTitle + "'mNotifyID='" + this.mNotifyID + "', mContent='" + this.mContent + "', mGlobalId='" + this.mGlobalId + "', mBalanceTime='" + this.mBalanceTime + "', mStartDate='" + this.mStartDate + "', mEndDate='" + this.mEndDate + "', mTimeRanges='" + this.mTimeRanges + "', mRule='" + this.mRule + "', mForcedDelivery='" + this.mForcedDelivery + "', mDistinctContent='" + this.mDistinctContent + "', mAppId='" + this.mAppId + "'}";
    }
}