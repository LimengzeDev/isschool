package com.example.is.presenter;

import com.example.is.bean.chat.ChatFriend;
import com.example.is.model.ChatModel;
import com.example.is.model.IChatModel;
import com.example.is.view.IFriendListView;
import com.xckj.base.base.BasePresenter;
import com.xckj.base.base.IBaseModel;
import java.util.ArrayList;
import java.util.Map;

public class FriendListPresenter extends BasePresenter<IFriendListView> {
    private IChatModel model = new ChatModel();
    private IBaseModel.IBaseCallBackWithListResult<ChatFriend> callBack = new IBaseModel.IBaseCallBackWithListResult<ChatFriend>() { // from class: com.example.is.presenter.FriendListPresenter.1
        public void onSuccess(ArrayList<ChatFriend> arrayList) {
            if (FriendListPresenter.this.isViewAttached()) {
                ((IFriendListView) FriendListPresenter.this.getView()).hideLoading();
                ((IFriendListView) FriendListPresenter.this.getView()).setPhonePersonList(arrayList);
                ((IFriendListView) FriendListPresenter.this.getView()).finishRefreshing();
            }
        }

        public void onFail() {
            if (FriendListPresenter.this.isViewAttached()) {
                ((IFriendListView) FriendListPresenter.this.getView()).hideLoading();
                ((IFriendListView) FriendListPresenter.this.getView()).showToastMsg(2131821470);
                ((IFriendListView) FriendListPresenter.this.getView()).finishRefreshing();
            }
        }
    };

    public void getFriendList(String str, Map<String, Object> map) {
        if (isViewAttached()) {
            this.model.getFriendList(str, map, this.callBack);
        }
    }
}