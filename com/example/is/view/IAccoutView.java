package com.example.is.view;

import com.xckj.base.base.IBaseView;
import java.util.Map;

public interface IAccoutView extends IBaseView {
    void getLoginConfig(Map<String, Object> map);

    void loginFail(int i);

    void loginFail(String str);

    void loginSuccess();

    void logoutFinish();
}