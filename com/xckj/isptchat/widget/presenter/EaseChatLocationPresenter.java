package com.xckj.isptchat.widget.presenter;

import android.content.Context;
import android.widget.BaseAdapter;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.exceptions.HyphenateException;
import com.xckj.isptchat.widget.chatrow.EaseChatRow;
import com.xckj.isptchat.widget.chatrow.EaseChatRowLocation;

public class EaseChatLocationPresenter extends EaseChatRowPresenter {
    @Override // com.xckj.isptchat.widget.presenter.EaseChatRowPresenter, com.xckj.isptchat.widget.chatrow.EaseChatRow.EaseChatRowActionCallback
    public void onBubbleClick(EMMessage eMMessage) {
    }

    @Override // com.xckj.isptchat.widget.presenter.EaseChatRowPresenter
    protected EaseChatRow onCreateChatRow(Context context, EMMessage eMMessage, int i, BaseAdapter baseAdapter) {
        return new EaseChatRowLocation(context, eMMessage, i, baseAdapter);
    }

    @Override // com.xckj.isptchat.widget.presenter.EaseChatRowPresenter
    protected void handleReceiveMessage(EMMessage eMMessage) {
        if (eMMessage.isAcked() || eMMessage.getChatType() != EMMessage.ChatType.Chat) {
            return;
        }
        try {
            EMClient.getInstance().chatManager().ackMessageRead(eMMessage.getFrom(), eMMessage.getMsgId());
        } catch (HyphenateException e) {
            e.printStackTrace();
        }
    }
}