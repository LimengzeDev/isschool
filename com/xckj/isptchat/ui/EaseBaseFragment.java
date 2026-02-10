package com.xckj.isptchat.ui;

import android.os.Bundle;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.xckj.base.Utils.ui.StatusBarUtil;
import com.xckj.isptchat.R;

public abstract class EaseBaseFragment extends Fragment {
    protected RelativeLayout backLayout;
    protected ImageView backView;
    protected InputMethodManager inputMethodManager;
    protected RelativeLayout operationLayout;
    protected ImageView operationView;
    protected RelativeLayout titleLayout;
    protected TextView titleView;

    protected abstract void initView();

    protected abstract void setUpView();

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.inputMethodManager = (InputMethodManager) getActivity().getSystemService("input_method");
        this.titleLayout = (RelativeLayout) getView().findViewById(R.id.root);
        this.titleView = (TextView) getView().findViewById(R.id.title);
        this.backView = (ImageView) getView().findViewById(R.id.left_image);
        this.backLayout = (RelativeLayout) getView().findViewById(R.id.left_layout);
        this.operationView = (ImageView) getView().findViewById(R.id.right_image);
        this.operationLayout = (RelativeLayout) getView().findViewById(R.id.right_layout);
        initView();
        setUpView();
        if (getActivity() == null || this.titleLayout == null) {
            return;
        }
        StatusBarUtil.initSystemBar(getActivity(), this.titleLayout);
    }

    public void showTitleBar() {
        RelativeLayout relativeLayout = this.titleLayout;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
    }

    public void hideTitleBar() {
        RelativeLayout relativeLayout = this.titleLayout;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
    }

    public void setTitleDrawable(int i) {
        if (getActivity() == null || this.titleLayout == null) {
            return;
        }
        this.titleLayout.setBackground(getActivity().getDrawable(i));
    }

    protected void hideSoftKeyboard() {
        if (getActivity().getWindow().getAttributes().softInputMode == 2 || getActivity().getCurrentFocus() == null) {
            return;
        }
        this.inputMethodManager.hideSoftInputFromWindow(getActivity().getCurrentFocus().getWindowToken(), 2);
    }
}