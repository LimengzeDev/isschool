package com.example.is.presenter;

import android.content.Context;
import com.example.is.model.HomeNewsModel;
import com.example.is.model.IHomeNewsModel;
import com.example.is.view.IHomeView;
import com.xckj.base.base.BasePresenter;
import com.xckj.base.base.IBaseModel;

public class HomePresenter extends BasePresenter<IHomeView> {
    private IHomeNewsModel mHomeNewsModel;
    private IBaseModel.IBaseCallBackWithStringResult weatherCallBack = new IBaseModel.IBaseCallBackWithStringResult() { // from class: com.example.is.presenter.HomePresenter.1
        public void onFail() {
        }

        public void onSuccess(String str) {
            if (HomePresenter.this.isViewAttached()) {
                ((IHomeView) HomePresenter.this.getView()).showWeather(str);
            }
        }
    };

    public HomePresenter(Context context) {
        this.mHomeNewsModel = new HomeNewsModel(context);
    }

    public void getWeather(String str) {
        this.mHomeNewsModel.getWeather(str, this.weatherCallBack);
    }
}