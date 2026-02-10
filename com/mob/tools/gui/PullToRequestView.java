package com.mob.tools.gui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;

public class PullToRequestView extends RelativeLayout {
    private static final int FAULT_TOLERANCE_RANGE = 10;
    private static final long MIN_REF_TIME = 1000;
    private PullToRequestAdatper adapter;
    private View bodyView;
    private float downY;
    private int footerHeight;
    private View footerView;
    private int headerHeight;
    private View headerView;
    private long pullTime;
    private boolean pullingDownLock;
    private boolean pullingUpLock;
    private int state;
    private Runnable stopAct;

    /* renamed from: top  reason: collision with root package name */
    private int f1074top;

    public PullToRequestView(Context context) {
        super(context);
        init();
    }

    public PullToRequestView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public PullToRequestView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    private void init() {
        this.stopAct = new Runnable() { // from class: com.mob.tools.gui.PullToRequestView.1
            @Override // java.lang.Runnable
            public void run() {
                PullToRequestView.this.reversePulling();
            }
        };
    }

    public void setAdapter(PullToRequestAdatper pullToRequestAdatper) {
        this.adapter = pullToRequestAdatper;
        removeAllViews();
        this.bodyView = (View) pullToRequestAdatper.getBodyView();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(9);
        layoutParams.addRule(11);
        layoutParams.addRule(10);
        addView(this.bodyView, layoutParams);
        View headerView = pullToRequestAdatper.getHeaderView();
        this.headerView = headerView;
        headerView.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        this.headerView.measure(0, 0);
        this.headerHeight = this.headerView.getMeasuredHeight();
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, this.headerHeight);
        layoutParams2.addRule(9);
        layoutParams2.addRule(11);
        layoutParams2.addRule(10);
        layoutParams2.topMargin = -this.headerHeight;
        addView(this.headerView, layoutParams2);
        View footerView = pullToRequestAdatper.getFooterView();
        this.footerView = footerView;
        footerView.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        this.footerView.measure(0, 0);
        this.footerHeight = this.footerView.getMeasuredHeight();
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, this.headerHeight);
        layoutParams3.addRule(9);
        layoutParams3.addRule(11);
        layoutParams3.addRule(12);
        layoutParams3.bottomMargin = -this.headerHeight;
        addView(this.footerView, layoutParams3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0011, code lost:
        if (r0 != 3) goto L9;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        int i4;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.downY = motionEvent.getY();
        } else {
            if (action != 1) {
                if (action == 2) {
                    float y = motionEvent.getY();
                    int i5 = this.state;
                    if (i5 == -1) {
                        int i6 = (int) (this.f1074top + ((y - this.downY) / 2.0f));
                        this.f1074top = i6;
                        if (i6 > 0) {
                            this.f1074top = 0;
                        }
                        scrollTo(0, -this.f1074top);
                        motionEvent = getCancelEvent(motionEvent);
                    } else if (i5 == 1) {
                        int i7 = (int) (this.f1074top + ((y - this.downY) / 2.0f));
                        this.f1074top = i7;
                        if (i7 < 0) {
                            this.f1074top = 0;
                        }
                        scrollTo(0, -this.f1074top);
                        motionEvent = getCancelEvent(motionEvent);
                    } else {
                        int i8 = this.f1074top;
                        if (i8 > 0) {
                            int i9 = (int) (i8 + ((y - this.downY) / 2.0f));
                            this.f1074top = i9;
                            if (i9 < 0) {
                                this.f1074top = 0;
                            }
                            scrollTo(0, -this.f1074top);
                            PullToRequestAdatper pullToRequestAdatper = this.adapter;
                            if (pullToRequestAdatper != null && (i4 = this.headerHeight) != 0) {
                                pullToRequestAdatper.onPullDown((this.f1074top * 100) / i4);
                            }
                            motionEvent = getCancelEvent(motionEvent);
                        } else if (i8 < 0) {
                            int i10 = (int) (i8 + ((y - this.downY) / 2.0f));
                            this.f1074top = i10;
                            if (i10 > 0) {
                                this.f1074top = 0;
                            }
                            scrollTo(0, -this.f1074top);
                            PullToRequestAdatper pullToRequestAdatper2 = this.adapter;
                            if (pullToRequestAdatper2 != null && (i3 = this.footerHeight) != 0) {
                                pullToRequestAdatper2.onPullUp(((-this.f1074top) * 100) / i3);
                            }
                            motionEvent = getCancelEvent(motionEvent);
                        } else {
                            float f = this.downY;
                            if (y - f > 10.0f) {
                                if (canPullDown()) {
                                    int i11 = (int) (this.f1074top + ((y - this.downY) / 2.0f));
                                    this.f1074top = i11;
                                    scrollTo(0, -i11);
                                    PullToRequestAdatper pullToRequestAdatper3 = this.adapter;
                                    if (pullToRequestAdatper3 != null && (i2 = this.headerHeight) != 0) {
                                        pullToRequestAdatper3.onPullUp(((-this.f1074top) * 100) / i2);
                                    }
                                    motionEvent = getCancelEvent(motionEvent);
                                }
                            } else if (f - y > 10.0f && canPullUp()) {
                                int i12 = (int) (this.f1074top + ((y - this.downY) / 2.0f));
                                this.f1074top = i12;
                                scrollTo(0, -i12);
                                PullToRequestAdatper pullToRequestAdatper4 = this.adapter;
                                if (pullToRequestAdatper4 != null && (i = this.footerHeight) != 0) {
                                    pullToRequestAdatper4.onPullUp(((-this.f1074top) * 100) / i);
                                }
                                motionEvent = getCancelEvent(motionEvent);
                            }
                        }
                    }
                    this.downY = y;
                }
            }
            int i13 = this.state;
            if (i13 == -1) {
                int i14 = -this.footerHeight;
                this.f1074top = i14;
                scrollTo(0, -i14);
            } else if (i13 == 0) {
                int i15 = this.f1074top;
                int i16 = this.headerHeight;
                if (i15 > i16) {
                    this.f1074top = i16;
                    scrollTo(0, -i16);
                    PullToRequestAdatper pullToRequestAdatper5 = this.adapter;
                    if (pullToRequestAdatper5 != null) {
                        pullToRequestAdatper5.onPullDown(100);
                    }
                    performFresh();
                    motionEvent = getCancelEvent(motionEvent);
                } else {
                    int i17 = this.footerHeight;
                    if (i15 < (-i17)) {
                        int i18 = -i17;
                        this.f1074top = i18;
                        scrollTo(0, -i18);
                        PullToRequestAdatper pullToRequestAdatper6 = this.adapter;
                        if (pullToRequestAdatper6 != null) {
                            pullToRequestAdatper6.onPullUp(100);
                        }
                        performRequestNext();
                        motionEvent = getCancelEvent(motionEvent);
                    } else if (i15 != 0) {
                        scrollTo(0, 0);
                        PullToRequestAdatper pullToRequestAdatper7 = this.adapter;
                        if (pullToRequestAdatper7 != null) {
                            if (this.f1074top > 0) {
                                pullToRequestAdatper7.onPullDown(0);
                            } else {
                                pullToRequestAdatper7.onPullUp(0);
                            }
                        }
                        this.f1074top = 0;
                    }
                }
            } else if (i13 == 1) {
                int i19 = this.headerHeight;
                this.f1074top = i19;
                scrollTo(0, -i19);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    private MotionEvent getCancelEvent(MotionEvent motionEvent) {
        return MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), 3, motionEvent.getX(), motionEvent.getY(), motionEvent.getMetaState());
    }

    public void performPullingDown(boolean z) {
        int i = this.headerHeight;
        this.f1074top = i;
        scrollTo(0, -i);
        if (z) {
            performFresh();
        }
    }

    protected void performFresh() {
        this.pullTime = System.currentTimeMillis();
        this.state = 1;
        PullToRequestAdatper pullToRequestAdatper = this.adapter;
        if (pullToRequestAdatper != null) {
            pullToRequestAdatper.onRefresh();
        }
    }

    public void performPullingUp(boolean z) {
        int i = -this.footerHeight;
        this.f1074top = i;
        scrollTo(0, -i);
        if (z) {
            performRequestNext();
        }
    }

    private void performRequestNext() {
        this.pullTime = System.currentTimeMillis();
        this.state = -1;
        PullToRequestAdatper pullToRequestAdatper = this.adapter;
        if (pullToRequestAdatper != null) {
            pullToRequestAdatper.onRequestNext();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reversePulling() {
        this.f1074top = 0;
        scrollTo(0, 0);
        this.state = 0;
        PullToRequestAdatper pullToRequestAdatper = this.adapter;
        if (pullToRequestAdatper != null) {
            pullToRequestAdatper.onReversed();
        }
    }

    public void stopPulling() {
        long currentTimeMillis = System.currentTimeMillis() - this.pullTime;
        if (currentTimeMillis < MIN_REF_TIME) {
            postDelayed(this.stopAct, MIN_REF_TIME - currentTimeMillis);
        } else {
            post(this.stopAct);
        }
    }

    public void lockPullingDown() {
        this.pullingDownLock = true;
    }

    public void lockPullingUp() {
        this.pullingUpLock = true;
    }

    public void releasePullingDownLock() {
        this.pullingDownLock = false;
    }

    public void releasePullingUpLock() {
        this.pullingUpLock = false;
    }

    private boolean canPullDown() {
        return !this.pullingDownLock && this.adapter.isPullDownReady() && this.state == 0;
    }

    private boolean canPullUp() {
        return !this.pullingUpLock && this.adapter.isPullUpReady() && this.state == 0;
    }
}