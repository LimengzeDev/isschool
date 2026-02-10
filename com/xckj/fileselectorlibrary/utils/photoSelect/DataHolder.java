package com.xckj.fileselectorlibrary.utils.photoSelect;

import com.xckj.fileselectorlibrary.model.PhotoInfo;
import java.util.ArrayList;
import java.util.HashMap;

public class DataHolder {
    private static final DataHolder holder = new DataHolder();
    private ArrayList<HashMap<String, PhotoInfo>> mSelectPhotoList;
    private ArrayList<PhotoInfo> photoInfoList;

    public ArrayList<PhotoInfo> getPhotoInfoList() {
        return this.photoInfoList;
    }

    public void setPhotoInfoList(ArrayList<PhotoInfo> arrayList) {
        this.photoInfoList = arrayList;
    }

    public ArrayList<HashMap<String, PhotoInfo>> getmSelectPhotoList() {
        return this.mSelectPhotoList;
    }

    public void setmSelectPhotoList(ArrayList<HashMap<String, PhotoInfo>> arrayList) {
        this.mSelectPhotoList = arrayList;
    }

    public static DataHolder getInstance() {
        return holder;
    }
}