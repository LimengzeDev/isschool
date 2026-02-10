package com.example.is.bean.jsonbean;

import com.alipay.sdk.cons.c;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

public class FindReplyBarJsonBean {
    @SerializedName("list")
    private ArrayList<ReplyBarItemJsonbean> list;

    public ArrayList<ReplyBarItemJsonbean> getList() {
        return this.list;
    }

    public void setList(ArrayList<ReplyBarItemJsonbean> arrayList) {
        this.list = arrayList;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class ReplyBarItemJsonbean {
        @SerializedName("buttonURL")
        private String buttonURL;
        @SerializedName(c.e)
        private String name;
        @SerializedName("photo")
        private String photo;

        public ReplyBarItemJsonbean() {
        }

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public String getPhoto() {
            return this.photo;
        }

        public void setPhoto(String str) {
            this.photo = str;
        }

        public String getButtonURL() {
            return this.buttonURL;
        }

        public void setButtonURL(String str) {
            this.buttonURL = str;
        }
    }
}