package com.example.is.presenter;

import com.example.is.bean.jsonbean.ScanFaceJsonBean;
import com.example.is.model.IScanFaceModel;
import com.example.is.model.ScanFaceModel;
import com.example.is.view.IScanFaceView;
import com.xckj.base.base.BasePresenter;
import java.util.Map;

public class ScanFacePresenter extends BasePresenter<IScanFaceView> {
    private IScanFaceModel model = new ScanFaceModel();
    private IScanFaceModel.ICallBackWithBeanResultAndToastMsg mCallBack = new IScanFaceModel.ICallBackWithBeanResultAndToastMsg() { // from class: com.example.is.presenter.ScanFacePresenter.1
        @Override // com.example.is.model.IScanFaceModel.ICallBackWithBeanResultAndToastMsg
        public void onSuccess(ScanFaceJsonBean scanFaceJsonBean) {
            if (ScanFacePresenter.this.isViewAttached()) {
                ((IScanFaceView) ScanFacePresenter.this.getView()).getDataSucc(scanFaceJsonBean);
            }
        }

        @Override // com.example.is.model.IScanFaceModel.ICallBackWithBeanResultAndToastMsg
        public void onFail(String str) {
            if (ScanFacePresenter.this.isViewAttached()) {
                ((IScanFaceView) ScanFacePresenter.this.getView()).getDataFailed();
            }
        }

        @Override // com.example.is.model.IScanFaceModel.ICallBackWithBeanResultAndToastMsg
        public void onFail(int i) {
            if (ScanFacePresenter.this.isViewAttached()) {
                ((IScanFaceView) ScanFacePresenter.this.getView()).getDataFailed();
            }
        }
    };

    public void requestGetScanFace(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            this.model.requestGetScanFace(str, map, this.mCallBack);
        }
    }
}