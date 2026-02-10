package com.xckj.isptchat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.isptchat.R;
import java.util.List;

public class PopUpwindowLayout extends LinearLayout {
    private OnClickCallback mCallback;
    Context mContext;
    private LayoutInflater mInflater;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface OnClickCallback {
        void onItemClick(LinearLayout linearLayout, int i, int i2);
    }

    public PopUpwindowLayout(Context context) {
        this(context, null);
    }

    public PopUpwindowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PopUpwindowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setOrientation(0);
        setBackgroundResource(R.drawable.bmap_bg);
    }

    public void initViews(Context context, List<String> list) {
        initViews(context, list, true);
    }

    public void initViews(Context context, List<String> list, boolean z) {
        this.mContext = context;
        setLayoutContent(context, list, z);
    }

    public void setClickListener(OnClickCallback onClickCallback) {
        this.mCallback = onClickCallback;
    }

    private void setLayoutContent(Context context, final List<String> list, boolean z) {
        removeAllViews();
        if (list == null || list.size() <= 0) {
            throw new RuntimeException("标题个数小于0");
        }
        if (z) {
            return;
        }
        for (final int i = 0; i < list.size(); i++) {
            TextView textView = new TextView(context);
            textView.setText(list.get(i));
            textView.setTextColor(getContext().getResources().getColor(R.color.white));
            textView.setTextSize(UIUtils.px2sp(context, getContext().getResources().getDimension(R.dimen.text_size_18)));
            textView.setGravity(17);
            textView.setPadding(20, 0, 20, 0);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1, 1.0f);
            layoutParams.gravity = 17;
            textView.setLayoutParams(layoutParams);
            addView(textView);
            if (i < list.size() - 1) {
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(1, 48);
                layoutParams2.gravity = 16;
                View view = new View(context);
                view.setLayoutParams(layoutParams2);
                view.setBackgroundResource(R.color.white);
                addView(view);
            }
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.xckj.isptchat.widget.PopUpwindowLayout.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (PopUpwindowLayout.this.mCallback != null) {
                        PopUpwindowLayout.this.mCallback.onItemClick(PopUpwindowLayout.this, list.size(), i);
                    }
                }
            });
        }
    }
}