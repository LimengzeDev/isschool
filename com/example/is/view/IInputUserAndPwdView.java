package com.example.is.view;

import com.example.is.bean.jsonbean.LoginGetFlagJsonBean;
import com.example.is.bean.jsonbean.UserSelectInfoJsonBean;
import com.xckj.base.base.IBaseView;
import com.xckj.base.bean.dbbean.DBDistrict;
import com.xckj.base.bean.dbbean.DBSchool;
import java.util.List;
import java.util.Map;

public interface IInputUserAndPwdView extends IBaseView {
    void getLoginConfig(Map<String, Object> map);

    void getLoginFlag(LoginGetFlagJsonBean loginGetFlagJsonBean);

    void getSmsCodeFail(int i);

    void getSmsCodeFail(String str);

    void getSmsCodeSuccess(String str);

    void hideInputPhone();

    void hideSchoolSelectView();

    void hideUserSelectView();

    void loginFail(int i);

    void loginFail(String str);

    void loginSuccess();

    void showInputPhone();

    void showSchoolSelectView(List<DBSchool> list);

    void showSchoolSelectView(List<DBDistrict> list, List<String> list2);

    void showUserSelectView(List<UserSelectInfoJsonBean> list);
}