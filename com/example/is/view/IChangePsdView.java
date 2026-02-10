package com.example.is.view;

import com.example.is.bean.jsonbean.FlagJsonBean;
import com.xckj.base.base.IBaseView;

public interface IChangePsdView extends IBaseView {
    void logout();

    void setPwdRule(FlagJsonBean flagJsonBean);
}