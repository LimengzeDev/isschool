package com.example.is.view;

import com.xckj.base.base.IBaseView;
import java.util.Map;

public interface ISMSView extends IBaseView {
    void getLoginConfig(Map<String, Object> map);

    void getSmsSuccess(String str);

    void loginSuccess();
}