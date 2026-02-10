package com.example.is.presenter;

import com.example.is.bean.jsonbean.RedPacketDetailJsonBean;
import com.example.is.model.IRedPacketDetailModel;
import com.example.is.model.RedPacketDetailModel;
import com.example.is.view.IRedPacketDetailView;
import com.xckj.base.base.BasePresenter;
import com.xckj.base.base.IBaseModel;
import java.util.ArrayList;
import java.util.Map;

public class RedPacketDetailPresenter extends BasePresenter<IRedPacketDetailView> {
    IRedPacketDetailModel model = new RedPacketDetailModel();
    private IBaseModel.IBaseCallBackWithMapResult getDetailsCallback = new IBaseModel.IBaseCallBackWithMapResult() { // from class: com.example.is.presenter.RedPacketDetailPresenter.1
        public void onSuccess(Map<String, Object> map) {
            if (RedPacketDetailPresenter.this.isViewAttached()) {
                RedPacketDetailJsonBean.AllRedpacketBean allRedpacketBean = (RedPacketDetailJsonBean.AllRedpacketBean) map.get("all_detail");
                ((IRedPacketDetailView) RedPacketDetailPresenter.this.getView()).setRpDetails(allRedpacketBean, (ArrayList) map.get("grab_list"), (RedPacketDetailJsonBean.RedPacketDetail) map.get("grab_detail"));
            }
        }

        public void onFail() {
            if (RedPacketDetailPresenter.this.isViewAttached()) {
                ((IRedPacketDetailView) RedPacketDetailPresenter.this.getView()).showToastMsg(2131821470);
            }
        }
    };

    public void getDetails(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            this.model.getRedPacketDetail(str, map, this.getDetailsCallback);
        }
    }
}