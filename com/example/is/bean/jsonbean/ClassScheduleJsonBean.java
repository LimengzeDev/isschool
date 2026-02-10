package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class ClassScheduleJsonBean {
    @SerializedName("lessonTimes")
    private String[] lessonTimes;
    @SerializedName("resultDateList")
    private List<ResultDateListBean> resultDateList;
    @SerializedName("resultLessonList")
    private List<ResultLessonListBean> resultLessonList;

    public List<ResultDateListBean> getResultDateList() {
        return this.resultDateList;
    }

    public void setResultDateList(List<ResultDateListBean> list) {
        this.resultDateList = list;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class ResultDateListBean {
        private String dateIndex;
        private String dateStr;

        public String getDateStr() {
            return this.dateStr;
        }

        public void setDateStr(String str) {
            this.dateStr = str;
        }

        public String getDateIndex() {
            return this.dateIndex;
        }

        public void setDateIndex(String str) {
            this.dateIndex = str;
        }
    }

    public List<ResultLessonListBean> getResultLessonList() {
        return this.resultLessonList;
    }

    public void setResultLessonList(List<ResultLessonListBean> list) {
        this.resultLessonList = list;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class ResultLessonListBean {
        private String subname;
        private String tename;
        private String x;
        private String y;

        public String getX() {
            return this.x;
        }

        public void setX(String str) {
            this.x = str;
        }

        public String getY() {
            return this.y;
        }

        public void setY(String str) {
            this.y = str;
        }

        public String getSubname() {
            return this.subname;
        }

        public void setSubname(String str) {
            this.subname = str;
        }

        public String getTename() {
            return this.tename;
        }

        public void setTename(String str) {
            this.tename = str;
        }
    }

    public String[] getLessonTimes() {
        return this.lessonTimes;
    }

    public void setLessonTimes(String[] strArr) {
        this.lessonTimes = strArr;
    }
}