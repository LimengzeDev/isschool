package com.example.is.model;

import com.example.is.bean.jsonbean.ClassScheduleJsonBean;
import java.util.Map;

public interface IClassScheduleModel {

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface ICallBackWithClassScheduleListResult {
        void onFail();

        void onSuccess(ClassScheduleJsonBean classScheduleJsonBean);
    }

    void getClassSchedule(String str, Map<String, String> map, ICallBackWithClassScheduleListResult iCallBackWithClassScheduleListResult);
}