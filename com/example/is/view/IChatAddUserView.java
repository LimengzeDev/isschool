package com.example.is.view;

import com.example.is.bean.chat.ChatAddFriend;
import com.xckj.base.base.IBaseView;
import java.util.ArrayList;

public interface IChatAddUserView extends IBaseView {
    void getUserListSuccess(ArrayList<ChatAddFriend> arrayList);
}