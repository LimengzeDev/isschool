package com.xckj.isptchat.widget.presenter;

import android.content.Context;
import android.widget.BaseAdapter;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.exceptions.HyphenateException;
import com.xckj.isptchat.model.EaseDingMessageHelper;
import com.xckj.isptchat.widget.chatrow.EaseChatRow;
import com.xckj.isptchat.widget.chatrow.EaseChatRowText;

public class EaseChatTextPresenter extends EaseChatRowPresenter {
    private static final String TAG = "EaseChatTextPresenter";

    @Override // com.xckj.isptchat.widget.presenter.EaseChatRowPresenter
    protected EaseChatRow onCreateChatRow(Context context, EMMessage eMMessage, int i, BaseAdapter baseAdapter) {
        return new EaseChatRowText(context, eMMessage, i, baseAdapter);
    }

    @Override // com.xckj.isptchat.widget.presenter.EaseChatRowPresenter, com.xckj.isptchat.widget.chatrow.EaseChatRow.EaseChatRowActionCallback
    public void onBubbleClick(EMMessage eMMessage) {
        super.onBubbleClick(eMMessage);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xckj.isptchat.widget.presenter.EaseChatRowPresenter
    public void handleReceiveMessage(EMMessage eMMessage) {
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