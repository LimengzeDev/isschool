package com.xiaomi.push;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.widget.RemoteViews;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public abstract class dy extends dw {
    private int a;

    /* renamed from: a  reason: collision with other field name */
    protected Bitmap f371a;

    /* renamed from: a  reason: collision with other field name */
    private RemoteViews f372a;

    /* renamed from: a  reason: collision with other field name */
    protected CharSequence f373a;

    /* renamed from: a  reason: collision with other field name */
    private String f374a;

    /* renamed from: a  reason: collision with other field name */
    private ArrayList<Notification.Action> f375a;

    /* renamed from: a  reason: collision with other field name */
    protected Map<String, String> f376a;

    /* renamed from: a  reason: collision with other field name */
    private boolean f377a;
    private int b;

    /* renamed from: b  reason: collision with other field name */
    protected CharSequence f378b;

    /* renamed from: b  reason: collision with other field name */
    private boolean f379b;

    /* renamed from: a  reason: collision with other method in class */
    protected abstract String mo333a();

    protected void a(int i, Notification.Action action) {
    }

    /* renamed from: a */
    protected abstract boolean mo327a();

    protected abstract String b();

    public dy(Context context, String str) {
        this(context, 0, str);
    }

    public dy(Context context, int i, String str) {
        super(context);
        this.f375a = new ArrayList<>();
        this.b = 0;
        this.f374a = str;
        this.a = i;
        m329c();
    }

    @Override // android.app.Notification.Builder
    /* renamed from: a */
    public dy setContentTitle(CharSequence charSequence) {
        this.f373a = charSequence;
        return this;
    }

    @Override // android.app.Notification.Builder
    /* renamed from: b */
    public dy setContentText(CharSequence charSequence) {
        this.f378b = charSequence;
        return this;
    }

    @Override // android.app.Notification.Builder
    /* renamed from: a */
    public dy setLargeIcon(Bitmap bitmap) {
        this.f371a = bitmap;
        return this;
    }

    @Override // com.xiaomi.push.dw
    public dw a(Map<String, String> map) {
        this.f376a = map;
        return this;
    }

    @Override // android.app.Notification.Builder
    /* renamed from: a */
    public dy addAction(int i, CharSequence charSequence, PendingIntent pendingIntent) {
        addAction(new Notification.Action(i, charSequence, pendingIntent));
        return this;
    }

    @Override // android.app.Notification.Builder
    /* renamed from: a */
    public dy addAction(Notification.Action action) {
        if (action != null) {
            this.f375a.add(action);
        }
        int i = this.b;
        this.b = i + 1;
        a(i, action);
        return this;
    }

    /* renamed from: c  reason: collision with other method in class */
    private boolean m330c() {
        Map<String, String> map = this.f376a;
        return map != null && Boolean.parseBoolean(map.get("custom_builder_set_title"));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xiaomi.push.dw
    /* renamed from: a */
    public void mo326a() {
        super.mo326a();
        Bundle bundle = new Bundle();
        if (m331d()) {
            bundle.putBoolean("mipush.customCopyLayout", this.f379b);
        } else {
            bundle.putBoolean("mipush.customCopyLayout", false);
        }
        bundle.putBoolean("miui.customHeight", false);
        bundle.putBoolean("mipush.customNotification", true);
        bundle.putInt("mipush.customLargeIconId", a("large_icon"));
        if (this.f375a.size() > 0) {
            Notification.Action[] actionArr = new Notification.Action[this.f375a.size()];
            this.f375a.toArray(actionArr);
            bundle.putParcelableArray("mipush.customActions", actionArr);
        }
        if (m330c() || !com.xiaomi.push.service.ag.m656a(a().getContentResolver())) {
            d();
        } else {
            bundle.putCharSequence("mipush.customTitle", this.f373a);
            bundle.putCharSequence("mipush.customContent", this.f378b);
        }
        addExtras(bundle);
    }

    /* renamed from: c  reason: collision with other method in class */
    private void m329c() {
        int a = a(a().getResources(), c(), "layout", a().getPackageName());
        if (a != 0) {
            this.f372a = new RemoteViews(a().getPackageName(), a);
            this.f377a = mo327a();
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m14a("create RemoteViews failed, no such layout resource was found");
    }

    /* renamed from: b  reason: collision with other method in class */
    protected final void m335b() {
        super.setContentTitle(this.f373a);
        super.setContentText(this.f378b);
        Bitmap bitmap = this.f371a;
        if (bitmap != null) {
            super.setLargeIcon(bitmap);
        }
    }

    private void d() {
        super.setContentTitle(this.f373a);
        super.setContentText(this.f378b);
    }

    private String c() {
        boolean e = e();
        this.f379b = e;
        return e ? b() : mo333a();
    }

    /* renamed from: a  reason: collision with other method in class */
    public final RemoteViews m332a() {
        return this.f372a;
    }

    /* renamed from: b  reason: collision with other method in class */
    protected final boolean m336b() {
        return this.f377a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(int i) {
        Bitmap a = a();
        if (a != null) {
            m332a().setImageViewBitmap(i, a);
            return;
        }
        int b = g.b(a(), this.f374a);
        if (b != 0) {
            m332a().setImageViewResource(i, b);
        }
    }

    private Bitmap a() {
        return com.xiaomi.push.service.x.a(g.m411a(a(), this.f374a));
    }

    /* renamed from: d  reason: collision with other method in class */
    private boolean m331d() {
        return (TextUtils.isEmpty(b()) || TextUtils.isEmpty(this.f374a)) ? false : true;
    }

    private boolean e() {
        return m331d() && f();
    }

    private boolean f() {
        List<StatusBarNotification> m654b;
        if (Build.VERSION.SDK_INT >= 20 && (m654b = com.xiaomi.push.service.af.a(a(), this.f374a).m654b()) != null && !m654b.isEmpty()) {
            for (StatusBarNotification statusBarNotification : m654b) {
                if (statusBarNotification.getId() == this.a) {
                    Notification notification = statusBarNotification.getNotification();
                    if (notification == null) {
                        return false;
                    }
                    return !notification.extras.getBoolean("mipush.customCopyLayout", true);
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int a(float f) {
        return (int) ((f * a().getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Bitmap a(Bitmap bitmap, float f) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        canvas.drawRoundRect(new RectF(rect), f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    /* renamed from: a  reason: collision with other method in class */
    protected final boolean m334a(int i) {
        return ((((double) Color.red(i)) * 0.299d) + (((double) Color.green(i)) * 0.587d)) + (((double) Color.blue(i)) * 0.114d) < 192.0d;
    }
}