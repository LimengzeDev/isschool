package com.example.is.presenter;

import com.example.is.R;
import com.example.is.model.IPayJifenModel;
import com.example.is.model.PayJifenModel;
import com.example.is.view.IPayJifenView;
import com.xckj.base.base.BasePresenter;
import com.xckj.base.base.IBaseModel;
import java.util.Map;

public class PayJifenPresenter extends BasePresenter<IPayJifenView> {
    IPayJifenModel model = new PayJifenModel();
    private IBaseModel.IBaseCallBackWithMapResult createOrderCallBack = new IBaseModel.IBaseCallBackWithMapResult() { // from class: com.example.is.presenter.PayJifenPresenter.1
        public void onSuccess(Map<String, Object> map) {
            if (PayJifenPresenter.this.isViewAttached()) {
                ((IPayJifenView) PayJifenPresenter.this.getView()).hideLoading();
                ((IPayJifenView) PayJifenPresenter.this.getView()).createOrderSucc(map);
            }
        }

        public void onFail() {
            if (PayJifenPresenter.this.isViewAttached()) {
                ((IPayJifenView) PayJifenPresenter.this.getView()).hideLoading();
                ((IPayJifenView) PayJifenPresenter.this.getView()).showToastMsg(R.string.pay_false);
            }
        }
    };

    public void payToSendRedPacket(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            ((IPayJifenView) getView()).showLoading(2131821266, false);
            this.model.createOrder(str, map, this.createOrderCallBack);
        }
    }
}