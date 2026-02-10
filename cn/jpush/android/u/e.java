package cn.jpush.android.u;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import cn.jpush.android.ad.g;
import cn.jpush.android.ad.m;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.helper.Logger;
import org.json.JSONArray;
import org.json.JSONObject;

public abstract class e extends b {
    protected View f;

    public e(Context context, cn.jpush.android.t.a aVar, cn.jpush.android.d.d dVar, int i) {
        super(context, aVar, dVar, i);
    }

    private void a(int i, boolean z) {
        a(i != 1 ? i != 2 ? -1L : z ? 4002L : 4001L : z ? 4004L : 4003L);
    }

    private void a(long j) {
        Logger.d("BaseInAppWrapper", "report code=" + j);
        if (j > 0) {
            cn.jpush.android.helper.c.a(this.d, this.b.d, j, 4);
        }
    }

    private void d(int i) {
        a(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? -1L : 4013L : 4014L : 4012L : 4011L : 4000L);
    }

    private int e(int i) {
        if (i != 2) {
            return i != 3 ? 17 : 5;
        }
        return 3;
    }

    public View a(String str) {
        int identifier = this.d.getResources().getIdentifier(str, "layout", this.d.getPackageName());
        if (identifier <= 0) {
            throw new IllegalArgumentException("\"" + str + ".xml\" not found,please check res-layout file!!");
        }
        View inflate = LayoutInflater.from(this.d).inflate(identifier, (ViewGroup) null);
        if (inflate != null) {
            return inflate;
        }
        throw new IllegalArgumentException("\"" + str + ".xml\" not found,please check res-layout file!!");
    }

    protected abstract void a();

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(int i, String str, int i2) {
        if (i == 1 || i == 2) {
            cn.jpush.android.k.a.a(this.d, this.b);
            cn.jpush.android.x.b.a(this.d, JPushInterface.ACTION_IN_APP_MSG_CLICK, this.b, (Intent) null, str);
            a(i, g.a().a(this.d, -1, str, (String) null, (String) null));
        }
        if (this.a != null) {
            this.a.a(this.d, e(), this.b);
        }
        d(i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(ImageView imageView, String str, JSONObject jSONObject, final int i, int i2, int i3) {
        try {
            if (!TextUtils.isEmpty(str)) {
                imageView.setImageBitmap(cn.jpush.android.ad.e.a(str, i2, i3));
            }
            if (jSONObject != null) {
                final int optInt = jSONObject.optInt(com.alipay.sdk.packet.e.p);
                final String optString = jSONObject.optString("action");
                imageView.setOnClickListener(new View.OnClickListener() { // from class: cn.jpush.android.u.e.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        e.this.a(optInt, optString, i);
                    }
                });
            }
        } catch (Throwable th) {
            Logger.d("BaseInAppWrapper", "native updateImage throwable=" + th);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(TextView textView) {
        String charSequence = textView.getText().toString();
        int b = m.b(charSequence);
        if (b <= 1) {
            this.a.a(this.d, this.f, this.b);
            return;
        }
        textView.setText(charSequence.replace("" + b, "" + (b - 1)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(TextView textView, JSONObject jSONObject, final int i) {
        JSONObject optJSONObject;
        JSONArray optJSONArray;
        try {
            String optString = jSONObject.optString("text");
            if (jSONObject.has("duration")) {
                textView.setText((jSONObject.optInt("duration") / 1000) + "s" + optString);
            } else {
                textView.setText(optString);
            }
            if (jSONObject.has("style") && (optJSONArray = jSONObject.optJSONArray("style")) != null && optJSONArray.length() == 4) {
                if (optJSONArray.optInt(0) == 1) {
                    textView.setTypeface(Typeface.DEFAULT_BOLD);
                }
                int optInt = optJSONArray.optInt(1);
                if (optInt > 0) {
                    textView.setTextSize(optInt);
                }
                int optInt2 = optJSONArray.optInt(2);
                if (optInt2 > 0) {
                    textView.setGravity(e(optInt2));
                }
                String optString2 = optJSONArray.optString(3);
                if (!TextUtils.isEmpty(optString2) && optString2.startsWith("#")) {
                    textView.setTextColor(Color.parseColor(optString2));
                }
            }
            if (jSONObject.has("click") && (optJSONObject = jSONObject.optJSONObject("click")) != null) {
                final int optInt3 = optJSONObject.optInt(com.alipay.sdk.packet.e.p);
                final String optString3 = optJSONObject.optString("action");
                textView.setOnClickListener(new View.OnClickListener() { // from class: cn.jpush.android.u.e.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        e.this.a(optInt3, optString3, i);
                    }
                });
            }
            if (jSONObject.has("bg_color")) {
                String optString4 = jSONObject.optString("bg_color");
                if (TextUtils.isEmpty(optString4) || !optString4.startsWith("#")) {
                    return;
                }
                ((GradientDrawable) textView.getBackground()).setColor(Color.parseColor(optString4));
            }
        } catch (Throwable th) {
            Logger.d("BaseInAppWrapper", "native updateTextView throwable=" + th);
        }
    }

    public final <T extends View> T b(String str) {
        int identifier = this.d.getResources().getIdentifier(str, "id", this.d.getPackageName());
        if (identifier <= 0) {
            throw new IllegalArgumentException("view id=\"" + str + "\" not found, check layout.xml or not confused keep it");
        }
        T t = (T) this.f.findViewById(identifier);
        if (t != null) {
            return t;
        }
        throw new IllegalArgumentException("view id=\"" + str + "\" not found, check layout.xml or not confused keep it");
    }

    protected abstract String b();

    @Override // cn.jpush.android.u.b
    public View e() {
        return this.f;
    }

    @Override // cn.jpush.android.u.b
    public boolean f() {
        long j;
        try {
            this.f = a(b());
        } catch (Throwable th) {
            Logger.ke("BaseInAppWrapper", "inflateLayout throwable " + th.getMessage());
            j = 3013;
        }
        try {
            a();
            return true;
        } catch (Throwable th2) {
            Logger.ke("BaseInAppWrapper", "findViewByName throwable =" + th2.getMessage());
            j = 3014;
            a(j);
            return false;
        }
    }

    @Override // cn.jpush.android.u.b
    public void g() {
    }
}