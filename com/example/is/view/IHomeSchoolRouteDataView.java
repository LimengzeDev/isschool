package com.example.is.view;

import com.example.is.bean.jsonbean.HomeSchoolRouteDataItem;
import com.example.is.bean.jsonbean.HomeSchoolRouteGroupsBean;
import com.xckj.base.base.IBaseView;
import java.util.ArrayList;

public interface IHomeSchoolRouteDataView extends IBaseView {
    void RefreshComplete();

    void deleteFenceFail();

    void deleteFenceSucc();

    void getDataSucc(ArrayList<HomeSchoolRouteDataItem> arrayList);

    void getGroupsSucc(ArrayList<HomeSchoolRouteGroupsBean> arrayList);
}