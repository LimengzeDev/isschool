package com.example.is.presenter;

import android.app.Activity;
import com.example.is.R;
import com.example.is.bean.jsonbean.LoginGetFlagJsonBean;
import com.example.is.bean.jsonbean.UserSelectInfoJsonBean;
import com.example.is.bean.login.InputLoginInfoBean;
import com.example.is.model.ILoginNewModel;
import com.example.is.model.LoadModel;
import com.example.is.model.LoginNewModel;
import com.example.is.view.IInputUserAndPwdView;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.base.BasePresenter;
import com.xckj.base.base.IBaseModel;
import com.xckj.base.bean.dbbean.DBDistrict;
import com.xckj.base.bean.dbbean.DBSchool;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class InputUserAndPwdPresenter extends BasePresenter<IInputUserAndPwdView> {
    private LoadModel mLoadModel;
    private LoginNewModel mLoginModel;
    private List<String> schoolList;
    private ArrayList<LoginGetFlagJsonBean.LoginUserInfoBean> selectSchoolResultList;
    private int loginLoadingResId = R.string.login_next;
    private ILoginNewModel.ILoginGetFlagCallBack loginFlagCallBack = new ILoginNewModel.ILoginGetFlagCallBack() { // from class: com.example.is.presenter.InputUserAndPwdPresenter.1
        @Override // com.example.is.model.ILoginNewModel.ILoginGetFlagCallBack
        public void onSuccess(LoginGetFlagJsonBean loginGetFlagJsonBean) {
            if (InputUserAndPwdPresenter.this.isViewAttached()) {
                ((IInputUserAndPwdView) InputUserAndPwdPresenter.this.getView()).hideInputPhone();
                ((IInputUserAndPwdView) InputUserAndPwdPresenter.this.getView()).getLoginFlag(loginGetFlagJsonBean);
            }
        }

        @Override // com.example.is.model.ILoginNewModel.ILoginGetFlagCallBack
        public void onFail(String str) {
            if (InputUserAndPwdPresenter.this.isViewAttached()) {
                ((IInputUserAndPwdView) InputUserAndPwdPresenter.this.getView()).loginFail(str);
            }
        }

        @Override // com.example.is.model.ILoginNewModel.ILoginGetFlagCallBack
        public void onFail(int i) {
            if (InputUserAndPwdPresenter.this.isViewAttached()) {
                ((IInputUserAndPwdView) InputUserAndPwdPresenter.this.getView()).loginFail(i);
            }
        }
    };
    private IBaseModel.IBaseCallBackWithMapResult configCallBack = new IBaseModel.IBaseCallBackWithMapResult() { // from class: com.example.is.presenter.InputUserAndPwdPresenter.2
        public void onSuccess(Map<String, Object> map) {
            if (InputUserAndPwdPresenter.this.isViewAttached()) {
                ((IInputUserAndPwdView) InputUserAndPwdPresenter.this.getView()).getLoginConfig(map);
            }
        }

        public void onFail() {
            if (InputUserAndPwdPresenter.this.isViewAttached()) {
                ((IInputUserAndPwdView) InputUserAndPwdPresenter.this.getView()).loginFail(2131821470);
            }
        }
    };
    private IBaseModel.IBaseCallBack configSaveCallBack = new IBaseModel.IBaseCallBack() { // from class: com.example.is.presenter.InputUserAndPwdPresenter.3
        public void onProgress() {
        }

        public void onSuccess() {
            if (InputUserAndPwdPresenter.this.isViewAttached()) {
                ((IInputUserAndPwdView) InputUserAndPwdPresenter.this.getView()).hideLoading();
                ((IInputUserAndPwdView) InputUserAndPwdPresenter.this.getView()).loginSuccess();
            }
        }

        public void onFail() {
            if (InputUserAndPwdPresenter.this.isViewAttached()) {
                ((IInputUserAndPwdView) InputUserAndPwdPresenter.this.getView()).hideLoading();
            }
        }
    };
    private IBaseModel.IBaseCallBack dbUpdateCallBack = new IBaseModel.IBaseCallBack() { // from class: com.example.is.presenter.InputUserAndPwdPresenter.4
        public void onProgress() {
        }

        public void onSuccess() {
            InputUserAndPwdPresenter inputUserAndPwdPresenter = InputUserAndPwdPresenter.this;
            inputUserAndPwdPresenter.schoolList = inputUserAndPwdPresenter.mLoginModel.parseSchoolSelect(InputUserAndPwdPresenter.this.selectSchoolResultList);
            List<DBDistrict> parseProvinceList = InputUserAndPwdPresenter.this.mLoginModel.parseProvinceList(InputUserAndPwdPresenter.this.schoolList);
            InputUserAndPwdPresenter inputUserAndPwdPresenter2 = InputUserAndPwdPresenter.this;
            inputUserAndPwdPresenter2.showSchoolSelectView(inputUserAndPwdPresenter2.schoolList, parseProvinceList);
        }

        public void onFail() {
            if (InputUserAndPwdPresenter.this.isViewAttached()) {
                ((IInputUserAndPwdView) InputUserAndPwdPresenter.this.getView()).loginFail(R.string.toast_synchro_fail);
            }
        }
    };
    private IBaseModel.IBaseCallBackWithStringResultAndToastMsg getSmsCodeCallBack = new IBaseModel.IBaseCallBackWithStringResultAndToastMsg() { // from class: com.example.is.presenter.InputUserAndPwdPresenter.5
        public void onSuccess(String str) {
            if (InputUserAndPwdPresenter.this.isViewAttached()) {
                ((IInputUserAndPwdView) InputUserAndPwdPresenter.this.getView()).getSmsCodeSuccess(str);
            }
        }

        public void onFail(String str) {
            if (InputUserAndPwdPresenter.this.isViewAttached()) {
                ((IInputUserAndPwdView) InputUserAndPwdPresenter.this.getView()).getSmsCodeFail(str);
                ((IInputUserAndPwdView) InputUserAndPwdPresenter.this.getView()).loginFail(str);
            }
        }

        public void onFail(int i) {
            if (InputUserAndPwdPresenter.this.isViewAttached()) {
                ((IInputUserAndPwdView) InputUserAndPwdPresenter.this.getView()).getSmsCodeFail(i);
                ((IInputUserAndPwdView) InputUserAndPwdPresenter.this.getView()).loginFail(i);
            }
        }
    };

    public InputUserAndPwdPresenter(Activity activity) {
        this.mLoginModel = new LoginNewModel(activity);
        this.mLoadModel = new LoadModel(activity);
    }

    public void sendToGetLoginFlag(InputLoginInfoBean inputLoginInfoBean) {
        if (isViewAttached()) {
            if (inputLoginInfoBean == null) {
                ((IInputUserAndPwdView) getView()).showToastMsg(R.string.toast_namenull);
            } else if (IsStringUtil.isEmpty(inputLoginInfoBean.getLoginInputID())) {
                ((IInputUserAndPwdView) getView()).showToastMsg(R.string.toast_namenull);
            } else if (IsStringUtil.isEmpty(inputLoginInfoBean.getPassword())) {
                ((IInputUserAndPwdView) getView()).showToastMsg(R.string.toast_mimanull);
            } else {
                ((IInputUserAndPwdView) getView()).showLoading(this.loginLoadingResId, false);
                this.mLoginModel.sendToGetLoginFlag(inputLoginInfoBean, this.loginFlagCallBack);
            }
        }
    }

    public void sendToGetLoginFlagBySms(InputLoginInfoBean inputLoginInfoBean) {
        if (isViewAttached()) {
            if (inputLoginInfoBean == null) {
                ((IInputUserAndPwdView) getView()).showToastMsg(R.string.toast_namenull);
            } else if (IsStringUtil.isEmpty(inputLoginInfoBean.getLoginInputID())) {
                ((IInputUserAndPwdView) getView()).showToastMsg(R.string.toast_namenull);
            } else if (IsStringUtil.isEmpty(inputLoginInfoBean.getSmsCode())) {
                ((IInputUserAndPwdView) getView()).showToastMsg(R.string.toast_sms_null);
            } else {
                ((IInputUserAndPwdView) getView()).showLoading(this.loginLoadingResId, false);
                this.mLoginModel.sendToGetLoginFlagBySms(inputLoginInfoBean, this.loginFlagCallBack);
            }
        }
    }

    public void sendToGetConfig(InputLoginInfoBean inputLoginInfoBean) {
        if (isViewAttached()) {
            ((IInputUserAndPwdView) getView()).showLoading(this.loginLoadingResId, false);
        }
        this.mLoginModel.sendToGetConfig(inputLoginInfoBean, this.configCallBack);
    }

    public void requestSmsCode(String str) {
        this.mLoginModel.requestSmsCode(str, this.getSmsCodeCallBack);
    }

    public void getUserSelectInfoList(ArrayList<LoginGetFlagJsonBean.LoginUserInfoBean> arrayList) {
        List<UserSelectInfoJsonBean> parseUserSelectList = this.mLoginModel.parseUserSelectList(arrayList);
        if (isViewAttached()) {
            ((IInputUserAndPwdView) getView()).hideLoading();
            ((IInputUserAndPwdView) getView()).showUserSelectView(parseUserSelectList);
        }
    }

    public void getSchoolSelectInfoList(ArrayList<LoginGetFlagJsonBean.LoginUserInfoBean> arrayList) {
        this.selectSchoolResultList = arrayList;
        this.mLoadModel.getServerDbVersion(new IBaseModel.IBaseCallBack() { // from class: com.example.is.presenter.InputUserAndPwdPresenter.6
            public void onSuccess() {
            }

            public void onFail() {
                InputUserAndPwdPresenter inputUserAndPwdPresenter = InputUserAndPwdPresenter.this;
                inputUserAndPwdPresenter.schoolList = inputUserAndPwdPresenter.mLoginModel.parseSchoolSelect(InputUserAndPwdPresenter.this.selectSchoolResultList);
                List<DBDistrict> parseProvinceList = InputUserAndPwdPresenter.this.mLoginModel.parseProvinceList(InputUserAndPwdPresenter.this.schoolList);
                InputUserAndPwdPresenter inputUserAndPwdPresenter2 = InputUserAndPwdPresenter.this;
                inputUserAndPwdPresenter2.showSchoolSelectView(inputUserAndPwdPresenter2.schoolList, parseProvinceList);
            }

            public void onProgress() {
                if (InputUserAndPwdPresenter.this.isViewAttached()) {
                    ((IInputUserAndPwdView) InputUserAndPwdPresenter.this.getView()).showLoading(R.string.dialog_synchro, false);
                }
            }
        }, this.dbUpdateCallBack);
    }

    public void getSchoolSelectInfoListByArea(ArrayList<LoginGetFlagJsonBean.LoginUserInfoBean> arrayList) {
        this.selectSchoolResultList = arrayList;
        this.mLoadModel.getServerDbVersion(new IBaseModel.IBaseCallBack() { // from class: com.example.is.presenter.InputUserAndPwdPresenter.7
            public void onSuccess() {
            }

            public void onFail() {
                List<DBSchool> parseSchoolSelectByArea = InputUserAndPwdPresenter.this.mLoginModel.parseSchoolSelectByArea(InputUserAndPwdPresenter.this.selectSchoolResultList);
                if (InputUserAndPwdPresenter.this.isViewAttached()) {
                    ((IInputUserAndPwdView) InputUserAndPwdPresenter.this.getView()).hideLoading();
                    ((IInputUserAndPwdView) InputUserAndPwdPresenter.this.getView()).showSchoolSelectView(parseSchoolSelectByArea);
                }
            }

            public void onProgress() {
                if (InputUserAndPwdPresenter.this.isViewAttached()) {
                    ((IInputUserAndPwdView) InputUserAndPwdPresenter.this.getView()).showLoading(R.string.dialog_synchro, false);
                }
            }
        }, this.dbUpdateCallBack);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showSchoolSelectView(List<String> list, List<DBDistrict> list2) {
        if (isViewAttached()) {
            ((IInputUserAndPwdView) getView()).hideLoading();
            ((IInputUserAndPwdView) getView()).showSchoolSelectView(list2, list);
        }
    }

    public void saveLoginInfo(InputLoginInfoBean inputLoginInfoBean, Map<String, Object> map) {
        this.mLoginModel.saveLoginInfo(inputLoginInfoBean, map, this.configSaveCallBack);
    }
}