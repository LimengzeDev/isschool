package com.example.is.model;

import com.example.is.bean.jsonbean.HomeSchoolRouteDataItem;
import com.example.is.bean.jsonbean.HomeSchoolRouteGroupsBean;
import com.xckj.base.base.IBaseModel;
import java.util.Map;

public interface IHomeSchoolRouteDataModel extends IBaseModel {
    void deleteFenceItem(String str, Map<String, Object> map, IBaseModel.IBaseCallBackWithStringResultAndToastMsg iBaseCallBackWithStringResultAndToastMsg);

    void requestFenceData(String str, Map<String, Object> map, IBaseModel.IBaseCallBackWithListResultAndToastMsg<HomeSchoolRouteDataItem> iBaseCallBackWithListResultAndToastMsg);

    void requestGroups(String str, Map<String, Object> map, IBaseModel.IBaseCallBackWithListResultAndToastMsg<HomeSchoolRouteGroupsBean> iBaseCallBackWithListResultAndToastMsg);
}