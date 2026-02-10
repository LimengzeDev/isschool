package com.example.is.utils.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.example.is.R;
import java.util.ArrayList;

public class SideBar extends View {
    private static final int FONT_SIZE = 45;
    private int choose;
    public ArrayList<String> list;
    private TextView mTextDialog;
    private int naviColor;
    private OnTouchingLetterChangedListener onTouchingLetterChangedListener;
    private Paint paint;
    private int screenHeigth;
    private float spaceHeight;
    private int titleHight;
    private float validHeight;

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface OnTouchingLetterChangedListener {
        void onTouchingLetterChanged(String str);
    }

    public void setmTextDialog(TextView textView) {
        this.mTextDialog = textView;
    }

    public SideBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.list = new ArrayList<>();
        this.choose = -1;
        this.paint = new Paint();
        this.spaceHeight = 20.0f;
        this.screenHeigth = 0;
        this.titleHight = 100;
        this.screenHeigth = context.getResources().getDisplayMetrics().heightPixels;
        this.naviColor = getResources().getColor(R.color.sideBarTextColor);
    }

    public SideBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.list = new ArrayList<>();
        this.choose = -1;
        this.paint = new Paint();
        this.spaceHeight = 20.0f;
        this.screenHeigth = 0;
        this.titleHight = 100;
        this.screenHeigth = context.getResources().getDisplayMetrics().heightPixels;
        this.naviColor = getResources().getColor(R.color.sideBarTextColor);
    }

    public SideBar(Context context) {
        super(context);
        this.list = new ArrayList<>();
        this.choose = -1;
        this.paint = new Paint();
        this.spaceHeight = 20.0f;
        this.screenHeigth = 0;
        this.titleHight = 100;
        this.screenHeigth = context.getResources().getDisplayMetrics().heightPixels;
        this.naviColor = getResources().getColor(R.color.sideBarTextColor);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList<String> arrayList = this.list;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        int height = getHeight();
        int width = getWidth();
        int i = this.screenHeigth;
        if (i > 0) {
            if (i - height > 800) {
                this.titleHight = ((i - height) / 3) - 150;
                this.spaceHeight = 15.0f;
            } else if (i - height > 400) {
                this.titleHight = ((i - height) / 2) - 220;
                this.spaceHeight = 30.0f;
            } else {
                this.titleHight = 30;
                this.spaceHeight = 30.0f;
            }
        }
        Rect rect = new Rect();
        this.paint.getTextBounds(this.list.get(0), 0, 1, rect);
        float size = (height - (this.list.size() * 45)) - ((this.list.size() - 1) * 15);
        this.validHeight = 0.0f;
        for (int i2 = 0; i2 < this.list.size(); i2++) {
            this.paint.setColor(this.naviColor);
            this.paint.setTypeface(Typeface.DEFAULT_BOLD);
            this.paint.setAntiAlias(true);
            this.paint.setTextSize(45.0f);
            if (i2 == this.choose) {
                this.paint.setColor(getResources().getColor(R.color.zhuangtailan));
                this.paint.setFakeBoldText(true);
            }
            float measureText = (width / 2) - (this.paint.measureText(this.list.get(i2)) / 2.0f);
            float f = (size / 2.0f) + this.validHeight + this.titleHight;
            this.paint.getTextBounds(this.list.get(i2), 0, 1, rect);
            this.validHeight = this.validHeight + rect.height() + this.spaceHeight;
            canvas.drawText(this.list.get(i2), measureText, f, this.paint);
            this.paint.reset();
        }
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int size;
        int action = motionEvent.getAction();
        float y = motionEvent.getY();
        int i = this.choose;
        OnTouchingLetterChangedListener onTouchingLetterChangedListener = this.onTouchingLetterChangedListener;
        float height = (((getHeight() - (this.list.size() * 45)) - ((this.list.size() - 1) * 15)) / 2) + this.titleHight;
        if (y < height) {
            size = 0;
        } else {
            float f = this.validHeight;
            if (y > height + f) {
                size = this.list.size();
            } else {
                size = (int) (((y - height) / f) * this.list.size());
            }
        }
        if (action == 1) {
            this.choose = -1;
            invalidate();
            TextView textView = this.mTextDialog;
            if (textView != null) {
                textView.setVisibility(4);
            }
        } else if (i != size && size >= 0 && size < this.list.size()) {
            if (onTouchingLetterChangedListener != null) {
                onTouchingLetterChangedListener.onTouchingLetterChanged(this.list.get(size));
            }
            TextView textView2 = this.mTextDialog;
            if (textView2 != null) {
                textView2.setText(this.list.get(size));
                this.mTextDialog.setVisibility(0);
            }
            this.choose = size;
            invalidate();
        }
        return true;
    }

    public void setOnTouchingLetterChangedListener(OnTouchingLetterChangedListener onTouchingLetterChangedListener) {
        this.onTouchingLetterChangedListener = onTouchingLetterChangedListener;
    }

    public void setListData(ArrayList<String> arrayList) {
        this.list = arrayList;
    }
}