package com.xckj.isptchat.widget.presenter;

import android.content.Context;
import android.media.MediaPlayer;
import android.os.AsyncTask;
import android.widget.BaseAdapter;
import android.widget.Toast;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMFileMessageBody;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMVoiceMessageBody;
import com.hyphenate.exceptions.HyphenateException;
import com.hyphenate.util.EMLog;
import com.xckj.isptchat.R;
import com.xckj.isptchat.widget.chatrow.EaseChatRow;
import com.xckj.isptchat.widget.chatrow.EaseChatRowVoice;
import com.xckj.isptchat.widget.chatrow.EaseChatRowVoicePlayer;
import java.io.File;

public class EaseChatVoicePresenter extends EaseChatFilePresenter {
    private static final String TAG = "EaseChatVoicePresenter";
    private EaseChatRowVoicePlayer voicePlayer;

    @Override // com.xckj.isptchat.widget.presenter.EaseChatFilePresenter, com.xckj.isptchat.widget.presenter.EaseChatRowPresenter
    protected EaseChatRow onCreateChatRow(Context context, EMMessage eMMessage, int i, BaseAdapter baseAdapter) {
        this.voicePlayer = EaseChatRowVoicePlayer.getInstance(context);
        return new EaseChatRowVoice(context, eMMessage, i, baseAdapter);
    }

    @Override // com.xckj.isptchat.widget.presenter.EaseChatFilePresenter, com.xckj.isptchat.widget.presenter.EaseChatRowPresenter, com.xckj.isptchat.widget.chatrow.EaseChatRow.EaseChatRowActionCallback
    public void onBubbleClick(EMMessage eMMessage) {
        String msgId = eMMessage.getMsgId();
        if (this.voicePlayer.isPlaying()) {
            this.voicePlayer.stop();
            ((EaseChatRowVoice) getChatRow()).stopVoicePlayAnimation();
            if (msgId.equals(this.voicePlayer.getCurrentPlayingId())) {
                return;
            }
        }
        if (eMMessage.direct() == EMMessage.Direct.SEND) {
            File file = new File(eMMessage.getBody().getLocalUrl());
            if (file.exists() && file.isFile()) {
                playVoice(eMMessage);
                ((EaseChatRowVoice) getChatRow()).startVoicePlayAnimation();
                return;
            }
            asyncDownloadVoice(eMMessage);
            return;
        }
        String string = getContext().getResources().getString(R.string.Is_download_voice_click_later);
        if (eMMessage.status() == EMMessage.Status.SUCCESS) {
            if (EMClient.getInstance().getOptions().getAutodownloadThumbnail()) {
                play(eMMessage);
                return;
            }
            EMVoiceMessageBody body = eMMessage.getBody();
            EMLog.i(TAG, "Voice body download status: " + body.downloadStatus());
            int i = AnonymousClass3.$SwitchMap$com$hyphenate$chat$EMFileMessageBody$EMDownloadStatus[body.downloadStatus().ordinal()];
            if (i == 1 || i == 2) {
                getChatRow().updateView(getMessage());
                asyncDownloadVoice(eMMessage);
            } else if (i == 3) {
                Toast.makeText(getContext(), string, 0).show();
            } else if (i != 4) {
            } else {
                play(eMMessage);
            }
        } else if (eMMessage.status() == EMMessage.Status.INPROGRESS) {
            Toast.makeText(getContext(), string, 0).show();
        } else if (eMMessage.status() == EMMessage.Status.FAIL) {
            Toast.makeText(getContext(), string, 0).show();
            asyncDownloadVoice(eMMessage);
        }
    }

    /* renamed from: com.xckj.isptchat.widget.presenter.EaseChatVoicePresenter$3  reason: invalid class name */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$hyphenate$chat$EMFileMessageBody$EMDownloadStatus;

        static {
            int[] iArr = new int[EMFileMessageBody.EMDownloadStatus.values().length];
            $SwitchMap$com$hyphenate$chat$EMFileMessageBody$EMDownloadStatus = iArr;
            try {
                iArr[EMFileMessageBody.EMDownloadStatus.PENDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMFileMessageBody$EMDownloadStatus[EMFileMessageBody.EMDownloadStatus.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMFileMessageBody$EMDownloadStatus[EMFileMessageBody.EMDownloadStatus.DOWNLOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMFileMessageBody$EMDownloadStatus[EMFileMessageBody.EMDownloadStatus.SUCCESSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // com.xckj.isptchat.widget.presenter.EaseChatRowPresenter, com.xckj.isptchat.widget.chatrow.EaseChatRow.EaseChatRowActionCallback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.voicePlayer.isPlaying()) {
            this.voicePlayer.stop();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.xckj.isptchat.widget.presenter.EaseChatVoicePresenter$1] */
    private void asyncDownloadVoice(final EMMessage eMMessage) {
        new AsyncTask<Void, Void, Void>() { // from class: com.xckj.isptchat.widget.presenter.EaseChatVoicePresenter.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public Void doInBackground(Void... voidArr) {
                EMClient.getInstance().chatManager().downloadAttachment(eMMessage);
                return null;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public void onPostExecute(Void r2) {
                super.onPostExecute((AnonymousClass1) r2);
                EaseChatVoicePresenter.this.getChatRow().updateView(EaseChatVoicePresenter.this.getMessage());
            }
        }.execute(new Void[0]);
    }

    private void play(EMMessage eMMessage) {
        File file = new File(eMMessage.getBody().getLocalUrl());
        if (file.exists() && file.isFile()) {
            ackMessage(eMMessage);
            playVoice(eMMessage);
            ((EaseChatRowVoice) getChatRow()).startVoicePlayAnimation();
            return;
        }
        EMLog.e(TAG, "file not exist");
    }

    private void ackMessage(EMMessage eMMessage) {
        EMMessage.ChatType chatType = eMMessage.getChatType();
        if (!eMMessage.isAcked() && chatType == EMMessage.ChatType.Chat) {
            try {
                EMClient.getInstance().chatManager().ackMessageRead(eMMessage.getFrom(), eMMessage.getMsgId());
            } catch (HyphenateException e) {
                e.printStackTrace();
            }
        }
        if (eMMessage.isListened()) {
            return;
        }
        EMClient.getInstance().chatManager().setVoiceMessageListened(eMMessage);
    }

    private void playVoice(EMMessage eMMessage) {
        this.voicePlayer.play(eMMessage, new MediaPlayer.OnCompletionListener() { // from class: com.xckj.isptchat.widget.presenter.EaseChatVoicePresenter.2
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer) {
                ((EaseChatRowVoice) EaseChatVoicePresenter.this.getChatRow()).stopVoicePlayAnimation();
            }
        });
    }
}