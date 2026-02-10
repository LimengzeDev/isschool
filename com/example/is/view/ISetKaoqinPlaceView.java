package com.example.is.view;

import com.example.is.bean.jsonbean.DakaMapJsonBean;
import com.xckj.base.base.IBaseView;
import java.util.ArrayList;

public interface ISetKaoqinPlaceView extends IBaseView {
    void getPlaceSucc(ArrayList<DakaMapJsonBean.KaoqinPlaceBean> arrayList);

    void uploadDataFail(String str);

    void uploadDataSuccess();
}