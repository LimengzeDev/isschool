package com.xckj.base.Utils.ui.customView;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;

public class ImageTextViewUtil extends TextView {
    public static final int BOTTOM = 4;
    public static final int LEFT = 1;
    public static final int RIGHT = 2;
    public static final int TOP = 3;

    @Override // android.view.View
    public boolean isFocused() {
        return true;
    }

    public ImageTextViewUtil(Context context) {
        super(context);
    }

    public ImageTextViewUtil(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ImageTextViewUtil(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void setImageInView(int i, int i2) {
        if (i == 0) {
            setCompoundDrawables(null, null, null, null);
            return;
        }
        Drawable drawable = getResources().getDrawable(i2);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getMinimumHeight());
        if (i == 1) {
            setCompoundDrawables(drawable, null, null, null);
        } else if (i == 2) {
            setCompoundDrawables(null, null, drawable, null);
        } else if (i == 3) {
            setCompoundDrawables(null, drawable, null, null);
        } else if (i != 4) {
        } else {
            setCompoundDrawables(null, null, null, drawable);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        Drawable drawable = getCompoundDrawables()[0];
        if (drawable != null) {
            canvas.translate((getWidth() - ((getPaint().measureText(getText().toString()) + drawable.getIntrinsicWidth()) + getCompoundDrawablePadding())) / 2.0f, 0.0f);
        }
        Drawable drawable2 = getCompoundDrawables()[2];
        if (drawable2 != null) {
            float measureText = getPaint().measureText(getText().toString()) + drawable2.getIntrinsicWidth() + getCompoundDrawablePadding();
            setPadding(0, 0, (int) (getWidth() - measureText), 0);
            canvas.translate((getWidth() - measureText) / 2.0f, 0.0f);
        }
        if (drawable2 == null && drawable == null) {
            setPadding(10, 0, 0, 0);
        }
        super.onDraw(canvas);
    }
}