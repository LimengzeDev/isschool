package com.example.is.bean.tab;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.xckj.base.Utils.ui.customView.IconFontTextView;

public class TabBarItemBean {
    private Fragment fragment;
    private String fragmentName;
    private IconFontTextView iconImage;
    private View layout;
    private TextView nameView;
    private int selectStringId;
    private String tabBarNmae;
    private TextView tipsNumView;
    private ImageView tipsView;
    private int unSelectStringId;

    public int getUnSelectStringId() {
        return this.unSelectStringId;
    }

    public void setUnSelectStringId(int i) {
        this.unSelectStringId = i;
    }

    public int getSelectStringId() {
        return this.selectStringId;
    }

    public void setSelectStringId(int i) {
        this.selectStringId = i;
    }

    public String getFragmentName() {
        return this.fragmentName;
    }

    public void setFragmentName(String str) {
        this.fragmentName = str;
    }

    public Fragment getFragment() {
        return this.fragment;
    }

    public void setFragment(Fragment fragment) {
        this.fragment = fragment;
    }

    public String getTabBarNmae() {
        return this.tabBarNmae;
    }

    public void setTabBarNmae(String str) {
        this.tabBarNmae = str;
    }

    public IconFontTextView getIconImage() {
        return this.iconImage;
    }

    public void setIconImage(IconFontTextView iconFontTextView) {
        this.iconImage = iconFontTextView;
    }

    public View getLayout() {
        return this.layout;
    }

    public void setLayout(View view) {
        this.layout = view;
    }

    public TextView getNameView() {
        return this.nameView;
    }

    public void setNameView(TextView textView) {
        this.nameView = textView;
    }

    public ImageView getTipsView() {
        return this.tipsView;
    }

    public void setTipsView(ImageView imageView) {
        this.tipsView = imageView;
    }

    public TextView getTipsNumView() {
        return this.tipsNumView;
    }

    public void setTipsNumView(TextView textView) {
        this.tipsNumView = textView;
    }
}