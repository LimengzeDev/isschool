package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

public class GeiFileFavoritesJsonBean {
    @SerializedName("data")
    private ArrayList<FileJsonBean> data;
    @SerializedName("flag")
    private String flag;

    public String getFlag() {
        return this.flag;
    }

    public void setFlag(String str) {
        this.flag = str;
    }

    public ArrayList<FileJsonBean> getList() {
        return this.data;
    }

    public void setList(ArrayList<FileJsonBean> arrayList) {
        this.data = arrayList;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class FileJsonBean {
        @SerializedName("gcfFileName")
        private String fileName;
        @SerializedName("gcfFileUrl")
        private String filePath;
        @SerializedName("gcfFileSize")
        private long fileSize;
        @SerializedName("gcfFileType")
        private String fileType;
        @SerializedName("photo")
        private String iconUrl;
        @SerializedName("gcfCreateTime")
        private String time;

        public FileJsonBean() {
        }

        public String getFileName() {
            return this.fileName;
        }

        public void setFileName(String str) {
            this.fileName = str;
        }

        public String getFilePath() {
            return this.filePath;
        }

        public void setFilePath(String str) {
            this.filePath = str;
        }

        public long getFileSize() {
            return this.fileSize;
        }

        public void setFileSize(long j) {
            this.fileSize = j;
        }

        public String getTime() {
            return this.time;
        }

        public void setTime(String str) {
            this.time = str;
        }

        public String getFileType() {
            return this.fileType;
        }

        public void setFileType(String str) {
            this.fileType = str;
        }

        public String getIconUrl() {
            return this.iconUrl;
        }

        public void setIconUrl(String str) {
            this.iconUrl = str;
        }
    }
}