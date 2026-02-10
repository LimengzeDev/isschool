package com.example.is.presenter;

import android.content.Context;
import com.example.is.bean.jsonbean.QuanActivitiesJsonBean;
import com.example.is.model.QuanModel;
import com.example.is.view.IGetQuanActivitysView;
import com.xckj.base.base.BasePresenter;
import com.xckj.base.base.IBaseModel;
import java.util.ArrayList;
import java.util.Map;

public class QuanGetActivityspresenter extends BasePresenter<IGetQuanActivitysView> {
    private IBaseModel.IBaseCallBackWithListResult<QuanActivitiesJsonBean.QuanActivityBean> getListByNameCallBack = new IBaseModel.IBaseCallBackWithListResult<QuanActivitiesJsonBean.QuanActivityBean>() { // from class: com.example.is.presenter.QuanGetActivityspresenter.1
        public void onSuccess(ArrayList<QuanActivitiesJsonBean.QuanActivityBean> arrayList) {
            if (QuanGetActivityspresenter.this.isViewAttached()) {
                ((IGetQuanActivitysView) QuanGetActivityspresenter.this.getView()).hideLoading();
                ((IGetQuanActivitysView) QuanGetActivityspresenter.this.getView()).refreshList(arrayList);
            }
        }

        public void onFail() {
            if (QuanGetActivityspresenter.this.isViewAttached()) {
                ((IGetQuanActivitysView) QuanGetActivityspresenter.this.getView()).hideLoading();
                ((IGetQuanActivitysView) QuanGetActivityspresenter.this.getView()).showAlertNoData();
            }
        }
    };
    private QuanModel mQuanModel;

    public QuanGetActivityspresenter(Context context) {
        this.mQuanModel = new QuanModel(context);
    }

    public void getActivityList(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            this.mQuanModel.findActivityList(str, map, this.getListByNameCallBack);
        }
    }
}