package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

public class HomePageJsonBean {
    @SerializedName("addUp")
    private ArrayList<DesktopFirstJsonBean> addUp;
    @SerializedName("down")
    private ArrayList<DesktopThirdJsonBean> downList;
    @SerializedName("middle")
    private ArrayList<DesktopSecondJsonBean> middle;
    @SerializedName("up")
    private ArrayList<DesktopFirstJsonBean> upList;

    public ArrayList<DesktopThirdJsonBean> getDownList() {
        return this.downList;
    }

    public void setDownList(ArrayList<DesktopThirdJsonBean> arrayList) {
        this.downList = arrayList;
    }

    public ArrayList<DesktopFirstJsonBean> getUpList() {
        return this.upList;
    }

    public void setUpList(ArrayList<DesktopFirstJsonBean> arrayList) {
        this.upList = arrayList;
    }

    public ArrayList<DesktopFirstJsonBean> getAddUp() {
        return this.addUp;
    }

    public void setAddUp(ArrayList<DesktopFirstJsonBean> arrayList) {
        this.addUp = arrayList;
    }

    public ArrayList<DesktopSecondJsonBean> getMiddle() {
        return this.middle;
    }

    public void setMiddle(ArrayList<DesktopSecondJsonBean> arrayList) {
        this.middle = arrayList;
    }
}