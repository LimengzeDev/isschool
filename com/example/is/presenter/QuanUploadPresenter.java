package com.example.is.presenter;

import android.content.Context;
import android.util.Log;
import com.example.is.R;
import com.example.is.model.IQuanModel;
import com.example.is.model.QuanModel;
import com.example.is.view.IQuanUploadView;
import com.xckj.base.base.BasePresenter;
import java.util.ArrayList;

public class QuanUploadPresenter extends BasePresenter<IQuanUploadView> {
    private QuanModel mQuanModel;
    private IQuanModel.IUploadCallBack mUploadCallBack;

    public QuanUploadPresenter(final Context context) {
        this.mQuanModel = new QuanModel(context);
        this.mUploadCallBack = new IQuanModel.IUploadCallBack() { // from class: com.example.is.presenter.QuanUploadPresenter.1
            @Override // com.example.is.model.IQuanModel.IUploadCallBack
            public void onSuccess() {
                if (QuanUploadPresenter.this.isViewAttached()) {
                    ((IQuanUploadView) QuanUploadPresenter.this.getView()).onUploadSuccess();
                }
            }

            @Override // com.example.is.model.IQuanModel.IUploadCallBack
            public void onFail() {
                if (QuanUploadPresenter.this.isViewAttached()) {
                    ((IQuanUploadView) QuanUploadPresenter.this.getView()).setUploadState(0);
                    ((IQuanUploadView) QuanUploadPresenter.this.getView()).hideLoading();
                    ((IQuanUploadView) QuanUploadPresenter.this.getView()).showToastMsg(context.getString(R.string.toast_upload_fail));
                }
            }

            @Override // com.example.is.model.IQuanModel.IUploadCallBack
            public void onProgress(double d) {
                if (QuanUploadPresenter.this.isViewAttached()) {
                    ((IQuanUploadView) QuanUploadPresenter.this.getView()).OnUploadProgress(d);
                }
            }
        };
    }

    public void uploadQuanzi(String str, String str2, String str3, ArrayList<String> arrayList, int i, String str4) {
        if (isViewAttached()) {
            ((IQuanUploadView) getView()).setUploadState(1);
            ((IQuanUploadView) getView()).showUploadProgress();
            Log.e("cjqlog", "uploadQuanzi " + System.currentTimeMillis());
            this.mQuanModel.uploadQuanzi(str, str2, str3, arrayList, this.mUploadCallBack, i, str4);
        }
    }
}