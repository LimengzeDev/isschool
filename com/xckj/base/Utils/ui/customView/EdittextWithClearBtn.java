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

public class EdittextWithClearBtn extends EditText {
    private Drawable leftDrawable;
    private Drawable rightDrawable;

    public EdittextWithClearBtn(Context context) {
        super(context);
    }

    public EdittextWithClearBtn(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context, attributeSet);
    }

    public EdittextWithClearBtn(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16843119, 16843120});
        this.leftDrawable = obtainStyledAttributes.getDrawable(0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.rightDrawable = drawable;
        hideDeleteDrawable(this.leftDrawable, drawable);
        addTextChangedListener(new TextWatcher() { // from class: com.xckj.base.Utils.ui.customView.EdittextWithClearBtn.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                EdittextWithClearBtn edittextWithClearBtn = EdittextWithClearBtn.this;
                edittextWithClearBtn.setDeleteDrawable(edittextWithClearBtn.leftDrawable, EdittextWithClearBtn.this.rightDrawable);
            }
        });
        setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.xckj.base.Utils.ui.customView.EdittextWithClearBtn.2
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                if (z) {
                    EdittextWithClearBtn edittextWithClearBtn = EdittextWithClearBtn.this;
                    edittextWithClearBtn.setDeleteDrawable(edittextWithClearBtn.leftDrawable, EdittextWithClearBtn.this.rightDrawable);
                    EdittextWithClearBtn edittextWithClearBtn2 = EdittextWithClearBtn.this;
                    edittextWithClearBtn2.setSelection(edittextWithClearBtn2.length());
                    return;
                }
                EdittextWithClearBtn edittextWithClearBtn3 = EdittextWithClearBtn.this;
                edittextWithClearBtn3.hideDeleteDrawable(edittextWithClearBtn3.leftDrawable, EdittextWithClearBtn.this.rightDrawable);
            }
        });
        obtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeleteDrawable(Drawable drawable, Drawable drawable2) {
        if (length() >= 1 && hasFocus()) {
            setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, drawable2, (Drawable) null);
        } else {
            setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideDeleteDrawable(Drawable drawable, Drawable drawable2) {
        setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z = true;
        if (motionEvent.getAction() == 1) {
            if ((motionEvent.getX() <= ((float) (getWidth() - getTotalPaddingRight())) || motionEvent.getX() >= ((float) (getWidth() - getPaddingRight()))) ? false : false) {
                try {
                    setText("");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}