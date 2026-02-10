package com.example.is.utils.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.UIUtils;
import com.xckj.base.Utils.ui.customView.AvatarImageView;

public class ISAvatarImageView extends AvatarImageView {
    private final int OFFSET_NUM;
    private Context context;
    private String showText;

    public ISAvatarImageView(Context context) {
        super(context);
        this.OFFSET_NUM = 3;
        this.context = context;
    }

    public ISAvatarImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OFFSET_NUM = 3;
        this.context = context;
    }

    public ISAvatarImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OFFSET_NUM = 3;
        this.context = context;
    }

    protected void drawBoarder(Canvas canvas) {
        if (IsStringUtil.isEmpty(this.showText)) {
            return;
        }
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(this.mBoarderSurfaceColor);
        paint.setStrokeWidth(this.mBoarderWidth);
        canvas.drawCircle(((float) (getWidth() * 0.85d)) - 3.0f, ((float) (getWidth() * 0.15d)) + 3.0f, ((float) (getWidth() * 0.15d)) + (this.mBoarderWidth / 2), paint);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(this.mBoarderColor);
        paint2.setStrokeWidth(this.mBoarderWidth);
        canvas.drawCircle(((float) (getWidth() * 0.85d)) - 3.0f, ((float) (getWidth() * 0.15d)) + 3.0f, (float) (getWidth() * 0.15d), paint2);
        Paint paint3 = new Paint();
        paint3.setColor(this.mTextColor);
        paint3.setAntiAlias(true);
        paint3.setTextAlign(Paint.Align.CENTER);
        paint3.setTextSize(15.0f);
        if (this.showText.length() > 2) {
            this.showText = this.showText.substring(0, 2);
        }
        if (this.showText.length() == 1) {
            canvas.drawText(this.showText, ((float) (getWidth() * 0.85d)) - 3.0f, ((float) (getWidth() * 0.25d)) + 3.0f, paint3);
        } else if (this.showText.length() == 2) {
            canvas.drawText(this.showText.substring(0, 1), ((float) (getWidth() * 0.85d)) - 3.0f, ((float) (getWidth() * 0.13d)) + 3.0f, paint3);
            canvas.drawText(this.showText.substring(1, 2), ((float) (getWidth() * 0.85d)) - 3.0f, ((float) (getWidth() * 0.22d)) + 3.0f, paint3);
        }
    }

    public void setShowBoarder(boolean z) {
        this.mShowBoarder = z;
    }

    public void setBoarderColorInRes(int i) {
        this.mBoarderColor = UIUtils.getColor(this.context, i);
    }

    public void setBoarderColor(int i) {
        this.mBoarderColor = i;
    }

    public void setBoarderSurfaceColor(int i) {
        this.mBoarderSurfaceColor = UIUtils.getColor(this.context, i);
    }

    public void setShowText(String str) {
        this.showText = str;
    }
}