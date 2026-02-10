package com.xckj.isptchat.widget.chatrow;

import android.content.Context;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.hyphenate.chat.EMMessage;
import com.xckj.isptchat.EaseConstant;
import com.xckj.isptchat.R;

public class EaseChatRowRovoke extends EaseChatRow {
    private TextView revokeView;

    @Override // com.xckj.isptchat.widget.chatrow.EaseChatRow
    protected void onBubbleClick() {
    }

    @Override // com.xckj.isptchat.widget.chatrow.EaseChatRow
    protected void onBubbleLongClick() {
    }

    public EaseChatRowRovoke(Context context, EMMessage eMMessage, int i, BaseAdapter baseAdapter) {
        super(context, eMMessage, i, baseAdapter);
    }

    @Override // com.xckj.isptchat.widget.chatrow.EaseChatRow
    protected void onInflateView() {
        this.inflater.inflate(R.layout.ease_row_revoke, this);
    }

    @Override // com.xckj.isptchat.widget.chatrow.EaseChatRow
    protected void onFindViewById() {
        this.revokeView = (TextView) findViewById(R.id.tv_revoke);
    }

    @Override // com.xckj.isptchat.widget.chatrow.EaseChatRow
    protected void onViewUpdate(EMMessage eMMessage) {
        this.adapter.notifyDataSetChanged();
    }

    @Override // com.xckj.isptchat.widget.chatrow.EaseChatRow
    protected void onSetUpView() {
        if (this.message.direct() == EMMessage.Direct.RECEIVE) {
            String stringAttribute = this.message.getStringAttribute(EaseConstant.IS_USER_NAME, "");
            TextView textView = this.revokeView;
            textView.setText(stringAttribute + "撤回了一条消息");
            return;
        }
        this.revokeView.setText("你撤回了一条消息");
    }
}