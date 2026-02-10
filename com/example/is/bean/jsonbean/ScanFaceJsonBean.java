package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

public class ScanFaceJsonBean {
    @SerializedName("list")
    private ArrayList<FaceListBean> list;
    @SerializedName("webURL")
    private String webURL;

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class FaceListBean {
        @SerializedName("face_id")
        private String face_id;
        @SerializedName("photo")
        private String photo;
        @SerializedName("user_id")
        private String user_id;
        @SerializedName("user_name")
        private String user_name;

        public FaceListBean() {
        }

        public String getFace_id() {
            return this.face_id;
        }

        public void setFace_id(String str) {
            this.face_id = str;
        }

        public String getUser_id() {
            return this.user_id;
        }

        public void setUser_id(String str) {
            this.user_id = str;
        }

        public String getUser_name() {
            return this.user_name;
        }

        public void setUser_name(String str) {
            this.user_name = str;
        }

        public String getPhoto() {
            return this.photo;
        }

        public void setPhoto(String str) {
            this.photo = str;
        }
    }

    public String getWebURL() {
        return this.webURL;
    }

    public void setWebURL(String str) {
        this.webURL = str;
    }

    public ArrayList<FaceListBean> getList() {
        return this.list;
    }

    public void setList(ArrayList<FaceListBean> arrayList) {
        this.list = arrayList;
    }
}