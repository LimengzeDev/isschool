package com.xckj.isptchat.widget.chatrow;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMMessage;
import com.xckj.base.Constant.ISKeyConstant;
import com.xckj.isptchat.EaseConstant;
import com.xckj.isptchat.R;
import com.xckj.isptchat.adapter.EaseMessageAdapter;
import com.xckj.isptchat.widget.PopUpwindowLayout;
import java.util.ArrayList;
import java.util.Map;

public class EaseChatRowLinkCardMessage extends EaseChatRow {
    private RelativeLayout bubble;
    private TextView link_content;
    private ImageView link_icon;
    private ImageView link_image;
    private TextView link_title;
    private View popView;
    private PopupWindow popupWindow;

    @Override // com.xckj.isptchat.widget.chatrow.EaseChatRow
    protected void onBubbleClick() {
    }

    @Override // com.xckj.isptchat.widget.chatrow.EaseChatRow
    protected void onViewUpdate(EMMessage eMMessage) {
    }

    public EaseChatRowLinkCardMessage(Context context, EMMessage eMMessage, int i, BaseAdapter baseAdapter) {
        super(context, eMMessage, i, baseAdapter);
    }

    @Override // com.xckj.isptchat.widget.chatrow.EaseChatRow
    protected void onInflateView() {
        this.inflater.inflate(this.message.direct() == EMMessage.Direct.RECEIVE ? R.layout.ease_row_received_link_card : R.layout.ease_row_sent_link_card, this);
    }

    @Override // com.xckj.isptchat.widget.chatrow.EaseChatRow
    protected void onFindViewById() {
        this.bubble = (RelativeLayout) findViewById(R.id.bubble);
        this.link_title = (TextView) findViewById(R.id.link_title);
        this.link_content = (TextView) findViewById(R.id.link_content);
        this.link_image = (ImageView) findViewById(R.id.link_image);
        this.link_icon = (ImageView) findViewById(R.id.link_icon);
    }

    @Override // com.xckj.isptchat.widget.chatrow.EaseChatRow
    protected void onSetUpView() {
        Map params = this.message.getBody().getParams();
        String str = (String) params.get("linkUrl");
        this.message.getStringAttribute(EaseConstant.IS_USER_ID, "");
        this.message.getStringAttribute(EaseConstant.IS_USER_NAME, "");
        this.link_title.setText((String) params.get("titleStr"));
        this.link_content.setText((String) params.get("contentStr"));
        this.link_image.setOnClickListener(new View.OnClickListener() { // from class: com.xckj.isptchat.widget.chatrow.EaseChatRowLinkCardMessage.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EaseChatRowLinkCardMessage.this.itemClickListener.onImageLinkClick(EaseChatRowLinkCardMessage.this.message);
            }
        });
        Glide.with(this.context).load((String) params.get("imgUrl")).error(R.drawable.link_card_img_default).into(this.link_image);
        Glide.with(this.context).load((String) params.get(ISKeyConstant.KEY_HTTP_BLOCK_MESSAGE_ICON_URL)).error(R.drawable.dialog_icon_alert).into(this.link_icon);
    }

    @Override // com.xckj.isptchat.widget.chatrow.EaseChatRow
    protected void onBubbleLongClick() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("删除");
        if (EaseConstant.isAdmin || this.message.direct() != EMMessage.Direct.RECEIVE) {
            arrayList.add("撤回");
        }
        if (this.popupWindow == null) {
            View inflate = this.inflater.inflate(R.layout.layout_popupwindow, (ViewGroup) null);
            this.popView = inflate;
            PopUpwindowLayout popUpwindowLayout = (PopUpwindowLayout) inflate.findViewById(R.id.llayout_popupwindow);
            popUpwindowLayout.initViews(this.context, arrayList, false);
            this.popupWindow = new PopupWindow(this.popView, -2, -2);
            this.popView.measure(0, 0);
            this.popupWindow.setBackgroundDrawable(new BitmapDrawable());
            this.popupWindow.setOutsideTouchable(true);
            this.popupWindow.setFocusable(true);
            popUpwindowLayout.setClickListener(new PopUpwindowLayout.OnClickCallback() { // from class: com.xckj.isptchat.widget.chatrow.EaseChatRowLinkCardMessage.2
                @Override // com.xckj.isptchat.widget.PopUpwindowLayout.OnClickCallback
                public void onItemClick(LinearLayout linearLayout, int i, int i2) {
                    String conversationId = EaseChatRowLinkCardMessage.this.message.conversationId();
                    if (i2 != 0) {
                        return;
                    }
                    EMClient.getInstance().chatManager().getConversation(conversationId).removeMessage(EaseChatRowLinkCardMessage.this.message.getMsgId());
                    EaseChatRowLinkCardMessage.this.popupWindow.dismiss();
                    ((EaseMessageAdapter) EaseChatRowLinkCardMessage.this.adapter).refresh();
                }
            });
        }
        if (this.popupWindow.isShowing()) {
            this.popupWindow.dismiss();
        }
        int measuredWidth = this.popView.getMeasuredWidth();
        int measuredHeight = this.popView.getMeasuredHeight();
        int[] iArr = new int[2];
        this.link_title.getLocationOnScreen(iArr);
        this.popupWindow.setAnimationStyle(R.style.mypopwindow_anim_style);
        PopupWindow popupWindow = this.popupWindow;
        RelativeLayout relativeLayout = this.bubble;
        popupWindow.showAtLocation(relativeLayout, 0, (iArr[0] + (relativeLayout.getWidth() / 2)) - (measuredWidth / 2), iArr[1] - measuredHeight);
    }
}