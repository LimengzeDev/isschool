package com.example.is.view;

import com.example.is.bean.chat.ChatFriend;
import com.xckj.base.base.IBaseView;
import java.util.ArrayList;

public interface IFriendListView extends IBaseView {
    void finishRefreshing();

    void setPhonePersonList(ArrayList<ChatFriend> arrayList);
}