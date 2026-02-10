package com.xckj.isptchat.widget.presenter;

import android.content.Context;
import android.os.Bundle;
import android.widget.BaseAdapter;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.exceptions.HyphenateException;
import com.hyphenate.util.EMLog;
import com.xckj.isptchat.R;
import com.xckj.isptchat.model.styles.EaseMessageListItemStyle;
import com.xckj.isptchat.widget.EaseAlertDialog;
import com.xckj.isptchat.widget.EaseChatMessageList;
import com.xckj.isptchat.widget.chatrow.EaseChatRow;

public abstract class EaseChatRowPresenter implements EaseChatRow.EaseChatRowActionCallback {
    private BaseAdapter adapter;
    private EaseChatRow chatRow;
    private Context context;
    private EaseChatMessageList.MessageListItemClickListener itemClickListener;
    private EMMessage message;
    private int position;

    @Override // com.xckj.isptchat.widget.chatrow.EaseChatRow.EaseChatRowActionCallback
    public void onBubbleClick(EMMessage eMMessage) {
    }

    protected abstract EaseChatRow onCreateChatRow(Context context, EMMessage eMMessage, int i, BaseAdapter baseAdapter);

    @Override // com.xckj.isptchat.widget.chatrow.EaseChatRow.EaseChatRowActionCallback
    public void onDetachedFromWindow() {
    }

    @Override // com.xckj.isptchat.widget.chatrow.EaseChatRow.EaseChatRowActionCallback
    public void onResendClick(final EMMessage eMMessage) {
        new EaseAlertDialog(getContext(), R.string.resend, R.string.confirm_resend, (Bundle) null, new EaseAlertDialog.AlertDialogUser() { // from class: com.xckj.isptchat.widget.presenter.EaseChatRowPresenter.1
            @Override // com.xckj.isptchat.widget.EaseAlertDialog.AlertDialogUser
            public void onResult(boolean z, Bundle bundle) {
                if (z) {
                    eMMessage.setStatus(EMMessage.Status.CREATE);
                    EaseChatRowPresenter.this.handleSendMessage(eMMessage);
                }
            }
        }, true).show();
    }

    public EaseChatRow createChatRow(Context context, EMMessage eMMessage, int i, BaseAdapter baseAdapter) {
        this.context = context;
        this.adapter = baseAdapter;
        EaseChatRow onCreateChatRow = onCreateChatRow(context, eMMessage, i, baseAdapter);
        this.chatRow = onCreateChatRow;
        return onCreateChatRow;
    }

    public void setup(EMMessage eMMessage, int i, EaseChatMessageList.MessageListItemClickListener messageListItemClickListener, EaseMessageListItemStyle easeMessageListItemStyle) {
        this.message = eMMessage;
        this.position = i;
        this.itemClickListener = messageListItemClickListener;
        this.chatRow.setUpView(eMMessage, i, messageListItemClickListener, this, easeMessageListItemStyle);
        handleMessage();
    }

    protected void handleSendMessage(EMMessage eMMessage) {
        getChatRow().updateView(eMMessage);
        if (eMMessage.status() == EMMessage.Status.INPROGRESS) {
            EMLog.i("handleSendMessage", "Message is INPROGRESS");
            EaseChatMessageList.MessageListItemClickListener messageListItemClickListener = this.itemClickListener;
            if (messageListItemClickListener != null) {
                messageListItemClickListener.onMessageInProgress(eMMessage);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void handleReceiveMessage(EMMessage eMMessage) {
        if (eMMessage.direct() == EMMessage.Direct.RECEIVE && !eMMessage.isAcked() && eMMessage.getChatType() == EMMessage.ChatType.Chat) {
            try {
                EMClient.getInstance().chatManager().ackMessageRead(eMMessage.getFrom(), eMMessage.getMsgId());
            } catch (HyphenateException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public EaseChatRow getChatRow() {
        return this.chatRow;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Context getContext() {
        return this.context;
    }

    protected BaseAdapter getAdapter() {
        return this.adapter;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public EMMessage getMessage() {
        return this.message;
    }

    protected int getPosition() {
        return this.position;
    }

    private void handleMessage() {
        if (this.message.direct() == EMMessage.Direct.SEND) {
            handleSendMessage(this.message);
        } else if (this.message.direct() == EMMessage.Direct.RECEIVE) {
            handleReceiveMessage(this.message);
        }
    }
}