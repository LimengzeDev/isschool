package com.xckj.base.Utils.ui.customView;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.webkit.WebView;
import com.xckj.base.R;

public class CornersWebView extends WebView {
    private float bottom_left;
    private float bottom_right;
    private Paint paint1;
    private Paint paint2;
    private float[] radiusArray;
    private float top_left;
    private float top_right;
    private int vHeight;
    private int vWidth;
    private int x;
    private int y;

    public CornersWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.top_left = 0.0f;
        this.top_right = 0.0f;
        this.bottom_left = 0.0f;
        this.bottom_right = 0.0f;
        this.radiusArray = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        init(context, attributeSet);
    }

    public CornersWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.top_left = 0.0f;
        this.top_right = 0.0f;
        this.bottom_left = 0.0f;
        this.bottom_right = 0.0f;
        this.radiusArray = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        Paint paint = new Paint();
        this.paint1 = paint;
        paint.setColor(-1);
        this.paint1.setAntiAlias(true);
        this.paint1.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        Paint paint2 = new Paint();
        this.paint2 = paint2;
        paint2.setXfermode(null);
        this.top_left = getResources().getDimensionPixelOffset(R.dimen.cornersWebView_top_left);
        this.top_right = getResources().getDimensionPixelOffset(R.dimen.cornersWebView_top_right);
        this.bottom_left = getResources().getDimensionPixelOffset(R.dimen.cornersWebView_bottom_left);
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.cornersWebView_bottom_right);
        this.bottom_right = dimensionPixelOffset;
        setRadius(this.top_left, this.top_right, dimensionPixelOffset, this.bottom_left);
    }

    public void setRadius(float f, float f2, float f3, float f4) {
        float[] fArr = this.radiusArray;
        fArr[0] = f;
        fArr[1] = f;
        fArr[2] = f2;
        fArr[3] = f2;
        fArr[4] = f3;
        fArr[5] = f3;
        fArr[6] = f4;
        fArr[7] = f4;
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.vWidth = getMeasuredWidth();
        this.vHeight = getMeasuredHeight();
    }

    @Override // android.webkit.WebView, android.view.View
    public void onDraw(Canvas canvas) {
        this.x = getScrollX();
        this.y = getScrollY();
        Path path = new Path();
        int i = this.y;
        path.addRoundRect(new RectF(0.0f, i, this.x + this.vWidth, i + this.vHeight), this.radiusArray, Path.Direction.CW);
        canvas.clipPath(path);
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        super.scrollTo(0, 0);
    }
}