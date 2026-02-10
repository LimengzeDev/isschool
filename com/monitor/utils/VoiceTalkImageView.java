package com.monitor.utils;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.core.view.GestureDetectorCompat;
import androidx.core.view.MotionEventCompat;

public class VoiceTalkImageView extends ImageView {
    private boolean isLongClick;
    private OnProgressTouchListener listener;
    private GestureDetectorCompat mDetector;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface OnProgressTouchListener {
        void onClick(VoiceTalkImageView voiceTalkImageView);

        void onLongClick(VoiceTalkImageView voiceTalkImageView);

        void onLongClickUp(VoiceTalkImageView voiceTalkImageView);
    }

    public VoiceTalkImageView(Context context) {
        super(context);
        init(context);
    }

    public VoiceTalkImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public VoiceTalkImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
    }

    public VoiceTalkImageView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        init(context);
    }

    private void init(Context context) {
        GestureDetectorCompat gestureDetectorCompat = new GestureDetectorCompat(context, new GestureDetector.SimpleOnGestureListener() { // from class: com.monitor.utils.VoiceTalkImageView.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                VoiceTalkImageView.this.isLongClick = false;
                return super.onSingleTapConfirmed(motionEvent);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent motionEvent) {
                VoiceTalkImageView.this.isLongClick = true;
                VoiceTalkImageView.this.postInvalidate();
                if (VoiceTalkImageView.this.listener != null) {
                    VoiceTalkImageView.this.listener.onLongClick(VoiceTalkImageView.this);
                }
            }
        });
        this.mDetector = gestureDetectorCompat;
        gestureDetectorCompat.setIsLongpressEnabled(true);
    }

    public void setOnProgressTouchListener(OnProgressTouchListener onProgressTouchListener) {
        this.listener = onProgressTouchListener;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.mDetector.onTouchEvent(motionEvent);
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        if (actionMasked == 0) {
            this.isLongClick = false;
        } else if ((actionMasked == 1 || actionMasked == 3) && this.isLongClick) {
            this.isLongClick = false;
            postInvalidate();
            OnProgressTouchListener onProgressTouchListener = this.listener;
            if (onProgressTouchListener != null) {
                onProgressTouchListener.onLongClickUp(this);
            }
        }
        return true;
    }
}