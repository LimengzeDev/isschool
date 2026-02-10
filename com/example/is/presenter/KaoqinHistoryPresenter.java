package com.example.is.presenter;

import com.example.is.bean.jsonbean.KaoqinHistoryBean;
import com.example.is.model.IKaoqinHistoryModel;
import com.example.is.model.KaoqinHistoryModel;
import com.example.is.view.IKaoqinHistoryView;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.base.BasePresenter;
import java.util.Map;

public class KaoqinHistoryPresenter extends BasePresenter<IKaoqinHistoryView> {
    private IKaoqinHistoryModel model = new KaoqinHistoryModel();
    private IKaoqinHistoryModel.ICallBackWithBeanResultAndToastMsg mCallBack = new IKaoqinHistoryModel.ICallBackWithBeanResultAndToastMsg() { // from class: com.example.is.presenter.KaoqinHistoryPresenter.1
        @Override // com.example.is.model.IKaoqinHistoryModel.ICallBackWithBeanResultAndToastMsg
        public void onSuccess(KaoqinHistoryBean kaoqinHistoryBean) {
            if (KaoqinHistoryPresenter.this.isViewAttached()) {
                ((IKaoqinHistoryView) KaoqinHistoryPresenter.this.getView()).hideLoading();
                ((IKaoqinHistoryView) KaoqinHistoryPresenter.this.getView()).getDataSucc(kaoqinHistoryBean);
            }
        }

        @Override // com.example.is.model.IKaoqinHistoryModel.ICallBackWithBeanResultAndToastMsg
        public void onFail(String str) {
            if (KaoqinHistoryPresenter.this.isViewAttached()) {
                ((IKaoqinHistoryView) KaoqinHistoryPresenter.this.getView()).hideLoading();
                ((IKaoqinHistoryView) KaoqinHistoryPresenter.this.getView()).showToastMsg(str);
                ((IKaoqinHistoryView) KaoqinHistoryPresenter.this.getView()).getDataFailed();
            }
        }

        @Override // com.example.is.model.IKaoqinHistoryModel.ICallBackWithBeanResultAndToastMsg
        public void onFail(int i) {
            if (KaoqinHistoryPresenter.this.isViewAttached()) {
                ((IKaoqinHistoryView) KaoqinHistoryPresenter.this.getView()).hideLoading();
                ((IKaoqinHistoryView) KaoqinHistoryPresenter.this.getView()).showToastMsg(i);
                ((IKaoqinHistoryView) KaoqinHistoryPresenter.this.getView()).getDataFailed();
            }
        }
    };
    private IKaoqinHistoryModel.IGetUUIDCallBack mGetKaoqinUuidCallback = new IKaoqinHistoryModel.IGetUUIDCallBack() { // from class: com.example.is.presenter.KaoqinHistoryPresenter.2
        @Override // com.example.is.model.IKaoqinHistoryModel.IGetUUIDCallBack
        public void onSuccess(String str) {
            if (KaoqinHistoryPresenter.this.isViewAttached()) {
                ((IKaoqinHistoryView) KaoqinHistoryPresenter.this.getView()).saveKaoqinUUID(str);
            }
        }

        @Override // com.example.is.model.IKaoqinHistoryModel.IGetUUIDCallBack
        public void onFail(String str, String str2) {
            if (KaoqinHistoryPresenter.this.isViewAttached()) {
                ((IKaoqinHistoryView) KaoqinHistoryPresenter.this.getView()).showToastMsg(str);
                if (!IsStringUtil.isEmpty(str2)) {
                    ((IKaoqinHistoryView) KaoqinHistoryPresenter.this.getView()).saveKaoqinUUID(str2);
                } else {
                    ((IKaoqinHistoryView) KaoqinHistoryPresenter.this.getView()).hideLoading();
                }
            }
        }

        @Override // com.example.is.model.IKaoqinHistoryModel.IGetUUIDCallBack
        public void onFail(int i, String str) {
            if (KaoqinHistoryPresenter.this.isViewAttached()) {
                ((IKaoqinHistoryView) KaoqinHistoryPresenter.this.getView()).showToastMsg(i);
                if (!IsStringUtil.isEmpty(str)) {
                    ((IKaoqinHistoryView) KaoqinHistoryPresenter.this.getView()).saveKaoqinUUID(str);
                } else {
                    ((IKaoqinHistoryView) KaoqinHistoryPresenter.this.getView()).hideLoading();
                }
            }
        }
    };

    public void getKaoqinHistory(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            ((IKaoqinHistoryView) getView()).showLoading(2131821266, false);
            this.model.requestGetKaoqinHistory(str, map, this.mCallBack);
        }
    }

    public void requestGetKaoqinUUID(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            ((IKaoqinHistoryView) getView()).showLoading(2131821266, false);
            this.model.requestGetKaoqinUUID(str, map, this.mGetKaoqinUuidCallback);
        }
    }
}