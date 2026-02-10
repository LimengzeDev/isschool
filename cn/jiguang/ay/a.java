package cn.jiguang.ay;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.api.ReportCallBack;

public class a implements ReportCallBack {
    private Context a;
    private String b;
    private String c;

    public a(Context context, String str, String str2) {
        this.a = context;
        this.b = str;
        this.c = str2;
    }

    @Override // cn.jiguang.api.ReportCallBack
    public void onFinish(int i) {
        cn.jiguang.w.a.b("DeviceReport", "report finish code:" + i);
        if (i != 0) {
            return;
        }
        cn.jiguang.ah.c.h(this.a, this.c);
        if (TextUtils.isEmpty(this.b)) {
            return;
        }
        cn.jiguang.ah.c.u(this.a, this.b);
    }
}