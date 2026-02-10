package com.xckj.base.Utils.camera;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.core.view.MotionEventCompat;
import java.util.concurrent.TimeUnit;
import rx.Observable;
import rx.Subscriber;
import rx.Subscription;

public class CameraView extends View {
    private static final int ANIM_MILS = 600;
    private static final int ANIM_UPDATE = 30;
    private int focusSize;
    private int lineSize;
    private OnViewTouchListener listener;
    private float oldDist;
    private Paint paint;
    public int paintColor;
    public float paintWidth;
    private RectF rectF;
    private float scale;
    private Subscription subscription;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface OnViewTouchListener {
        void handleFocus(float f, float f2);

        void handleZoom(boolean z);
    }

    public CameraView(Context context) {
        super(context);
        this.paintColor = -16711936;
        this.rectF = new RectF();
        this.focusSize = 120;
        this.lineSize = 120 / 4;
        this.oldDist = 1.0f;
        this.paintWidth = 6.0f;
        init();
    }

    public CameraView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.paintColor = -16711936;
        this.rectF = new RectF();
        this.focusSize = 120;
        this.lineSize = 120 / 4;
        this.oldDist = 1.0f;
        this.paintWidth = 6.0f;
        init();
    }

    public CameraView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.paintColor = -16711936;
        this.rectF = new RectF();
        this.focusSize = 120;
        this.lineSize = 120 / 4;
        this.oldDist = 1.0f;
        this.paintWidth = 6.0f;
        init();
    }

    private void init() {
        Paint paint = new Paint();
        this.paint = paint;
        paint.setColor(this.paintColor);
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setStrokeWidth(this.paintWidth);
        new Paint().setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        OnViewTouchListener onViewTouchListener;
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        if (motionEvent.getPointerCount() == 1 && actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            setFoucsPoint(x, y);
            OnViewTouchListener onViewTouchListener2 = this.listener;
            if (onViewTouchListener2 != null) {
                onViewTouchListener2.handleFocus(x, y);
            }
        } else if (motionEvent.getPointerCount() >= 2) {
            int action = motionEvent.getAction() & 255;
            if (action == 2) {
                float fingerSpacing = getFingerSpacing(motionEvent);
                float f = this.oldDist;
                if (fingerSpacing > f) {
                    OnViewTouchListener onViewTouchListener3 = this.listener;
                    if (onViewTouchListener3 != null) {
                        onViewTouchListener3.handleZoom(true);
                    }
                } else if (fingerSpacing < f && (onViewTouchListener = this.listener) != null) {
                    onViewTouchListener.handleZoom(false);
                }
                this.oldDist = fingerSpacing;
            } else if (action == 5) {
                this.oldDist = getFingerSpacing(motionEvent);
            }
        }
        return true;
    }

    private float getFingerSpacing(MotionEvent motionEvent) {
        float x = motionEvent.getX(0) - motionEvent.getX(1);
        float y = motionEvent.getY(0) - motionEvent.getY(1);
        return (float) Math.sqrt((x * x) + (y * y));
    }

    public void setFoucsPoint(PointF pointF) {
        PointF transPointF = transPointF(pointF, this);
        setFoucsPoint(transPointF.x, transPointF.y);
    }

    private void setFoucsPoint(float f, float f2) {
        Subscription subscription = this.subscription;
        if (subscription != null) {
            subscription.unsubscribe();
        }
        RectF rectF = this.rectF;
        int i = this.focusSize;
        rectF.set(f - i, f2 - i, f + i, f2 + i);
        this.subscription = Observable.interval(30L, TimeUnit.MILLISECONDS).take(20).subscribe((Subscriber<? super Long>) new Subscriber<Long>() { // from class: com.xckj.base.Utils.camera.CameraView.1
            @Override // rx.Observer
            public void onCompleted() {
                CameraView.this.scale = 0.0f;
                CameraView.this.postInvalidate();
            }

            @Override // rx.Observer
            public void onError(Throwable th) {
                CameraView.this.scale = 0.0f;
                CameraView.this.postInvalidate();
            }

            @Override // rx.Observer
            public void onNext(Long l) {
                CameraView.this.scale = 1.0f - ((l == null ? 0.0f : (float) l.longValue()) / 20.0f);
                if (CameraView.this.scale <= 0.5f) {
                    CameraView.this.scale = 0.5f;
                }
                CameraView.this.postInvalidate();
            }
        });
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.scale != 0.0f) {
            float centerX = this.rectF.centerX();
            float centerY = this.rectF.centerY();
            float f = this.scale;
            canvas.scale(f, f, centerX, centerY);
            canvas.drawRect(this.rectF, this.paint);
            canvas.drawLine(this.rectF.left, centerY, this.rectF.left + this.lineSize, centerY, this.paint);
            canvas.drawLine(this.rectF.right, centerY, this.rectF.right - this.lineSize, centerY, this.paint);
            canvas.drawLine(centerX, this.rectF.top, centerX, this.rectF.top + this.lineSize, this.paint);
            canvas.drawLine(centerX, this.rectF.bottom, centerX, this.rectF.bottom - this.lineSize, this.paint);
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Subscription subscription = this.subscription;
        if (subscription != null) {
            subscription.unsubscribe();
        }
    }

    private PointF transPointF(PointF pointF, View view) {
        pointF.x -= view.getX();
        pointF.y -= view.getY();
        ViewParent parent = view.getParent();
        return parent instanceof View ? transPointF(pointF, (View) parent) : pointF;
    }

    public void setOnViewTouchListener(OnViewTouchListener onViewTouchListener) {
        this.listener = onViewTouchListener;
    }

    public void removeOnZoomListener() {
        this.listener = null;
    }
}