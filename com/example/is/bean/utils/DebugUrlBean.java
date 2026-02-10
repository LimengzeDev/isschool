package com.example.is.bean.utils;

import com.xckj.httplibrary.KeyValue;
import java.util.Date;
import java.util.List;
import java.util.Map;

public class DebugUrlBean {
    private Date creatTime;
    private Map<String, String> head;
    private Map<String, Object> params;
    private List<KeyValue> paramsList;
    private String url;
    private int urlType;

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public Map<String, Object> getParams() {
        return this.params;
    }

    public void setParams(Map<String, Object> map) {
        this.params = map;
    }

    public List<KeyValue> getParamsList() {
        return this.paramsList;
    }

    public void setParamsList(List<KeyValue> list) {
        this.paramsList = list;
    }

    public Map<String, String> getHead() {
        return this.head;
    }

    public void setHead(Map<String, String> map) {
        this.head = map;
    }

    public Date getCreatTime() {
        return this.creatTime;
    }

    public void setCreatTime(Date date) {
        this.creatTime = date;
    }

    public int getUrlType() {
        return this.urlType;
    }

    public void setUrlType(int i) {
        this.urlType = i;
    }
}