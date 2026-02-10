package com.xiaomi.push;

import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.neutral.netsdk.SDKError;
import com.tencent.smtt.sdk.WebView;
import com.tencent.tbs.reader.ITbsReader;

public class dx extends dy {
    private int a;

    /* renamed from: a  reason: collision with other field name */
    private PendingIntent f368a;
    private int b;

    /* renamed from: b  reason: collision with other field name */
    private Bitmap f369b;
    private int c;

    /* renamed from: c  reason: collision with other field name */
    private CharSequence f370c;

    @Override // com.xiaomi.push.dy
    /* renamed from: a */
    protected String mo333a() {
        return "notification_colorful";
    }

    @Override // com.xiaomi.push.dy
    protected String b() {
        return "notification_colorful_copy";
    }

    public dx(Context context, int i, String str) {
        super(context, i, str);
        this.a = ITbsReader.READER_MENU_ID_OPEN_THIRDPARTY;
        this.b = ITbsReader.READER_MENU_ID_OPEN_THIRDPARTY;
        this.c = ITbsReader.READER_MENU_ID_OPEN_THIRDPARTY;
    }

    @Override // com.xiaomi.push.dy
    /* renamed from: a */
    protected boolean mo327a() {
        if (j.m590a()) {
            Resources resources = mo333a().getResources();
            String packageName = mo333a().getPackageName();
            return (a(resources, "icon", "id", packageName) == 0 || a(resources, "title", "id", packageName) == 0 || a(resources, "content", "id", packageName) == 0) ? false : true;
        }
        return false;
    }

    public dx a(CharSequence charSequence, PendingIntent pendingIntent) {
        if (b()) {
            super.addAction(0, charSequence, pendingIntent);
            this.f370c = charSequence;
            this.f368a = pendingIntent;
        }
        return this;
    }

    @Override // com.xiaomi.push.dw
    /* renamed from: a */
    public dx mo328a(String str) {
        if (b() && !TextUtils.isEmpty(str)) {
            try {
                this.b = Color.parseColor(str);
            } catch (Exception unused) {
                com.xiaomi.channel.commonutils.logger.b.m14a("parse colorful notification button bg color error");
            }
        }
        return this;
    }

    public dx b(String str) {
        if (b() && !TextUtils.isEmpty(str)) {
            try {
                this.a = Color.parseColor(str);
            } catch (Exception unused) {
                com.xiaomi.channel.commonutils.logger.b.m14a("parse colorful notification bg color error");
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.dy
    public dx a(Bitmap bitmap) {
        if (b() && bitmap != null) {
            if (bitmap.getWidth() == 984 && bitmap.getHeight() >= 177 && bitmap.getHeight() <= 207) {
                this.f369b = bitmap;
            } else {
                com.xiaomi.channel.commonutils.logger.b.m14a("colorful notification bg image resolution error, must [984*177, 984*207]");
            }
        }
        return this;
    }

    public dx c(String str) {
        if (b() && !TextUtils.isEmpty(str)) {
            try {
                this.c = Color.parseColor(str);
            } catch (Exception unused) {
                com.xiaomi.channel.commonutils.logger.b.m14a("parse colorful notification image text color error");
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.dy, com.xiaomi.push.dw
    /* renamed from: a */
    public void mo326a() {
        if (b()) {
            super.mo326a();
            Resources resources = mo333a().getResources();
            String packageName = mo333a().getPackageName();
            int a = a(resources, "icon", "id", packageName);
            if (this.f371a == null) {
                a(a);
            } else {
                mo333a().setImageViewBitmap(a, this.f371a);
            }
            int a2 = a(resources, "title", "id", packageName);
            int a3 = a(resources, "content", "id", packageName);
            mo333a().setTextViewText(a2, this.f373a);
            mo333a().setTextViewText(a3, this.f378b);
            if (!TextUtils.isEmpty(this.f370c)) {
                int a4 = a(resources, "buttonContainer", "id", packageName);
                int a5 = a(resources, "button", "id", packageName);
                int a6 = a(resources, "buttonBg", "id", packageName);
                mo333a().setViewVisibility(a4, 0);
                mo333a().setTextViewText(a5, this.f370c);
                mo333a().setOnClickPendingIntent(a4, this.f368a);
                if (this.b != 16777216) {
                    int a7 = a(70.0f);
                    int a8 = a(29.0f);
                    mo333a().setImageViewBitmap(a6, com.xiaomi.push.service.x.a(a(this.b, a7, a8, a8 / 2.0f)));
                    mo333a().setTextColor(a5, a(this.b) ? -1 : WebView.NIGHT_MODE_COLOR);
                }
            }
            int a9 = a(resources, "bg", "id", packageName);
            int a10 = a(resources, "container", "id", packageName);
            if (this.a != 16777216) {
                if (j.a(mo333a()) >= 10) {
                    mo333a().setImageViewBitmap(a9, com.xiaomi.push.service.x.a(a(this.a, SDKError.NET_DVR_ERR_CLOSE_WINDOWS, 192, 30.0f)));
                } else {
                    mo333a().setImageViewBitmap(a9, com.xiaomi.push.service.x.a(a(this.a, SDKError.NET_DVR_ERR_CLOSE_WINDOWS, 192, 0.0f)));
                }
                a(mo333a(), a10, a2, a3, a(this.a));
            } else if (this.f369b != null) {
                if (j.a(mo333a()) >= 10) {
                    mo333a().setImageViewBitmap(a9, a(this.f369b, 30.0f));
                } else {
                    mo333a().setImageViewBitmap(a9, this.f369b);
                }
                if (this.f376a != null && this.c == 16777216) {
                    c(this.f376a.get("notification_image_text_color"));
                }
                int i = this.c;
                a(mo333a(), a10, a2, a3, i == 16777216 || !a(i));
            } else if (Build.VERSION.SDK_INT >= 24) {
                mo333a().setViewVisibility(a, 8);
                mo333a().setViewVisibility(a9, 8);
                try {
                    ax.a((Object) this, "setStyle", s.a(mo333a(), "android.app.Notification$DecoratedCustomViewStyle").getConstructor(new Class[0]).newInstance(new Object[0]));
                } catch (Exception unused) {
                    com.xiaomi.channel.commonutils.logger.b.m14a("load class DecoratedCustomViewStyle failed");
                }
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("miui.customHeight", true);
            addExtras(bundle);
            setCustomContentView(mo333a());
            return;
        }
        b();
    }

    private void a(RemoteViews remoteViews, int i, int i2, int i3, boolean z) {
        int a = a(6.0f);
        remoteViews.setViewPadding(i, a, 0, a, 0);
        if (z) {
            remoteViews.setTextColor(i2, -1);
            remoteViews.setTextColor(i3, -1);
            return;
        }
        remoteViews.setTextColor(i2, WebView.NIGHT_MODE_COLOR);
        remoteViews.setTextColor(i3, WebView.NIGHT_MODE_COLOR);
    }

    private Drawable a(int i, int i2, int i3, float f) {
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setShape(new RoundRectShape(new float[]{f, f, f, f, f, f, f, f}, null, null));
        shapeDrawable.getPaint().setColor(i);
        shapeDrawable.getPaint().setStyle(Paint.Style.FILL);
        shapeDrawable.setIntrinsicWidth(i2);
        shapeDrawable.setIntrinsicHeight(i3);
        return shapeDrawable;
    }
}