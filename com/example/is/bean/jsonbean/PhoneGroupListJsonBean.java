package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

public class PhoneGroupListJsonBean {
    @SerializedName("list")
    private ArrayList<PhoneGroupJsonBean> list;

    public ArrayList<PhoneGroupJsonBean> getList() {
        return this.list;
    }

    public void setList(ArrayList<PhoneGroupJsonBean> arrayList) {
        this.list = arrayList;
    }
}