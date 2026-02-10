package com.example.is.bean.chat;

import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.example.is.utils.ui.ISAvatarImageView;

public class WatchesViewHolderVoice implements WatchesAdapterViewHolder {
    public RelativeLayout bubbleView;
    public TextView isAckView;
    public ImageView msgStatusView;
    public ProgressBar sendingView;
    public TextView timestamp;
    public ISAvatarImageView userHeadView;
    public ImageView voiceImageView;
    public TextView voiceLengthView;
    public ImageView voiceUnreadView;
}