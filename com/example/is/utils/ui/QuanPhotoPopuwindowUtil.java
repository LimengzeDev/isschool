package com.example.is.utils.ui;

import android.app.Activity;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.PopupWindow;
import com.example.is.R;

public class QuanPhotoPopuwindowUtil extends PopupWindow {
    private Button btn_take_photo;

    public QuanPhotoPopuwindowUtil(Activity activity, View.OnClickListener onClickListener) {
        super(activity);
        View inflate = ((LayoutInflater) activity.getSystemService("layout_inflater")).inflate(R.layout.getphoto, (ViewGroup) null);
        this.btn_take_photo = (Button) inflate.findViewById(R.id.btn_take_photo);
        ((Button) inflate.findViewById(R.id.btn_pick_photo)).setOnClickListener(onClickListener);
        this.btn_take_photo.setOnClickListener(onClickListener);
        ((Button) inflate.findViewById(2131361909)).setOnClickListener(onClickListener);
        setContentView(inflate);
        setWidth(-1);
        setHeight(-2);
        setFocusable(true);
        setBackgroundDrawable(new BitmapDrawable());
        setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.example.is.utils.ui.QuanPhotoPopuwindowUtil.1
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
            }
        });
    }

    public void setTakePhotoText(String str) {
        this.btn_take_photo.setText(str);
    }
}