package com.example.is.presenter;

import android.content.Context;
import com.example.is.R;
import com.example.is.bean.jsonbean.FlagJsonBean;
import com.example.is.model.ChangePsdModel;
import com.example.is.model.IChangePsdModel;
import com.example.is.view.IChangePsdView;
import com.xckj.base.base.BasePresenter;

public class ChangePsdPresenter extends BasePresenter<IChangePsdView> {
    private IChangePsdModel model;
    private IChangePsdModel.IGetPwdRuleCallback getPwdRuleCallBack = new IChangePsdModel.IGetPwdRuleCallback() { // from class: com.example.is.presenter.ChangePsdPresenter.1
        @Override // com.example.is.model.IChangePsdModel.IGetPwdRuleCallback
        public void onSuccess(FlagJsonBean flagJsonBean) {
            if (ChangePsdPresenter.this.isViewAttached()) {
                ((IChangePsdView) ChangePsdPresenter.this.getView()).hideLoading();
                ((IChangePsdView) ChangePsdPresenter.this.getView()).setPwdRule(flagJsonBean);
            }
        }

        @Override // com.example.is.model.IChangePsdModel.IGetPwdRuleCallback
        public void onFail(String str) {
            if (ChangePsdPresenter.this.isViewAttached()) {
                ((IChangePsdView) ChangePsdPresenter.this.getView()).hideLoading();
                ((IChangePsdView) ChangePsdPresenter.this.getView()).showToastMsg(str);
            }
        }
    };
    private IChangePsdModel.IChangePsdCallback changePsdCallback = new IChangePsdModel.IChangePsdCallback() { // from class: com.example.is.presenter.ChangePsdPresenter.2
        @Override // com.example.is.model.IChangePsdModel.IChangePsdCallback
        public void onSuccess(String str) {
            if (ChangePsdPresenter.this.isViewAttached()) {
                ((IChangePsdView) ChangePsdPresenter.this.getView()).hideLoading();
                ((IChangePsdView) ChangePsdPresenter.this.getView()).logout();
                ((IChangePsdView) ChangePsdPresenter.this.getView()).showToastMsg(str);
            }
        }

        @Override // com.example.is.model.IChangePsdModel.IChangePsdCallback
        public void onFail(String str) {
            if (ChangePsdPresenter.this.isViewAttached()) {
                ((IChangePsdView) ChangePsdPresenter.this.getView()).hideLoading();
                ((IChangePsdView) ChangePsdPresenter.this.getView()).showToastMsg(str);
            }
        }
    };

    public ChangePsdPresenter(Context context) {
        this.model = new ChangePsdModel(context);
    }

    public void changePsd(String str, String str2, String str3, String str4, String str5) {
        if (isViewAttached()) {
            this.model.changePsd(str, str2, str3, str4, str5, this.changePsdCallback);
        }
    }

    public void getPwdRule(String str, String str2, String str3) {
        if (isViewAttached()) {
            ((IChangePsdView) getView()).showLoading(R.string.load_please_wait, false);
            this.model.getPwdRule(str, str2, str3, this.getPwdRuleCallBack);
        }
    }
}