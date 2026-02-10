package com.xckj.fileselectorlibrary.selector;

import java.io.File;

public class FileItem {
    private int childNum;
    private File file;
    private boolean isBackFileItem;
    private boolean isSelect;

    public FileItem(File file) {
        this.isBackFileItem = false;
        this.childNum = -1;
        this.isSelect = false;
        this.file = file;
    }

    public FileItem(File file, boolean z) {
        this.childNum = -1;
        this.isSelect = false;
        this.file = file;
        this.isBackFileItem = z;
    }

    public String getFileName() {
        return this.file.getName();
    }

    public boolean isBackFileItem() {
        return this.isBackFileItem;
    }

    public File getFile() {
        return this.file;
    }

    public int getChildNum() {
        return this.childNum;
    }

    public void setChildNum(int i) {
        this.childNum = i;
    }

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setSelect(boolean z) {
        this.isSelect = z;
    }
}