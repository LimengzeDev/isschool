package com.xckj.isptchat.widget.presenter;

import android.content.Context;
import android.content.Intent;
import android.widget.BaseAdapter;
import com.hyphenate.EMCallBack;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMFileMessageBody;
import com.hyphenate.chat.EMImageMessageBody;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.util.UriUtils;
import com.xckj.isptchat.widget.chatrow.EaseChatRow;
import com.xckj.isptchat.widget.chatrow.EaseChatRowImage;
import java.util.ArrayList;

public class EaseChatImagePresenter extends EaseChatFilePresenter {
    @Override // com.xckj.isptchat.widget.presenter.EaseChatFilePresenter, com.xckj.isptchat.widget.presenter.EaseChatRowPresenter
    protected EaseChatRow onCreateChatRow(Context context, EMMessage eMMessage, int i, BaseAdapter baseAdapter) {
        return new EaseChatRowImage(context, eMMessage, i, baseAdapter);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xckj.isptchat.widget.presenter.EaseChatFilePresenter, com.xckj.isptchat.widget.presenter.EaseChatRowPresenter
    public void handleReceiveMessage(final EMMessage eMMessage) {
        super.handleReceiveMessage(eMMessage);
        getChatRow().updateView(eMMessage);
        eMMessage.setMessageStatusCallback(new EMCallBack() { // from class: com.xckj.isptchat.widget.presenter.EaseChatImagePresenter.1
            public void onSuccess() {
                EaseChatImagePresenter.this.getChatRow().updateView(eMMessage);
            }

            public void onError(int i, String str) {
                EaseChatImagePresenter.this.getChatRow().updateView(eMMessage);
            }

            public void onProgress(int i, String str) {
                EaseChatImagePresenter.this.getChatRow().updateView(eMMessage);
            }
        });
        if (eMMessage.direct() == EMMessage.Direct.RECEIVE && !eMMessage.isAcked() && eMMessage.getChatType() == EMMessage.ChatType.Chat) {
            try {
                EMClient.getInstance().chatManager().ackMessageRead(eMMessage.getFrom(), eMMessage.getMsgId());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.xckj.isptchat.widget.presenter.EaseChatFilePresenter, com.xckj.isptchat.widget.presenter.EaseChatRowPresenter, com.xckj.isptchat.widget.chatrow.EaseChatRow.EaseChatRowActionCallback
    public void onBubbleClick(EMMessage eMMessage) {
        EMImageMessageBody body = eMMessage.getBody();
        if (EMClient.getInstance().getOptions().getAutodownloadThumbnail()) {
            if (body.thumbnailDownloadStatus() == EMFileMessageBody.EMDownloadStatus.FAILED) {
                getChatRow().updateView(eMMessage);
                EMClient.getInstance().chatManager().downloadThumbnail(eMMessage);
            }
        } else if (body.thumbnailDownloadStatus() == EMFileMessageBody.EMDownloadStatus.DOWNLOADING || body.thumbnailDownloadStatus() == EMFileMessageBody.EMDownloadStatus.PENDING || body.thumbnailDownloadStatus() == EMFileMessageBody.EMDownloadStatus.FAILED) {
            EMClient.getInstance().chatManager().downloadThumbnail(eMMessage);
            getChatRow().updateView(eMMessage);
            return;
        }
        Intent intent = new Intent("com.xckj.BigPhotoView");
        ArrayList arrayList = new ArrayList();
        if (UriUtils.isFileExistByUri(getContext(), body.getLocalUri())) {
            arrayList.add(body.getLocalUri().getPath());
        } else {
            arrayList.add(body.getRemoteUrl());
        }
        intent.setPackage(getContext().getPackageName());
        intent.putExtra("urllist", arrayList);
        intent.putExtra("position", 0);
        getContext().startActivity(intent);
    }
}