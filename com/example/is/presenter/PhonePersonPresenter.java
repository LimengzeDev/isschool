package com.example.is.presenter;

import com.example.is.R;
import com.example.is.bean.jsonbean.PhoneGroupJsonBean;
import com.example.is.bean.jsonbean.PhoneSchoolJsonBean;
import com.example.is.bean.setting.PersonBean;
import com.example.is.model.IPhonePersonModel;
import com.example.is.model.PhonePersonModel;
import com.example.is.view.IPhonePersonView;
import com.xckj.base.base.BasePresenter;
import com.xckj.base.base.IBaseModel;
import java.util.ArrayList;
import java.util.Map;

public class PhonePersonPresenter extends BasePresenter<IPhonePersonView> {
    IPhonePersonModel model = new PhonePersonModel();
    private IBaseModel.IBaseCallBackWithListResult<PhoneSchoolJsonBean> getSchoolCallBack = new IBaseModel.IBaseCallBackWithListResult<PhoneSchoolJsonBean>() { // from class: com.example.is.presenter.PhonePersonPresenter.1
        public void onSuccess(ArrayList<PhoneSchoolJsonBean> arrayList) {
            if (PhonePersonPresenter.this.isViewAttached()) {
                ((IPhonePersonView) PhonePersonPresenter.this.getView()).setPhoneSchool(arrayList);
            }
        }

        public void onFail() {
            if (PhonePersonPresenter.this.isViewAttached()) {
                ((IPhonePersonView) PhonePersonPresenter.this.getView()).setPhoneSchool(null);
            }
        }
    };
    private IBaseModel.IBaseCallBackWithListResult<PhoneGroupJsonBean> getGroupCallBack = new IBaseModel.IBaseCallBackWithListResult<PhoneGroupJsonBean>() { // from class: com.example.is.presenter.PhonePersonPresenter.2
        public void onSuccess(ArrayList<PhoneGroupJsonBean> arrayList) {
            if (PhonePersonPresenter.this.isViewAttached()) {
                ((IPhonePersonView) PhonePersonPresenter.this.getView()).setPhoneGroup(arrayList);
            }
        }

        public void onFail() {
            if (PhonePersonPresenter.this.isViewAttached()) {
                ((IPhonePersonView) PhonePersonPresenter.this.getView()).showToastMsg(2131820904);
            }
        }
    };
    private IBaseModel.IBaseCallBackWithListResult<PersonBean> getPhonePersonCallBack = new IBaseModel.IBaseCallBackWithListResult<PersonBean>() { // from class: com.example.is.presenter.PhonePersonPresenter.3
        public void onSuccess(ArrayList<PersonBean> arrayList) {
            if (PhonePersonPresenter.this.isViewAttached()) {
                ((IPhonePersonView) PhonePersonPresenter.this.getView()).hideLoading();
                ((IPhonePersonView) PhonePersonPresenter.this.getView()).setPhonePersonList(arrayList);
                ((IPhonePersonView) PhonePersonPresenter.this.getView()).finishRefreshing();
            }
        }

        public void onFail() {
            if (PhonePersonPresenter.this.isViewAttached()) {
                ((IPhonePersonView) PhonePersonPresenter.this.getView()).hideLoading();
                ((IPhonePersonView) PhonePersonPresenter.this.getView()).showToastMsg(2131820904);
                ((IPhonePersonView) PhonePersonPresenter.this.getView()).finishRefreshing();
            }
        }
    };

    public void getPhoneSchool(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            this.model.getPhoneSchoolList(str, map, this.getSchoolCallBack);
        }
    }

    public void getPhoneGroup(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            this.model.getPhoneGroupList(str, map, this.getGroupCallBack);
        }
    }

    public void getPhonePerson(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            ((IPhonePersonView) getView()).showLoading(R.string.load_please_wait, true);
            this.model.getPhoneList(str, map, this.getPhonePersonCallBack);
        }
    }
}