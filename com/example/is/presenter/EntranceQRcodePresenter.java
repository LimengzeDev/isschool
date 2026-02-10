package com.example.is.presenter;

import com.example.is.model.EntranceQRcodeModel;
import com.example.is.model.IEntranceQRcodeModel;
import com.example.is.view.IEntranceQRcodeView;
import com.xckj.base.base.BasePresenter;
import java.util.Map;

public class EntranceQRcodePresenter extends BasePresenter<IEntranceQRcodeView> {
    private EntranceQRcodeModel model = new EntranceQRcodeModel();
    private IEntranceQRcodeModel.getEntranceQRcodeCallBack mCallBack = new IEntranceQRcodeModel.getEntranceQRcodeCallBack() { // from class: com.example.is.presenter.EntranceQRcodePresenter.1
        @Override // com.example.is.model.IEntranceQRcodeModel.getEntranceQRcodeCallBack
        public void onSuccessWithUrl(String str) {
            if (EntranceQRcodePresenter.this.isViewAttached()) {
                ((IEntranceQRcodeView) EntranceQRcodePresenter.this.getView()).getQRceodeSuccWithUrl(str);
            }
        }

        @Override // com.example.is.model.IEntranceQRcodeModel.getEntranceQRcodeCallBack
        public void onSuccessWithBase64(String str) {
            if (EntranceQRcodePresenter.this.isViewAttached()) {
                ((IEntranceQRcodeView) EntranceQRcodePresenter.this.getView()).getQRceodeSuccWithBase64(str);
            }
        }

        @Override // com.example.is.model.IEntranceQRcodeModel.getEntranceQRcodeCallBack
        public void onFail(String str) {
            if (EntranceQRcodePresenter.this.isViewAttached()) {
                ((IEntranceQRcodeView) EntranceQRcodePresenter.this.getView()).getQRceodeFail(str);
            }
        }

        @Override // com.example.is.model.IEntranceQRcodeModel.getEntranceQRcodeCallBack
        public void onFail(int i) {
            if (EntranceQRcodePresenter.this.isViewAttached()) {
                ((IEntranceQRcodeView) EntranceQRcodePresenter.this.getView()).getQRceodeFail(i);
            }
        }
    };

    public void getEntranceQRcode(String str, Map<String, String> map) {
        if (isViewAttached()) {
            this.model.getEntranceQRcode(str, map, this.mCallBack);
        }
    }
}