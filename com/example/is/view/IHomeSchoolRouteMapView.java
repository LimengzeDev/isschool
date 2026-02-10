package com.example.is.view;

import com.example.is.bean.jsonbean.HomeSchoolRouteDataItem;
import com.xckj.base.base.IBaseView;

public interface IHomeSchoolRouteMapView extends IBaseView {
    void getDataSucc(HomeSchoolRouteDataItem homeSchoolRouteDataItem);

    void setFenceSucc();
}