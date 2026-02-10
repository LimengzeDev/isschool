package com.example.is.utils.ui;

import android.app.Activity;
import android.content.Context;
import android.inputmethodservice.Keyboard;
import android.inputmethodservice.KeyboardView;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import com.example.is.R;
import java.util.List;

public class KeyboardUtil {
    public static KeyboardView keyboardView;
    private EditText ed;
    private Keyboard k1;
    private Keyboard k2;
    private boolean isnun = false;
    private boolean isupper = false;
    private KeyboardView.OnKeyboardActionListener listener = new KeyboardView.OnKeyboardActionListener() { // from class: com.example.is.utils.ui.KeyboardUtil.1
        @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
        public void onPress(int i) {
        }

        @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
        public void onRelease(int i) {
        }

        @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
        public void onText(CharSequence charSequence) {
        }

        @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
        public void swipeDown() {
        }

        @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
        public void swipeLeft() {
        }

        @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
        public void swipeRight() {
        }

        @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
        public void swipeUp() {
        }

        @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
        public void onKey(int i, int[] iArr) {
            Editable text = KeyboardUtil.this.ed.getText();
            int selectionStart = KeyboardUtil.this.ed.getSelectionStart();
            if (i == -3) {
                KeyboardUtil.hideKeyboard();
            } else if (i == -5) {
                if (text == null || text.length() <= 0 || selectionStart <= 0) {
                    return;
                }
                text.delete(selectionStart - 1, selectionStart);
            } else if (i == -1) {
                KeyboardUtil.this.changeKey();
                KeyboardUtil.keyboardView.setKeyboard(KeyboardUtil.this.k1);
            } else if (i == -2) {
                if (KeyboardUtil.this.isnun) {
                    KeyboardUtil.this.isnun = false;
                    KeyboardUtil.keyboardView.setKeyboard(KeyboardUtil.this.k1);
                    return;
                }
                KeyboardUtil.this.isnun = true;
                KeyboardUtil.keyboardView.setKeyboard(KeyboardUtil.this.k2);
            } else if (i == 57419) {
                if (selectionStart > 0) {
                    KeyboardUtil.this.ed.setSelection(selectionStart - 1);
                }
            } else if (i == 57421) {
                if (selectionStart < KeyboardUtil.this.ed.length()) {
                    KeyboardUtil.this.ed.setSelection(selectionStart + 1);
                }
            } else {
                text.insert(selectionStart, Character.toString((char) i));
            }
        }
    };

    public KeyboardUtil(Activity activity, Context context, EditText editText) {
        this.ed = editText;
        this.k1 = new Keyboard(context, R.xml.qwerty);
        this.k2 = new Keyboard(context, R.xml.symbols);
        KeyboardView keyboardView2 = (KeyboardView) activity.findViewById(R.id.keyboard_view);
        keyboardView = keyboardView2;
        keyboardView2.setKeyboard(this.k1);
        keyboardView.setEnabled(true);
        keyboardView.setPreviewEnabled(false);
        keyboardView.setOnKeyboardActionListener(this.listener);
    }

    public KeyboardUtil(View view, Context context, EditText editText) {
        this.ed = editText;
        this.k1 = new Keyboard(context, R.xml.qwertyview);
        this.k2 = new Keyboard(context, R.xml.symbolsview);
        KeyboardView keyboardView2 = (KeyboardView) view.findViewById(R.id.keyboard_view);
        keyboardView = keyboardView2;
        keyboardView2.setKeyboard(this.k1);
        keyboardView.setEnabled(true);
        keyboardView.setPreviewEnabled(true);
        keyboardView.setOnKeyboardActionListener(this.listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeKey() {
        List<Keyboard.Key> keys = this.k1.getKeys();
        if (this.isupper) {
            this.isupper = false;
            for (Keyboard.Key key : keys) {
                if (key.label != null && isword(key.label.toString())) {
                    key.label = key.label.toString().toLowerCase();
                    key.codes[0] = key.codes[0] + 32;
                }
            }
            return;
        }
        this.isupper = true;
        for (Keyboard.Key key2 : keys) {
            if (key2.label != null && isword(key2.label.toString())) {
                key2.label = key2.label.toString().toUpperCase();
                key2.codes[0] = key2.codes[0] - 32;
            }
        }
    }

    public static void showKeyboard() {
        KeyboardView keyboardView2 = keyboardView;
        if (keyboardView2 == null) {
            return;
        }
        int visibility = keyboardView2.getVisibility();
        if (visibility == 8 || visibility == 4) {
            keyboardView.setVisibility(0);
        }
    }

    public static void hideKeyboard() {
        KeyboardView keyboardView2 = keyboardView;
        if (keyboardView2 != null && keyboardView2.getVisibility() == 0) {
            keyboardView.setVisibility(8);
        }
    }

    private boolean isword(String str) {
        return "abcdefghijklmnopqrstuvwxyz".contains(str.toLowerCase());
    }
}