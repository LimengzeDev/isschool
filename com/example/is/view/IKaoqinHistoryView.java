package com.example.is.view;

import com.example.is.bean.jsonbean.KaoqinHistoryBean;
import com.xckj.base.base.IBaseView;

public interface IKaoqinHistoryView extends IBaseView {
    void getDataFailed();

    void getDataSucc(KaoqinHistoryBean kaoqinHistoryBean);

    void saveKaoqinUUID(String str);
}