package com.monitor.entity;

import com.google.gson.annotations.SerializedName;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.xckj.base.Utils.BaseStringUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import java.io.Serializable;
import java.util.ArrayList;

public class MonitorItemJsonBean implements Serializable {
    @SerializedName("data")
    private ArrayList<MonitorItem> list;

    public ArrayList<MonitorItem> getList() {
        return this.list;
    }

    public void setList(ArrayList<MonitorItem> arrayList) {
        this.list = arrayList;
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class MonitorItem implements Serializable {
        @SerializedName("defaultBitStream")
        private String defaultBitStream;
        private boolean isAesPwd = true;
        @SerializedName("isPlayBack")
        private String isPlayBack;
        @SerializedName("reserve6")
        private String isTalk;
        @SerializedName("monitorChanle")
        private String monitorChanle;
        @SerializedName("monitorID")
        private String monitorID;
        @SerializedName("monitorIp")
        private String monitorIp;
        @SerializedName("monitorName")
        private String monitorName;
        @SerializedName("monitorParameter")
        private String monitorParameter;
        @SerializedName("monitorPort")
        private String monitorPort;
        @SerializedName("monitorType")
        private String monitorType;
        @SerializedName("monitorUserName")
        private String monitorUserName;
        @SerializedName("monitorUserPsd")
        private String monitorUserPsd;
        private ArrayList<String> streamUrlList;
        @SerializedName("streamUrl")
        private String streamUrlStr;
        @SerializedName(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL)
        private String url;
        @SerializedName("urlHistory")
        private String urlHistory;
        @SerializedName("videoControl")
        private String videoControl;
        @SerializedName("videoStatus")
        private String videoStatus;

        public String getVideoControl() {
            return this.videoControl;
        }

        public void setVideoControl(String str) {
            this.videoControl = str;
        }

        public String getMonitorID() {
            return this.monitorID;
        }

        public void setMonitorID(String str) {
            this.monitorID = str;
        }

        public String getMonitorName() {
            return this.monitorName;
        }

        public void setMonitorName(String str) {
            this.monitorName = str;
        }

        public String getStreamUrlStr() {
            return this.streamUrlStr;
        }

        public void setStreamUrlStr(String str) {
            this.streamUrlStr = str;
        }

        public String getMonitorType() {
            return this.monitorType;
        }

        public void setMonitorType(String str) {
            this.monitorType = str;
        }

        public String getMonitorIp() {
            return this.monitorIp;
        }

        public void setMonitorIp(String str) {
            this.monitorIp = str;
        }

        public String getMonitorPort() {
            return this.monitorPort;
        }

        public void setMonitorPort(String str) {
            this.monitorPort = str;
        }

        public String getMonitorChanle() {
            return this.monitorChanle;
        }

        public void setMonitorChanle(String str) {
            this.monitorChanle = str;
        }

        public String getMonitorUserName() {
            return this.monitorUserName;
        }

        public void setMonitorUserName(String str) {
            this.monitorUserName = str;
        }

        public String getMonitorUserPsd() {
            return this.monitorUserPsd;
        }

        public void setMonitorUserPsd(String str) {
            this.monitorUserPsd = str;
        }

        public String getDefaultBitStream() {
            if (IsStringUtil.isEmpty(this.defaultBitStream)) {
                this.defaultBitStream = "1";
            }
            return this.defaultBitStream;
        }

        public void setDefaultBitStream(String str) {
            this.defaultBitStream = str;
        }

        public String getIsplayBack() {
            return BaseStringUtil.getUnNullString(this.isPlayBack);
        }

        public void setIsplayBack(String str) {
            this.isPlayBack = str;
        }

        public String getMonitorParameter() {
            return this.monitorParameter;
        }

        public void setMonitorParameter(String str) {
            this.monitorParameter = str;
        }

        public String getIsTalk() {
            return this.isTalk;
        }

        public void setIsTalk(String str) {
            this.isTalk = str;
        }

        public String getVideoStatus() {
            return IsStringUtil.isEmpty(this.videoStatus) ? "0" : this.videoStatus;
        }

        public void setVideoStatus(String str) {
            this.videoStatus = str;
        }

        public String getUrl() {
            return this.url;
        }

        public void setUrl(String str) {
            this.url = str;
        }

        public String getUrlHistory() {
            return this.urlHistory;
        }

        public void setUrlHistory(String str) {
            this.urlHistory = str;
        }

        public boolean isAesPwd() {
            return this.isAesPwd;
        }

        public void setAesPwd(boolean z) {
            this.isAesPwd = z;
        }

        public ArrayList<String> getStreamUrl() {
            String[] split;
            ArrayList<String> arrayList = this.streamUrlList;
            if (arrayList != null && arrayList.size() > 0) {
                return this.streamUrlList;
            }
            if (this.streamUrlStr != null) {
                ArrayList<String> arrayList2 = new ArrayList<>();
                for (String str : this.streamUrlStr.split(";")) {
                    if (!IsStringUtil.isEmpty(str)) {
                        arrayList2.add(str);
                    }
                }
                this.streamUrlList = arrayList2;
                return arrayList2;
            }
            return null;
        }
    }
}