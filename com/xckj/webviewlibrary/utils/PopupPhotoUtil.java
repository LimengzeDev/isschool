package com.xckj.webviewlibrary.utils;

import android.app.Activity;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.PopupWindow;
import com.xckj.webviewlibrary.R;

public class PopupPhotoUtil extends PopupWindow {
    public PopupPhotoUtil(Activity activity, View.OnClickListener onClickListener, PopupWindow.OnDismissListener onDismissListener, String[] strArr, boolean z, boolean z2) {
        super(activity);
        boolean z3;
        View inflate = ((LayoutInflater) activity.getSystemService("layout_inflater")).inflate(R.layout.getphoto, (ViewGroup) null);
        Button button = (Button) inflate.findViewById(R.id.btn_take_photo);
        Button button2 = (Button) inflate.findViewById(R.id.btn_pick_photo);
        Button button3 = (Button) inflate.findViewById(R.id.btn_pick_photo_more);
        Button button4 = (Button) inflate.findViewById(R.id.btn_pick_file);
        Button button5 = (Button) inflate.findViewById(R.id.btn_pick_file_more);
        Button button6 = (Button) inflate.findViewById(R.id.btn_cancel);
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z3 = true;
                break;
            } else if (strArr[i].equals("image/*")) {
                z3 = false;
                break;
            } else {
                i++;
            }
        }
        if (!z3) {
            button4.setVisibility(8);
        } else if (z2) {
            button5.setVisibility(0);
            button4.setVisibility(8);
        } else {
            button5.setVisibility(8);
            button4.setVisibility(0);
        }
        if (!z) {
            button2.setVisibility(8);
        } else if (z2) {
            button3.setVisibility(0);
            button2.setVisibility(8);
        } else {
            button3.setVisibility(8);
            button2.setVisibility(0);
        }
        button2.setOnClickListener(onClickListener);
        button3.setOnClickListener(onClickListener);
        button.setOnClickListener(onClickListener);
        button4.setOnClickListener(onClickListener);
        button5.setOnClickListener(onClickListener);
        button6.setOnClickListener(onClickListener);
        setContentView(inflate);
        setWidth(-1);
        setHeight(-2);
        setFocusable(true);
        setBackgroundDrawable(new BitmapDrawable());
        setOnDismissListener(onDismissListener);
    }
}