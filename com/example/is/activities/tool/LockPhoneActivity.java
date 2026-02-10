package com.example.is.activities.tool;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.example.is.R;
import com.xckj.base.base.BaseActivitySimple;

public class LockPhoneActivity extends BaseActivitySimple {
    private String lockOn;
    private PopupWindow lockPopup;

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.activity_lock_phone);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = -1;
        getWindow().setAttributes(attributes);
        initData(getIntent());
    }

    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        initData(intent);
        if ("true".equals(this.lockOn)) {
            PopupWindow popupWindow = this.lockPopup;
            if (popupWindow == null || !popupWindow.isShowing()) {
                showLockPopupWindow();
                return;
            }
            return;
        }
        PopupWindow popupWindow2 = this.lockPopup;
        if (popupWindow2 == null || !popupWindow2.isShowing()) {
            return;
        }
        this.lockPopup.dismiss();
    }

    public void onWindowFocusChanged(boolean z) {
        if (z) {
            if ("true".equals(this.lockOn)) {
                PopupWindow popupWindow = this.lockPopup;
                if (popupWindow == null || !popupWindow.isShowing()) {
                    showLockPopupWindow();
                }
            } else {
                PopupWindow popupWindow2 = this.lockPopup;
                if (popupWindow2 != null && popupWindow2.isShowing()) {
                    this.lockPopup.dismiss();
                }
            }
        }
        super.onWindowFocusChanged(z);
    }

    private void initData(Intent intent) {
        if (intent != null) {
            this.lockOn = intent.getStringExtra("switch");
        }
    }

    protected void onDestroy() {
        super.onDestroy();
        PopupWindow popupWindow = this.lockPopup;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.lockPopup.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showLockPopupWindow() {
        PopupWindow popupWindow = this.lockPopup;
        if (popupWindow == null || !popupWindow.isShowing()) {
            View inflate = ((LayoutInflater) getSystemService("layout_inflater")).inflate(R.layout.lock_layout, (ViewGroup) null);
            PopupWindow popupWindow2 = new PopupWindow((Context) this);
            this.lockPopup = popupWindow2;
            popupWindow2.setHeight(-1);
            this.lockPopup.setWidth(-1);
            this.lockPopup.setBackgroundDrawable(new BitmapDrawable());
            this.lockPopup.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.example.is.activities.tool.LockPhoneActivity.1
                @Override // android.widget.PopupWindow.OnDismissListener
                public void onDismiss() {
                    LockPhoneActivity.this.finish();
                }
            });
            this.lockPopup.setContentView(inflate);
            this.lockPopup.showAtLocation(findViewById(R.id.layout_comment), 81, 0, 0);
        }
    }
}