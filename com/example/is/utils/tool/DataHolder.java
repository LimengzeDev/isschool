package com.example.is.utils.tool;

import com.example.is.bean.jsonbean.PayChatJsonBean;
import com.example.is.bean.quan.QuanItem;
import com.example.is.bean.utils.DebugUrlBean;
import java.util.ArrayList;

public class DataHolder {
    private static volatile DataHolder instance = new DataHolder();
    private ArrayList<QuanItem> changeList = new ArrayList<>();
    private ArrayList<DebugUrlBean> debugUrlList = new ArrayList<>();
    private PayChatJsonBean payChatJsonBean;
    private String signChatUserName;

    private DataHolder() {
    }

    public static DataHolder getInstance() {
        if (instance == null) {
            synchronized (DataHolder.class) {
                if (instance == null) {
                    instance = new DataHolder();
                }
            }
        }
        return instance;
    }

    public String getSignChatUserName() {
        return this.signChatUserName;
    }

    public void setSignChatUserName(String str) {
        this.signChatUserName = str;
    }

    public ArrayList<QuanItem> getChangeList() {
        return this.changeList;
    }

    public void setChangeList(ArrayList<QuanItem> arrayList) {
        this.changeList = arrayList;
    }

    public ArrayList<DebugUrlBean> getDebugUrlList() {
        return this.debugUrlList;
    }

    public void addDebugUrlList(DebugUrlBean debugUrlBean) {
        ArrayList<DebugUrlBean> arrayList = this.debugUrlList;
        if (arrayList != null) {
            arrayList.add(0, debugUrlBean);
        }
    }

    public PayChatJsonBean getPayChatJsonBean() {
        return this.payChatJsonBean;
    }

    public void setPayChatJsonBean(PayChatJsonBean payChatJsonBean) {
        this.payChatJsonBean = payChatJsonBean;
    }
}