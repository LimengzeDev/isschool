package com.xckj.base.Utils.thirdparty.dateTimePicker;

import android.app.Activity;
import android.view.View;

public abstract class WheelPicker extends ConfirmDialog<View> {
    protected boolean canLinkage;
    protected boolean canLoop;
    private View contentView;
    protected LineConfig lineConfig;
    protected int offset;
    protected int textColorFocus;
    protected int textColorNormal;
    protected int textSize;
    protected boolean weightEnable;
    protected boolean wheelModeEnable;

    public WheelPicker(Activity activity) {
        super(activity);
        this.textSize = 16;
        this.textColorNormal = WheelListView.TEXT_COLOR_NORMAL;
        this.textColorFocus = WheelListView.TEXT_COLOR_FOCUS;
        this.offset = 2;
        this.canLoop = true;
        this.wheelModeEnable = false;
        this.weightEnable = false;
        this.canLinkage = false;
    }

    public void setTextSize(int i) {
        this.textSize = i;
    }

    public void setUnSelectedTextColor(int i) {
        this.textColorNormal = i;
    }

    public void setSelectedTextColor(int i) {
        this.textColorFocus = i;
    }

    public void setLineVisible(boolean z) {
        if (this.lineConfig == null) {
            this.lineConfig = new LineConfig();
        }
        this.lineConfig.setVisible(z);
    }

    public void setCanLinkage(boolean z) {
        this.canLinkage = z;
    }

    public void setLineColor(int i) {
        if (this.lineConfig == null) {
            this.lineConfig = new LineConfig();
        }
        this.lineConfig.setVisible(true);
        this.lineConfig.setColor(i);
    }

    public void setLineConfig(LineConfig lineConfig) {
        if (lineConfig == null) {
            LineConfig lineConfig2 = new LineConfig();
            this.lineConfig = lineConfig2;
            lineConfig2.setVisible(false);
            this.lineConfig.setShadowVisible(false);
            return;
        }
        this.lineConfig = lineConfig;
    }

    public void setOffset(int i) {
        this.offset = i;
    }

    public void setCanLoop(boolean z) {
        this.canLoop = z;
    }

    public void setWheelModeEnable(boolean z) {
        this.wheelModeEnable = z;
    }

    public void setWeightEnable(boolean z) {
        this.weightEnable = z;
    }

    @Override // com.xckj.base.Utils.thirdparty.dateTimePicker.BaseDialog
    public View getContentView() {
        if (this.contentView == null) {
            this.contentView = makeCenterView();
        }
        return this.contentView;
    }
}