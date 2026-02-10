package com.xckj.base.Utils.thirdparty.dateTimePicker;

import android.view.GestureDetector;
import android.view.MotionEvent;

public final class WheelViewGestureListener extends GestureDetector.SimpleOnGestureListener {
    final WheelView wheelView;

    public WheelViewGestureListener(WheelView wheelView) {
        this.wheelView = wheelView;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        this.wheelView.scrollBy(f2);
        return true;
    }
}