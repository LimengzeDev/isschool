package com.example.is.utils.ui.chat;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.example.is.R;
import com.example.is.utils.ui.chat.WatchesChatPrimaryMenuBase;

public class WatchesChatInputMenu extends LinearLayout {
    protected WatchesChatPrimaryMenuBase chatPrimaryMenu;
    private Context context;
    private Handler handler;
    private boolean inited;
    protected LayoutInflater layoutInflater;
    private ChatInputMenuListener listener;
    FrameLayout primaryMenuContainer;

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface ChatInputMenuListener {
        boolean onPressToSpeakBtnTouch(View view, MotionEvent motionEvent);

        void onSendMessage(String str);

        void onTyping(CharSequence charSequence, CharSequence charSequence2, int i, int i2, int i3);
    }

    public WatchesChatInputMenu(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet);
    }

    public WatchesChatInputMenu(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.handler = new Handler();
        init(context, attributeSet);
    }

    public WatchesChatInputMenu(Context context) {
        super(context);
        this.handler = new Handler();
        init(context, null);
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.context = context;
        LayoutInflater from = LayoutInflater.from(context);
        this.layoutInflater = from;
        from.inflate(R.layout.ease_widget_chat_input_menu, this);
        this.primaryMenuContainer = (FrameLayout) findViewById(R.id.primary_menu_container);
    }

    public void init() {
        if (this.inited) {
            return;
        }
        if (this.chatPrimaryMenu == null) {
            this.chatPrimaryMenu = (WatchesChatPrimaryMenu) this.layoutInflater.inflate(R.layout.watches_chat_layout_chat_primary_menu, (ViewGroup) null);
        }
        this.primaryMenuContainer.addView(this.chatPrimaryMenu);
        processChatMenu();
        this.inited = true;
    }

    public WatchesChatPrimaryMenuBase getPrimaryMenu() {
        return this.chatPrimaryMenu;
    }

    protected void processChatMenu() {
        this.chatPrimaryMenu.setChatPrimaryMenuListener(new WatchesChatPrimaryMenuBase.WatchesChatPrimaryMenuListener() { // from class: com.example.is.utils.ui.chat.WatchesChatInputMenu.1
            @Override // com.example.is.utils.ui.chat.WatchesChatPrimaryMenuBase.WatchesChatPrimaryMenuListener
            public void onToggleEmojiconClicked() {
            }

            @Override // com.example.is.utils.ui.chat.WatchesChatPrimaryMenuBase.WatchesChatPrimaryMenuListener
            public void onToggleExtendClicked() {
            }

            @Override // com.example.is.utils.ui.chat.WatchesChatPrimaryMenuBase.WatchesChatPrimaryMenuListener
            public void onTyping(CharSequence charSequence, CharSequence charSequence2, int i, int i2, int i3) {
                if (WatchesChatInputMenu.this.listener != null) {
                    WatchesChatInputMenu.this.listener.onTyping(charSequence, charSequence2, i, i2, i3);
                }
            }

            @Override // com.example.is.utils.ui.chat.WatchesChatPrimaryMenuBase.WatchesChatPrimaryMenuListener
            public void onSendBtnClicked(String str) {
                if (WatchesChatInputMenu.this.listener != null) {
                    WatchesChatInputMenu.this.listener.onSendMessage(str);
                }
            }

            @Override // com.example.is.utils.ui.chat.WatchesChatPrimaryMenuBase.WatchesChatPrimaryMenuListener
            public void onToggleVoiceBtnClicked() {
                WatchesChatInputMenu.this.hideExtendMenuContainer();
            }

            @Override // com.example.is.utils.ui.chat.WatchesChatPrimaryMenuBase.WatchesChatPrimaryMenuListener
            public void onEditTextClicked() {
                WatchesChatInputMenu.this.hideExtendMenuContainer();
            }

            @Override // com.example.is.utils.ui.chat.WatchesChatPrimaryMenuBase.WatchesChatPrimaryMenuListener
            public boolean onPressToSpeakBtnTouch(View view, MotionEvent motionEvent) {
                if (WatchesChatInputMenu.this.listener != null) {
                    return WatchesChatInputMenu.this.listener.onPressToSpeakBtnTouch(view, motionEvent);
                }
                return false;
            }
        });
    }

    public void insertText(String str) {
        getPrimaryMenu().onTextInsert(str);
    }

    public EditText getEditText() {
        return getPrimaryMenu().getEditText();
    }

    private void hideKeyboard() {
        this.chatPrimaryMenu.hideKeyboard();
    }

    public void hideExtendMenuContainer() {
        this.chatPrimaryMenu.onExtendMenuContainerHide();
    }

    public void setChatInputMenuListener(ChatInputMenuListener chatInputMenuListener) {
        this.listener = chatInputMenuListener;
    }
}