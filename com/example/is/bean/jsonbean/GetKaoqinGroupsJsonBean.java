package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

public class GetKaoqinGroupsJsonBean {
    @SerializedName("isadmin")
    private String isadmin;
    @SerializedName("list")
    private ArrayList<KaoqinGroupBean> list;

    public String getIsadmin() {
        return this.isadmin;
    }

    public void setIsadmin(String str) {
        this.isadmin = str;
    }

    public ArrayList<KaoqinGroupBean> getList() {
        return this.list;
    }

    public void setList(ArrayList<KaoqinGroupBean> arrayList) {
        this.list = arrayList;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class KaoqinGroupBean {
        @SerializedName("groupname")
        private String groupname;
        @SerializedName("id")
        private String id;

        public KaoqinGroupBean() {
        }

        public String getId() {
            return this.id;
        }

        public void setId(String str) {
            this.id = str;
        }

        public String getGroupname() {
            return this.groupname;
        }

        public void setGroupname(String str) {
            this.groupname = str;
        }
    }
}