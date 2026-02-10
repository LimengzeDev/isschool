package com.example.is.presenter;

import android.content.Context;
import com.example.is.R;
import com.example.is.bean.jsonbean.QuanGiftJsonBean;
import com.example.is.bean.quan.QuanComment;
import com.example.is.bean.quan.QuanItem;
import com.example.is.model.IQuanModel;
import com.example.is.model.QuanModel;
import com.example.is.view.IQuanListView;
import com.xckj.base.base.BasePresenter;
import com.xckj.base.base.IBaseModel;
import java.util.ArrayList;
import java.util.Map;

public class QuanListPresenter extends BasePresenter<IQuanListView> {
    private QuanModel mQuanModel;
    private IQuanModel.IGetListCallBack mGetListCallBack = new IQuanModel.IGetListCallBack() { // from class: com.example.is.presenter.QuanListPresenter.1
        @Override // com.example.is.model.IQuanModel.IGetListCallBack
        public void onSuccess(ArrayList<QuanItem> arrayList) {
            if (QuanListPresenter.this.isViewAttached()) {
                ((IQuanListView) QuanListPresenter.this.getView()).hideLoading();
                ((IQuanListView) QuanListPresenter.this.getView()).refreshList(arrayList);
                ((IQuanListView) QuanListPresenter.this.getView()).RefreshComplete();
            }
        }

        @Override // com.example.is.model.IQuanModel.IGetListCallBack
        public void onFail() {
            if (QuanListPresenter.this.isViewAttached()) {
                ((IQuanListView) QuanListPresenter.this.getView()).hideLoading();
                ((IQuanListView) QuanListPresenter.this.getView()).showToastMsg(R.string.no_more_data);
                ((IQuanListView) QuanListPresenter.this.getView()).RefreshComplete();
            }
        }
    };
    private IQuanModel.IGetAreaCallBack mGetAreaCallBack = new IQuanModel.IGetAreaCallBack() { // from class: com.example.is.presenter.QuanListPresenter.2
        @Override // com.example.is.model.IQuanModel.IGetAreaCallBack
        public void onSuccess(ArrayList<Map<String, Object>>[] arrayListArr) {
            if (QuanListPresenter.this.isViewAttached()) {
                ((IQuanListView) QuanListPresenter.this.getView()).showAreaPopupWindow(arrayListArr);
            }
        }

        @Override // com.example.is.model.IQuanModel.IGetAreaCallBack
        public void onFail() {
            if (QuanListPresenter.this.isViewAttached()) {
                ((IQuanListView) QuanListPresenter.this.getView()).showToastMsg(R.string.get_user_data_failed);
            }
        }
    };
    private IQuanModel.IAddCommentCallBack mAddCommentCallBack = new IQuanModel.IAddCommentCallBack() { // from class: com.example.is.presenter.QuanListPresenter.3
        @Override // com.example.is.model.IQuanModel.IAddCommentCallBack
        public void onSuccess(QuanComment quanComment, int i) {
            if (QuanListPresenter.this.isViewAttached()) {
                ((IQuanListView) QuanListPresenter.this.getView()).addComment(quanComment, i);
            }
        }

        @Override // com.example.is.model.IQuanModel.IAddCommentCallBack
        public void onFail() {
            if (QuanListPresenter.this.isViewAttached()) {
                ((IQuanListView) QuanListPresenter.this.getView()).showToastMsg(R.string.comment_send_failed);
            }
        }
    };
    private IBaseModel.IBaseCallBackWithListResult<QuanGiftJsonBean> getGIftTypeCallBack = new IBaseModel.IBaseCallBackWithListResult<QuanGiftJsonBean>() { // from class: com.example.is.presenter.QuanListPresenter.4
        public void onFail() {
        }

        public void onSuccess(ArrayList<QuanGiftJsonBean> arrayList) {
            if (QuanListPresenter.this.isViewAttached()) {
                ((IQuanListView) QuanListPresenter.this.getView()).setGiftTypeList(arrayList);
            }
        }
    };

    public QuanListPresenter(Context context) {
        this.mQuanModel = new QuanModel(context);
    }

    public void getQuanList(String str, Map<String, String> map) {
        if (isViewAttached()) {
            this.mQuanModel.getAllList(str, map, this.mGetListCallBack);
        }
    }

    public void getArea(String str, String str2) {
        if (isViewAttached()) {
            this.mQuanModel.getAreaList(str, str2, this.mGetAreaCallBack);
        }
    }

    public void addComment(String str, QuanComment quanComment, int i) {
        if (isViewAttached()) {
            this.mQuanModel.sendComment(str, quanComment, i, this.mAddCommentCallBack);
        }
    }

    public void getGiftTypeList(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            this.mQuanModel.getGiftTypeList(str, map, this.getGIftTypeCallBack);
        }
    }
}