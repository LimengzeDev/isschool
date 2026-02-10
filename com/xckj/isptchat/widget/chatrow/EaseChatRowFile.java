package com.xckj.isptchat.widget.chatrow;

import android.content.Context;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.hyphenate.chat.EMMessage;
import com.xckj.base.Constant.ISKeyConstant;
import com.xckj.isptchat.R;
import java.io.File;
import java.util.Map;

public class EaseChatRowFile extends EaseChatRow {
    private static final String TAG = "EaseChatRowFile";
    protected ImageView fileIconView;
    protected TextView fileNameView;
    protected TextView fileSizeView;
    protected TextView fileStateView;

    @Override // com.xckj.isptchat.widget.chatrow.EaseChatRow
    protected void onBubbleClick() {
    }

    @Override // com.xckj.isptchat.widget.chatrow.EaseChatRow
    protected void onBubbleLongClick() {
    }

    public EaseChatRowFile(Context context, EMMessage eMMessage, int i, BaseAdapter baseAdapter) {
        super(context, eMMessage, i, baseAdapter);
    }

    @Override // com.xckj.isptchat.widget.chatrow.EaseChatRow
    protected void onInflateView() {
        this.inflater.inflate(this.message.direct() == EMMessage.Direct.RECEIVE ? R.layout.ease_row_received_file : R.layout.ease_row_sent_file, this);
    }

    @Override // com.xckj.isptchat.widget.chatrow.EaseChatRow
    protected void onFindViewById() {
        this.fileIconView = (ImageView) findViewById(R.id.iv_file_icon);
        this.fileNameView = (TextView) findViewById(R.id.tv_file_name);
        this.fileSizeView = (TextView) findViewById(R.id.tv_file_size);
        this.fileStateView = (TextView) findViewById(R.id.tv_file_state);
        this.percentageView = (TextView) findViewById(R.id.percentage);
    }

    @Override // com.xckj.isptchat.widget.chatrow.EaseChatRow
    protected void onSetUpView() {
        Map params = this.message.getBody().getParams();
        String str = (String) params.get(ISKeyConstant.KEY_HTTP_BLOCK_MESSAGE_ICON_URL);
        String str2 = (String) params.get("fileUrl");
        String str3 = (String) params.get("fileName");
        String str4 = (String) params.get("fileType");
        String str5 = (String) params.get("fileSize");
        String str6 = (String) params.get(ISKeyConstant.KEY_HTTP_BLOCK_MESSAGE_FILE_LOCAL_PATH);
        if (str6 == null) {
            str6 = "";
        }
        Glide.with(this.context).load(str).error(R.drawable.ease_file_icon_common).into(this.fileIconView);
        this.fileNameView.setText(str3);
        this.fileSizeView.setText(str5);
        if (this.message.direct() == EMMessage.Direct.RECEIVE) {
            if (new File(str6).exists()) {
                this.fileStateView.setText(R.string.Have_downloaded);
            } else {
                this.fileStateView.setText(R.string.Did_not_download);
            }
        }
    }

    /* renamed from: com.xckj.isptchat.widget.chatrow.EaseChatRowFile$1  reason: invalid class name */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$hyphenate$chat$EMMessage$Status;

        static {
            int[] iArr = new int[EMMessage.Status.values().length];
            $SwitchMap$com$hyphenate$chat$EMMessage$Status = iArr;
            try {
                iArr[EMMessage.Status.CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMMessage$Status[EMMessage.Status.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMMessage$Status[EMMessage.Status.FAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$hyphenate$chat$EMMessage$Status[EMMessage.Status.INPROGRESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xckj.isptchat.widget.chatrow.EaseChatRow
    public void onViewUpdate(EMMessage eMMessage) {
        int i = AnonymousClass1.$SwitchMap$com$hyphenate$chat$EMMessage$Status[eMMessage.status().ordinal()];
        if (i == 1) {
            onMessageCreate();
        } else if (i == 2) {
            onMessageSuccess();
        } else if (i == 3) {
            onMessageError();
        } else if (i != 4) {
        } else {
            onMessageInProgress();
        }
    }

    private void onMessageCreate() {
        this.progressBar.setVisibility(0);
        if (this.percentageView != null) {
            this.percentageView.setVisibility(4);
        }
        if (this.statusView != null) {
            this.statusView.setVisibility(4);
        }
    }

    private void onMessageSuccess() {
        this.progressBar.setVisibility(4);
        if (this.percentageView != null) {
            this.percentageView.setVisibility(4);
        }
        if (this.statusView != null) {
            this.statusView.setVisibility(4);
        }
    }

    private void onMessageError() {
        this.progressBar.setVisibility(4);
        if (this.percentageView != null) {
            this.percentageView.setVisibility(4);
        }
        if (this.statusView != null) {
            this.statusView.setVisibility(0);
        }
    }

    private void onMessageInProgress() {
        this.progressBar.setVisibility(0);
        if (this.percentageView != null) {
            this.percentageView.setVisibility(0);
            TextView textView = this.percentageView;
            textView.setText(this.message.progress() + "%");
        }
        if (this.statusView != null) {
            this.statusView.setVisibility(4);
        }
    }
}