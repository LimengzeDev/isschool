package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

public class PhoneSchoolListJsonBean {
    @SerializedName("list")
    private ArrayList<PhoneSchoolJsonBean> list;

    public ArrayList<PhoneSchoolJsonBean> getList() {
        return this.list;
    }

    public void setList(ArrayList<PhoneSchoolJsonBean> arrayList) {
        this.list = arrayList;
    }
}