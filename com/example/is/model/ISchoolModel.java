package com.example.is.model;

import com.example.is.bean.webservice.SchoolJsonBean;
import com.xckj.base.base.IBaseModel;
import java.util.List;

public interface ISchoolModel extends IBaseModel {
    public static final int UI_TYPE_CITY = 1;
    public static final int UI_TYPE_COUNTY = 2;
    public static final int UI_TYPE_PRONVINCE = 0;
    public static final int UI_TYPE_SCHOOL = 3;

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface IGetSchoolListCallBack {
        void onFail();

        void onSuccess(List<SchoolJsonBean> list);
    }
}