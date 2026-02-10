package com.example.is.presenter;

import com.example.is.R;
import com.example.is.model.ISendRedPacketModel;
import com.example.is.model.SendRedPacketModel;
import com.example.is.view.ISendRedPacketView;
import com.xckj.base.base.BasePresenter;
import com.xckj.base.base.IBaseModel;
import java.util.Map;

public class SendPacketPresenter extends BasePresenter<ISendRedPacketView> {
    ISendRedPacketModel model = new SendRedPacketModel();
    private IBaseModel.IBaseCallBackWithMapResult sendRedPacketCallBack = new IBaseModel.IBaseCallBackWithMapResult() { // from class: com.example.is.presenter.SendPacketPresenter.1
        public void onSuccess(Map<String, Object> map) {
            if (SendPacketPresenter.this.isViewAttached()) {
                ((ISendRedPacketView) SendPacketPresenter.this.getView()).hideLoading();
                ((ISendRedPacketView) SendPacketPresenter.this.getView()).createRedPacketSucc(map);
            }
        }

        public void onFail() {
            if (SendPacketPresenter.this.isViewAttached()) {
                ((ISendRedPacketView) SendPacketPresenter.this.getView()).hideLoading();
                ((ISendRedPacketView) SendPacketPresenter.this.getView()).showToastMsg(R.string.pay_false);
            }
        }
    };

    public void payToSendRedPacket(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            ((ISendRedPacketView) getView()).showLoading(2131821266, false);
            this.model.sendRedPacket(str, map, this.sendRedPacketCallBack);
        }
    }
}