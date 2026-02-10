package com.xiaomi.push;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.tencent.smtt.sdk.WebView;
import com.tencent.tbs.reader.ITbsReader;

public class dv extends dy {
    private int a;
    private Bitmap b;
    private Bitmap c;

    @Override // com.xiaomi.push.dy, android.app.Notification.Builder
    /* renamed from: a */
    public dy setLargeIcon(Bitmap bitmap) {
        return this;
    }

    @Override // com.xiaomi.push.dy
    /* renamed from: a */
    protected String mo333a() {
        return "notification_banner";
    }

    @Override // com.xiaomi.push.dy
    protected String b() {
        return null;
    }

    public dv(Context context, String str) {
        super(context, str);
        this.a = ITbsReader.READER_MENU_ID_OPEN_THIRDPARTY;
    }

    @Override // com.xiaomi.push.dy
    /* renamed from: a  reason: collision with other method in class */
    protected boolean mo327a() {
        if (j.m590a()) {
            Resources resources = mo333a().getResources();
            String packageName = mo333a().getPackageName();
            return (a(mo333a().getResources(), "bg", "id", mo333a().getPackageName()) == 0 || a(resources, "icon", "id", packageName) == 0 || a(resources, "title", "id", packageName) == 0 || j.a(mo333a()) < 9) ? false : true;
        }
        return false;
    }

    @Override // com.xiaomi.push.dy
    public dv a(Bitmap bitmap) {
        if (b() && bitmap != null) {
            if (bitmap.getWidth() == 984 && 184 <= bitmap.getHeight() && bitmap.getHeight() <= 1678) {
                this.b = bitmap;
            } else {
                com.xiaomi.channel.commonutils.logger.b.m14a("colorful notification banner image resolution error, must belong to [984*184, 984*1678]");
            }
        }
        return this;
    }

    public dv b(Bitmap bitmap) {
        if (b() && bitmap != null) {
            this.c = bitmap;
        }
        return this;
    }

    @Override // com.xiaomi.push.dw
    /* renamed from: a */
    public dv mo328a(String str) {
        if (b() && !TextUtils.isEmpty(str)) {
            try {
                this.a = Color.parseColor(str);
            } catch (Exception unused) {
                com.xiaomi.channel.commonutils.logger.b.m14a("parse banner notification image text color error");
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.dy, com.xiaomi.push.dw
    /* renamed from: a  reason: collision with other method in class */
    public void mo326a() {
        if (b() && this.b != null) {
            super.mo326a();
            Resources resources = mo333a().getResources();
            String packageName = mo333a().getPackageName();
            int a = a(resources, "bg", "id", packageName);
            if (j.a(mo333a()) >= 10) {
                mo333a().setImageViewBitmap(a, a(this.b, 30.0f));
            } else {
                mo333a().setImageViewBitmap(a, this.b);
            }
            int a2 = a(resources, "icon", "id", packageName);
            if (this.c != null) {
                mo333a().setImageViewBitmap(a2, this.c);
            } else {
                a(a2);
            }
            int a3 = a(resources, "title", "id", packageName);
            mo333a().setTextViewText(a3, this.f373a);
            if (this.f376a != null && this.a == 16777216) {
                mo328a(this.f376a.get("notification_image_text_color"));
            }
            RemoteViews a4 = mo333a();
            int i = this.a;
            a4.setTextColor(a3, (i == 16777216 || !a(i)) ? -1 : WebView.NIGHT_MODE_COLOR);
            setCustomContentView(mo333a());
            Bundle bundle = new Bundle();
            bundle.putBoolean("miui.customHeight", true);
            addExtras(bundle);
            return;
        }
        b();
    }
}