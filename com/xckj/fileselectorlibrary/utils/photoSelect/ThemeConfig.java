package com.xckj.fileselectorlibrary.utils.photoSelect;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import com.tencent.smtt.sdk.TbsListener;
import com.xckj.fileselectorlibrary.R;

public class ThemeConfig {
    private Drawable bgEditTexture;
    private Drawable bgPreveiw;
    private int checkNornalColor;
    private int checkSelectedColor;
    private int cropControlColor;
    private int fabNornalColor;
    private int fabPressedColor;
    private int iconBack;
    private int iconCheck;
    private int iconClear;
    private int iconFab;
    private int iconFolderArrow;
    private int titleBarBgColor;
    private int titleBarIconColor;
    private int titleBarTextColor;
    public static ThemeConfig DEFAULT = new Builder().build();
    public static ThemeConfig DARK = new Builder().setTitleBarBgColor(Color.rgb(56, 66, 72)).setFabNornalColor(Color.rgb(56, 66, 72)).setFabPressedColor(Color.rgb(32, 37, 40)).setCheckSelectedColor(Color.rgb(56, 66, 72)).setCropControlColor(Color.rgb(56, 66, 72)).build();
    public static ThemeConfig CYAN = new Builder().setTitleBarBgColor(Color.rgb(1, 131, 147)).setFabNornalColor(Color.rgb(0, 172, 193)).setFabPressedColor(Color.rgb(1, 131, 147)).setCheckSelectedColor(Color.rgb(0, 172, 193)).setCropControlColor(Color.rgb(0, 172, 193)).build();
    public static ThemeConfig ORANGE = new Builder().setTitleBarBgColor(Color.rgb(255, 87, 34)).setFabNornalColor(Color.rgb(255, 87, 34)).setFabPressedColor(Color.rgb((int) TbsListener.ErrorCode.RENAME_SUCCESS, 74, 25)).setCheckSelectedColor(Color.rgb(255, 87, 34)).setCropControlColor(Color.rgb(255, 87, 34)).build();
    public static ThemeConfig GREEN = new Builder().setTitleBarBgColor(Color.rgb(76, 175, 80)).setFabNornalColor(Color.rgb(76, 175, 80)).setFabPressedColor(Color.rgb(56, 142, 60)).setCheckSelectedColor(Color.rgb(76, 175, 80)).setCropControlColor(Color.rgb(76, 175, 80)).build();
    public static ThemeConfig TEAL = new Builder().setTitleBarBgColor(Color.rgb(0, 150, 136)).setFabNornalColor(Color.rgb(0, 150, 136)).setFabPressedColor(Color.rgb(0, 121, 107)).setCheckSelectedColor(Color.rgb(0, 150, 136)).setCropControlColor(Color.rgb(0, 150, 136)).build();

    private ThemeConfig(Builder builder) {
        this.titleBarTextColor = builder.titleBarTextColor;
        this.titleBarBgColor = builder.titleBarBgColor;
        this.titleBarIconColor = builder.titleBarIconColor;
        this.checkNornalColor = builder.checkNornalColor;
        this.checkSelectedColor = builder.checkSelectedColor;
        this.fabNornalColor = builder.fabNornalColor;
        this.fabPressedColor = builder.fabPressedColor;
        this.cropControlColor = builder.cropControlColor;
        this.iconBack = builder.iconBack;
        this.iconClear = builder.iconClear;
        this.iconFolderArrow = builder.iconFolderArrow;
        this.iconCheck = builder.iconCheck;
        this.iconFab = builder.iconFab;
        this.bgEditTexture = builder.bgEditTexture;
        this.bgPreveiw = builder.bgPreveiw;
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class Builder {
        private Drawable bgEditTexture;
        private Drawable bgPreveiw;
        private int titleBarTextColor = -1;
        private int titleBarBgColor = Color.rgb(63, 81, 181);
        private int titleBarIconColor = -1;
        private int checkNornalColor = Color.rgb(210, 210, 215);
        private int checkSelectedColor = Color.rgb(63, 81, 181);
        private int fabNornalColor = Color.rgb(63, 81, 181);
        private int fabPressedColor = Color.rgb(48, 63, 159);
        private int cropControlColor = Color.rgb(63, 81, 181);
        private int iconBack = R.drawable.back_black;
        private int iconClear = R.drawable.ic_file_clear;
        private int iconFolderArrow = R.drawable.ic_file_triangle_arrow;
        private int iconCheck = R.drawable.ic_folder_check;
        private int iconFab = R.drawable.ic_folder_check;

        public Builder setTitleBarTextColor(int i) {
            this.titleBarTextColor = i;
            return this;
        }

        public Builder setTitleBarBgColor(int i) {
            this.titleBarBgColor = i;
            return this;
        }

        public Builder setTitleBarIconColor(int i) {
            this.titleBarIconColor = i;
            return this;
        }

        public Builder setCheckNornalColor(int i) {
            this.checkNornalColor = i;
            return this;
        }

        public Builder setCheckSelectedColor(int i) {
            this.checkSelectedColor = i;
            return this;
        }

        public Builder setCropControlColor(int i) {
            this.cropControlColor = i;
            return this;
        }

        public Builder setFabNornalColor(int i) {
            this.fabNornalColor = i;
            return this;
        }

        public Builder setFabPressedColor(int i) {
            this.fabPressedColor = i;
            return this;
        }

        public Builder setIconBack(int i) {
            this.iconBack = i;
            return this;
        }

        public Builder setIconClear(int i) {
            this.iconClear = i;
            return this;
        }

        public Builder setIconFolderArrow(int i) {
            this.iconFolderArrow = i;
            return this;
        }

        public Builder setIconCheck(int i) {
            this.iconCheck = i;
            return this;
        }

        public Builder setIconFab(int i) {
            this.iconFab = i;
            return this;
        }

        public Builder setEditPhotoBgTexture(Drawable drawable) {
            this.bgEditTexture = drawable;
            return this;
        }

        public Builder setPreviewBg(Drawable drawable) {
            this.bgPreveiw = drawable;
            return this;
        }

        public ThemeConfig build() {
            return new ThemeConfig(this);
        }
    }

    public int getTitleBarTextColor() {
        return this.titleBarTextColor;
    }

    public int getTitleBarBgColor() {
        return this.titleBarBgColor;
    }

    public int getCheckNornalColor() {
        return this.checkNornalColor;
    }

    public int getCheckSelectedColor() {
        return this.checkSelectedColor;
    }

    public int getTitleBarIconColor() {
        return this.titleBarIconColor;
    }

    public int getFabNornalColor() {
        return this.fabNornalColor;
    }

    public int getFabPressedColor() {
        return this.fabPressedColor;
    }

    public int getCropControlColor() {
        return this.cropControlColor;
    }

    public int getIconBack() {
        return this.iconBack;
    }

    public int getIconClear() {
        return this.iconClear;
    }

    public int getIconFolderArrow() {
        return this.iconFolderArrow;
    }

    public int getIconCheck() {
        return this.iconCheck;
    }

    public int getIconFab() {
        return this.iconFab;
    }

    public Drawable getPreviewBg() {
        return this.bgPreveiw;
    }

    public Drawable getEditPhotoBgTexture() {
        return this.bgEditTexture;
    }
}