package com.example.is.bean.jsonbean;

import com.alipay.sdk.util.l;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

public class QuanListJaonBean {
    @SerializedName("message")
    private QuanItemJsonBean message;
    @SerializedName(l.c)
    private ArrayList<QuanItemJsonBean> result;
    @SerializedName("right")
    private String right;

    public ArrayList<QuanItemJsonBean> getResult() {
        return this.result;
    }

    public void setResult(ArrayList<QuanItemJsonBean> arrayList) {
        this.result = arrayList;
    }

    public QuanItemJsonBean getMessage() {
        return this.message;
    }

    public void setMessage(QuanItemJsonBean quanItemJsonBean) {
        this.message = quanItemJsonBean;
    }

    public String getRight() {
        return this.right;
    }

    public void setRight(String str) {
        this.right = str;
    }
}