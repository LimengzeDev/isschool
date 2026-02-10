package com.example.is.presenter;

import com.example.is.bean.chat.ChatAddFriend;
import com.example.is.model.ChatModel;
import com.example.is.model.IChatModel;
import com.example.is.view.IChatAddUserView;
import com.xckj.base.base.BasePresenter;
import com.xckj.base.base.IBaseModel;
import java.util.ArrayList;
import java.util.Map;

public class ChatAddUsersPresenter extends BasePresenter<IChatAddUserView> {
    IChatModel model = new ChatModel();
    private IBaseModel.IBaseCallBackWithListResult<ChatAddFriend> getGroupCallBack = new IBaseModel.IBaseCallBackWithListResult<ChatAddFriend>() { // from class: com.example.is.presenter.ChatAddUsersPresenter.1
        public void onSuccess(ArrayList<ChatAddFriend> arrayList) {
            if (ChatAddUsersPresenter.this.isViewAttached()) {
                ((IChatAddUserView) ChatAddUsersPresenter.this.getView()).hideLoading();
                ((IChatAddUserView) ChatAddUsersPresenter.this.getView()).getUserListSuccess(arrayList);
            }
        }

        public void onFail() {
            if (ChatAddUsersPresenter.this.isViewAttached()) {
                ((IChatAddUserView) ChatAddUsersPresenter.this.getView()).hideLoading();
                ((IChatAddUserView) ChatAddUsersPresenter.this.getView()).showToastMsg(2131820904);
            }
        }
    };

    public void getAddFriendList(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            ((IChatAddUserView) getView()).showLoading(2131821266, true);
            this.model.getAddFriendList(str, map, this.getGroupCallBack);
        }
    }
}