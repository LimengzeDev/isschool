package com.example.is.bean.quan;

import java.io.Serializable;

public class ImageBean implements Serializable {
    private static final long serialVersionUID = 1;
    private int height;
    private String path;
    private int width;

    public String getPath() {
        return this.path;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public int getWidth() {
        return this.width;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public int getHeight() {
        return this.height;
    }

    public void setHeight(int i) {
        this.height = i;
    }
}