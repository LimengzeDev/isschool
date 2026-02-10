package com.example.is.presenter;

import com.example.is.model.ITakeTemperatureModel;
import com.example.is.model.TakeTemperatureModel;
import com.example.is.view.ITakeTemperatureView;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.base.BasePresenter;
import com.xckj.base.base.IBaseModel;
import java.util.Map;

public class TakeTemperaturePresenter extends BasePresenter<ITakeTemperatureView> {
    private ITakeTemperatureModel model = new TakeTemperatureModel();
    private IBaseModel.IBaseCallBackWithStringResultAndToastMsg updateCallBack = new IBaseModel.IBaseCallBackWithStringResultAndToastMsg() { // from class: com.example.is.presenter.TakeTemperaturePresenter.1
        public void onSuccess(String str) {
            if (TakeTemperaturePresenter.this.isViewAttached()) {
                if (!IsStringUtil.isEmpty(str)) {
                    ((ITakeTemperatureView) TakeTemperaturePresenter.this.getView()).showToastMsg(str);
                }
                ((ITakeTemperatureView) TakeTemperaturePresenter.this.getView()).hideLoading();
                ((ITakeTemperatureView) TakeTemperaturePresenter.this.getView()).updateSuccess();
            }
        }

        public void onFail(String str) {
            if (TakeTemperaturePresenter.this.isViewAttached()) {
                ((ITakeTemperatureView) TakeTemperaturePresenter.this.getView()).hideLoading();
                ((ITakeTemperatureView) TakeTemperaturePresenter.this.getView()).showToastMsg(str);
                ((ITakeTemperatureView) TakeTemperaturePresenter.this.getView()).updateFailed();
            }
        }

        public void onFail(int i) {
            if (TakeTemperaturePresenter.this.isViewAttached()) {
                ((ITakeTemperatureView) TakeTemperaturePresenter.this.getView()).hideLoading();
                ((ITakeTemperatureView) TakeTemperaturePresenter.this.getView()).showToastMsg(i);
                ((ITakeTemperatureView) TakeTemperaturePresenter.this.getView()).updateFailed();
            }
        }
    };
    private IBaseModel.IBaseCallBackWithMapResultAndToastMsg getTemperatureScopeCallBack = new IBaseModel.IBaseCallBackWithMapResultAndToastMsg() { // from class: com.example.is.presenter.TakeTemperaturePresenter.2
        public void onSuccess(Map<String, Object> map) {
            if (TakeTemperaturePresenter.this.isViewAttached()) {
                ((ITakeTemperatureView) TakeTemperaturePresenter.this.getView()).getTemperatureScopeSuccess(map);
            }
        }

        public void onFail(String str) {
            if (TakeTemperaturePresenter.this.isViewAttached()) {
                ((ITakeTemperatureView) TakeTemperaturePresenter.this.getView()).showToastMsg(str);
            }
        }

        public void onFail(int i) {
            if (TakeTemperaturePresenter.this.isViewAttached()) {
                ((ITakeTemperatureView) TakeTemperaturePresenter.this.getView()).showToastMsg(i);
            }
        }
    };

    public void updateTemperatureData(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            ((ITakeTemperatureView) getView()).showLoading(2131821266, false);
        }
        this.model.updateTemperatureData(str, map, this.updateCallBack);
    }

    public void getTemperatureScope(String str, Map<String, Object> map) {
        this.model.getTemperatureScope(str, map, this.getTemperatureScopeCallBack);
    }
}