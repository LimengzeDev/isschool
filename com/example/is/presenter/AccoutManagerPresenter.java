package com.example.is.presenter;

import android.app.Activity;
import com.example.is.R;
import com.example.is.bean.login.InputLoginInfoBean;
import com.example.is.model.AccoutManagerModel;
import com.example.is.service.ServiceHolder;
import com.example.is.view.IAccoutView;
import com.xckj.base.base.BasePresenter;
import com.xckj.base.base.IBaseModel;
import com.xckj.base.bean.dbbean.DBAccount;
import java.util.Map;

public class AccoutManagerPresenter extends BasePresenter<IAccoutView> {
    private AccoutManagerModel mAccountModel;
    private Activity mContext;
    private IBaseModel.IBaseCallBackWithMapResult configCallBack = new IBaseModel.IBaseCallBackWithMapResult() { // from class: com.example.is.presenter.AccoutManagerPresenter.1
        public void onSuccess(Map<String, Object> map) {
            if (AccoutManagerPresenter.this.isViewAttached()) {
                ((IAccoutView) AccoutManagerPresenter.this.getView()).getLoginConfig(map);
            }
        }

        public void onFail() {
            ((IAccoutView) AccoutManagerPresenter.this.getView()).loginFail(2131821470);
        }
    };
    private IBaseModel.IBaseCallBack configSaveCallBack = new IBaseModel.IBaseCallBack() { // from class: com.example.is.presenter.AccoutManagerPresenter.2
        public void onProgress() {
        }

        public void onSuccess() {
            if (AccoutManagerPresenter.this.isViewAttached()) {
                ((IAccoutView) AccoutManagerPresenter.this.getView()).hideLoading();
                ((IAccoutView) AccoutManagerPresenter.this.getView()).loginSuccess();
            }
        }

        public void onFail() {
            if (AccoutManagerPresenter.this.isViewAttached()) {
                ((IAccoutView) AccoutManagerPresenter.this.getView()).hideLoading();
            }
        }
    };
    private IBaseModel.IBaseCallBack mLogoutCallBack = new IBaseModel.IBaseCallBack() { // from class: com.example.is.presenter.AccoutManagerPresenter.3
        public void onProgress() {
        }

        public void onSuccess() {
            if (AccoutManagerPresenter.this.isViewAttached()) {
                ((IAccoutView) AccoutManagerPresenter.this.getView()).logoutFinish();
            }
        }

        public void onFail() {
            if (AccoutManagerPresenter.this.isViewAttached()) {
                ((IAccoutView) AccoutManagerPresenter.this.getView()).showToastMsg(R.string.toast_log_out_error);
            }
        }
    };

    public AccoutManagerPresenter(Activity activity) {
        this.mContext = activity;
        this.mAccountModel = new AccoutManagerModel(this.mContext);
    }

    public void saveLoginInfo(InputLoginInfoBean inputLoginInfoBean, Map<String, Object> map) {
        this.mAccountModel.saveLoginInfo(inputLoginInfoBean, map, this.configSaveCallBack);
        if (ServiceHolder.getInstance().getHxServiceIntent() != null) {
            this.mContext.stopService(ServiceHolder.getInstance().getHxServiceIntent());
            ServiceHolder.getInstance().setHxServiceIntent(null);
        }
    }

    public void sendToGetConfig(InputLoginInfoBean inputLoginInfoBean) {
        this.mAccountModel.sendToGetConfig(inputLoginInfoBean, this.configCallBack);
    }

    public void logoutAndClearDb(DBAccount dBAccount) {
        if (isViewAttached()) {
            this.mAccountModel.logoutAndClearDb(dBAccount, this.mLogoutCallBack);
        }
    }

    public void clearDb(DBAccount dBAccount) {
        if (isViewAttached()) {
            this.mAccountModel.clearDb(dBAccount);
            ((IAccoutView) getView()).showToastMsg(R.string.toast_delete_success);
        }
    }
}