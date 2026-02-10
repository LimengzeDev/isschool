package com.xckj.base.Utils.thirdparty.dateTimePicker;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.smtt.sdk.WebView;
import com.xckj.base.Utils.tool.IsStringUtil;
import java.util.Objects;

public abstract class ConfirmDialog<V extends View> extends BaseDialog<View> {
    protected int backgroundColor;
    private TextView cancelButton;
    protected CharSequence cancelText;
    protected int cancelTextColor;
    protected int cancelTextSize;
    protected boolean cancelVisible;
    protected boolean isActionButtonTop;
    protected int pressedTextColor;
    private TextView submitButton;
    protected CharSequence submitText;
    protected int submitTextColor;
    protected int submitTextSize;
    protected CharSequence titleText;
    protected int titleTextColor;
    protected int titleTextSize;
    private View titleView;
    protected int topBackgroundColor;
    protected int topHeight;
    protected int topLineColor;
    protected int topLineHeight;
    protected boolean topLineVisible;
    protected int topPadding;

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract V makeCenterView();

    protected void onCancel() {
    }

    protected void onSubmit() {
    }

    public void setActionButtonTop(boolean z) {
        this.isActionButtonTop = z;
    }

    public ConfirmDialog(Activity activity) {
        super(activity);
        this.topLineVisible = true;
        this.topLineColor = -2236963;
        this.topLineHeight = 1;
        this.topBackgroundColor = -1;
        this.topHeight = 40;
        this.topPadding = 15;
        this.cancelVisible = true;
        this.isActionButtonTop = true;
        this.cancelText = "";
        this.submitText = "";
        this.titleText = "";
        this.cancelTextColor = WebView.NIGHT_MODE_COLOR;
        this.submitTextColor = WebView.NIGHT_MODE_COLOR;
        this.titleTextColor = WebView.NIGHT_MODE_COLOR;
        this.pressedTextColor = WheelListView.TEXT_COLOR_FOCUS;
        this.cancelTextSize = 0;
        this.submitTextSize = 0;
        this.titleTextSize = 0;
        this.backgroundColor = -1;
        this.cancelText = activity.getString(17039360);
        this.submitText = activity.getString(17039370);
    }

    public void setTopLineColor(int i) {
        this.topLineColor = i;
    }

    public void setTopLineHeight(int i) {
        this.topLineHeight = i;
    }

    public void setTopBackgroundColor(int i) {
        this.topBackgroundColor = i;
    }

    public void setTopHeight(int i) {
        this.topHeight = i;
    }

    public void setTopPadding(int i) {
        this.topPadding = i;
    }

    public void setTopLineVisible(boolean z) {
        this.topLineVisible = z;
    }

    public void setCancelVisible(boolean z) {
        TextView textView = this.cancelButton;
        if (textView != null) {
            textView.setVisibility(z ? 0 : 8);
        } else {
            this.cancelVisible = z;
        }
    }

    public void setCancelText(CharSequence charSequence) {
        TextView textView = this.cancelButton;
        if (textView != null) {
            textView.setText(charSequence);
        } else {
            this.cancelText = charSequence;
        }
    }

    public void setCancelText(int i) {
        setCancelText(this.activity.getString(i));
    }

    public void setSubmitText(CharSequence charSequence) {
        TextView textView = this.submitButton;
        if (textView != null) {
            textView.setText(charSequence);
        } else {
            this.submitText = charSequence;
        }
    }

    public void setSubmitText(int i) {
        setSubmitText(this.activity.getString(i));
    }

    public void setTitleText(CharSequence charSequence) {
        View view = this.titleView;
        if (view != null && (view instanceof TextView)) {
            ((TextView) view).setText(charSequence);
        } else {
            this.titleText = charSequence;
        }
    }

    public void setTitleText(int i) {
        setTitleText(this.activity.getString(i));
    }

    public void setCancelTextColor(int i) {
        TextView textView = this.cancelButton;
        if (textView != null) {
            textView.setTextColor(i);
        } else {
            this.cancelTextColor = i;
        }
    }

    public void setSubmitTextColor(int i) {
        TextView textView = this.submitButton;
        if (textView != null) {
            textView.setTextColor(i);
        } else {
            this.submitTextColor = i;
        }
    }

    public void setTitleTextColor(int i) {
        View view = this.titleView;
        if (view != null && (view instanceof TextView)) {
            ((TextView) view).setTextColor(i);
        } else {
            this.titleTextColor = i;
        }
    }

    public void setPressedTextColor(int i) {
        this.pressedTextColor = i;
    }

    public void setCancelTextSize(int i) {
        this.cancelTextSize = i;
    }

    public void setSubmitTextSize(int i) {
        this.submitTextSize = i;
    }

    public void setTitleTextSize(int i) {
        this.titleTextSize = i;
    }

    public void setBackgroundColor(int i) {
        this.backgroundColor = i;
    }

    public void setTitleView(View view) {
        this.titleView = view;
    }

    public View getTitleView() {
        View view = this.titleView;
        Objects.requireNonNull(view, "please call show at first");
        return view;
    }

    public TextView getCancelButton() {
        TextView textView = this.cancelButton;
        Objects.requireNonNull(textView, "please call show at first");
        return textView;
    }

    public TextView getSubmitButton() {
        TextView textView = this.submitButton;
        Objects.requireNonNull(textView, "please call show at first");
        return textView;
    }

    @Override // com.xckj.base.Utils.thirdparty.dateTimePicker.BaseDialog
    protected final View makeContentView() {
        LinearLayout linearLayout = new LinearLayout(this.activity);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        linearLayout.setBackgroundColor(this.backgroundColor);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setPadding(0, 0, 0, 0);
        linearLayout.setClipToPadding(false);
        if (this.isActionButtonTop) {
            View makeHeaderView = makeHeaderView();
            if (makeHeaderView != null) {
                linearLayout.addView(makeHeaderView);
            }
            if (this.topLineVisible) {
                View view = new View(this.activity);
                view.setLayoutParams(new LinearLayout.LayoutParams(-1, dp2px(this.activity, this.topLineHeight)));
                view.setBackgroundColor(this.topLineColor);
                linearLayout.addView(view);
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
            layoutParams.setMargins(0, 15, 0, 15);
            linearLayout.addView(makeCenterView(), layoutParams);
        } else {
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 0, 1.0f);
            layoutParams2.setMargins(0, 15, 0, 15);
            linearLayout.addView(makeCenterView(), layoutParams2);
            if (this.topLineVisible) {
                View view2 = new View(this.activity);
                view2.setLayoutParams(new LinearLayout.LayoutParams(-1, dp2px(this.activity, this.topLineHeight)));
                view2.setBackgroundColor(this.topLineColor);
                linearLayout.addView(view2);
            }
            View makeFooterView = makeFooterView();
            if (makeFooterView != null) {
                linearLayout.addView(makeFooterView);
            }
        }
        return linearLayout;
    }

    protected View makeHeaderView() {
        RelativeLayout relativeLayout = new RelativeLayout(this.activity);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, dp2px(this.activity, this.topHeight)));
        relativeLayout.setBackgroundColor(this.topBackgroundColor);
        relativeLayout.setGravity(16);
        TextView textView = new TextView(this.activity);
        this.cancelButton = textView;
        textView.setVisibility(this.cancelVisible ? 0 : 8);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams.addRule(9, -1);
        layoutParams.addRule(15, -1);
        this.cancelButton.setLayoutParams(layoutParams);
        this.cancelButton.setBackgroundColor(0);
        this.cancelButton.setGravity(17);
        int dp2px = dp2px(this.activity, this.topPadding);
        this.cancelButton.setPadding(dp2px, 0, dp2px, 0);
        if (!IsStringUtil.isEmpty(this.cancelText)) {
            this.cancelButton.setText(this.cancelText);
        }
        this.cancelButton.setTextColor(toColorStateList(this.cancelTextColor, this.pressedTextColor));
        int i = this.cancelTextSize;
        if (i != 0) {
            this.cancelButton.setTextSize(i);
        }
        this.cancelButton.setOnClickListener(new View.OnClickListener() { // from class: com.xckj.base.Utils.thirdparty.dateTimePicker.ConfirmDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ConfirmDialog.this.dismiss();
                ConfirmDialog.this.onCancel();
            }
        });
        relativeLayout.addView(this.cancelButton);
        if (this.titleView == null) {
            TextView textView2 = new TextView(this.activity);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            int dp2px2 = dp2px(this.activity, this.topPadding);
            layoutParams2.leftMargin = dp2px2;
            layoutParams2.rightMargin = dp2px2;
            layoutParams2.addRule(14, -1);
            layoutParams2.addRule(15, -1);
            textView2.setLayoutParams(layoutParams2);
            textView2.setGravity(17);
            if (!IsStringUtil.isEmpty(this.titleText)) {
                textView2.setText(this.titleText);
            }
            textView2.setTextColor(this.titleTextColor);
            int i2 = this.titleTextSize;
            if (i2 != 0) {
                textView2.setTextSize(i2);
            }
            this.titleView = textView2;
        }
        relativeLayout.addView(this.titleView);
        this.submitButton = new TextView(this.activity);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams3.addRule(11, -1);
        layoutParams3.addRule(15, -1);
        this.submitButton.setLayoutParams(layoutParams3);
        this.submitButton.setBackgroundColor(0);
        this.submitButton.setGravity(17);
        this.submitButton.setPadding(dp2px, 0, dp2px, 0);
        if (!IsStringUtil.isEmpty(this.submitText)) {
            this.submitButton.setText(this.submitText);
        }
        this.submitButton.setTextColor(toColorStateList(this.submitTextColor, this.pressedTextColor));
        int i3 = this.submitTextSize;
        if (i3 != 0) {
            this.submitButton.setTextSize(i3);
        }
        this.submitButton.setOnClickListener(new View.OnClickListener() { // from class: com.xckj.base.Utils.thirdparty.dateTimePicker.ConfirmDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ConfirmDialog.this.dismiss();
                ConfirmDialog.this.onSubmit();
            }
        });
        relativeLayout.addView(this.submitButton);
        return relativeLayout;
    }

    protected View makeFooterView() {
        RelativeLayout relativeLayout = new RelativeLayout(this.activity);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, dp2px(this.activity, this.topHeight)));
        relativeLayout.setBackgroundColor(this.topBackgroundColor);
        relativeLayout.setGravity(16);
        TextView textView = new TextView(this.activity);
        this.cancelButton = textView;
        textView.setVisibility(this.cancelVisible ? 0 : 8);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams.addRule(9, -1);
        layoutParams.addRule(15, -1);
        this.cancelButton.setLayoutParams(layoutParams);
        this.cancelButton.setBackgroundColor(0);
        this.cancelButton.setGravity(17);
        int dp2px = dp2px(this.activity, this.topPadding);
        this.cancelButton.setPadding(dp2px, 0, dp2px, 0);
        if (!IsStringUtil.isEmpty(this.cancelText)) {
            this.cancelButton.setText(this.cancelText);
        }
        this.cancelButton.setTextColor(toColorStateList(this.cancelTextColor, this.pressedTextColor));
        int i = this.cancelTextSize;
        if (i != 0) {
            this.cancelButton.setTextSize(i);
        }
        this.cancelButton.setOnClickListener(new View.OnClickListener() { // from class: com.xckj.base.Utils.thirdparty.dateTimePicker.ConfirmDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ConfirmDialog.this.dismiss();
                ConfirmDialog.this.onCancel();
            }
        });
        relativeLayout.addView(this.cancelButton);
        if (this.titleView == null) {
            TextView textView2 = new TextView(this.activity);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            int dp2px2 = dp2px(this.activity, this.topPadding);
            layoutParams2.leftMargin = dp2px2;
            layoutParams2.rightMargin = dp2px2;
            layoutParams2.addRule(14, -1);
            layoutParams2.addRule(15, -1);
            textView2.setLayoutParams(layoutParams2);
            textView2.setGravity(17);
            if (!IsStringUtil.isEmpty(this.titleText)) {
                textView2.setText(this.titleText);
            }
            textView2.setTextColor(this.titleTextColor);
            int i2 = this.titleTextSize;
            if (i2 != 0) {
                textView2.setTextSize(i2);
            }
            this.titleView = textView2;
        }
        relativeLayout.addView(this.titleView);
        this.submitButton = new TextView(this.activity);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams3.addRule(11, -1);
        layoutParams3.addRule(15, -1);
        this.submitButton.setLayoutParams(layoutParams3);
        this.submitButton.setBackgroundColor(0);
        this.submitButton.setGravity(17);
        this.submitButton.setPadding(dp2px, 0, dp2px, 0);
        if (!IsStringUtil.isEmpty(this.submitText)) {
            this.submitButton.setText(this.submitText);
        }
        this.submitButton.setTextColor(toColorStateList(this.submitTextColor, this.pressedTextColor));
        int i3 = this.submitTextSize;
        if (i3 != 0) {
            this.submitButton.setTextSize(i3);
        }
        this.submitButton.setOnClickListener(new View.OnClickListener() { // from class: com.xckj.base.Utils.thirdparty.dateTimePicker.ConfirmDialog.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ConfirmDialog.this.dismiss();
                ConfirmDialog.this.onSubmit();
            }
        });
        relativeLayout.addView(this.submitButton);
        return relativeLayout;
    }

    private int dp2px(Context context, int i) {
        return (int) TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    public static ColorStateList toColorStateList(int i, int i2) {
        return toColorStateList(i, i2, i2, i);
    }

    public static ColorStateList toColorStateList(int i, int i2, int i3, int i4) {
        return new ColorStateList(new int[][]{new int[]{16842919, 16842910}, new int[]{16842910, 16842908}, new int[]{16842910}, new int[]{16842908}, new int[]{16842909}, new int[0]}, new int[]{i2, i3, i, i3, i4, i});
    }
}