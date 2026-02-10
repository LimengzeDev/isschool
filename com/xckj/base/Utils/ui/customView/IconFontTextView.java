package com.xckj.base.Utils.ui.customView;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.TextView;

public class IconFontTextView extends TextView {
    private Context mContext;

    public IconFontTextView(Context context) {
        super(context);
        this.mContext = context;
        initView();
    }

    public IconFontTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mContext = context;
        initView();
    }

    private void initView() {
        setTypeface(Typeface.createFromAsset(this.mContext.getAssets(), "iconfont.ttf"));
    }
}