package com.example.is.model;

import com.example.is.bean.jsonbean.DakaMapJsonBean;
import com.xckj.base.base.IBaseModel;
import java.util.Map;

public interface ISetKaoqinPlaceModel extends IBaseModel {
    void getKaoqinPlaceInfo(String str, Map<String, Object> map, IBaseModel.IBaseCallBackWithListResultAndToastMsg<DakaMapJsonBean.KaoqinPlaceBean> iBaseCallBackWithListResultAndToastMsg);

    void requestSetKaoqinPlace(String str, Map<String, Object> map, IBaseModel.IBaseCallBackToastMsg iBaseCallBackToastMsg);
}