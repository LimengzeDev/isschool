package com.xckj.base.Utils.thirdparty.dateTimePicker;

public final class OnItemPickedRunnable implements Runnable {
    private OnItemPickListener onItemPickListener;
    private final WheelView wheelView;

    public OnItemPickedRunnable(WheelView wheelView, OnItemPickListener onItemPickListener) {
        this.wheelView = wheelView;
        this.onItemPickListener = onItemPickListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.onItemPickListener.onItemPicked(this.wheelView.getCurrentPosition(), this.wheelView.getCurrentItem());
    }
}