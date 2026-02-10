package com.example.is.adapter;

import android.app.Activity;
import android.graphics.drawable.AnimationDrawable;
import android.media.MediaPlayer;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.example.is.R;
import com.example.is.bean.chat.WatchesAdapterViewHolder;
import com.example.is.bean.chat.WatchesChatMessage;
import com.example.is.bean.chat.WatchesChatMessageBodyText;
import com.example.is.bean.chat.WatchesChatMessageBodyVoice;
import com.example.is.bean.chat.WatchesViewHolderText;
import com.example.is.bean.chat.WatchesViewHolderVoice;
import com.example.is.bean.utils.UserHeadBean;
import com.example.is.utils.chat.WatchesChatVoicePlayer;
import com.example.is.utils.net.http.ISHttpUtils;
import com.example.is.utils.ui.ISAvatarImageView;
import com.example.is.utils.ui.ImageViewSetUtil;
import com.hyphenate.chat.EMClient;
import com.xckj.base.Utils.ToastUtil;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.httplibrary.CommonHttpCallback;
import java.io.File;
import java.util.ArrayList;

public class WatchesChatAdapter extends BaseAdapter {
    private Activity context;
    private LayoutInflater inflater;
    private ArrayList<WatchesChatMessage> messageList;
    private int phoneWidth;
    private AnimationDrawable voiceAnimation;
    private WatchesChatVoicePlayer voicePlayer;
    private final int TYPE_UNKONWN = 0;
    private final int TYPE_TXT = 1;
    private final int TYPE_VOICE = 2;
    private final int VIEW_TAG_MSG_TYPE = 2131820897;
    private final int VIEW_TAG_HOLDER = 2131820797;
    private final int VIEW_TAG_MSG_DIRECT = R.string.search;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 3;
    }

    public WatchesChatAdapter(ArrayList<WatchesChatMessage> arrayList, Activity activity) {
        this.messageList = arrayList;
        this.context = activity;
        this.inflater = LayoutInflater.from(activity);
        this.phoneWidth = ((WindowManager) activity.getSystemService("window")).getDefaultDisplay().getWidth();
        this.voicePlayer = WatchesChatVoicePlayer.getInstance(activity);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        ArrayList<WatchesChatMessage> arrayList = this.messageList;
        if (arrayList != null && arrayList.size() > 0 && this.messageList.get(i) != null) {
            if (this.messageList.get(i).getType() == WatchesChatMessage.Type.TXT) {
                return 1;
            }
            if (this.messageList.get(i).getType() == WatchesChatMessage.Type.VOICE) {
                return 2;
            }
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.messageList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.messageList.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        WatchesViewHolderText watchesViewHolderText;
        WatchesViewHolderText watchesViewHolderText2;
        final WatchesViewHolderVoice watchesViewHolderVoice;
        WatchesViewHolderText watchesViewHolderText3;
        WatchesViewHolderVoice watchesViewHolderVoice2;
        View view2 = view;
        int itemViewType = getItemViewType(i);
        final WatchesChatMessage watchesChatMessage = this.messageList.get(i);
        WatchesChatMessage.Direct direct = watchesChatMessage.getDirect();
        if (view2 == null) {
            if (itemViewType != 1) {
                if (itemViewType != 2) {
                    watchesViewHolderVoice2 = null;
                } else {
                    view2 = this.inflater.inflate(direct == WatchesChatMessage.Direct.RECEIVE ? R.layout.watches_chat_row_received_voice : R.layout.watches_chat_row_sent_voice, viewGroup, false);
                    WatchesViewHolderVoice watchesViewHolderVoice3 = new WatchesViewHolderVoice();
                    watchesViewHolderVoice3.timestamp = (TextView) view2.findViewById(R.id.timestamp);
                    watchesViewHolderVoice3.userHeadView = (ISAvatarImageView) view2.findViewById(R.id.iv_userhead);
                    watchesViewHolderVoice3.bubbleView = (RelativeLayout) view2.findViewById(R.id.bubble);
                    watchesViewHolderVoice3.voiceImageView = (ImageView) view2.findViewById(R.id.iv_voice);
                    watchesViewHolderVoice3.voiceLengthView = (TextView) view2.findViewById(R.id.tv_length);
                    watchesViewHolderVoice3.voiceUnreadView = (ImageView) view2.findViewById(R.id.iv_unread_voice);
                    watchesViewHolderVoice3.msgStatusView = (ImageView) view2.findViewById(R.id.msg_status);
                    watchesViewHolderVoice3.isAckView = (TextView) view2.findViewById(R.id.tv_ack);
                    watchesViewHolderVoice3.sendingView = (ProgressBar) view2.findViewById(R.id.progress_bar);
                    view2.setTag(2131820897, 2);
                    view2.setTag(R.string.search, direct);
                    view2.setTag(2131820797, watchesViewHolderVoice3);
                    watchesViewHolderVoice2 = watchesViewHolderVoice3;
                }
                watchesViewHolderText3 = null;
            } else {
                view2 = this.inflater.inflate(direct == WatchesChatMessage.Direct.RECEIVE ? R.layout.watches_chat_row_received_txt : R.layout.watches_chat_row_sent_txt, viewGroup, false);
                WatchesViewHolderText watchesViewHolderText4 = new WatchesViewHolderText();
                watchesViewHolderText4.timestamp = (TextView) view2.findViewById(R.id.timestamp);
                watchesViewHolderText4.userHeadView = (ISAvatarImageView) view2.findViewById(R.id.iv_userhead);
                watchesViewHolderText4.bubbleView = (RelativeLayout) view2.findViewById(R.id.bubble);
                watchesViewHolderText4.chatContentView = (TextView) view2.findViewById(R.id.tv_chatcontent);
                watchesViewHolderText4.msgStatusView = (ImageView) view2.findViewById(R.id.msg_status);
                watchesViewHolderText4.isAckView = (TextView) view2.findViewById(R.id.tv_ack);
                watchesViewHolderText4.sendingView = (ProgressBar) view2.findViewById(R.id.progress_bar);
                view2.setTag(2131820897, 1);
                view2.setTag(R.string.search, direct);
                view2.setTag(2131820797, watchesViewHolderText4);
                watchesViewHolderText3 = watchesViewHolderText4;
                watchesViewHolderVoice2 = null;
            }
            watchesViewHolderVoice = watchesViewHolderVoice2;
            watchesViewHolderText2 = watchesViewHolderText3;
        } else if (itemViewType != 1) {
            if (itemViewType != 2) {
                watchesViewHolderVoice = null;
            } else {
                int intValue = ((Integer) view2.getTag(2131820897)).intValue();
                WatchesChatMessage.Direct direct2 = (WatchesChatMessage.Direct) view2.getTag(R.string.search);
                if (intValue == 2 && direct2 == direct) {
                    watchesViewHolderVoice = (WatchesViewHolderVoice) view2.getTag(2131820797);
                } else {
                    view2 = this.inflater.inflate(direct == WatchesChatMessage.Direct.RECEIVE ? R.layout.watches_chat_row_received_voice : R.layout.watches_chat_row_sent_voice, viewGroup, false);
                    watchesViewHolderVoice = new WatchesViewHolderVoice();
                    watchesViewHolderVoice.timestamp = (TextView) view2.findViewById(R.id.timestamp);
                    watchesViewHolderVoice.userHeadView = (ISAvatarImageView) view2.findViewById(R.id.iv_userhead);
                    watchesViewHolderVoice.bubbleView = (RelativeLayout) view2.findViewById(R.id.bubble);
                    watchesViewHolderVoice.voiceImageView = (ImageView) view2.findViewById(R.id.iv_voice);
                    watchesViewHolderVoice.voiceLengthView = (TextView) view2.findViewById(R.id.tv_length);
                    watchesViewHolderVoice.voiceUnreadView = (ImageView) view2.findViewById(R.id.iv_unread_voice);
                    watchesViewHolderVoice.msgStatusView = (ImageView) view2.findViewById(R.id.msg_status);
                    watchesViewHolderVoice.isAckView = (TextView) view2.findViewById(R.id.tv_ack);
                    watchesViewHolderVoice.sendingView = (ProgressBar) view2.findViewById(R.id.progress_bar);
                    view2.setTag(2131820897, 2);
                    view2.setTag(R.string.search, direct);
                    view2.setTag(2131820797, watchesViewHolderVoice);
                }
            }
            watchesViewHolderText2 = null;
        } else {
            int intValue2 = ((Integer) view2.getTag(2131820897)).intValue();
            WatchesChatMessage.Direct direct3 = (WatchesChatMessage.Direct) view2.getTag(R.string.search);
            if (1 == intValue2 && direct3 == direct) {
                watchesViewHolderText = (WatchesViewHolderText) view2.getTag(2131820797);
            } else {
                view2 = this.inflater.inflate(direct == WatchesChatMessage.Direct.RECEIVE ? R.layout.watches_chat_row_received_txt : R.layout.watches_chat_row_sent_txt, viewGroup, false);
                watchesViewHolderText = new WatchesViewHolderText();
                watchesViewHolderText.timestamp = (TextView) view2.findViewById(R.id.timestamp);
                watchesViewHolderText.userHeadView = (ISAvatarImageView) view2.findViewById(R.id.iv_userhead);
                watchesViewHolderText.bubbleView = (RelativeLayout) view2.findViewById(R.id.bubble);
                watchesViewHolderText.chatContentView = (TextView) view2.findViewById(R.id.tv_chatcontent);
                watchesViewHolderText.msgStatusView = (ImageView) view2.findViewById(R.id.msg_status);
                watchesViewHolderText.isAckView = (TextView) view2.findViewById(R.id.tv_ack);
                watchesViewHolderText.sendingView = (ProgressBar) view2.findViewById(R.id.progress_bar);
                view2.setTag(2131820897, 1);
                view2.setTag(R.string.search, direct);
                view2.setTag(2131820797, watchesViewHolderText);
            }
            watchesViewHolderText2 = watchesViewHolderText;
            watchesViewHolderVoice = null;
        }
        if (itemViewType == 1) {
            String userType = IsStringUtil.getUserType(watchesChatMessage.getAuthorId());
            ImageViewSetUtil.setISUserAvaterWithoutLogo(this.context, watchesViewHolderText2.userHeadView, new UserHeadBean(watchesChatMessage.getAuthorId(), watchesChatMessage.getAuthorNick(), watchesChatMessage.getAuthorPhoto(), userType, IsStringUtil.getBadgeColorByUserType(this.context, userType)));
            watchesViewHolderText2.chatContentView.setText(((WatchesChatMessageBodyText) watchesChatMessage.getMsgBody()).getTextContent());
        } else if (itemViewType == 2) {
            String userType2 = IsStringUtil.getUserType(watchesChatMessage.getAuthorId());
            ImageViewSetUtil.setISUserAvaterWithoutLogo(this.context, watchesViewHolderVoice.userHeadView, new UserHeadBean(watchesChatMessage.getAuthorId(), watchesChatMessage.getAuthorNick(), watchesChatMessage.getAuthorPhoto(), userType2, IsStringUtil.getBadgeColorByUserType(this.context, userType2)));
            watchesViewHolderVoice.voiceLengthView.setText(voiceLengthToString(((WatchesChatMessageBodyVoice) watchesChatMessage.getMsgBody()).getVoiceLength()));
            if (watchesViewHolderVoice.msgStatusView != null) {
                watchesViewHolderVoice.msgStatusView.setVisibility(8);
            }
            watchesViewHolderVoice.bubbleView.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.adapter.WatchesChatAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    WatchesChatAdapter.this.onBubbleClick(watchesChatMessage, watchesViewHolderVoice);
                }
            });
        }
        return view2;
    }

    private String voiceLengthToString(long j) {
        return String.valueOf(j / 1000) + " \"";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.example.is.adapter.WatchesChatAdapter$4  reason: invalid class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$example$is$bean$chat$WatchesChatMessage$Type;
        static final /* synthetic */ int[] $SwitchMap$com$example$is$bean$chat$WatchesChatMessageBodyVoice$DownloadStatus;

        static {
            int[] iArr = new int[WatchesChatMessage.Type.values().length];
            $SwitchMap$com$example$is$bean$chat$WatchesChatMessage$Type = iArr;
            try {
                iArr[WatchesChatMessage.Type.TXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$example$is$bean$chat$WatchesChatMessage$Type[WatchesChatMessage.Type.VOICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[WatchesChatMessageBodyVoice.DownloadStatus.values().length];
            $SwitchMap$com$example$is$bean$chat$WatchesChatMessageBodyVoice$DownloadStatus = iArr2;
            try {
                iArr2[WatchesChatMessageBodyVoice.DownloadStatus.PENDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$example$is$bean$chat$WatchesChatMessageBodyVoice$DownloadStatus[WatchesChatMessageBodyVoice.DownloadStatus.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$example$is$bean$chat$WatchesChatMessageBodyVoice$DownloadStatus[WatchesChatMessageBodyVoice.DownloadStatus.DOWNLOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$example$is$bean$chat$WatchesChatMessageBodyVoice$DownloadStatus[WatchesChatMessageBodyVoice.DownloadStatus.SUCCESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public void onBubbleClick(WatchesChatMessage watchesChatMessage, WatchesAdapterViewHolder watchesAdapterViewHolder) {
        if (watchesChatMessage != null && AnonymousClass4.$SwitchMap$com$example$is$bean$chat$WatchesChatMessage$Type[watchesChatMessage.getType().ordinal()] == 2) {
            String id = watchesChatMessage.getId();
            if (this.voicePlayer.isPlaying()) {
                this.voicePlayer.stop();
                stopVoicePlayAnimation(watchesChatMessage, watchesAdapterViewHolder);
                if (id.equals(this.voicePlayer.getCurrentPlayingId())) {
                    return;
                }
            }
            if (watchesChatMessage.getDirect() == WatchesChatMessage.Direct.SEND) {
                File file = new File(((WatchesChatMessageBodyVoice) watchesChatMessage.getMsgBody()).getVoiceLocalPath());
                if (file.exists() && file.isFile()) {
                    playVoice(watchesChatMessage, watchesAdapterViewHolder);
                    startVoicePlayAnimation(watchesChatMessage, watchesAdapterViewHolder);
                    return;
                }
                asyncDownloadVoice(watchesChatMessage, watchesAdapterViewHolder);
                return;
            }
            String string = this.context.getResources().getString(R.string.Is_download_voice_click_later);
            if (EMClient.getInstance().getOptions().getAutodownloadThumbnail()) {
                play(watchesChatMessage, watchesAdapterViewHolder);
                return;
            }
            int i = AnonymousClass4.$SwitchMap$com$example$is$bean$chat$WatchesChatMessageBodyVoice$DownloadStatus[((WatchesChatMessageBodyVoice) watchesChatMessage.getMsgBody()).getDownloadStatus().ordinal()];
            if (i == 1 || i == 2) {
                WatchesViewHolderVoice watchesViewHolderVoice = (WatchesViewHolderVoice) watchesAdapterViewHolder;
                if (watchesViewHolderVoice.msgStatusView != null) {
                    watchesViewHolderVoice.msgStatusView.setVisibility(0);
                }
                asyncDownloadVoice(watchesChatMessage, watchesAdapterViewHolder);
            } else if (i == 3) {
                ToastUtil.showToast(this.context, string);
            } else if (i != 4) {
            } else {
                play(watchesChatMessage, watchesAdapterViewHolder);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void play(WatchesChatMessage watchesChatMessage, WatchesAdapterViewHolder watchesAdapterViewHolder) {
        File file = new File(((WatchesChatMessageBodyVoice) watchesChatMessage.getMsgBody()).getVoiceLocalPath());
        if (file.exists() && file.isFile()) {
            playVoice(watchesChatMessage, watchesAdapterViewHolder);
            startVoicePlayAnimation(watchesChatMessage, watchesAdapterViewHolder);
            return;
        }
        Log.e("play", "file not exist");
    }

    private void playVoice(final WatchesChatMessage watchesChatMessage, final WatchesAdapterViewHolder watchesAdapterViewHolder) {
        this.voicePlayer.play(watchesChatMessage, new MediaPlayer.OnCompletionListener() { // from class: com.example.is.adapter.WatchesChatAdapter.2
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer) {
                WatchesChatAdapter.this.stopVoicePlayAnimation(watchesChatMessage, watchesAdapterViewHolder);
            }
        });
    }

    private void startVoicePlayAnimation(WatchesChatMessage watchesChatMessage, WatchesAdapterViewHolder watchesAdapterViewHolder) {
        if (watchesChatMessage != null && watchesChatMessage.getType() == WatchesChatMessage.Type.VOICE && (watchesAdapterViewHolder instanceof WatchesViewHolderVoice)) {
            if (watchesChatMessage.getDirect() == WatchesChatMessage.Direct.RECEIVE) {
                ((WatchesViewHolderVoice) watchesAdapterViewHolder).voiceImageView.setImageResource(R.anim.voice_from_icon);
            } else {
                ((WatchesViewHolderVoice) watchesAdapterViewHolder).voiceImageView.setImageResource(R.anim.voice_to_icon);
            }
            WatchesViewHolderVoice watchesViewHolderVoice = (WatchesViewHolderVoice) watchesAdapterViewHolder;
            AnimationDrawable animationDrawable = (AnimationDrawable) watchesViewHolderVoice.voiceImageView.getDrawable();
            this.voiceAnimation = animationDrawable;
            animationDrawable.start();
            if (watchesChatMessage.getDirect() == WatchesChatMessage.Direct.RECEIVE) {
                watchesViewHolderVoice.voiceUnreadView.setVisibility(4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopVoicePlayAnimation(WatchesChatMessage watchesChatMessage, WatchesAdapterViewHolder watchesAdapterViewHolder) {
        if (watchesChatMessage != null && watchesChatMessage.getType() == WatchesChatMessage.Type.VOICE && (watchesAdapterViewHolder instanceof WatchesViewHolderVoice)) {
            AnimationDrawable animationDrawable = this.voiceAnimation;
            if (animationDrawable != null) {
                animationDrawable.stop();
            }
            if (watchesChatMessage.getDirect() == WatchesChatMessage.Direct.RECEIVE) {
                ((WatchesViewHolderVoice) watchesAdapterViewHolder).voiceImageView.setImageResource(R.drawable.ease_chatfrom_voice_playing);
            } else {
                ((WatchesViewHolderVoice) watchesAdapterViewHolder).voiceImageView.setImageResource(R.drawable.ease_chatto_voice_playing);
            }
        }
    }

    private void asyncDownloadVoice(final WatchesChatMessage watchesChatMessage, final WatchesAdapterViewHolder watchesAdapterViewHolder) {
        if (watchesChatMessage == null || watchesChatMessage.getType() != WatchesChatMessage.Type.VOICE) {
            return;
        }
        if ((watchesChatMessage.getMsgBody() instanceof WatchesChatMessageBodyVoice) || !(watchesAdapterViewHolder instanceof WatchesViewHolderVoice)) {
            final WatchesChatMessageBodyVoice watchesChatMessageBodyVoice = (WatchesChatMessageBodyVoice) watchesChatMessage.getMsgBody();
            if (new File(watchesChatMessageBodyVoice.getVoiceLocalPath()).exists()) {
                watchesChatMessageBodyVoice.setDownloadStatus(WatchesChatMessageBodyVoice.DownloadStatus.SUCCESS);
                WatchesViewHolderVoice watchesViewHolderVoice = (WatchesViewHolderVoice) watchesAdapterViewHolder;
                if (watchesViewHolderVoice.msgStatusView != null) {
                    watchesViewHolderVoice.msgStatusView.setVisibility(8);
                }
                play(watchesChatMessage, watchesAdapterViewHolder);
                return;
            }
            watchesChatMessageBodyVoice.setDownloadStatus(WatchesChatMessageBodyVoice.DownloadStatus.PENDING);
            ISHttpUtils.download(watchesChatMessageBodyVoice.getVoiceUrl(), null, null, new CommonHttpCallback<File>() { // from class: com.example.is.adapter.WatchesChatAdapter.3
                public void onFinish() {
                }

                public void onSuccess(File file) {
                    watchesChatMessageBodyVoice.setDownloadStatus(WatchesChatMessageBodyVoice.DownloadStatus.SUCCESS);
                    if (((WatchesViewHolderVoice) watchesAdapterViewHolder).msgStatusView != null) {
                        ((WatchesViewHolderVoice) watchesAdapterViewHolder).msgStatusView.setVisibility(8);
                    }
                    WatchesChatAdapter.this.play(watchesChatMessage, watchesAdapterViewHolder);
                }

                public void onFail(String str, String str2) {
                    watchesChatMessageBodyVoice.setDownloadStatus(WatchesChatMessageBodyVoice.DownloadStatus.FAILED);
                    if (((WatchesViewHolderVoice) watchesAdapterViewHolder).msgStatusView != null) {
                        ((WatchesViewHolderVoice) watchesAdapterViewHolder).msgStatusView.setVisibility(0);
                    }
                }

                public void onFail(int i, String str) {
                    watchesChatMessageBodyVoice.setDownloadStatus(WatchesChatMessageBodyVoice.DownloadStatus.FAILED);
                    if (((WatchesViewHolderVoice) watchesAdapterViewHolder).msgStatusView != null) {
                        ((WatchesViewHolderVoice) watchesAdapterViewHolder).msgStatusView.setVisibility(0);
                    }
                }

                public void onProgress(double d) {
                    if (d < 100.0d) {
                        watchesChatMessageBodyVoice.setDownloadStatus(WatchesChatMessageBodyVoice.DownloadStatus.DOWNLOADING);
                    }
                }

                public void onCancelled() {
                    watchesChatMessageBodyVoice.setDownloadStatus(WatchesChatMessageBodyVoice.DownloadStatus.FAILED);
                    if (((WatchesViewHolderVoice) watchesAdapterViewHolder).msgStatusView != null) {
                        ((WatchesViewHolderVoice) watchesAdapterViewHolder).msgStatusView.setVisibility(0);
                    }
                }
            }, watchesChatMessageBodyVoice.getVoiceLocalPath(), false);
        }
    }
}