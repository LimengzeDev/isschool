package com.example.is.model;

import com.example.is.bean.jsonbean.LoginGetFlagJsonBean;
import com.example.is.bean.jsonbean.UserSelectInfoJsonBean;
import com.example.is.bean.login.InputLoginInfoBean;
import com.xckj.base.base.IBaseModel;
import com.xckj.base.bean.dbbean.DBDistrict;
import com.xckj.base.bean.dbbean.DBSchool;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public interface ILoginNewModel extends IBaseModel {

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface ILoginGetFlagCallBack {
        void onFail(int i);

        void onFail(String str);

        void onSuccess(LoginGetFlagJsonBean loginGetFlagJsonBean);
    }

    List<DBDistrict> parseProvinceList(List<String> list);

    List<String> parseSchoolSelect(ArrayList<LoginGetFlagJsonBean.LoginUserInfoBean> arrayList);

    List<DBSchool> parseSchoolSelectByArea(ArrayList<LoginGetFlagJsonBean.LoginUserInfoBean> arrayList);

    List<UserSelectInfoJsonBean> parseUserSelectList(ArrayList<LoginGetFlagJsonBean.LoginUserInfoBean> arrayList);

    void requestSmsCode(String str, IBaseModel.IBaseCallBackWithStringResultAndToastMsg iBaseCallBackWithStringResultAndToastMsg);

    void saveLoginInfo(InputLoginInfoBean inputLoginInfoBean, Map<String, Object> map, IBaseModel.IBaseCallBack iBaseCallBack);

    void saveSchoolIP(String str);

    void sendToGetConfig(InputLoginInfoBean inputLoginInfoBean, IBaseModel.IBaseCallBackWithMapResult iBaseCallBackWithMapResult);

    void sendToGetLoginFlag(InputLoginInfoBean inputLoginInfoBean, ILoginGetFlagCallBack iLoginGetFlagCallBack);

    void sendToGetLoginFlagBySms(InputLoginInfoBean inputLoginInfoBean, ILoginGetFlagCallBack iLoginGetFlagCallBack);
}