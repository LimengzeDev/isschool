package com.example.is.presenter;

import com.example.is.bean.jsonbean.ChatGroupDetailsJsonBean;
import com.example.is.model.ChatModel;
import com.example.is.model.IChatModel;
import com.example.is.view.IChatAtUserView;
import com.xckj.base.base.BasePresenter;
import com.xckj.base.base.IBaseModel;
import java.util.ArrayList;
import java.util.Map;

public class ChatAtUserPresenter extends BasePresenter<IChatAtUserView> {
    IChatModel model = new ChatModel();
    private IBaseModel.IBaseCallBackWithListResult<ChatGroupDetailsJsonBean.GroupUserJsonBean> getGroupCallBack = new IBaseModel.IBaseCallBackWithListResult<ChatGroupDetailsJsonBean.GroupUserJsonBean>() { // from class: com.example.is.presenter.ChatAtUserPresenter.1
        public void onSuccess(ArrayList<ChatGroupDetailsJsonBean.GroupUserJsonBean> arrayList) {
            if (ChatAtUserPresenter.this.isViewAttached()) {
                ((IChatAtUserView) ChatAtUserPresenter.this.getView()).hideLoading();
                ((IChatAtUserView) ChatAtUserPresenter.this.getView()).getUserListSuccess(arrayList);
            }
        }

        public void onFail() {
            if (ChatAtUserPresenter.this.isViewAttached()) {
                ((IChatAtUserView) ChatAtUserPresenter.this.getView()).hideLoading();
                ((IChatAtUserView) ChatAtUserPresenter.this.getView()).showToastMsg(2131820904);
            }
        }
    };

    public void getGroupUsers(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            ((IChatAtUserView) getView()).showLoading(2131821266, true);
            this.model.getGroupUsers(str, map, this.getGroupCallBack);
        }
    }
}