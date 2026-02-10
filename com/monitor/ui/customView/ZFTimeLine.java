package com.monitor.ui.customView;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.example.monitorlib.R;
import com.monitor.entity.PlayBackItemBean;
import com.xckj.base.Utils.ui.UIUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

public class ZFTimeLine extends View {
    private final int SCALE_TYPE_BIG;
    private final int SCALE_TYPE_SMALL;
    List<PlayBackItemBean> calstuff;
    private long currentInterval;
    private SimpleDateFormat formatterProject;
    private SimpleDateFormat formatterScale;
    private int intervalValue;
    private boolean isZoom;
    private OnTimeLineListener listener;
    private float moveStartX;
    private boolean onLock;
    private Paint paintBlue;
    private Paint paintGrey;
    private Paint paintTextGrey;
    private int point;
    private int scaleType;
    private float scaleValue;

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface OnTimeLineListener {
        void didMoveToDate(long j);

        void onDateChange(long j);

        void onStartTouch();
    }

    public void setListener(OnTimeLineListener onTimeLineListener) {
        this.listener = onTimeLineListener;
    }

    public ZFTimeLine(Context context) {
        super(context);
        this.SCALE_TYPE_BIG = 1;
        this.SCALE_TYPE_SMALL = 2;
        this.point = 0;
        this.moveStartX = 0.0f;
        this.scaleValue = 0.0f;
        this.isZoom = false;
        init();
    }

    public ZFTimeLine(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.SCALE_TYPE_BIG = 1;
        this.SCALE_TYPE_SMALL = 2;
        this.point = 0;
        this.moveStartX = 0.0f;
        this.scaleValue = 0.0f;
        this.isZoom = false;
        init();
    }

    public ZFTimeLine(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.SCALE_TYPE_BIG = 1;
        this.SCALE_TYPE_SMALL = 2;
        this.point = 0;
        this.moveStartX = 0.0f;
        this.scaleValue = 0.0f;
        this.isZoom = false;
        init();
    }

    private void init() {
        this.scaleType = 1;
        this.intervalValue = 0;
        setAlpha(0.8f);
        setBackgroundColor(0);
        timeNow();
        this.onLock = false;
        this.formatterScale = new SimpleDateFormat("HH:mm");
        this.formatterProject = new SimpleDateFormat("yyyyMMddHHmmss");
        Paint paint = new Paint();
        this.paintGrey = paint;
        paint.setColor(UIUtils.getColor(getContext(), R.color.time_tick_mark_color));
        this.paintGrey.setTextSize(intDip2px(10.0f));
        this.paintGrey.setTextAlign(Paint.Align.CENTER);
        this.paintGrey.setStrokeWidth(dip2px(0.5f));
        Paint paint2 = new Paint();
        this.paintBlue = paint2;
        paint2.setColor(UIUtils.getColor(getContext(), R.color.time_tick_mark_blue_color));
        Paint paint3 = new Paint();
        this.paintTextGrey = paint3;
        paint3.setColor(UIUtils.getColor(getContext(), R.color.time_tick_mark_text_color));
        this.paintTextGrey.setTextSize(intDip2px(10.0f));
        this.paintTextGrey.setTextAlign(Paint.Align.CENTER);
        this.paintTextGrey.setStrokeWidth(dip2px(0.5f));
    }

    private void timeNow() {
        this.currentInterval = System.currentTimeMillis();
    }

    private long milliscondsOfIntervalValue() {
        double d;
        int i;
        if (this.scaleType == 1) {
            d = 360000.0d;
            i = this.intervalValue;
        } else {
            d = 60000.0d;
            i = this.intervalValue;
        }
        return (long) (d / i);
    }

    private float dip2px(float f) {
        return f * (getResources().getDisplayMetrics().densityDpi / 160);
    }

    private int intDip2px(float f) {
        return (int) (dip2px(f) + 0.5d);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(measureWidth(i), measureHeight(i2));
    }

    private int measureHeight(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            return size;
        }
        return 500;
    }

    private int measureWidth(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            return size;
        }
        return 500;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        long j;
        long milliscondsOfIntervalValue;
        long j2;
        super.onDraw(canvas);
        if (this.intervalValue == 0) {
            this.intervalValue = intDip2px(10.0f);
        }
        long width = getWidth() / 2;
        long milliscondsOfIntervalValue2 = this.currentInterval - (milliscondsOfIntervalValue() * width);
        long milliscondsOfIntervalValue3 = this.currentInterval + (milliscondsOfIntervalValue() * width);
        if (this.scaleType == 1) {
            j = ((milliscondsOfIntervalValue2 / 360000) + 1) * 360000;
            milliscondsOfIntervalValue = (j - milliscondsOfIntervalValue2) / milliscondsOfIntervalValue();
        } else {
            j = ((milliscondsOfIntervalValue2 / 60000) + 1) * 60000;
            milliscondsOfIntervalValue = (j - milliscondsOfIntervalValue2) / milliscondsOfIntervalValue();
        }
        if (this.calstuff != null) {
            int i = 0;
            while (i < this.calstuff.size()) {
                PlayBackItemBean playBackItemBean = this.calstuff.get(i);
                long startTime = playBackItemBean.getStartTime();
                long endTime = playBackItemBean.getEndTime();
                int i2 = (startTime > milliscondsOfIntervalValue2 ? 1 : (startTime == milliscondsOfIntervalValue2 ? 0 : -1));
                if ((i2 <= 0 || startTime >= milliscondsOfIntervalValue3) && ((endTime <= milliscondsOfIntervalValue2 || endTime >= milliscondsOfIntervalValue3) && (i2 >= 0 || endTime <= milliscondsOfIntervalValue3))) {
                    j2 = width;
                } else {
                    j2 = width;
                    canvas.drawRect((float) ((startTime - milliscondsOfIntervalValue2) / milliscondsOfIntervalValue()), dip2px(27.0f), (float) ((endTime - milliscondsOfIntervalValue2) / milliscondsOfIntervalValue()), getHeight(), this.paintBlue);
                }
                i++;
                width = j2;
            }
        }
        long j3 = width;
        while (milliscondsOfIntervalValue >= 0 && milliscondsOfIntervalValue <= getWidth()) {
            int i3 = this.scaleType == 1 ? 360000 : 60000;
            if (j % (i3 * 10) == 0) {
                float f = (float) milliscondsOfIntervalValue;
                canvas.drawText(this.formatterScale.format(Long.valueOf(j)), f, dip2px(12.0f), this.paintTextGrey);
                canvas.drawLine(f, dip2px(14.0f), f, dip2px(10.0f) + dip2px(14.0f), this.paintGrey);
            }
            milliscondsOfIntervalValue += this.intervalValue;
            j += i3;
        }
        float f2 = (float) j3;
        canvas.drawLine(f2, 0.0f, f2, getHeight(), this.paintGrey);
        canvas.drawLine(0.0f, dip2px(10.0f) + dip2px(14.0f), getWidth(), dip2px(10.0f) + dip2px(14.0f), this.paintGrey);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        OnTimeLineListener onTimeLineListener;
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.point = 1;
            this.isZoom = false;
            this.moveStartX = motionEvent.getX();
            OnTimeLineListener onTimeLineListener2 = this.listener;
            if (onTimeLineListener2 != null) {
                onTimeLineListener2.onStartTouch();
            }
        } else if (action == 1) {
            this.point = 0;
            if (!this.isZoom && (onTimeLineListener = this.listener) != null) {
                onTimeLineListener.didMoveToDate(this.currentInterval);
            }
        } else if (action == 2) {
            int i = this.point;
            if (i == 1) {
                this.currentInterval -= milliscondsOfIntervalValue() * (motionEvent.getX() - this.moveStartX);
                this.moveStartX = motionEvent.getX();
                OnTimeLineListener onTimeLineListener3 = this.listener;
                if (onTimeLineListener3 != null) {
                    onTimeLineListener3.onDateChange(this.currentInterval);
                }
            } else if (i != 2) {
                return true;
            } else {
                float abs = Math.abs(motionEvent.getX(1) - motionEvent.getX(0));
                if (this.scaleType == 1) {
                    float f = this.scaleValue;
                    if (f - abs < 0.0f) {
                        int dip2px = this.intervalValue + ((int) ((abs - f) / dip2px(100.0f)));
                        this.intervalValue = dip2px;
                        if (dip2px >= intDip2px(15.0f)) {
                            this.scaleType = 2;
                            this.intervalValue = intDip2px(10.0f);
                        }
                    } else {
                        int dip2px2 = this.intervalValue + ((int) ((abs - f) / dip2px(100.0f)));
                        this.intervalValue = dip2px2;
                        if (dip2px2 < intDip2px(10.0f)) {
                            this.intervalValue = intDip2px(10.0f);
                        }
                    }
                } else {
                    float f2 = this.scaleValue;
                    if (f2 - abs < 0.0f) {
                        int dip2px3 = this.intervalValue + ((int) ((abs - f2) / dip2px(100.0f)));
                        this.intervalValue = dip2px3;
                        if (dip2px3 >= intDip2px(15.0f)) {
                            this.intervalValue = intDip2px(15.0f);
                        }
                    } else {
                        int dip2px4 = this.intervalValue + ((int) ((abs - f2) / dip2px(100.0f)));
                        this.intervalValue = dip2px4;
                        if (dip2px4 < intDip2px(10.0f)) {
                            this.scaleType = 1;
                            this.intervalValue = intDip2px(10.0f);
                        }
                    }
                }
            }
        } else if (action == 5) {
            int i2 = this.point + 1;
            this.point = i2;
            this.isZoom = true;
            if (i2 == 2) {
                this.scaleValue = Math.abs(motionEvent.getX(1) - motionEvent.getX(0));
            }
        } else if (action == 6) {
            this.point--;
        }
        invalidate();
        return true;
    }

    public void refresh() {
        invalidate();
    }

    public void refreshNow() {
        if (this.onLock || this.point != 0) {
            return;
        }
        timeNow();
        refresh();
    }

    public void moveTodate(String str) {
        if (this.onLock || this.point != 0) {
            return;
        }
        try {
            this.currentInterval = this.formatterProject.parse(str).getTime();
            invalidate();
            OnTimeLineListener onTimeLineListener = this.listener;
            if (onTimeLineListener != null) {
                onTimeLineListener.didMoveToDate(this.currentInterval);
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    public void moveTodate(long j) {
        if (this.onLock || this.point != 0 || j == 0) {
            return;
        }
        this.currentInterval = j;
        invalidate();
    }

    public String currentTimeStr() {
        return this.formatterProject.format(Long.valueOf(this.currentInterval));
    }

    public void lockMove() {
        this.onLock = true;
    }

    public void unLockMove() {
        this.onLock = false;
    }

    public long getCurrentInterval() {
        return this.currentInterval;
    }

    public long timeIntervalFromStr(String str) {
        try {
            return this.formatterProject.parse(str).getTime();
        } catch (ParseException e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public String timeStrFromInterval(long j) {
        return this.formatterProject.format(Long.valueOf(j));
    }

    public void setCalstuff(List<PlayBackItemBean> list) {
        this.calstuff = list;
        refresh();
    }

    public void clearVideoInfos() {
        this.calstuff = null;
        refresh();
    }
}