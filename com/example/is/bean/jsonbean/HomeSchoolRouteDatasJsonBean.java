package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

public class HomeSchoolRouteDatasJsonBean {
    @SerializedName("data")
    private ArrayList<HomeSchoolRouteDataItem> data;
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

    public ArrayList<HomeSchoolRouteDataItem> getData() {
        return this.data;
    }

    public void setData(ArrayList<HomeSchoolRouteDataItem> arrayList) {
        this.data = arrayList;
    }
}