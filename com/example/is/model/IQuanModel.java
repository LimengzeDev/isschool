package com.example.is.model;

import com.example.is.bean.jsonbean.QuanActivitiesJsonBean;
import com.example.is.bean.jsonbean.QuanGiftJsonBean;
import com.example.is.bean.quan.QuanComment;
import com.example.is.bean.quan.QuanItem;
import com.xckj.base.base.IBaseModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public interface IQuanModel extends IBaseModel {

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface IAddCommentCallBack {
        void onFail();

        void onSuccess(QuanComment quanComment, int i);
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface IGetAreaCallBack {
        void onFail();

        void onSuccess(ArrayList<Map<String, Object>>[] arrayListArr);
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface IGetDeatilCallBack {
        void onFail();

        void onSuccess(QuanItem quanItem, String str);
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface IGetListCallBack {
        void onFail();

        void onSuccess(ArrayList<QuanItem> arrayList);
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface IGetUserListCallBack {
        void onFail();

        void onSuccess(ArrayList<QuanItem> arrayList, HashMap<String, Object> hashMap);
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface IUploadCallBack {
        void onFail();

        void onProgress(double d);

        void onSuccess();
    }

    void changeZan(String str, String str2, String str3, int i, IBaseModel.IBaseCallBack iBaseCallBack);

    void deleteComment(String str, String str2, String str3, IBaseModel.IBaseCallBack iBaseCallBack);

    void deleteQuanZi(String str, String str2, String str3, IBaseModel.IBaseCallBack iBaseCallBack);

    void findActivityList(String str, Map<String, Object> map, IBaseModel.IBaseCallBackWithListResult<QuanActivitiesJsonBean.QuanActivityBean> iBaseCallBackWithListResult);

    void getAllList(String str, Map<String, String> map, IGetListCallBack iGetListCallBack);

    void getAreaList(String str, String str2, IGetAreaCallBack iGetAreaCallBack);

    void getDeatils(String str, String str2, String str3, IGetDeatilCallBack iGetDeatilCallBack);

    void getGiftTypeList(String str, Map<String, Object> map, IBaseModel.IBaseCallBackWithListResult<QuanGiftJsonBean> iBaseCallBackWithListResult);

    void getListByUser(String str, int i, String str2, IGetUserListCallBack iGetUserListCallBack);

    void sendComment(String str, QuanComment quanComment, int i, IAddCommentCallBack iAddCommentCallBack);

    void sendGift(String str, Map<String, Object> map, IBaseModel.IBaseCallBackWithMapResult iBaseCallBackWithMapResult);

    void uploadQuanzi(String str, String str2, String str3, ArrayList<String> arrayList, IUploadCallBack iUploadCallBack, int i, String str4);
}