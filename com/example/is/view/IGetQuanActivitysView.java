package com.example.is.view;

import com.example.is.bean.jsonbean.QuanActivitiesJsonBean;
import com.xckj.base.base.IBaseView;
import java.util.ArrayList;

public interface IGetQuanActivitysView extends IBaseView {
    void RefreshComplete();

    void refreshList(ArrayList<QuanActivitiesJsonBean.QuanActivityBean> arrayList);

    void showAlertNoData();
}