package com.example.is.utils.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.example.is.R;
import com.xckj.base.Utils.ui.customView.IconFontTextView;

public class ChatSwitchButton extends FrameLayout {
    private IconFontTextView closeImage;
    private IconFontTextView openImage;

    public ChatSwitchButton(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet);
    }

    public ChatSwitchButton(Context context) {
        this(context, null);
    }

    public ChatSwitchButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ChatSwitchButton);
        int i = obtainStyledAttributes.getInt(2, 0);
        obtainStyledAttributes.recycle();
        LayoutInflater.from(context).inflate(R.layout.chat_widget_switch_button, this);
        this.openImage = findViewById(R.id.iv_switch_open);
        this.closeImage = findViewById(R.id.iv_switch_close);
        if (i == 1) {
            closeSwitch();
        }
    }

    public boolean isSwitchOpen() {
        return this.openImage.getVisibility() == 0;
    }

    public void openSwitch() {
        this.openImage.setVisibility(0);
        this.closeImage.setVisibility(4);
    }

    public void closeSwitch() {
        this.openImage.setVisibility(4);
        this.closeImage.setVisibility(0);
    }
}