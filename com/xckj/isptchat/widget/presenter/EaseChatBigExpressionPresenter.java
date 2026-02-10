package com.xckj.isptchat.widget.presenter;

import android.content.Context;
import android.widget.BaseAdapter;
import com.hyphenate.chat.EMMessage;
import com.xckj.isptchat.widget.chatrow.EaseChatRow;
import com.xckj.isptchat.widget.chatrow.EaseChatRowBigExpression;

public class EaseChatBigExpressionPresenter extends EaseChatTextPresenter {
    @Override // com.xckj.isptchat.widget.presenter.EaseChatTextPresenter, com.xckj.isptchat.widget.presenter.EaseChatRowPresenter
    protected void handleReceiveMessage(EMMessage eMMessage) {
    }

    @Override // com.xckj.isptchat.widget.presenter.EaseChatTextPresenter, com.xckj.isptchat.widget.presenter.EaseChatRowPresenter
    protected EaseChatRow onCreateChatRow(Context context, EMMessage eMMessage, int i, BaseAdapter baseAdapter) {
        return new EaseChatRowBigExpression(context, eMMessage, i, baseAdapter);
    }
}