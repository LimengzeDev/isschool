package com.example.is.presenter;

import android.app.Activity;
import com.example.is.bean.jsonbean.LoginGetFlagJsonBean;
import com.example.is.bean.login.InputLoginInfoBean;
import com.example.is.model.ILoginNewModel;
import com.example.is.model.LoadModel;
import com.example.is.view.ILoadView;
import com.xckj.base.base.BasePresenter;
import com.xckj.base.base.IBaseModel;
import java.util.Map;

public class LoadPresenter extends BasePresenter<ILoadView> {
    private LoadModel mLoadModel;
    private ILoginNewModel.ILoginGetFlagCallBack getLoginFlagCallBack = new ILoginNewModel.ILoginGetFlagCallBack() { // from class: com.example.is.presenter.LoadPresenter.1
        @Override // com.example.is.model.ILoginNewModel.ILoginGetFlagCallBack
        public void onSuccess(LoginGetFlagJsonBean loginGetFlagJsonBean) {
            if (LoadPresenter.this.isViewAttached()) {
                ((ILoadView) LoadPresenter.this.getView()).getLoginFlag(loginGetFlagJsonBean);
            }
        }

        @Override // com.example.is.model.ILoginNewModel.ILoginGetFlagCallBack
        public void onFail(String str) {
            if (LoadPresenter.this.isViewAttached()) {
                ((ILoadView) LoadPresenter.this.getView()).hideLoading();
                ((ILoadView) LoadPresenter.this.getView()).showToastMsg(str);
            }
        }

        @Override // com.example.is.model.ILoginNewModel.ILoginGetFlagCallBack
        public void onFail(int i) {
            if (LoadPresenter.this.isViewAttached()) {
                ((ILoadView) LoadPresenter.this.getView()).hideLoading();
                ((ILoadView) LoadPresenter.this.getView()).showToastMsg(i);
            }
        }
    };
    private IBaseModel.IBaseCallBackWithMapResult configCallBack = new IBaseModel.IBaseCallBackWithMapResult() { // from class: com.example.is.presenter.LoadPresenter.2
        public void onSuccess(Map<String, Object> map) {
            if (LoadPresenter.this.isViewAttached()) {
                ((ILoadView) LoadPresenter.this.getView()).getLoginConfig(map);
            }
        }

        public void onFail() {
            if (LoadPresenter.this.isViewAttached()) {
                ((ILoadView) LoadPresenter.this.getView()).loginFail(2131821470);
            }
        }
    };
    private IBaseModel.IBaseCallBack configSaveCallBack = new IBaseModel.IBaseCallBack() { // from class: com.example.is.presenter.LoadPresenter.3
        public void onProgress() {
        }

        public void onSuccess() {
            if (LoadPresenter.this.isViewAttached()) {
                ((ILoadView) LoadPresenter.this.getView()).hideLoading();
                ((ILoadView) LoadPresenter.this.getView()).loginSuccess();
            }
        }

        public void onFail() {
            if (LoadPresenter.this.isViewAttached()) {
                ((ILoadView) LoadPresenter.this.getView()).hideLoading();
            }
        }
    };

    public LoadPresenter(Activity activity) {
        this.mLoadModel = new LoadModel(activity);
    }

    public void sendToGetConfig(InputLoginInfoBean inputLoginInfoBean) {
        this.mLoadModel.sendToGetConfig(inputLoginInfoBean, this.configCallBack);
    }

    public void sendToGetLoginFlag(InputLoginInfoBean inputLoginInfoBean) {
        this.mLoadModel.sendToGetLoginFlag(inputLoginInfoBean, this.getLoginFlagCallBack);
    }

    public void saveLoginInfo(InputLoginInfoBean inputLoginInfoBean, Map<String, Object> map) {
        this.mLoadModel.saveLoginInfo(inputLoginInfoBean, map, this.configSaveCallBack);
    }
}