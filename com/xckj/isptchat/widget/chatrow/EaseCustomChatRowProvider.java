package com.xckj.isptchat.widget.chatrow;

import android.widget.BaseAdapter;
import com.hyphenate.chat.EMMessage;
import com.xckj.isptchat.widget.presenter.EaseChatRowPresenter;

public interface EaseCustomChatRowProvider {
    EaseChatRowPresenter getCustomChatRow(EMMessage eMMessage, int i, BaseAdapter baseAdapter);

    int getCustomChatRowType(EMMessage eMMessage);

    int getCustomChatRowTypeCount();
}