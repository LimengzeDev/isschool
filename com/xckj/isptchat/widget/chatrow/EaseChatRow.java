package com.xckj.isptchat.widget.chatrow;

import android.app.Activity;
import android.content.Context;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.util.DateUtils;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.customView.AvatarImageView;
import com.xckj.isptchat.EaseConstant;
import com.xckj.isptchat.EaseUI;
import com.xckj.isptchat.R;
import com.xckj.isptchat.adapter.EaseMessageAdapter;
import com.xckj.isptchat.bean.EaseUserHead;
import com.xckj.isptchat.domain.EaseAvatarOptions;
import com.xckj.isptchat.model.styles.EaseMessageListItemStyle;
import com.xckj.isptchat.utils.EaseUserUtils;
import com.xckj.isptchat.widget.EaseChatMessageList;
import com.xckj.isptchat.widget.EaseImageView;
import java.util.Date;

public abstract class EaseChatRow extends LinearLayout {
    protected static final String TAG = "EaseChatRow";
    protected TextView ackedView;
    protected Activity activity;
    protected BaseAdapter adapter;
    protected View bubbleLayout;
    protected Context context;
    protected LayoutInflater inflater;
    protected EaseChatRowActionCallback itemActionCallback;
    protected EaseChatMessageList.MessageListItemClickListener itemClickListener;
    protected EaseMessageListItemStyle itemStyle;
    protected EMMessage message;
    protected TextView percentageView;
    protected int position;
    protected ProgressBar progressBar;
    protected ImageView statusView;
    protected TextView timeStampView;
    protected AvatarImageView userAvatarView;
    protected TextView usernickView;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface EaseChatRowActionCallback {
        void onBubbleClick(EMMessage eMMessage);

        void onDetachedFromWindow();

        void onResendClick(EMMessage eMMessage);
    }

    protected abstract void onBubbleClick();

    protected abstract void onBubbleLongClick();

    protected abstract void onFindViewById();

    protected abstract void onInflateView();

    protected abstract void onSetUpView();

    protected abstract void onViewUpdate(EMMessage eMMessage);

    public EaseChatRow(Context context, EMMessage eMMessage, int i, BaseAdapter baseAdapter) {
        super(context);
        this.context = context;
        this.message = eMMessage;
        this.position = i;
        this.adapter = baseAdapter;
        this.activity = (Activity) context;
        this.inflater = LayoutInflater.from(context);
        initView();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.itemActionCallback.onDetachedFromWindow();
        super.onDetachedFromWindow();
    }

    public void updateView(final EMMessage eMMessage) {
        this.activity.runOnUiThread(new Runnable() { // from class: com.xckj.isptchat.widget.chatrow.EaseChatRow.1
            @Override // java.lang.Runnable
            public void run() {
                EaseChatRow.this.onViewUpdate(eMMessage);
            }
        });
    }

    private void initView() {
        onInflateView();
        this.timeStampView = (TextView) findViewById(R.id.timestamp);
        this.userAvatarView = (AvatarImageView) findViewById(R.id.iv_userhead);
        this.bubbleLayout = findViewById(R.id.bubble);
        this.usernickView = (TextView) findViewById(R.id.tv_userid);
        this.progressBar = (ProgressBar) findViewById(R.id.progress_bar);
        this.statusView = (ImageView) findViewById(R.id.msg_status);
        this.ackedView = (TextView) findViewById(R.id.tv_ack);
        onFindViewById();
    }

    public void setUpView(EMMessage eMMessage, int i, EaseChatMessageList.MessageListItemClickListener messageListItemClickListener, EaseChatRowActionCallback easeChatRowActionCallback, EaseMessageListItemStyle easeMessageListItemStyle) {
        this.message = eMMessage;
        this.position = i;
        this.itemClickListener = messageListItemClickListener;
        this.itemActionCallback = easeChatRowActionCallback;
        this.itemStyle = easeMessageListItemStyle;
        setUpBaseView();
        onSetUpView();
        setClickListener();
    }

    private void setUpBaseView() {
        TextView textView = (TextView) findViewById(R.id.timestamp);
        if (textView != null) {
            int i = this.position;
            if (i == 0) {
                textView.setText(DateUtils.getTimestampString(new Date(this.message.getMsgTime())));
                textView.setVisibility(0);
            } else {
                EMMessage eMMessage = (EMMessage) this.adapter.getItem(i - 1);
                if (eMMessage != null && DateUtils.isCloseEnough(this.message.getMsgTime(), eMMessage.getMsgTime())) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(DateUtils.getTimestampString(new Date(this.message.getMsgTime())));
                    textView.setVisibility(0);
                }
            }
        }
        if (this.userAvatarView != null) {
            String stringAttribute = this.message.getStringAttribute(EaseConstant.IS_USER_ID, "");
            String stringAttribute2 = this.message.getStringAttribute(EaseConstant.IS_USER_NAME, "");
            String stringAttribute3 = this.message.getStringAttribute(EaseConstant.IS_USER_PIC, "");
            if (this.message.direct() == EMMessage.Direct.SEND) {
                EaseUserUtils.setUserAvater(getContext(), this.userAvatarView, new EaseUserHead(stringAttribute, stringAttribute2, stringAttribute3, "", IsStringUtil.getBadgeColorByUserType(getContext(), IsStringUtil.getUserType(stringAttribute))));
            } else {
                this.usernickView.setText(stringAttribute2);
                EaseUserUtils.setUserAvater(getContext(), this.userAvatarView, new EaseUserHead(stringAttribute, stringAttribute2, stringAttribute3, "", IsStringUtil.getBadgeColorByUserType(getContext(), IsStringUtil.getUserType(stringAttribute))));
            }
        }
        if (EMClient.getInstance().getOptions().getRequireAck() && this.ackedView != null) {
            if (this.message.getChatType() != EMMessage.ChatType.Chat) {
                this.ackedView.setVisibility(4);
            } else {
                this.ackedView.setVisibility(0);
                if (this.message.isAcked()) {
                    this.ackedView.setText(R.string.text_ack_msg);
                } else {
                    this.ackedView.setText(R.string.text_un_ack_msg);
                }
            }
        }
        EaseMessageListItemStyle easeMessageListItemStyle = this.itemStyle;
        if (easeMessageListItemStyle != null) {
            if (this.userAvatarView != null) {
                if (easeMessageListItemStyle.isShowAvatar()) {
                    this.userAvatarView.setVisibility(0);
                    EaseAvatarOptions avatarOptions = EaseUI.getInstance().getAvatarOptions();
                    if (avatarOptions != null) {
                        AvatarImageView avatarImageView = this.userAvatarView;
                        if (avatarImageView instanceof EaseImageView) {
                            EaseImageView easeImageView = (EaseImageView) avatarImageView;
                            if (avatarOptions.getAvatarShape() != 0) {
                                easeImageView.setShapeType(avatarOptions.getAvatarShape());
                            }
                            if (avatarOptions.getAvatarBorderWidth() != 0) {
                                easeImageView.setBorderWidth(avatarOptions.getAvatarBorderWidth());
                            }
                            if (avatarOptions.getAvatarBorderColor() != 0) {
                                easeImageView.setBorderColor(avatarOptions.getAvatarBorderColor());
                            }
                            if (avatarOptions.getAvatarRadius() != 0) {
                                easeImageView.setRadius(avatarOptions.getAvatarRadius());
                            }
                        }
                    }
                } else {
                    this.userAvatarView.setVisibility(8);
                }
            }
            if (this.usernickView != null) {
                if (this.itemStyle.isShowUserNick()) {
                    this.usernickView.setVisibility(0);
                } else {
                    this.usernickView.setVisibility(8);
                }
            }
            if (this.bubbleLayout != null) {
                if (this.message.direct() == EMMessage.Direct.SEND) {
                    if (this.itemStyle.getMyBubbleBg() != null) {
                        this.bubbleLayout.setBackground(((EaseMessageAdapter) this.adapter).getMyBubbleBg());
                    }
                } else if (this.message.direct() != EMMessage.Direct.RECEIVE || this.itemStyle.getOtherBubbleBg() == null) {
                } else {
                    this.bubbleLayout.setBackground(((EaseMessageAdapter) this.adapter).getOtherBubbleBg());
                }
            }
        }
    }

    private void setClickListener() {
        View view = this.bubbleLayout;
        if (view != null) {
            view.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.xckj.isptchat.widget.chatrow.EaseChatRow.2
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view2) {
                    if (EaseChatRow.this.itemClickListener != null) {
                        EaseChatRow.this.itemClickListener.onBubbleLongClick(EaseChatRow.this.bubbleLayout, EaseChatRow.this.message);
                        return true;
                    }
                    return true;
                }
            });
            final GestureDetector gestureDetector = new GestureDetector(this.context, new GestureDetector.SimpleOnGestureListener() { // from class: com.xckj.isptchat.widget.chatrow.EaseChatRow.3
                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
                public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                    if (EaseChatRow.this.itemClickListener != null && EaseChatRow.this.itemClickListener.onBubbleClick(EaseChatRow.this.message)) {
                        return super.onSingleTapConfirmed(motionEvent);
                    }
                    if (EaseChatRow.this.itemActionCallback != null) {
                        EaseChatRow.this.itemActionCallback.onBubbleClick(EaseChatRow.this.message);
                    }
                    return super.onSingleTapConfirmed(motionEvent);
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
                public boolean onDoubleTap(MotionEvent motionEvent) {
                    if (EaseChatRow.this.itemClickListener != null) {
                        EaseChatRow.this.itemClickListener.onBubbleDoubleClick(EaseChatRow.this.message);
                    }
                    return super.onDoubleTap(motionEvent);
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
                public boolean onDoubleTapEvent(MotionEvent motionEvent) {
                    return super.onDoubleTapEvent(motionEvent);
                }
            });
            this.bubbleLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.xckj.isptchat.widget.chatrow.EaseChatRow.4
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    view2.performClick();
                    return gestureDetector.onTouchEvent(motionEvent);
                }
            });
        }
        ImageView imageView = this.statusView;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.xckj.isptchat.widget.chatrow.EaseChatRow.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if ((EaseChatRow.this.itemClickListener == null || !EaseChatRow.this.itemClickListener.onResendClick(EaseChatRow.this.message)) && EaseChatRow.this.itemActionCallback != null) {
                        EaseChatRow.this.itemActionCallback.onResendClick(EaseChatRow.this.message);
                    }
                }
            });
        }
        AvatarImageView avatarImageView = this.userAvatarView;
        if (avatarImageView != null) {
            avatarImageView.setOnClickListener(new View.OnClickListener() { // from class: com.xckj.isptchat.widget.chatrow.EaseChatRow.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (EaseChatRow.this.itemClickListener != null) {
                        String stringAttribute = EaseChatRow.this.message.getStringAttribute(EaseConstant.IS_USER_NAME, "");
                        String stringAttribute2 = EaseChatRow.this.message.getStringAttribute(EaseConstant.IS_USER_PIC, "");
                        if (EaseChatRow.this.message.direct() == EMMessage.Direct.SEND) {
                            EaseChatRow.this.itemClickListener.onUserAvatarClick(EaseChatRow.this.message, EMClient.getInstance().getCurrentUser().toUpperCase(), stringAttribute, stringAttribute2);
                        } else {
                            EaseChatRow.this.itemClickListener.onUserAvatarClick(EaseChatRow.this.message, EaseChatRow.this.message.getFrom(), stringAttribute, stringAttribute2);
                        }
                    }
                }
            });
            this.userAvatarView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.xckj.isptchat.widget.chatrow.EaseChatRow.7
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view2) {
                    if (EaseChatRow.this.itemClickListener != null) {
                        if (EaseChatRow.this.message.direct() == EMMessage.Direct.SEND) {
                            EaseChatRow.this.itemClickListener.onUserAvatarLongClick(EMClient.getInstance().getCurrentUser().toUpperCase());
                            return true;
                        }
                        EaseChatRow.this.itemClickListener.onUserAvatarLongClick(EaseChatRow.this.message.getFrom());
                        return true;
                    }
                    return false;
                }
            });
        }
    }
}