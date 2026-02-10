package com.example.is.presenter;

import com.example.is.R;
import com.example.is.model.IPayModel;
import com.example.is.model.PayModel;
import com.example.is.view.IPayView;
import com.xckj.base.base.BasePresenter;
import com.xckj.base.base.IBaseModel;
import java.util.Map;

public class PayPresenter extends BasePresenter<IPayView> {
    IPayModel model = new PayModel();
    private IBaseModel.IBaseCallBackWithMapResult createOrderCallBack = new IBaseModel.IBaseCallBackWithMapResult() { // from class: com.example.is.presenter.PayPresenter.1
        public void onSuccess(Map<String, Object> map) {
            if (PayPresenter.this.isViewAttached()) {
                ((IPayView) PayPresenter.this.getView()).hideLoading();
                ((IPayView) PayPresenter.this.getView()).createOrderSucc(map);
            }
        }

        public void onFail() {
            if (PayPresenter.this.isViewAttached()) {
                ((IPayView) PayPresenter.this.getView()).hideLoading();
                ((IPayView) PayPresenter.this.getView()).showToastMsg(R.string.pay_false);
            }
        }
    };

    public void payToCreateOrder(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            ((IPayView) getView()).showLoading(2131821266, false);
            this.model.createOrder(str, map, this.createOrderCallBack);
        }
    }
}