package com.example.is.bean.jsonbean;

import com.alipay.sdk.util.l;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

public class ChatFileJsonBean {
    @SerializedName("fileName")
    private String fileName;
    @SerializedName("fileSize")
    private String fileSize;
    @SerializedName("fileType")
    private String fileType;
    @SerializedName("fileUrl")
    private String fileUrl;
    @SerializedName("iconUrl")
    private String iconUrl;
    @SerializedName("isXHW")
    private ArrayList<String> isXHW;
    @SerializedName("noXHW")
    private ArrayList<String> noXHW;
    @SerializedName("noXHWFileTmpId")
    private ArrayList<String> noXHWFileTmpId;
    @SerializedName(l.c)
    private String result;

    public String getResult() {
        return this.result;
    }

    public void setResult(String str) {
        this.result = str;
    }

    public String getFileType() {
        return this.fileType;
    }

    public void setFileType(String str) {
        this.fileType = str;
    }

    public String getFileName() {
        return this.fileName;
    }

    public void setFileName(String str) {
        this.fileName = str;
    }

    public String getFileUrl() {
        return this.fileUrl;
    }

    public void setFileUrl(String str) {
        this.fileUrl = str;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public String getFileSize() {
        return this.fileSize;
    }

    public void setFileSize(String str) {
        this.fileSize = str;
    }

    public ArrayList<String> getIsXHW() {
        return this.isXHW;
    }

    public void setIsXHW(ArrayList<String> arrayList) {
        this.isXHW = arrayList;
    }

    public ArrayList<String> getNoXHW() {
        return this.noXHW;
    }

    public void setNoXHW(ArrayList<String> arrayList) {
        this.noXHW = arrayList;
    }

    public ArrayList<String> getNoXHWFileTmpId() {
        return this.noXHWFileTmpId;
    }

    public void setNoXHWFileTmpId(ArrayList<String> arrayList) {
        this.noXHWFileTmpId = arrayList;
    }
}