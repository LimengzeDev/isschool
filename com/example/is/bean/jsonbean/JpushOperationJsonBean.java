package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

public class JpushOperationJsonBean {
    @SerializedName("className")
    private String className;
    @SerializedName("data")
    private String data;
    @SerializedName("list")
    private ArrayList<String> list;
    @SerializedName("switch")
    private boolean mSwitch;
    @SerializedName("operationFlag")
    private String operationFlag;
    @SerializedName("packageName")
    private String packageName;

    public String getOperationFlag() {
        return this.operationFlag;
    }

    public void setOperationFlag(String str) {
        this.operationFlag = str;
    }

    public boolean isSwitch() {
        return this.mSwitch;
    }

    public void setSwitch(boolean z) {
        this.mSwitch = z;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public String getClassName() {
        return this.className;
    }

    public void setClassName(String str) {
        this.className = str;
    }

    public String getData() {
        return this.data;
    }

    public void setData(String str) {
        this.data = str;
    }

    public ArrayList<String> getList() {
        return this.list;
    }

    public void setList(ArrayList<String> arrayList) {
        this.list = arrayList;
    }
}