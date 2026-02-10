package com.xckj.isptchat.widget.presenter;

import android.content.Context;
import android.widget.BaseAdapter;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.exceptions.HyphenateException;
import com.xckj.isptchat.model.EaseDingMessageHelper;
import com.xckj.isptchat.widget.chatrow.EaseChatRow;
import com.xckj.isptchat.widget.chatrow.EaseChatRowCustom;

public class EaseChatCustomPresenter extends EaseChatRowPresenter {
    private static final String TAG = "EaseChatCustomPresenter";

    @Override // com.xckj.isptchat.widget.presenter.EaseChatRowPresenter
    protected EaseChatRow onCreateChatRow(Context context, EMMessage eMMessage, int i, BaseAdapter baseAdapter) {
        return new EaseChatRowCustom(context, eMMessage, i, baseAdapter);
    }

    @Override // com.xckj.isptchat.widget.presenter.EaseChatRowPresenter
    protected void handleReceiveMessage(EMMessage eMMessage) {
        if (!eMMessage.isAcked() && eMMessage.getChatType() == EMMessage.ChatType.Chat) {
            try {
                EMClient.getInstance().chatManager().ackMessageRead(eMMessage.getFrom(), eMMessage.getMsgId());
                return;
            } catch (HyphenateException e) {
                e.printStackTrace();
                return;
            }
        }
        EaseDingMessageHelper.get().sendAckMessage(eMMessage);
    }
}