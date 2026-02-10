package com.xckj.base.Utils.thirdparty.dateTimePicker;

import java.util.TimerTask;

public final class SmoothScrollTimerTask extends TimerTask {
    private int offset;
    private final WheelView wheelView;
    private int realTotalOffset = Integer.MAX_VALUE;
    private int realOffset = 0;

    public SmoothScrollTimerTask(WheelView wheelView, int i) {
        this.wheelView = wheelView;
        this.offset = i;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        if (this.realTotalOffset == Integer.MAX_VALUE) {
            this.realTotalOffset = this.offset;
        }
        int i = this.realTotalOffset;
        int i2 = (int) (i * 0.1f);
        this.realOffset = i2;
        if (i2 == 0) {
            if (i < 0) {
                this.realOffset = -1;
            } else {
                this.realOffset = 1;
            }
        }
        if (Math.abs(i) <= 1) {
            this.wheelView.cancelFuture();
            this.wheelView.handler.sendEmptyMessage(3000);
            return;
        }
        this.wheelView.totalScrollY += this.realOffset;
        if (!this.wheelView.isLoop) {
            float f = this.wheelView.itemHeight;
            float itemsCount = ((this.wheelView.getItemsCount() - 1) - this.wheelView.initPosition) * f;
            if (this.wheelView.totalScrollY <= (-this.wheelView.initPosition) * f || this.wheelView.totalScrollY >= itemsCount) {
                this.wheelView.totalScrollY -= this.realOffset;
                this.wheelView.cancelFuture();
                this.wheelView.handler.sendEmptyMessage(3000);
                return;
            }
        }
        this.wheelView.handler.sendEmptyMessage(1000);
        this.realTotalOffset -= this.realOffset;
    }
}