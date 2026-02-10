package com.xckj.base.Utils.ui.customView;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;

public class EdittextWithFindBtn extends EditText {
    private Drawable leftDrawable;
    private IClickListener listener;
    private Drawable rightDrawable;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface IClickListener {
        void findBean();
    }

    public EdittextWithFindBtn(Context context) {
        super(context);
    }

    public EdittextWithFindBtn(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context, attributeSet);
    }

    public EdittextWithFindBtn(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16843119, 16843120});
        this.leftDrawable = obtainStyledAttributes.getDrawable(0);
        this.rightDrawable = obtainStyledAttributes.getDrawable(1);
        addTextChangedListener(new TextWatcher() { // from class: com.xckj.base.Utils.ui.customView.EdittextWithFindBtn.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                EdittextWithFindBtn edittextWithFindBtn = EdittextWithFindBtn.this;
                edittextWithFindBtn.setCompoundDrawablesWithIntrinsicBounds(edittextWithFindBtn.leftDrawable, (Drawable) null, EdittextWithFindBtn.this.rightDrawable, (Drawable) null);
            }
        });
        setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.xckj.base.Utils.ui.customView.EdittextWithFindBtn.2
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                if (z) {
                    EdittextWithFindBtn edittextWithFindBtn = EdittextWithFindBtn.this;
                    edittextWithFindBtn.setSelection(edittextWithFindBtn.length());
                }
                EdittextWithFindBtn edittextWithFindBtn2 = EdittextWithFindBtn.this;
                edittextWithFindBtn2.setCompoundDrawablesWithIntrinsicBounds(edittextWithFindBtn2.leftDrawable, (Drawable) null, EdittextWithFindBtn.this.rightDrawable, (Drawable) null);
            }
        });
        obtainStyledAttributes.recycle();
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = true;
        if (motionEvent.getAction() == 1) {
            if ((motionEvent.getX() <= ((float) (getWidth() - getTotalPaddingRight())) || motionEvent.getX() >= ((float) (getWidth() - getPaddingRight()))) ? false : false) {
                this.listener.findBean();
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setClickListener(IClickListener iClickListener) {
        this.listener = iClickListener;
    }
}