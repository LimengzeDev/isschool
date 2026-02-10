package cn.jiguang.ci;

import android.content.Context;
import org.json.JSONObject;

public class b extends j {
    private int a;
    private String b;
    private String c;
    private int d;

    public b(Context context, String str) {
        super(context, str);
        this.b = "";
        this.c = "";
        this.a = !cn.jiguang.bt.b.a ? 1 : 0;
    }

    public void b(int i) {
        this.d = i;
    }

    public void b(String str) {
        this.b = str;
    }

    public void c(String str) {
        this.c = str;
    }

    @Override // cn.jiguang.ci.j
    JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_foreground", this.a);
        jSONObject.put("tcp_id", this.b);
        jSONObject.put(com.alipay.sdk.cons.c.f, this.c);
        jSONObject.put("port", this.d);
        return jSONObject;
    }
}