package com.example.is.presenter;

import android.app.Activity;
import com.example.is.bean.login.InputLoginInfoBean;
import com.example.is.model.ISMSModel;
import com.example.is.model.SMSLoginModel;
import com.example.is.view.ISMSView;
import com.xckj.base.base.BasePresenter;
import com.xckj.base.base.IBaseModel;
import java.util.Map;

public class SmsLoginPresenter extends BasePresenter<ISMSView> {
    private SMSLoginModel model;
    private ISMSModel.GetSmsCallBack mGetSmsCallback = new ISMSModel.GetSmsCallBack() { // from class: com.example.is.presenter.SmsLoginPresenter.1
        @Override // com.example.is.model.ISMSModel.GetSmsCallBack
        public void onSuccess(String str, String str2) {
            if (SmsLoginPresenter.this.isViewAttached()) {
                ((ISMSView) SmsLoginPresenter.this.getView()).showToastMsg(str2);
                ((ISMSView) SmsLoginPresenter.this.getView()).getSmsSuccess(str);
            }
        }

        @Override // com.example.is.model.ISMSModel.GetSmsCallBack
        public void onFail(String str) {
            if (SmsLoginPresenter.this.isViewAttached()) {
                ((ISMSView) SmsLoginPresenter.this.getView()).showToastMsg(str);
            }
        }

        @Override // com.example.is.model.ISMSModel.GetSmsCallBack
        public void onFail(int i) {
            if (SmsLoginPresenter.this.isViewAttached()) {
                ((ISMSView) SmsLoginPresenter.this.getView()).showToastMsg(i);
            }
        }
    };
    private IBaseModel.IBaseCallBackWithMapResult mLoginWithSmsCallback = new IBaseModel.IBaseCallBackWithMapResult() { // from class: com.example.is.presenter.SmsLoginPresenter.2
        public void onSuccess(Map<String, Object> map) {
            if (SmsLoginPresenter.this.isViewAttached()) {
                ((ISMSView) SmsLoginPresenter.this.getView()).getLoginConfig(map);
            }
        }

        public void onFail() {
            if (SmsLoginPresenter.this.isViewAttached()) {
                ((ISMSView) SmsLoginPresenter.this.getView()).hideLoading();
                ((ISMSView) SmsLoginPresenter.this.getView()).showToastMsg(2131821470);
            }
        }
    };
    private IBaseModel.IBaseCallBack configSaveCallBack = new IBaseModel.IBaseCallBack() { // from class: com.example.is.presenter.SmsLoginPresenter.3
        public void onProgress() {
        }

        public void onSuccess() {
            if (SmsLoginPresenter.this.isViewAttached()) {
                ((ISMSView) SmsLoginPresenter.this.getView()).hideLoading();
                ((ISMSView) SmsLoginPresenter.this.getView()).loginSuccess();
            }
        }

        public void onFail() {
            if (SmsLoginPresenter.this.isViewAttached()) {
                ((ISMSView) SmsLoginPresenter.this.getView()).hideLoading();
            }
        }
    };

    public SmsLoginPresenter(Activity activity) {
        this.model = new SMSLoginModel(activity);
    }

    public void getSms(String str, InputLoginInfoBean inputLoginInfoBean) {
        if (isViewAttached()) {
            this.model.getSMS(str, inputLoginInfoBean, this.mGetSmsCallback);
        }
    }

    public void loginWithSms(InputLoginInfoBean inputLoginInfoBean) {
        if (isViewAttached()) {
            ((ISMSView) getView()).showLoading(2131821266, false);
            this.model.sendToGetConfig(inputLoginInfoBean, this.mLoginWithSmsCallback);
        }
    }

    public void saveLoginInfo(InputLoginInfoBean inputLoginInfoBean, Map<String, Object> map) {
        this.model.saveLoginInfo(inputLoginInfoBean, map, this.configSaveCallBack);
    }
}