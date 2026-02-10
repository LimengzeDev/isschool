package com.example.is.view;

import com.example.is.bean.jsonbean.LoginGetFlagJsonBean;
import com.xckj.base.base.IBaseView;
import java.util.Map;

public interface ILoadView extends IBaseView {
    void getLoginConfig(Map<String, Object> map);

    void getLoginFlag(LoginGetFlagJsonBean loginGetFlagJsonBean);

    void getSPInfoAndLogin();

    void loginFail(int i);

    void loginFail(String str);

    void loginSuccess();
}