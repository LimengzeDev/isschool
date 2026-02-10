package com.example.is.bean.webservice;

import com.alipay.sdk.cons.c;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;

public class SchoolJsonBean implements Serializable {
    private static final long serialVersionUID = 1;
    @SerializedName("school")
    private ArrayList<School> list;

    public ArrayList<School> getList() {
        return this.list;
    }

    public void setList(ArrayList<School> arrayList) {
        this.list = arrayList;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class School {
        @SerializedName("id")
        private String schoolID;
        @SerializedName(c.e)
        private String schoolName;

        public School() {
        }

        public String getSchoolID() {
            return this.schoolID;
        }

        public void setSchoolID(String str) {
            this.schoolID = str;
        }

        public String getSchoolName() {
            return this.schoolName;
        }

        public void setSchoolName(String str) {
            this.schoolName = str;
        }
    }
}