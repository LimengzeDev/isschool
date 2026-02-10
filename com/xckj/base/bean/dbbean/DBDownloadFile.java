package com.xckj.base.bean.dbbean;

public class DBDownloadFile {
    private String fileName;
    private Long id;
    private String path;
    private String url;

    public DBDownloadFile(Long l, String str, String str2, String str3) {
        this.id = l;
        this.path = str2;
        this.fileName = str3;
    }

    public DBDownloadFile(String str, String str2, String str3) {
        this.url = str;
        this.path = str2;
        this.fileName = str3;
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String getPath() {
        return this.path;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public String getFileName() {
        return this.fileName;
    }

    public void setFileName(String str) {
        this.fileName = str;
    }
}