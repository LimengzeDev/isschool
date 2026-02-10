package com.monitor.ui.customView;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;

public class ScaleSurfaceView extends SurfaceView implements View.OnTouchListener {
    protected static final float FLING_MIN_DISTANCE = 50.0f;
    public static final float SCALE_MAX = 8.0f;
    private static final float SCALE_MIN = 1.0f;
    private double downX;
    private double downY;
    private boolean isCanTouch;
    private boolean isInScale;
    private boolean isInitScale;
    private SlideListener listener;
    private double moveDist;
    private double moveRawX;
    private double moveRawY;
    private double moveX;
    private double moveY;
    private boolean needClickUp;
    private double oldDist;
    private int point_num;
    private int slideOrientation;

    public void clearDraw() {
    }

    public ScaleSurfaceView(Context context) {
        this(context, null);
    }

    public ScaleSurfaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScaleSurfaceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isCanTouch = false;
        this.point_num = 0;
        this.oldDist = 0.0d;
        this.moveDist = 0.0d;
        this.moveX = 0.0d;
        this.moveY = 0.0d;
        this.downX = 0.0d;
        this.downY = 0.0d;
        this.moveRawX = 0.0d;
        this.moveRawY = 0.0d;
        this.slideOrientation = -1;
        this.isInitScale = true;
        this.needClickUp = true;
        this.isInScale = false;
        setOnTouchListener(this);
    }

    public void setIsCanTouch(boolean z) {
        this.isCanTouch = z;
    }

    public void setSlideListener(SlideListener slideListener) {
        this.listener = slideListener;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        float x;
        float abs;
        float y;
        float abs2;
        int i;
        if (this.isCanTouch) {
            int action = motionEvent.getAction() & 255;
            if (action == 0) {
                this.point_num = 1;
                this.downX = motionEvent.getX();
                this.downY = motionEvent.getY();
                this.needClickUp = true;
                this.slideOrientation = -1;
            } else if (action == 1) {
                this.point_num = 0;
                this.downX = 0.0d;
                this.downY = 0.0d;
                this.isInScale = false;
                SlideListener slideListener = this.listener;
                if (slideListener != null) {
                    if (this.isInitScale) {
                        slideListener.move(this.slideOrientation, true);
                    }
                    if (this.needClickUp) {
                        this.listener.clickUp();
                    }
                }
            } else if (action == 2) {
                double d = this.downX;
                int x2 = ((int) motionEvent.getX()) - ((int) d);
                int y2 = ((int) motionEvent.getY()) - ((int) this.downY);
                int i2 = this.point_num;
                if (i2 == 1) {
                    if (!this.isInScale) {
                        if (this.isInitScale) {
                            if ((x2 * x2) + (y2 * y2) > 2500.0f) {
                                if (Math.abs(x2) > Math.abs(y2)) {
                                    if (x2 < 0) {
                                        SlideListener slideListener2 = this.listener;
                                        if (slideListener2 != null) {
                                            this.slideOrientation = 3;
                                            slideListener2.move(3, false);
                                        }
                                    } else {
                                        SlideListener slideListener3 = this.listener;
                                        if (slideListener3 != null) {
                                            this.slideOrientation = 4;
                                            slideListener3.move(4, false);
                                        }
                                    }
                                } else if (y2 > 0) {
                                    SlideListener slideListener4 = this.listener;
                                    if (slideListener4 != null) {
                                        this.slideOrientation = 2;
                                        slideListener4.move(2, false);
                                    }
                                } else {
                                    SlideListener slideListener5 = this.listener;
                                    if (slideListener5 != null) {
                                        this.slideOrientation = 1;
                                        slideListener5.move(1, false);
                                    }
                                }
                                this.needClickUp = false;
                            }
                        } else if ((x2 * x2) + (y2 * y2) > 2500.0f) {
                            float y3 = (float) (this.downY - motionEvent.getY());
                            this.moveX = motionEvent.getX();
                            this.moveY = motionEvent.getY();
                            this.moveRawX = motionEvent.getRawX();
                            this.moveRawY = motionEvent.getRawY();
                            setSelfPivot((float) (d - motionEvent.getX()), y3);
                            this.needClickUp = false;
                        }
                    }
                } else if (i2 == 2) {
                    double spacing = spacing(motionEvent);
                    this.moveDist = spacing;
                    double d2 = this.oldDist;
                    float scaleX = getScaleX() + ((float) ((spacing - d2) / d2));
                    if (scaleX > 1.0f && scaleX < 8.0f) {
                        setScale(scaleX);
                    } else if (scaleX < 1.0f) {
                        setScale(1.0f);
                    }
                    this.needClickUp = false;
                }
            } else if (action == 5) {
                this.oldDist = spacing(motionEvent);
                float x3 = motionEvent.getX(0) - motionEvent.getX(1);
                float y4 = motionEvent.getY(0) - motionEvent.getY(1);
                if (motionEvent.getX(0) > motionEvent.getX(1)) {
                    x = motionEvent.getX(1);
                    abs = Math.abs(x3);
                } else {
                    x = motionEvent.getX(0);
                    abs = Math.abs(x3);
                }
                float f = x + (abs / 2.0f);
                if (motionEvent.getY(0) > motionEvent.getY(1)) {
                    y = motionEvent.getY(1);
                    abs2 = Math.abs(y4);
                } else {
                    y = motionEvent.getY(0);
                    abs2 = Math.abs(y4);
                }
                setPivot(f, y + (abs2 / 2.0f));
                this.point_num++;
                this.isInScale = true;
                SlideListener slideListener6 = this.listener;
                if (slideListener6 != null && (i = this.slideOrientation) != -1) {
                    slideListener6.move(i, true);
                }
            } else if (action == 6) {
                this.point_num--;
            }
            return true;
        }
        return true;
    }

    private void setSelfPivot(float f, float f2) {
        float pivotX = getPivotX() + f;
        float pivotY = getPivotY() + f2;
        Log.e("lawwingLog", "setPivotX:" + pivotX + "  setPivotY:" + pivotY + "  getWidth:" + getWidth() + "  getHeight:" + getHeight());
        int i = (pivotX > 0.0f ? 1 : (pivotX == 0.0f ? 0 : -1));
        if (i >= 0 || pivotY >= 0.0f) {
            if (pivotX > 0.0f && pivotY < 0.0f) {
                if (pivotX > getWidth()) {
                    pivotX = getWidth();
                }
                pivotY = 0.0f;
            } else if (i < 0 && pivotY > 0.0f) {
                if (pivotY > getHeight()) {
                    pivotY = getHeight();
                }
            } else {
                if (pivotX > getWidth()) {
                    pivotX = getWidth();
                }
                if (pivotY > getHeight()) {
                    pivotY = getHeight();
                }
            }
            setPivot(pivotX, pivotY);
        }
        pivotY = 0.0f;
        pivotX = 0.0f;
        setPivot(pivotX, pivotY);
    }

    private double spacing(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() == 2) {
            float x = motionEvent.getX(0) - motionEvent.getX(1);
            float y = motionEvent.getY(0) - motionEvent.getY(1);
            return Math.sqrt((x * x) + (y * y));
        }
        return 0.0d;
    }

    public void setPivot(float f, float f2) {
        setPivotX(f);
        setPivotY(f2);
    }

    public void setScale(float f) {
        setScaleX(f);
        setScaleY(f);
        this.isInitScale = f <= 1.0f;
    }

    public void setInitScale() {
        setScaleX(1.0f);
        setScaleY(1.0f);
        setPivot(getWidth() / 2, getHeight() / 2);
    }
}