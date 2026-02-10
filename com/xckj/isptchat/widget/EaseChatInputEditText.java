package com.xckj.isptchat.widget;

import android.content.ClipboardManager;
import android.content.Context;
import android.text.Spannable;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.EditText;
import com.xckj.isptchat.utils.EaseSmileUtils;

public class EaseChatInputEditText extends EditText {
    public EaseChatInputEditText(Context context) {
        super(context);
    }

    public EaseChatInputEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public EaseChatInputEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public EaseChatInputEditText(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            int selectionStart = getSelectionStart();
            String charSequence = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).getText().toString();
            super.onTextContextMenuItem(16908322);
            if (selectionStart != 0) {
                setText(EaseSmileUtils.getSmiledText(getContext(), getText()));
                setSelection(selectionStart + 1 + charSequence.length());
            } else {
                Spannable smiledText = EaseSmileUtils.getSmiledText(getContext(), getText());
                setText(smiledText);
                Log.e("cjqlog", "span:" + ((Object) smiledText) + " text:" + charSequence);
                setSelection(charSequence.length());
            }
            return true;
        }
        return super.onTextContextMenuItem(i);
    }
}