package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;
import com.monitor.utils.treeDirectory.MultiChildrenBean;
import java.util.ArrayList;

public class MonitorGetAllGroupJsonBean {
    @SerializedName("data")
    private ArrayList<MultiChildrenBean> data;
    @SerializedName("message")
    private String message;
    @SerializedName("success")
    private boolean success;

    public boolean isSuccess() {
        return this.success;
    }

    public void setSuccess(boolean z) {
        this.success = z;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public ArrayList<MultiChildrenBean> getData() {
        return this.data;
    }

    public void setData(ArrayList<MultiChildrenBean> arrayList) {
        this.data = arrayList;
    }
}