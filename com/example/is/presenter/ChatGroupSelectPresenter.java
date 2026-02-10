package com.example.is.presenter;

import com.example.is.model.ChatGroupSelectModel;
import com.example.is.model.IChatGroupSelectModel;
import com.example.is.view.IChatGroupSelectView;
import com.xckj.base.base.BasePresenter;
import com.xckj.base.base.IBaseModel;
import com.xckj.httplibrary.KeyValue;
import java.util.List;

public class ChatGroupSelectPresenter extends BasePresenter<IChatGroupSelectView> {
    IChatGroupSelectModel model = new ChatGroupSelectModel();
    private IBaseModel.IBaseCallBackWithStringResult callBack = new IBaseModel.IBaseCallBackWithStringResult() { // from class: com.example.is.presenter.ChatGroupSelectPresenter.1
        public void onSuccess(String str) {
            if (ChatGroupSelectPresenter.this.isViewAttached()) {
                ((IChatGroupSelectView) ChatGroupSelectPresenter.this.getView()).uploadSuccess(str);
            }
        }

        public void onFail() {
            if (ChatGroupSelectPresenter.this.isViewAttached()) {
                ((IChatGroupSelectView) ChatGroupSelectPresenter.this.getView()).hideLoading();
                ((IChatGroupSelectView) ChatGroupSelectPresenter.this.getView()).showToastMsg(2131821063);
            }
        }
    };

    public void UploadFileToSelectGroup(String str, List<KeyValue> list) {
        if (isViewAttached()) {
            this.model.UploadFileToSelectGroup(str, list, this.callBack);
        }
    }
}