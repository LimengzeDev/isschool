package com.xckj.base.Utils.ui.customView;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ListView;

public class NoScrollListViewUtil extends ListView {
    private int mPosition;

    public NoScrollListViewUtil(Context context) {
        super(context);
    }

    public NoScrollListViewUtil(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public NoScrollListViewUtil(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked() & 255;
        if (actionMasked == 0) {
            this.mPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            return super.dispatchTouchEvent(motionEvent);
        } else if (actionMasked == 2) {
            return true;
        } else {
            if (actionMasked == 1 || actionMasked == 3) {
                if (pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY()) == this.mPosition) {
                    super.dispatchTouchEvent(motionEvent);
                } else {
                    setPressed(false);
                    invalidate();
                    return true;
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
    }
}