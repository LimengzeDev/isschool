package com.xckj.isptchat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.xckj.base.Utils.ui.customView.AvatarImageView;
import com.xckj.isptchat.R;

public class EaseImageView extends AvatarImageView {
    private static final Bitmap.Config BITMAP_CONFIG = Bitmap.Config.ARGB_8888;
    private static final int COLORDRAWABLE_DIMENSION = 1;
    private int borderColor;
    private int borderWidth;
    private int height;
    private int pressAlpha;
    private int pressColor;
    private Paint pressPaint;
    private int radius;
    private int shapeType;
    private int width;

    public EaseImageView(Context context) {
        super(context);
        init(context, null);
    }

    public EaseImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    public EaseImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.borderWidth = 0;
        this.borderColor = -570425345;
        this.pressAlpha = 66;
        this.pressColor = 1107296256;
        this.radius = 16;
        this.shapeType = 0;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.EaseImageView);
            this.borderColor = obtainStyledAttributes.getColor(R.styleable.EaseImageView_ease_border_color, this.borderColor);
            this.borderWidth = obtainStyledAttributes.getDimensionPixelOffset(R.styleable.EaseImageView_ease_border_width, this.borderWidth);
            this.pressAlpha = obtainStyledAttributes.getInteger(R.styleable.EaseImageView_ease_press_alpha, this.pressAlpha);
            this.pressColor = obtainStyledAttributes.getColor(R.styleable.EaseImageView_ease_press_color, this.pressColor);
            this.radius = obtainStyledAttributes.getDimensionPixelOffset(R.styleable.EaseImageView_ease_radius, this.radius);
            this.shapeType = obtainStyledAttributes.getInteger(R.styleable.EaseImageView_ease_shape_type, this.shapeType);
            obtainStyledAttributes.recycle();
        }
        Paint paint = new Paint();
        this.pressPaint = paint;
        paint.setAntiAlias(true);
        this.pressPaint.setStyle(Paint.Style.FILL);
        this.pressPaint.setColor(this.pressColor);
        this.pressPaint.setAlpha(0);
        this.pressPaint.setFlags(1);
        setDrawingCacheEnabled(true);
        setWillNotDraw(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xckj.base.Utils.ui.customView.AvatarImageView, android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.shapeType == 0) {
            super.onDraw(canvas);
            return;
        }
        Drawable drawable = getDrawable();
        if (drawable == null || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        drawDrawable(canvas, getBitmapFromDrawable(drawable));
        if (isClickable()) {
            drawPress(canvas);
        }
        drawBorder(canvas);
    }

    private void drawDrawable(Canvas canvas, Bitmap bitmap) {
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setAntiAlias(true);
        PorterDuffXfermode porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
        if (Build.VERSION.SDK_INT < 23) {
            CanvasLegacy.saveLayer(canvas, 0.0f, 0.0f, this.width, this.height, null, CanvasLegacy.MATRIX_SAVE_FLAG | CanvasLegacy.CLIP_SAVE_FLAG | CanvasLegacy.HAS_ALPHA_LAYER_SAVE_FLAG | CanvasLegacy.FULL_COLOR_LAYER_SAVE_FLAG | CanvasLegacy.CLIP_TO_LAYER_SAVE_FLAG);
        } else {
            canvas.saveLayer(0.0f, 0.0f, this.width, this.height, null);
        }
        int i = this.shapeType;
        if (i == 1) {
            int i2 = this.width;
            canvas.drawCircle(i2 / 2, this.height / 2, (i2 / 2) - 1, paint);
        } else if (i == 2) {
            RectF rectF = new RectF(1.0f, 1.0f, getWidth() - 1, getHeight() - 1);
            int i3 = this.radius;
            canvas.drawRoundRect(rectF, i3 + 1, i3 + 1, paint);
        }
        paint.setXfermode(porterDuffXfermode);
        Matrix matrix = new Matrix();
        matrix.postScale(getWidth() / bitmap.getWidth(), getHeight() / bitmap.getHeight());
        canvas.drawBitmap(Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true), 0.0f, 0.0f, paint);
        canvas.restore();
    }

    private void drawPress(Canvas canvas) {
        int i = this.shapeType;
        if (i == 1) {
            int i2 = this.width;
            canvas.drawCircle(i2 / 2, this.height / 2, (i2 / 2) - 1, this.pressPaint);
        } else if (i == 2) {
            RectF rectF = new RectF(1.0f, 1.0f, this.width - 1, this.height - 1);
            int i3 = this.radius;
            canvas.drawRoundRect(rectF, i3 + 1, i3 + 1, this.pressPaint);
        }
    }

    private void drawBorder(Canvas canvas) {
        if (this.borderWidth > 0) {
            Paint paint = new Paint();
            paint.setStrokeWidth(this.borderWidth);
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(this.borderColor);
            paint.setAntiAlias(true);
            int i = this.shapeType;
            if (i == 1) {
                int i2 = this.width;
                canvas.drawCircle(i2 / 2, this.height / 2, (i2 - this.borderWidth) / 2, paint);
            } else if (i == 2) {
                int i3 = this.borderWidth;
                RectF rectF = new RectF(i3 / 2, i3 / 2, getWidth() - (this.borderWidth / 2), getHeight() - (this.borderWidth / 2));
                int i4 = this.radius;
                canvas.drawRoundRect(rectF, i4, i4, paint);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xckj.base.Utils.ui.customView.AvatarImageView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.width = i;
        this.height = i2;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.pressPaint.setAlpha(this.pressAlpha);
            invalidate();
        } else if (action == 1) {
            this.pressPaint.setAlpha(0);
            invalidate();
        } else if (action != 2) {
            this.pressPaint.setAlpha(0);
            invalidate();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.xckj.base.Utils.ui.customView.AvatarImageView
    protected Bitmap getBitmapFromDrawable(Drawable drawable) {
        Bitmap createBitmap;
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            if (drawable instanceof ColorDrawable) {
                createBitmap = Bitmap.createBitmap(1, 1, BITMAP_CONFIG_8888);
            } else {
                createBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), BITMAP_CONFIG_8888);
            }
            Canvas canvas = new Canvas(createBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return createBitmap;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void setBorderColor(int i) {
        this.borderColor = i;
        invalidate();
    }

    public void setBorderWidth(int i) {
        this.borderWidth = i;
    }

    public void setPressAlpha(int i) {
        this.pressAlpha = i;
    }

    public void setPressColor(int i) {
        this.pressColor = i;
    }

    public void setRadius(int i) {
        this.radius = i;
        invalidate();
    }

    public void setShapeType(int i) {
        this.shapeType = i;
        invalidate();
    }
}