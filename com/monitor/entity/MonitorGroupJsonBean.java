package com.monitor.entity;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

public class MonitorGroupJsonBean {
    @SerializedName("data")
    private ArrayList<MonitorGroup> list;

    public ArrayList<MonitorGroup> getList() {
        return this.list;
    }

    public void setList(ArrayList<MonitorGroup> arrayList) {
        this.list = arrayList;
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class MonitorGroup {
        @SerializedName("vmid")
        private String dirID;
        @SerializedName("vmnm")
        private String dirName;
        @SerializedName("ppos")
        private String parentGroupID;
        @SerializedName("cpos")
        private String thisGroupID;

        public MonitorGroup() {
        }

        public String getDirID() {
            return this.dirID;
        }

        public void setDirID(String str) {
            this.dirID = str;
        }

        public String getDirName() {
            return this.dirName;
        }

        public void setDirName(String str) {
            this.dirName = str;
        }

        public String getParentGroupID() {
            return this.parentGroupID;
        }

        public void setParentGroupID(String str) {
            this.parentGroupID = str;
        }

        public String getThisGroupID() {
            return this.thisGroupID;
        }

        public void setThisGroupID(String str) {
            this.thisGroupID = str;
        }
    }
}