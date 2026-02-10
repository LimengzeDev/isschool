package com.xckj.base.Utils.ui.customView;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.xckj.base.R;
import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.ui.UIUtils;

public class AvatarImageView extends ImageView {
    protected static final int COLORDRAWABLE_DIMENSION = 1;
    public static final int[] COLORS;
    protected static final int COLORS_NUMBER;
    protected static final int DEFAULT_BOARDER_COLOR = -1;
    protected static final boolean DEFAULT_BOARDER_SHOW = false;
    protected static final int DEFAULT_BOARDER_SURFACE_COLOR = -1;
    protected static final int DEFAULT_BOARDER_WIDTH = 4;
    protected static final String DEFAULT_TEXT = "";
    protected static final int DEFAULT_TEXT_COLOR = -1;
    protected static final float DEFAULT_TEXT_MASK_RATIO = 0.8f;
    protected static final float DEFAULT_TEXT_SIZE_RATIO = 0.4f;
    protected static final int DEFAULT_TYPE_BITMAP = 0;
    protected static final int DEFAULT_TYPE_TEXT = 1;
    private Context context;
    protected int mBgColor;
    private Bitmap mBitmap;
    private BitmapShader mBitmapShader;
    protected int mBoarderColor;
    protected int mBoarderSurfaceColor;
    protected int mBoarderWidth;
    protected int mCenterX;
    protected int mCenterY;
    protected Paint.FontMetrics mFontMetrics;
    private Matrix mMatrix;
    protected Paint mPaintCircle;
    protected Paint mPaintDraw;
    protected Paint mPaintTextBackground;
    protected Paint mPaintTextForeground;
    protected int mRadius;
    protected boolean mShowBoarder;
    protected String mText;
    protected int mTextColor;
    protected float mTextMaskRatio;
    protected float mTextSizeRatio;
    protected int mType;
    protected static final Bitmap.Config BITMAP_CONFIG_8888 = Bitmap.Config.ARGB_8888;
    protected static final Bitmap.Config BITMAP_CONFIG_4444 = Bitmap.Config.ARGB_4444;

    static {
        int[] iArr = {-12272794, -11154211, -4491469, -39339, -17596, -12276993};
        COLORS = iArr;
        COLORS_NUMBER = iArr.length;
    }

    public AvatarImageView(Context context) {
        super(context);
        this.mType = 0;
        this.mBgColor = COLORS[0];
        this.mTextColor = -1;
        this.mBoarderColor = -1;
        this.mBoarderSurfaceColor = -1;
        this.mBoarderWidth = 4;
        this.mTextSizeRatio = DEFAULT_TEXT_SIZE_RATIO;
        this.mTextMaskRatio = 0.8f;
        this.mShowBoarder = false;
        this.mText = "";
        this.context = context;
        init();
    }

    public AvatarImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mType = 0;
        this.mBgColor = COLORS[0];
        this.mTextColor = -1;
        this.mBoarderColor = -1;
        this.mBoarderSurfaceColor = -1;
        this.mBoarderWidth = 4;
        this.mTextSizeRatio = DEFAULT_TEXT_SIZE_RATIO;
        this.mTextMaskRatio = 0.8f;
        this.mShowBoarder = false;
        this.mText = "";
        this.context = context;
        initAttr(context, attributeSet);
        init();
    }

    public AvatarImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mType = 0;
        this.mBgColor = COLORS[0];
        this.mTextColor = -1;
        this.mBoarderColor = -1;
        this.mBoarderSurfaceColor = -1;
        this.mBoarderWidth = 4;
        this.mTextSizeRatio = DEFAULT_TEXT_SIZE_RATIO;
        this.mTextMaskRatio = 0.8f;
        this.mShowBoarder = false;
        this.mText = "";
        this.context = context;
        initAttr(context, attributeSet);
        init();
    }

    private void initAttr(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes;
        if (attributeSet == null || (obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.AvatarImageView)) == null) {
            return;
        }
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == R.styleable.AvatarImageView_aiv_TextSizeRatio) {
                this.mTextSizeRatio = obtainStyledAttributes.getFloat(index, DEFAULT_TEXT_SIZE_RATIO);
            } else if (index == R.styleable.AvatarImageView_aiv_TextMaskRatio) {
                this.mTextMaskRatio = obtainStyledAttributes.getFloat(index, 0.8f);
            } else if (index == R.styleable.AvatarImageView_aiv_BoarderWidth) {
                this.mBoarderWidth = obtainStyledAttributes.getDimensionPixelSize(index, 4);
            } else if (index == R.styleable.AvatarImageView_aiv_BoarderColor) {
                this.mBoarderColor = obtainStyledAttributes.getColor(index, -1);
            } else if (index == R.styleable.AvatarImageView_aiv_BoarderSurfaceColor) {
                this.mBoarderSurfaceColor = obtainStyledAttributes.getColor(index, -1);
            } else if (index == R.styleable.AvatarImageView_aiv_TextColor) {
                this.mTextColor = obtainStyledAttributes.getColor(index, -1);
            } else if (index == R.styleable.AvatarImageView_aiv_ShowBoarder) {
                this.mShowBoarder = obtainStyledAttributes.getBoolean(index, false);
            }
        }
        obtainStyledAttributes.recycle();
    }

    private void init() {
        this.mMatrix = new Matrix();
        Paint paint = new Paint();
        this.mPaintTextForeground = paint;
        paint.setColor(this.mTextColor);
        this.mPaintTextForeground.setAntiAlias(true);
        this.mPaintTextForeground.setTextAlign(Paint.Align.CENTER);
        Paint paint2 = new Paint();
        this.mPaintTextBackground = paint2;
        paint2.setAntiAlias(true);
        this.mPaintTextBackground.setStyle(Paint.Style.FILL);
        Paint paint3 = new Paint();
        this.mPaintDraw = paint3;
        paint3.setAntiAlias(true);
        this.mPaintDraw.setStyle(Paint.Style.FILL);
        Paint paint4 = new Paint();
        this.mPaintCircle = paint4;
        paint4.setAntiAlias(true);
        this.mPaintCircle.setStyle(Paint.Style.STROKE);
        this.mPaintCircle.setColor(this.mBoarderColor);
        this.mPaintCircle.setStrokeWidth(this.mBoarderWidth);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = (i - paddingLeft) - getPaddingRight();
        int paddingBottom = (i2 - paddingTop) - getPaddingBottom();
        int i5 = paddingRight < paddingBottom ? paddingRight / 2 : paddingBottom / 2;
        this.mRadius = i5;
        this.mCenterX = paddingLeft + i5;
        this.mCenterY = paddingTop + i5;
        refreshTextSizeConfig();
    }

    protected void refreshTextSizeConfig() {
        this.mPaintTextForeground.setTextSize(this.mTextSizeRatio * 2.0f * this.mRadius);
        this.mFontMetrics = this.mPaintTextForeground.getFontMetrics();
    }

    protected void refreshTextConfig() {
        if (this.mBgColor != this.mPaintTextBackground.getColor()) {
            this.mPaintTextBackground.setColor(this.mBgColor);
        }
        if (this.mTextColor != this.mPaintTextForeground.getColor()) {
            this.mPaintTextForeground.setColor(this.mTextColor);
        }
    }

    public void setTextAndColor(String str, int i) {
        if (this.mType == 1 && stringEqual(str, this.mText) && i == this.mBgColor) {
            return;
        }
        this.mText = str;
        this.mBgColor = i;
        this.mType = 1;
        invalidate();
    }

    public void setTextAndResColor(String str, int i) {
        int color = UIUtils.getColor(this.context, i);
        if (this.mType == 1 && stringEqual(str, this.mText) && color == this.mBgColor) {
            return;
        }
        this.mText = str;
        this.mBgColor = color;
        this.mType = 1;
        invalidate();
    }

    public void setTextColor(int i) {
        if (this.mTextColor != i) {
            this.mTextColor = i;
            this.mPaintTextForeground.setColor(i);
            invalidate();
        }
    }

    public void setTextAndColorSeed(String str, String str2) {
        setTextAndColor(str, getColorBySeed(str2));
    }

    public void setBitmap(Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        if (this.mType == 0 && bitmap == this.mBitmap) {
            return;
        }
        this.mBitmap = bitmap;
        this.mType = 0;
        invalidate();
    }

    public void setDrawable(Drawable drawable) {
        setBitmap(getBitmapFromDrawable(drawable));
    }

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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.mBitmap != null && this.mType == 0) {
            toDrawBitmap(canvas);
        } else if (this.mText != null && this.mType == 1) {
            toDrawText(canvas);
        }
        if (this.mShowBoarder) {
            drawBoarder(canvas);
        }
    }

    protected void toDrawText(Canvas canvas) {
        if (this.mText.length() == 1) {
            drawText(canvas);
        } else {
            drawBitmap(canvas, createClipTextBitmap((int) (this.mRadius / this.mTextMaskRatio)), false);
        }
    }

    protected void toDrawBitmap(Canvas canvas) {
        Bitmap bitmap = this.mBitmap;
        if (bitmap == null) {
            return;
        }
        drawBitmap(canvas, bitmap, true);
    }

    protected void drawBitmap(Canvas canvas, Bitmap bitmap, boolean z) {
        refreshBitmapShaderConfig(bitmap, z);
        this.mPaintDraw.setShader(this.mBitmapShader);
        canvas.drawCircle(this.mCenterX, this.mCenterY, this.mRadius, this.mPaintDraw);
    }

    protected void refreshBitmapShaderConfig(Bitmap bitmap, boolean z) {
        this.mBitmapShader = new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
        this.mMatrix.reset();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (z) {
            float min = (this.mRadius * 2.0f) / Math.min(width, height);
            this.mMatrix.setScale(min, min);
            if (width > height) {
                this.mMatrix.postTranslate(-((((width * min) / 2.0f) - this.mRadius) - getPaddingLeft()), getPaddingTop());
            } else {
                this.mMatrix.postTranslate(getPaddingLeft(), -((((height * min) / 2.0f) - this.mRadius) - getPaddingTop()));
            }
        } else {
            this.mMatrix.postTranslate(-(((width / 2) - this.mRadius) - getPaddingLeft()), -(((height / 2) - this.mRadius) - getPaddingTop()));
        }
        this.mBitmapShader.setLocalMatrix(this.mMatrix);
    }

    protected Bitmap createClipTextBitmap(int i) {
        int i2 = i * 2;
        Bitmap createBitmap = Bitmap.createBitmap(i2, i2, BITMAP_CONFIG_4444);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(this.mBgColor);
        float f = i;
        canvas.drawCircle(f, f, f, paint);
        paint.setTextSize(this.mTextSizeRatio * this.mRadius * 2.0f);
        paint.setColor(this.mTextColor);
        paint.setTextAlign(Paint.Align.CENTER);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        String str = this.mText;
        canvas.drawText(str, 0, str.length(), f, f + (Math.abs(fontMetrics.top + fontMetrics.bottom) / 2.0f), paint);
        return createBitmap;
    }

    protected void drawText(Canvas canvas) {
        refreshTextConfig();
        canvas.drawCircle(this.mCenterX, this.mCenterY, this.mRadius, this.mPaintTextBackground);
        String str = this.mText;
        canvas.drawText(str, 0, str.length(), this.mCenterX, this.mCenterY + (Math.abs(this.mFontMetrics.top + this.mFontMetrics.bottom) / 2.0f), this.mPaintTextForeground);
    }

    protected void drawBoarder(Canvas canvas) {
        canvas.drawCircle(this.mCenterX, this.mCenterY, this.mRadius - (this.mBoarderWidth / 2), this.mPaintCircle);
    }

    public int getColorBySeed(String str) {
        if (IsStringUtil.isEmpty(str)) {
            return COLORS[0];
        }
        return COLORS[Math.abs(str.hashCode() % COLORS_NUMBER)];
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        setDrawable(drawable);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            setDrawable(getContext().getDrawable(i));
        } else {
            setDrawable(getContext().getResources().getDrawable(i));
        }
    }

    protected boolean stringEqual(String str, String str2) {
        return str == null ? str2 == null : str2 != null && str.equals(str2);
    }
}