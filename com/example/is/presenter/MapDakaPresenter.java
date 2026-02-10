package com.example.is.presenter;

import com.example.is.R;
import com.example.is.model.IKaoqinHistoryModel;
import com.example.is.model.IMapDakaModel;
import com.example.is.model.MapDakaModel;
import com.example.is.view.IMapDakaView;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.base.BasePresenter;
import com.xckj.base.base.IBaseModel;
import com.xckj.httplibrary.KeyValue;
import java.util.List;
import java.util.Map;

public class MapDakaPresenter extends BasePresenter<IMapDakaView> {
    private IMapDakaModel model = new MapDakaModel();
    private IBaseModel.IBaseCallBackWithMapResultAndToastMsg getPlaceInfoCallBack = new IBaseModel.IBaseCallBackWithMapResultAndToastMsg() { // from class: com.example.is.presenter.MapDakaPresenter.1
        public void onSuccess(Map<String, Object> map) {
            if (MapDakaPresenter.this.isViewAttached()) {
                ((IMapDakaView) MapDakaPresenter.this.getView()).getDataSucc(map);
            }
        }

        public void onFail(String str) {
            if (MapDakaPresenter.this.isViewAttached()) {
                ((IMapDakaView) MapDakaPresenter.this.getView()).showToastMsg(str);
            }
        }

        public void onFail(int i) {
            if (MapDakaPresenter.this.isViewAttached()) {
                ((IMapDakaView) MapDakaPresenter.this.getView()).showToastMsg(i);
            }
        }
    };
    private IBaseModel.IBaseCallBackWithStringResultAndToastMsg dakaCallBack = new IBaseModel.IBaseCallBackWithStringResultAndToastMsg() { // from class: com.example.is.presenter.MapDakaPresenter.2
        public void onSuccess(String str) {
            if (MapDakaPresenter.this.isViewAttached()) {
                ((IMapDakaView) MapDakaPresenter.this.getView()).hideLoading();
                ((IMapDakaView) MapDakaPresenter.this.getView()).dakaSucc(str);
            }
        }

        public void onFail(String str) {
            if (MapDakaPresenter.this.isViewAttached()) {
                ((IMapDakaView) MapDakaPresenter.this.getView()).hideLoading();
                ((IMapDakaView) MapDakaPresenter.this.getView()).showToastMsg(str);
            }
        }

        public void onFail(int i) {
            if (MapDakaPresenter.this.isViewAttached()) {
                ((IMapDakaView) MapDakaPresenter.this.getView()).hideLoading();
                ((IMapDakaView) MapDakaPresenter.this.getView()).showToastMsg(i);
            }
        }
    };
    private IKaoqinHistoryModel.IGetUUIDCallBack mUpdateKaoqinUuidCallback = new IKaoqinHistoryModel.IGetUUIDCallBack() { // from class: com.example.is.presenter.MapDakaPresenter.3
        @Override // com.example.is.model.IKaoqinHistoryModel.IGetUUIDCallBack
        public void onSuccess(String str) {
            if (MapDakaPresenter.this.isViewAttached()) {
                ((IMapDakaView) MapDakaPresenter.this.getView()).showToastMsg(R.string.update_success);
                ((IMapDakaView) MapDakaPresenter.this.getView()).saveKaoqinUUID(str);
            }
        }

        @Override // com.example.is.model.IKaoqinHistoryModel.IGetUUIDCallBack
        public void onFail(String str, String str2) {
            if (MapDakaPresenter.this.isViewAttached()) {
                ((IMapDakaView) MapDakaPresenter.this.getView()).showToastMsg(str);
                if (!IsStringUtil.isEmpty(str2)) {
                    ((IMapDakaView) MapDakaPresenter.this.getView()).saveKaoqinUUID(str2);
                } else {
                    ((IMapDakaView) MapDakaPresenter.this.getView()).hideLoading();
                }
            }
        }

        @Override // com.example.is.model.IKaoqinHistoryModel.IGetUUIDCallBack
        public void onFail(int i, String str) {
            if (MapDakaPresenter.this.isViewAttached()) {
                ((IMapDakaView) MapDakaPresenter.this.getView()).showToastMsg(i);
                if (!IsStringUtil.isEmpty(str)) {
                    ((IMapDakaView) MapDakaPresenter.this.getView()).saveKaoqinUUID(str);
                } else {
                    ((IMapDakaView) MapDakaPresenter.this.getView()).hideLoading();
                }
            }
        }
    };

    public void getPlaceInfo(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            this.model.getKaoqinPlaceInfo(str, map, this.getPlaceInfoCallBack);
        }
    }

    public void gotoDaka(String str, List<KeyValue> list) {
        if (isViewAttached()) {
            ((IMapDakaView) getView()).showLoading(2131821266, true);
            this.model.requestDaka(str, list, this.dakaCallBack);
        }
    }

    public void requestUpdateKaoqinUUID(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            ((IMapDakaView) getView()).showLoading(2131821266, false);
            this.model.requestUpdateKaoqinUUID(str, map, this.mUpdateKaoqinUuidCallback);
        }
    }
}