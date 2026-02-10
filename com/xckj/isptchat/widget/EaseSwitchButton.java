package com.xckj.isptchat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.xckj.isptchat.R;

public class EaseSwitchButton extends FrameLayout {
    private ImageView closeImage;
    private ImageView openImage;

    public EaseSwitchButton(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet);
    }

    public EaseSwitchButton(Context context) {
        this(context, null);
    }

    public EaseSwitchButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ChatSwitchButton);
        Drawable drawable = obtainStyledAttributes.getDrawable(R.styleable.ChatSwitchButton_switchOpenImage);
        Drawable drawable2 = obtainStyledAttributes.getDrawable(R.styleable.ChatSwitchButton_switchCloseImage);
        int i = obtainStyledAttributes.getInt(R.styleable.ChatSwitchButton_switchStatus, 0);
        obtainStyledAttributes.recycle();
        LayoutInflater.from(context).inflate(R.layout.ease_widget_switch_button, this);
        this.openImage = (ImageView) findViewById(R.id.iv_switch_open);
        this.closeImage = (ImageView) findViewById(R.id.iv_switch_close);
        if (drawable != null) {
            this.openImage.setImageDrawable(drawable);
        }
        if (drawable2 != null) {
            this.closeImage.setImageDrawable(drawable2);
        }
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