package com.xckj.isptchat.widget.presenter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import android.widget.BaseAdapter;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.util.UriUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.isptchat.model.EaseCompat;
import com.xckj.isptchat.ui.EaseShowNormalFileActivity;
import com.xckj.isptchat.widget.chatrow.EaseChatRow;
import com.xckj.isptchat.widget.chatrow.EaseChatRowFile;
import java.io.File;

public class EaseChatFilePresenter extends EaseChatRowPresenter {
    @Override // com.xckj.isptchat.widget.presenter.EaseChatRowPresenter
    protected EaseChatRow onCreateChatRow(Context context, EMMessage eMMessage, int i, BaseAdapter baseAdapter) {
        return new EaseChatRowFile(context, eMMessage, i, baseAdapter);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xckj.isptchat.widget.presenter.EaseChatRowPresenter
    public void handleReceiveMessage(EMMessage eMMessage) {
        super.handleReceiveMessage(eMMessage);
    }

    @Override // com.xckj.isptchat.widget.presenter.EaseChatRowPresenter, com.xckj.isptchat.widget.chatrow.EaseChatRow.EaseChatRowActionCallback
    public void onBubbleClick(EMMessage eMMessage) {
        Uri localUri = eMMessage.getBody().getLocalUri();
        String filePath = UriUtils.getFilePath(getContext(), localUri);
        File file = !IsStringUtil.isEmpty(filePath) ? new File(filePath) : null;
        if (file != null && file.exists()) {
            EaseCompat.openFile(file, (Activity) getContext());
        } else if (UriUtils.isFileExistByUri(getContext(), localUri)) {
            EaseCompat.openFile(localUri, UriUtils.getFileMimeType(getContext(), localUri), (Activity) getContext());
        } else {
            getContext().startActivity(new Intent(getContext(), EaseShowNormalFileActivity.class).putExtra("msg", (Parcelable) eMMessage));
        }
    }
}