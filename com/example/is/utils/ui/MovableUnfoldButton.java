package com.example.is.utils.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import com.company.NetSDK.CtrlType;
import com.company.NetSDK.FinalVar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MovableUnfoldButton extends FloatingActionButton implements View.OnTouchListener {
    private static final float CLICK_DRAG_TOLERANCE = 10.0f;
    private static final int DO_ROTATE = 1;
    private static final int FOLDING = 1;
    private static final int RECOVER_ROTATE = -1;
    private static final String TAG = "UnfoldButton";
    private static final int UNFOLDING = 2;
    private float dX;
    private float dY;
    private float downRawX;
    private float downRawY;
    List<Map<String, Object>> elementList;
    int flag;
    private int length;
    private float mAlpha;
    private FrameLayout mBackground;
    private Context mContext;
    private int mDuration;
    private ViewGroup mRootView;
    private boolean mRotatable;
    private float mScale;
    private final int marginDefaultSize;
    private int startAngle;
    private int totalAngle;

    public MovableUnfoldButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.flag = 1;
        this.mRotatable = true;
        this.mAlpha = 1.0f;
        this.length = 200;
        this.mScale = 0.8f;
        this.mDuration = CtrlType.SDK_CTRL_NET_KEYBOARD;
        this.startAngle = 0;
        this.marginDefaultSize = 90;
        this.elementList = new ArrayList();
        this.totalAngle = 90;
        this.mContext = context;
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.example.is.utils.ui.MovableUnfoldButton.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                MovableUnfoldButton.this.init();
                MovableUnfoldButton.this.freshElement();
                MovableUnfoldButton.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
        setOnClickListener(new View.OnClickListener() { // from class: com.example.is.utils.ui.MovableUnfoldButton.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MovableUnfoldButton.this.expendMenu();
            }
        });
        initMovable();
    }

    private void initMovable() {
        setOnTouchListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void init() {
        this.mRootView = (ViewGroup) getParent();
        this.mBackground = new FrameLayout(this.mContext);
        this.mBackground.setLayoutParams(new ViewGroup.LayoutParams(this.mRootView.getWidth(), this.mRootView.getHeight()));
        this.mBackground.setBackgroundColor(getResources().getColor(2131100165));
        this.mBackground.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.utils.ui.MovableUnfoldButton.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MovableUnfoldButton.this.expendMenu();
            }
        });
        this.mBackground.setAlpha(0.0f);
        this.mBackground.setVisibility(4);
        this.mRootView.addView(this.mBackground);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void freshElement() {
        this.mBackground.removeAllViews();
        for (final Map<String, Object> map : this.elementList) {
            View floatingActionButton = new FloatingActionButton(this.mContext);
            floatingActionButton.setImageResource(((Integer) map.get("img")).intValue());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            int x = (int) getX();
            int y = (int) getY();
            int width = getWidth();
            int height = getHeight();
            int i = height + 90;
            if (y < i) {
                layoutParams.topMargin = ((height + y) + 90) - this.length;
            } else {
                layoutParams.topMargin = y;
            }
            if (x < width + 90) {
                layoutParams.leftMargin = ((x + width) + 90) - this.length;
                this.startAngle = y < i ? 180 : FinalVar.EVENT_IVS_TRAFFIC_YELLOWPLATEINLANE;
            } else {
                layoutParams.leftMargin = x;
                this.startAngle = y >= i ? 0 : 90;
            }
            floatingActionButton.setLayoutParams(layoutParams);
            floatingActionButton.setOnClickListener(new View.OnClickListener() { // from class: com.example.is.utils.ui.MovableUnfoldButton.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    View.OnClickListener onClickListener = (View.OnClickListener) map.get("listener");
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                    }
                    MovableUnfoldButton.this.expendMenu();
                }
            });
            floatingActionButton.setVisibility(4);
            floatingActionButton.setBackgroundTintList(ColorStateList.valueOf(((Integer) map.get("color")).intValue()));
            this.mBackground.addView(floatingActionButton);
        }
    }

    private void changeBackgroudStatus() {
        ObjectAnimator ofFloat;
        if (this.flag == 1) {
            ofFloat = ObjectAnimator.ofFloat(this.mBackground, "alpha", this.mAlpha);
            this.mBackground.setVisibility(0);
        } else {
            ofFloat = ObjectAnimator.ofFloat(this.mBackground, "alpha", 0.0f);
            ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.example.is.utils.ui.MovableUnfoldButton.5
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    MovableUnfoldButton.this.mBackground.setVisibility(4);
                }
            });
        }
        ofFloat.setDuration(this.mDuration);
        ofFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void expendMenu() {
        int childCount = this.mBackground.getChildCount();
        changeBackgroudStatus();
        if (this.flag == 1) {
            for (int i = 0; i < childCount; i++) {
                View childAt = this.mBackground.getChildAt(i);
                childAt.setVisibility(0);
                setTranslation(childAt, this.startAngle + ((this.totalAngle / (childCount - 1)) * (i + 0)));
            }
            if (this.mRotatable) {
                setRotateAnimation(this, 1);
            }
            this.flag = 2;
            return;
        }
        setBackTranslation();
        this.flag = 1;
        if (this.mRotatable) {
            setRotateAnimation(this, -1);
        }
    }

    public void addElement(int i, int i2, View.OnClickListener onClickListener) {
        HashMap hashMap = new HashMap();
        hashMap.put("img", Integer.valueOf(i));
        hashMap.put("listener", onClickListener);
        hashMap.put("color", Integer.valueOf(getResources().getColor(i2)));
        this.elementList.add(hashMap);
    }

    public void setRotateAnimation(View view, int i) {
        ObjectAnimator ofFloat;
        if (i == 1) {
            ofFloat = ObjectAnimator.ofFloat(view, "rotation", 135.0f);
        } else {
            ofFloat = ObjectAnimator.ofFloat(view, "rotation", 0.0f);
        }
        ofFloat.setDuration(this.mDuration);
        ofFloat.start();
    }

    public void setTranslation(View view, int i) {
        double d = i;
        int cos = (int) (this.length * Math.cos(Math.toRadians(d)));
        Log.d("ICE", "angle" + i + "y:" + cos);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "translationX", (float) (-((int) (((double) this.length) * Math.sin(Math.toRadians(d))))));
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "translationY", (float) (-cos));
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, "alpha", 1.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view, "scaleX", this.mScale);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(view, "scaleY", this.mScale);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ofFloat).with(ofFloat2).with(ofFloat3);
        animatorSet.play(ofFloat4).with(ofFloat5).with(ofFloat);
        animatorSet.setDuration(this.mDuration);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.start();
    }

    private void setBackTranslation() {
        int childCount = this.mBackground.getChildCount();
        for (int i = 0; i < childCount; i++) {
            final View childAt = this.mBackground.getChildAt(i);
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, "translationX", 0.0f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt, "translationY", 0.0f);
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(childAt, "alpha", 0.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(ofFloat).with(ofFloat2).with(ofFloat3);
            animatorSet.setDuration(this.mDuration);
            animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
            animatorSet.start();
            animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.example.is.utils.ui.MovableUnfoldButton.6
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    childAt.setVisibility(4);
                }
            });
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.downRawX = motionEvent.getRawX();
            this.downRawY = motionEvent.getRawY();
            this.dX = view.getX() - this.downRawX;
            this.dY = view.getY() - this.downRawY;
            return true;
        } else if (action == 2) {
            int width = view.getWidth();
            int height = view.getHeight();
            View view2 = (View) view.getParent();
            int width2 = view2.getWidth();
            int height2 = view2.getHeight();
            float min = Math.min(width2 - width, Math.max(0.0f, motionEvent.getRawX() + this.dX));
            view.animate().x(min).y(Math.min(height2 - height, Math.max(0.0f, motionEvent.getRawY() + this.dY))).setDuration(0L).start();
            return true;
        } else if (action == 1) {
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            float f = rawX - this.downRawX;
            float f2 = rawY - this.downRawY;
            if (Math.abs(f) < CLICK_DRAG_TOLERANCE && Math.abs(f2) < CLICK_DRAG_TOLERANCE) {
                return performClick();
            }
            if (this.flag == 2) {
                expendMenu();
            }
            freshElement();
            return true;
        } else {
            return super.onTouchEvent(motionEvent);
        }
    }

    public void setmAlpha(float f) {
        this.mAlpha = f;
    }

    public void setLength(int i) {
        this.length = i;
    }

    public void setmScale(float f) {
        this.mScale = f;
    }

    public void setmDuration(int i) {
        this.mDuration = i;
    }

    public void setmRotatable(boolean z) {
        this.mRotatable = z;
    }

    public void setAngle(int i) {
        this.totalAngle = i;
    }
}