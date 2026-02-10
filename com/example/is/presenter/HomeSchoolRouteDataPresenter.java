package com.example.is.presenter;

import android.app.Activity;
import com.example.is.R;
import com.example.is.bean.jsonbean.HomeSchoolRouteDataItem;
import com.example.is.bean.jsonbean.HomeSchoolRouteGroupsBean;
import com.example.is.model.HomeSchoolRouteDataModel;
import com.example.is.model.IHomeSchoolRouteDataModel;
import com.example.is.view.IHomeSchoolRouteDataView;
import com.xckj.base.base.BasePresenter;
import com.xckj.base.base.IBaseModel;
import java.util.ArrayList;
import java.util.Map;

public class HomeSchoolRouteDataPresenter extends BasePresenter<IHomeSchoolRouteDataView> {
    private IHomeSchoolRouteDataModel model = new HomeSchoolRouteDataModel();
    private IBaseModel.IBaseCallBackWithListResultAndToastMsg<HomeSchoolRouteGroupsBean> mGetGroupsCallBack = new IBaseModel.IBaseCallBackWithListResultAndToastMsg<HomeSchoolRouteGroupsBean>() { // from class: com.example.is.presenter.HomeSchoolRouteDataPresenter.1
        public void onSuccess(ArrayList<HomeSchoolRouteGroupsBean> arrayList) {
            if (HomeSchoolRouteDataPresenter.this.isViewAttached()) {
                ((IHomeSchoolRouteDataView) HomeSchoolRouteDataPresenter.this.getView()).hideLoading();
                ((IHomeSchoolRouteDataView) HomeSchoolRouteDataPresenter.this.getView()).getGroupsSucc(arrayList);
            }
        }

        public void onFail(String str) {
            if (HomeSchoolRouteDataPresenter.this.isViewAttached()) {
                ((IHomeSchoolRouteDataView) HomeSchoolRouteDataPresenter.this.getView()).hideLoading();
                ((IHomeSchoolRouteDataView) HomeSchoolRouteDataPresenter.this.getView()).showToastMsg(str);
            }
        }

        public void onFail(int i) {
            if (HomeSchoolRouteDataPresenter.this.isViewAttached()) {
                ((IHomeSchoolRouteDataView) HomeSchoolRouteDataPresenter.this.getView()).hideLoading();
                ((IHomeSchoolRouteDataView) HomeSchoolRouteDataPresenter.this.getView()).showToastMsg(i);
            }
        }
    };
    private IBaseModel.IBaseCallBackWithListResultAndToastMsg<HomeSchoolRouteDataItem> mGetDatasCallBack = new IBaseModel.IBaseCallBackWithListResultAndToastMsg<HomeSchoolRouteDataItem>() { // from class: com.example.is.presenter.HomeSchoolRouteDataPresenter.2
        public void onSuccess(ArrayList<HomeSchoolRouteDataItem> arrayList) {
            if (HomeSchoolRouteDataPresenter.this.isViewAttached()) {
                ((IHomeSchoolRouteDataView) HomeSchoolRouteDataPresenter.this.getView()).hideLoading();
                ((IHomeSchoolRouteDataView) HomeSchoolRouteDataPresenter.this.getView()).getDataSucc(arrayList);
                ((IHomeSchoolRouteDataView) HomeSchoolRouteDataPresenter.this.getView()).RefreshComplete();
            }
        }

        public void onFail(String str) {
            if (HomeSchoolRouteDataPresenter.this.isViewAttached()) {
                ((IHomeSchoolRouteDataView) HomeSchoolRouteDataPresenter.this.getView()).hideLoading();
                ((IHomeSchoolRouteDataView) HomeSchoolRouteDataPresenter.this.getView()).showToastMsg(str);
                ((IHomeSchoolRouteDataView) HomeSchoolRouteDataPresenter.this.getView()).RefreshComplete();
            }
        }

        public void onFail(int i) {
            if (HomeSchoolRouteDataPresenter.this.isViewAttached()) {
                ((IHomeSchoolRouteDataView) HomeSchoolRouteDataPresenter.this.getView()).hideLoading();
                ((IHomeSchoolRouteDataView) HomeSchoolRouteDataPresenter.this.getView()).showToastMsg(i);
                ((IHomeSchoolRouteDataView) HomeSchoolRouteDataPresenter.this.getView()).RefreshComplete();
            }
        }
    };
    private IBaseModel.IBaseCallBackWithStringResultAndToastMsg mDeleteFenceItemCallback = new IBaseModel.IBaseCallBackWithStringResultAndToastMsg() { // from class: com.example.is.presenter.HomeSchoolRouteDataPresenter.3
        public void onSuccess(String str) {
            if (HomeSchoolRouteDataPresenter.this.isViewAttached()) {
                ((IHomeSchoolRouteDataView) HomeSchoolRouteDataPresenter.this.getView()).hideLoading();
                ((IHomeSchoolRouteDataView) HomeSchoolRouteDataPresenter.this.getView()).deleteFenceSucc();
            }
        }

        public void onFail(String str) {
            if (HomeSchoolRouteDataPresenter.this.isViewAttached()) {
                ((IHomeSchoolRouteDataView) HomeSchoolRouteDataPresenter.this.getView()).hideLoading();
                ((IHomeSchoolRouteDataView) HomeSchoolRouteDataPresenter.this.getView()).showToastMsg(str);
                ((IHomeSchoolRouteDataView) HomeSchoolRouteDataPresenter.this.getView()).deleteFenceFail();
            }
        }

        public void onFail(int i) {
            if (HomeSchoolRouteDataPresenter.this.isViewAttached()) {
                ((IHomeSchoolRouteDataView) HomeSchoolRouteDataPresenter.this.getView()).hideLoading();
                ((IHomeSchoolRouteDataView) HomeSchoolRouteDataPresenter.this.getView()).showToastMsg(i);
                ((IHomeSchoolRouteDataView) HomeSchoolRouteDataPresenter.this.getView()).deleteFenceFail();
            }
        }
    };

    public HomeSchoolRouteDataPresenter(Activity activity) {
    }

    public void requestGroups(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            ((IHomeSchoolRouteDataView) getView()).showLoading(2131821266, false);
            this.model.requestGroups(str, map, this.mGetGroupsCallBack);
        }
    }

    public void requestFenceData(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            ((IHomeSchoolRouteDataView) getView()).showLoading(2131821266, false);
            this.model.requestFenceData(str, map, this.mGetDatasCallBack);
        }
    }

    public void deleteFenceItem(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            ((IHomeSchoolRouteDataView) getView()).showLoading(R.string.deleting, false);
            this.model.deleteFenceItem(str, map, this.mDeleteFenceItemCallback);
        }
    }
}