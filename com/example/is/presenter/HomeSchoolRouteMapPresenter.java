package com.example.is.presenter;

import android.app.Activity;
import com.example.is.R;
import com.example.is.bean.jsonbean.HomeSchoolRouteDataItem;
import com.example.is.model.HomeSchoolRouteMapModel;
import com.example.is.model.IHomeSchoolRouteMapModel;
import com.example.is.view.IHomeSchoolRouteMapView;
import com.xckj.base.base.BasePresenter;
import com.xckj.base.base.IBaseModel;
import java.util.Map;

public class HomeSchoolRouteMapPresenter extends BasePresenter<IHomeSchoolRouteMapView> {
    private IHomeSchoolRouteMapModel model = new HomeSchoolRouteMapModel();
    private IHomeSchoolRouteMapModel.IRequestFenceDataCallBack mGetDatasCallBack = new IHomeSchoolRouteMapModel.IRequestFenceDataCallBack() { // from class: com.example.is.presenter.HomeSchoolRouteMapPresenter.1
        @Override // com.example.is.model.IHomeSchoolRouteMapModel.IRequestFenceDataCallBack
        public void onSuccess(HomeSchoolRouteDataItem homeSchoolRouteDataItem) {
            if (HomeSchoolRouteMapPresenter.this.isViewAttached()) {
                ((IHomeSchoolRouteMapView) HomeSchoolRouteMapPresenter.this.getView()).hideLoading();
                ((IHomeSchoolRouteMapView) HomeSchoolRouteMapPresenter.this.getView()).getDataSucc(homeSchoolRouteDataItem);
            }
        }

        @Override // com.example.is.model.IHomeSchoolRouteMapModel.IRequestFenceDataCallBack
        public void onFail(String str) {
            if (HomeSchoolRouteMapPresenter.this.isViewAttached()) {
                ((IHomeSchoolRouteMapView) HomeSchoolRouteMapPresenter.this.getView()).hideLoading();
                ((IHomeSchoolRouteMapView) HomeSchoolRouteMapPresenter.this.getView()).showToastMsg(str);
            }
        }

        @Override // com.example.is.model.IHomeSchoolRouteMapModel.IRequestFenceDataCallBack
        public void onFail(int i) {
            if (HomeSchoolRouteMapPresenter.this.isViewAttached()) {
                ((IHomeSchoolRouteMapView) HomeSchoolRouteMapPresenter.this.getView()).hideLoading();
                ((IHomeSchoolRouteMapView) HomeSchoolRouteMapPresenter.this.getView()).showToastMsg(i);
            }
        }
    };
    private IBaseModel.IBaseCallBackWithStringResultAndToastMsg mDeleteFenceItemCallback = new IBaseModel.IBaseCallBackWithStringResultAndToastMsg() { // from class: com.example.is.presenter.HomeSchoolRouteMapPresenter.2
        public void onSuccess(String str) {
            if (HomeSchoolRouteMapPresenter.this.isViewAttached()) {
                ((IHomeSchoolRouteMapView) HomeSchoolRouteMapPresenter.this.getView()).hideLoading();
                ((IHomeSchoolRouteMapView) HomeSchoolRouteMapPresenter.this.getView()).setFenceSucc();
            }
        }

        public void onFail(String str) {
            if (HomeSchoolRouteMapPresenter.this.isViewAttached()) {
                ((IHomeSchoolRouteMapView) HomeSchoolRouteMapPresenter.this.getView()).hideLoading();
                ((IHomeSchoolRouteMapView) HomeSchoolRouteMapPresenter.this.getView()).showToastMsg(str);
            }
        }

        public void onFail(int i) {
            if (HomeSchoolRouteMapPresenter.this.isViewAttached()) {
                ((IHomeSchoolRouteMapView) HomeSchoolRouteMapPresenter.this.getView()).hideLoading();
                ((IHomeSchoolRouteMapView) HomeSchoolRouteMapPresenter.this.getView()).showToastMsg(i);
            }
        }
    };

    public HomeSchoolRouteMapPresenter(Activity activity) {
    }

    public void requestFenceData(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            ((IHomeSchoolRouteMapView) getView()).showLoading(2131821266, false);
            this.model.requestFenceData(str, map, this.mGetDatasCallBack);
        }
    }

    public void setFenceItem(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            ((IHomeSchoolRouteMapView) getView()).showLoading(R.string.saveing, false);
            this.model.setFenceItem(str, map, this.mDeleteFenceItemCallback);
        }
    }
}