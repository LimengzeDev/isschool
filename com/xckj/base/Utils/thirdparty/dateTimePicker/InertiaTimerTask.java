package com.xckj.base.Utils.thirdparty.dateTimePicker;

import java.util.TimerTask;

public final class InertiaTimerTask extends TimerTask {
    float a = 2.14748365E9f;
    final float velocityY;
    final WheelView wheelView;

    public InertiaTimerTask(WheelView wheelView, float f) {
        this.wheelView = wheelView;
        this.velocityY = f;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        if (this.a == 2.14748365E9f) {
            if (Math.abs(this.velocityY) > 2000.0f) {
                if (this.velocityY > 0.0f) {
                    this.a = 2000.0f;
                } else {
                    this.a = -2000.0f;
                }
            } else {
                this.a = this.velocityY;
            }
        }
        if (Math.abs(this.a) >= 0.0f && Math.abs(this.a) <= 20.0f) {
            this.wheelView.cancelFuture();
            this.wheelView.handler.sendEmptyMessage(2000);
            return;
        }
        WheelView wheelView = this.wheelView;
        float f = (int) ((this.a * 10.0f) / 1000.0f);
        wheelView.totalScrollY -= f;
        if (!this.wheelView.isLoop) {
            float f2 = this.wheelView.itemHeight;
            float f3 = (-this.wheelView.initPosition) * f2;
            float itemsCount = ((this.wheelView.getItemsCount() - 1) - this.wheelView.initPosition) * f2;
            double d = f2 * 0.25d;
            if (this.wheelView.totalScrollY - d < f3) {
                f3 = this.wheelView.totalScrollY + f;
            } else if (this.wheelView.totalScrollY + d > itemsCount) {
                itemsCount = this.wheelView.totalScrollY + f;
            }
            if (this.wheelView.totalScrollY <= f3) {
                this.a = 40.0f;
                this.wheelView.totalScrollY = (int) f3;
            } else if (this.wheelView.totalScrollY >= itemsCount) {
                this.wheelView.totalScrollY = (int) itemsCount;
                this.a = -40.0f;
            }
        }
        float f4 = this.a;
        if (f4 < 0.0f) {
            this.a = f4 + 20.0f;
        } else {
            this.a = f4 - 20.0f;
        }
        this.wheelView.handler.sendEmptyMessage(1000);
    }
}