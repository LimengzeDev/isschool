package com.example.is.presenter;

import android.content.Context;
import com.example.is.bean.quan.QuanItem;
import com.example.is.model.IQuanModel;
import com.example.is.model.QuanModel;
import com.example.is.view.IQuanConterView;
import com.xckj.base.base.BasePresenter;
import java.util.ArrayList;
import java.util.HashMap;

public class QuanConterPresenter extends BasePresenter<IQuanConterView> {
    private IQuanModel.IGetUserListCallBack mGetUserListCallBack = new IQuanModel.IGetUserListCallBack() { // from class: com.example.is.presenter.QuanConterPresenter.1
        @Override // com.example.is.model.IQuanModel.IGetUserListCallBack
        public void onSuccess(ArrayList<QuanItem> arrayList, HashMap<String, Object> hashMap) {
            if (QuanConterPresenter.this.isViewAttached()) {
                ((IQuanConterView) QuanConterPresenter.this.getView()).RefreshComplete();
                ((IQuanConterView) QuanConterPresenter.this.getView()).hideLoading();
                ((IQuanConterView) QuanConterPresenter.this.getView()).refreshList(arrayList);
                ((IQuanConterView) QuanConterPresenter.this.getView()).setHeadView(hashMap);
            }
        }

        @Override // com.example.is.model.IQuanModel.IGetUserListCallBack
        public void onFail() {
            if (QuanConterPresenter.this.isViewAttached()) {
                ((IQuanConterView) QuanConterPresenter.this.getView()).RefreshComplete();
                ((IQuanConterView) QuanConterPresenter.this.getView()).hideLoading();
                ((IQuanConterView) QuanConterPresenter.this.getView()).showToastMsg(2131821063);
            }
        }
    };
    private QuanModel mQuanModel;

    public QuanConterPresenter(Context context) {
        this.mQuanModel = new QuanModel(context);
    }

    public void getConterInfo(String str, int i, String str2) {
        if (isViewAttached()) {
            this.mQuanModel.getListByUser(str, i, str2, this.mGetUserListCallBack);
        }
    }
}