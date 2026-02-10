package com.example.is.presenter;

import com.example.is.bean.jsonbean.DakaMapJsonBean;
import com.example.is.model.ISetKaoqinPlaceModel;
import com.example.is.model.SetKaoqinPlaceModel;
import com.example.is.view.ISetKaoqinPlaceView;
import com.xckj.base.base.BasePresenter;
import com.xckj.base.base.IBaseModel;
import java.util.ArrayList;
import java.util.Map;

public class SetKaoqinPlacePresenter extends BasePresenter<ISetKaoqinPlaceView> {
    private ISetKaoqinPlaceModel model = new SetKaoqinPlaceModel();
    private IBaseModel.IBaseCallBackToastMsg mCallBack = new IBaseModel.IBaseCallBackToastMsg() { // from class: com.example.is.presenter.SetKaoqinPlacePresenter.1
        public void onSuccess() {
            if (SetKaoqinPlacePresenter.this.isViewAttached()) {
                ((ISetKaoqinPlaceView) SetKaoqinPlacePresenter.this.getView()).uploadDataSuccess();
            }
        }

        public void onFail(String str) {
            if (SetKaoqinPlacePresenter.this.isViewAttached()) {
                ((ISetKaoqinPlaceView) SetKaoqinPlacePresenter.this.getView()).uploadDataFail(str);
            }
        }

        public void onFail(int i) {
            if (SetKaoqinPlacePresenter.this.isViewAttached()) {
                ((ISetKaoqinPlaceView) SetKaoqinPlacePresenter.this.getView()).hideLoading();
                ((ISetKaoqinPlaceView) SetKaoqinPlacePresenter.this.getView()).showToastMsg(i);
            }
        }
    };
    private IBaseModel.IBaseCallBackWithListResultAndToastMsg<DakaMapJsonBean.KaoqinPlaceBean> getPlaceInfoCallBack = new IBaseModel.IBaseCallBackWithListResultAndToastMsg<DakaMapJsonBean.KaoqinPlaceBean>() { // from class: com.example.is.presenter.SetKaoqinPlacePresenter.2
        public void onFail(int i) {
        }

        public void onFail(String str) {
        }

        public void onSuccess(ArrayList<DakaMapJsonBean.KaoqinPlaceBean> arrayList) {
            if (SetKaoqinPlacePresenter.this.isViewAttached()) {
                ((ISetKaoqinPlaceView) SetKaoqinPlacePresenter.this.getView()).getPlaceSucc(arrayList);
            }
        }
    };

    public void uploadKaoqinPlace(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            this.model.requestSetKaoqinPlace(str, map, this.mCallBack);
        }
    }

    public void getPlaceInfo(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            this.model.getKaoqinPlaceInfo(str, map, this.getPlaceInfoCallBack);
        }
    }
}