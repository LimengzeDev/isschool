package com.example.is.presenter;

import android.app.Activity;
import com.example.is.bean.jsonbean.GetKaoqinAllGroupsJsonBean;
import com.example.is.bean.jsonbean.UpdatePhoneIdJsonBean;
import com.example.is.model.GetKaoqinGroupsModel;
import com.example.is.model.IGetKaoqinGroupsModel;
import com.example.is.view.IGetKaoqinGroupsView;
import com.xckj.base.base.BasePresenter;
import com.xckj.base.base.IBaseModel;
import java.util.ArrayList;
import java.util.Map;

public class GetKaoqinGroupsPresenter extends BasePresenter<IGetKaoqinGroupsView> {
    private Activity mActivity;
    private IGetKaoqinGroupsModel model;
    private IBaseModel.IBaseCallBackWithMapResultAndToastMsg mCallBack = new IBaseModel.IBaseCallBackWithMapResultAndToastMsg() { // from class: com.example.is.presenter.GetKaoqinGroupsPresenter.1
        public void onSuccess(Map<String, Object> map) {
            if (GetKaoqinGroupsPresenter.this.isViewAttached()) {
                ((IGetKaoqinGroupsView) GetKaoqinGroupsPresenter.this.getView()).hideLoading();
                ((IGetKaoqinGroupsView) GetKaoqinGroupsPresenter.this.getView()).getDataSucc(map);
            }
        }

        public void onFail(String str) {
            if (GetKaoqinGroupsPresenter.this.isViewAttached()) {
                ((IGetKaoqinGroupsView) GetKaoqinGroupsPresenter.this.getView()).hideLoading();
                ((IGetKaoqinGroupsView) GetKaoqinGroupsPresenter.this.getView()).showToastMsg(str);
            }
        }

        public void onFail(int i) {
            if (GetKaoqinGroupsPresenter.this.isViewAttached()) {
                ((IGetKaoqinGroupsView) GetKaoqinGroupsPresenter.this.getView()).hideLoading();
                ((IGetKaoqinGroupsView) GetKaoqinGroupsPresenter.this.getView()).showToastMsg(i);
            }
        }
    };
    private IBaseModel.IBaseCallBackWithListResultAndToastMsg<GetKaoqinAllGroupsJsonBean> mGetAllCallBack = new IBaseModel.IBaseCallBackWithListResultAndToastMsg<GetKaoqinAllGroupsJsonBean>() { // from class: com.example.is.presenter.GetKaoqinGroupsPresenter.2
        public void onSuccess(ArrayList<GetKaoqinAllGroupsJsonBean> arrayList) {
            if (GetKaoqinGroupsPresenter.this.isViewAttached()) {
                ((IGetKaoqinGroupsView) GetKaoqinGroupsPresenter.this.getView()).hideLoading();
                ((IGetKaoqinGroupsView) GetKaoqinGroupsPresenter.this.getView()).getAllGroupSucc(arrayList);
            }
        }

        public void onFail(String str) {
            if (GetKaoqinGroupsPresenter.this.isViewAttached()) {
                ((IGetKaoqinGroupsView) GetKaoqinGroupsPresenter.this.getView()).hideLoading();
                ((IGetKaoqinGroupsView) GetKaoqinGroupsPresenter.this.getView()).showToastMsg(str);
            }
        }

        public void onFail(int i) {
            if (GetKaoqinGroupsPresenter.this.isViewAttached()) {
                ((IGetKaoqinGroupsView) GetKaoqinGroupsPresenter.this.getView()).hideLoading();
                ((IGetKaoqinGroupsView) GetKaoqinGroupsPresenter.this.getView()).showToastMsg(i);
            }
        }
    };
    private IGetKaoqinGroupsModel.CheckPhoneIdCallBack checkPhoneIdCallBack = new IGetKaoqinGroupsModel.CheckPhoneIdCallBack() { // from class: com.example.is.presenter.GetKaoqinGroupsPresenter.3
        @Override // com.example.is.model.IGetKaoqinGroupsModel.CheckPhoneIdCallBack
        public void onSuccess(UpdatePhoneIdJsonBean updatePhoneIdJsonBean) {
            if (GetKaoqinGroupsPresenter.this.isViewAttached()) {
                ((IGetKaoqinGroupsView) GetKaoqinGroupsPresenter.this.getView()).showUpdatePhoneId(updatePhoneIdJsonBean);
            }
        }

        @Override // com.example.is.model.IGetKaoqinGroupsModel.CheckPhoneIdCallBack
        public void onFail() {
            if (GetKaoqinGroupsPresenter.this.isViewAttached()) {
                ((IGetKaoqinGroupsView) GetKaoqinGroupsPresenter.this.getView()).checkPhoneIdFailed(null);
                ((IGetKaoqinGroupsView) GetKaoqinGroupsPresenter.this.getView()).showToastMsg(2131821470);
            }
        }
    };
    private IBaseModel.IBaseCallBackToastMsg updatePhoneIdCallBack = new IBaseModel.IBaseCallBackToastMsg() { // from class: com.example.is.presenter.GetKaoqinGroupsPresenter.4
        public void onSuccess() {
            if (GetKaoqinGroupsPresenter.this.isViewAttached()) {
                ((IGetKaoqinGroupsView) GetKaoqinGroupsPresenter.this.getView()).hideLoading();
            }
        }

        public void onFail(String str) {
            if (GetKaoqinGroupsPresenter.this.isViewAttached()) {
                ((IGetKaoqinGroupsView) GetKaoqinGroupsPresenter.this.getView()).hideLoading();
                ((IGetKaoqinGroupsView) GetKaoqinGroupsPresenter.this.getView()).showToastMsg(str);
                ((IGetKaoqinGroupsView) GetKaoqinGroupsPresenter.this.getView()).updatePhoneIdFailed(str);
            }
        }

        public void onFail(int i) {
            if (GetKaoqinGroupsPresenter.this.isViewAttached()) {
                ((IGetKaoqinGroupsView) GetKaoqinGroupsPresenter.this.getView()).hideLoading();
                ((IGetKaoqinGroupsView) GetKaoqinGroupsPresenter.this.getView()).showToastMsg(i);
                ((IGetKaoqinGroupsView) GetKaoqinGroupsPresenter.this.getView()).updatePhoneIdFailed(null);
            }
        }
    };
    private IBaseModel.IBaseCallBackToastMsg requestPhoneIdCallBack = new IBaseModel.IBaseCallBackToastMsg() { // from class: com.example.is.presenter.GetKaoqinGroupsPresenter.5
        public void onSuccess() {
            if (GetKaoqinGroupsPresenter.this.isViewAttached()) {
                ((IGetKaoqinGroupsView) GetKaoqinGroupsPresenter.this.getView()).hideLoading();
            }
        }

        public void onFail(String str) {
            if (GetKaoqinGroupsPresenter.this.isViewAttached()) {
                ((IGetKaoqinGroupsView) GetKaoqinGroupsPresenter.this.getView()).hideLoading();
                ((IGetKaoqinGroupsView) GetKaoqinGroupsPresenter.this.getView()).showToastMsg(str);
                ((IGetKaoqinGroupsView) GetKaoqinGroupsPresenter.this.getView()).requestPhoneIdFailed(str);
            }
        }

        public void onFail(int i) {
            if (GetKaoqinGroupsPresenter.this.isViewAttached()) {
                ((IGetKaoqinGroupsView) GetKaoqinGroupsPresenter.this.getView()).hideLoading();
                ((IGetKaoqinGroupsView) GetKaoqinGroupsPresenter.this.getView()).showToastMsg(i);
                ((IGetKaoqinGroupsView) GetKaoqinGroupsPresenter.this.getView()).requestPhoneIdFailed(null);
            }
        }
    };

    public GetKaoqinGroupsPresenter(Activity activity) {
        this.mActivity = activity;
        this.model = new GetKaoqinGroupsModel(activity);
    }

    public void getKaoqinPlace(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            ((IGetKaoqinGroupsView) getView()).showLoading(2131821266, false);
            this.model.requestGetKaoqinGroups(str, map, this.mCallBack);
        }
    }

    public void getAllKaoqinPlace(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            ((IGetKaoqinGroupsView) getView()).showLoading(2131821266, false);
            this.model.requestGetAllKaoqinGroups(str, map, this.mGetAllCallBack);
        }
    }

    public void checkPhoneId(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            this.model.checkPhoneId(str, map, this.checkPhoneIdCallBack);
        }
    }

    public void updatePhoneId(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            ((IGetKaoqinGroupsView) getView()).showLoading(2131821266, false);
            this.model.updatePhoneId(str, map, this.updatePhoneIdCallBack);
        }
    }

    public void requestPhoneId(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            ((IGetKaoqinGroupsView) getView()).showLoading(2131821266, false);
            this.model.requestPhoneId(str, map, this.requestPhoneIdCallBack);
        }
    }
}