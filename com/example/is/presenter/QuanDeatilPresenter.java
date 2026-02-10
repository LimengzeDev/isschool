package com.example.is.presenter;

import android.content.Context;
import com.example.is.R;
import com.example.is.bean.jsonbean.QuanGiftJsonBean;
import com.example.is.bean.quan.QuanComment;
import com.example.is.bean.quan.QuanItem;
import com.example.is.model.IQuanModel;
import com.example.is.model.QuanModel;
import com.example.is.view.IQuanDeatilView;
import com.xckj.base.base.BasePresenter;
import com.xckj.base.base.IBaseModel;
import java.util.ArrayList;
import java.util.Map;

public class QuanDeatilPresenter extends BasePresenter<IQuanDeatilView> {
    private QuanModel mQuanModel;
    private IQuanModel.IGetDeatilCallBack mGetDeatilCallBack = new IQuanModel.IGetDeatilCallBack() { // from class: com.example.is.presenter.QuanDeatilPresenter.1
        @Override // com.example.is.model.IQuanModel.IGetDeatilCallBack
        public void onSuccess(QuanItem quanItem, String str) {
            if (QuanDeatilPresenter.this.isViewAttached()) {
                ((IQuanDeatilView) QuanDeatilPresenter.this.getView()).hideLoading();
                ((IQuanDeatilView) QuanDeatilPresenter.this.getView()).changeUI(quanItem, str);
            }
        }

        @Override // com.example.is.model.IQuanModel.IGetDeatilCallBack
        public void onFail() {
            if (QuanDeatilPresenter.this.isViewAttached()) {
                ((IQuanDeatilView) QuanDeatilPresenter.this.getView()).hideLoading();
                ((IQuanDeatilView) QuanDeatilPresenter.this.getView()).showToastMsg(2131821063);
            }
        }
    };
    private IBaseModel.IBaseCallBack mDeleteCommentCallBack = new IBaseModel.IBaseCallBack() { // from class: com.example.is.presenter.QuanDeatilPresenter.2
        public void onProgress() {
        }

        public void onSuccess() {
        }

        public void onFail() {
            if (QuanDeatilPresenter.this.isViewAttached()) {
                ((IQuanDeatilView) QuanDeatilPresenter.this.getView()).showToastMsg("评论删除失败");
            }
        }
    };
    private IBaseModel.IBaseCallBack mDeleteQuanziCallBack = new IBaseModel.IBaseCallBack() { // from class: com.example.is.presenter.QuanDeatilPresenter.3
        public void onProgress() {
        }

        public void onSuccess() {
            if (QuanDeatilPresenter.this.isViewAttached()) {
                ((IQuanDeatilView) QuanDeatilPresenter.this.getView()).deleteQuanzi();
            }
        }

        public void onFail() {
            if (QuanDeatilPresenter.this.isViewAttached()) {
                ((IQuanDeatilView) QuanDeatilPresenter.this.getView()).showToastMsg(R.string.delete_failed);
            }
        }
    };
    private IBaseModel.IBaseCallBack mChangeZanCallBack = new IBaseModel.IBaseCallBack() { // from class: com.example.is.presenter.QuanDeatilPresenter.4
        public void onProgress() {
        }

        public void onSuccess() {
        }

        public void onFail() {
            if (QuanDeatilPresenter.this.isViewAttached()) {
                ((IQuanDeatilView) QuanDeatilPresenter.this.getView()).showToastMsg(R.string.toast_praise_fail);
            }
        }
    };
    private IQuanModel.IAddCommentCallBack mAddCommentCallBack = new IQuanModel.IAddCommentCallBack() { // from class: com.example.is.presenter.QuanDeatilPresenter.5
        @Override // com.example.is.model.IQuanModel.IAddCommentCallBack
        public void onSuccess(QuanComment quanComment, int i) {
            ((IQuanDeatilView) QuanDeatilPresenter.this.getView()).addComment(quanComment);
        }

        @Override // com.example.is.model.IQuanModel.IAddCommentCallBack
        public void onFail() {
            ((IQuanDeatilView) QuanDeatilPresenter.this.getView()).showToastMsg(R.string.comment_send_failed);
        }
    };
    private IBaseModel.IBaseCallBackWithListResult<QuanGiftJsonBean> getGIftTypeCallBack = new IBaseModel.IBaseCallBackWithListResult<QuanGiftJsonBean>() { // from class: com.example.is.presenter.QuanDeatilPresenter.6
        public void onSuccess(ArrayList<QuanGiftJsonBean> arrayList) {
            if (QuanDeatilPresenter.this.isViewAttached()) {
                ((IQuanDeatilView) QuanDeatilPresenter.this.getView()).setGiftTypeList(arrayList);
            }
        }

        public void onFail() {
            if (QuanDeatilPresenter.this.isViewAttached()) {
                ((IQuanDeatilView) QuanDeatilPresenter.this.getView()).showToastMsg(R.string.toast_no_data);
            }
        }
    };
    private IBaseModel.IBaseCallBackWithMapResult sendGiftCallBack = new IBaseModel.IBaseCallBackWithMapResult() { // from class: com.example.is.presenter.QuanDeatilPresenter.7
        public void onSuccess(Map<String, Object> map) {
            if (QuanDeatilPresenter.this.isViewAttached()) {
                ((IQuanDeatilView) QuanDeatilPresenter.this.getView()).sendGiftSucc(map);
            }
        }

        public void onFail() {
            if (QuanDeatilPresenter.this.isViewAttached()) {
                ((IQuanDeatilView) QuanDeatilPresenter.this.getView()).showToastMsg(R.string.toast_no_data);
            }
        }
    };

    public QuanDeatilPresenter(Context context) {
        this.mQuanModel = new QuanModel(context);
    }

    public void getDeatilInfo(String str, String str2, String str3) {
        if (isViewAttached()) {
            ((IQuanDeatilView) getView()).showLoading(2131821266, true);
            this.mQuanModel.getDeatils(str, str2, str3, this.mGetDeatilCallBack);
        }
    }

    public void deleteComment(String str, String str2, String str3) {
        if (isViewAttached()) {
            this.mQuanModel.deleteComment(str, str2, str3, this.mDeleteCommentCallBack);
        }
    }

    public void deleteQuanzi(String str, String str2, String str3) {
        if (isViewAttached()) {
            this.mQuanModel.deleteQuanZi(str, str2, str3, this.mDeleteQuanziCallBack);
        }
    }

    public void changeZan(String str, String str2, String str3, int i) {
        if (isViewAttached()) {
            this.mQuanModel.changeZan(str, str2, str3, i, this.mChangeZanCallBack);
        }
    }

    public void sendComment(String str, QuanComment quanComment) {
        if (isViewAttached()) {
            this.mQuanModel.sendComment(str, quanComment, 0, this.mAddCommentCallBack);
        }
    }

    public void getGiftTypeList(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            this.mQuanModel.getGiftTypeList(str, map, this.getGIftTypeCallBack);
        }
    }
}