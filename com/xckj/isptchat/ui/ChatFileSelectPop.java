package com.xckj.isptchat.ui;

import android.app.Activity;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.PopupWindow;
import com.xckj.isptchat.R;

public class ChatFileSelectPop extends PopupWindow {
    public ChatFileSelectPop(Activity activity, View.OnClickListener onClickListener, PopupWindow.OnDismissListener onDismissListener, boolean z) {
        super(activity);
        View inflate = ((LayoutInflater) activity.getSystemService("layout_inflater")).inflate(R.layout.select_file_pop, (ViewGroup) null);
        Button button = (Button) inflate.findViewById(R.id.btn_local_file);
        Button button2 = (Button) inflate.findViewById(R.id.btn_favorite);
        Button button3 = (Button) inflate.findViewById(R.id.btn_cancel);
        if (z) {
            button2.setVisibility(0);
        } else {
            button2.setVisibility(8);
        }
        button.setOnClickListener(onClickListener);
        button2.setOnClickListener(onClickListener);
        button3.setOnClickListener(onClickListener);
        setContentView(inflate);
        setWidth(-1);
        setHeight(-2);
        setFocusable(true);
        setBackgroundDrawable(new BitmapDrawable());
        if (onDismissListener != null) {
            setOnDismissListener(onDismissListener);
        }
    }
}