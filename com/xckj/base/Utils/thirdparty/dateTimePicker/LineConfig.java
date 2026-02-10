package com.xckj.base.Utils.thirdparty.dateTimePicker;

public class LineConfig {
    private static final int LINE_ALPHA = 220;
    private static final int LINE_COLOR = -8139290;
    private static final float LINE_THICK = 1.0f;
    private int alpha;
    private int color;
    private int height;
    private int itemHeight;
    private float ratio;
    private boolean shadowVisible;
    private float thick;
    private boolean visible;
    private int wheelSize;
    private int width;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public enum DividerType {
        FILL,
        WRAP
    }

    public LineConfig() {
        this.visible = true;
        this.shadowVisible = false;
        this.color = LINE_COLOR;
        this.alpha = 220;
        this.ratio = 0.16666667f;
        this.thick = 1.0f;
        this.width = 0;
        this.height = 0;
        this.itemHeight = 0;
        this.wheelSize = 0;
    }

    public LineConfig(float f) {
        this.visible = true;
        this.shadowVisible = false;
        this.color = LINE_COLOR;
        this.alpha = 220;
        this.thick = 1.0f;
        this.width = 0;
        this.height = 0;
        this.itemHeight = 0;
        this.wheelSize = 0;
        this.ratio = f;
    }

    public void setVisible(boolean z) {
        this.visible = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isVisible() {
        return this.visible;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setShadowVisible(boolean z) {
        this.shadowVisible = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isShadowVisible() {
        return this.shadowVisible;
    }

    public int getColor() {
        return this.color;
    }

    public void setColor(int i) {
        this.color = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getAlpha() {
        return this.alpha;
    }

    public void setAlpha(int i) {
        this.alpha = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float getThick() {
        return this.thick;
    }

    public void setThick(float f) {
        this.thick = f;
    }

    public int getWidth() {
        return this.width;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public int getHeight() {
        return this.height;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public int getItemHeight() {
        return this.itemHeight;
    }

    public void setItemHeight(int i) {
        this.itemHeight = i;
    }

    public int getWheelSize() {
        return this.wheelSize;
    }

    public void setWheelSize(int i) {
        this.wheelSize = i;
    }

    public String toString() {
        return "visible=" + this.visible + "color=" + this.color + ", alpha=" + this.alpha + ", thick=" + this.thick + ", width=" + this.width;
    }
}