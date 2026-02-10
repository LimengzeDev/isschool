package cn.jiguang.ch;

import android.content.Context;
import cn.jiguang.bq.d;
import com.example.is.utils.ui.badge.shortcutbadger.impl.NewHtcHomeBadger;
import org.json.JSONObject;

public class c extends cn.jiguang.cg.a {
    private String a;

    public c(Context context, String str) {
        super(context, str);
    }

    @Override // cn.jiguang.cg.a
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk_type", this.a);
            jSONObject.put(NewHtcHomeBadger.COUNT, 1);
        } catch (Throwable th) {
            d.i("ExceptMonitor", "build getExtraJson data failed, " + th.getMessage());
        }
        return jSONObject;
    }

    public void a(String str) {
        this.a = str;
    }

    @Override // cn.jiguang.cg.a
    public JSONObject b() {
        return super.b();
    }

    @Override // cn.jiguang.cg.a
    public String c() {
        return super.c();
    }
}