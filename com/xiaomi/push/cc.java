package com.xiaomi.push;

import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import org.json.JSONObject;

public class cc {
    private int a;

    /* renamed from: a  reason: collision with other field name */
    private long f210a;

    /* renamed from: a  reason: collision with other field name */
    private String f211a;
    private long b;
    private long c;

    public cc() {
        this(0, 0L, 0L, null);
    }

    public cc(int i, long j, long j2, Exception exc) {
        this.a = i;
        this.f210a = j;
        this.c = j2;
        this.b = System.currentTimeMillis();
        if (exc != null) {
            this.f211a = exc.getClass().getSimpleName();
        }
    }

    public int a() {
        return this.a;
    }

    /* renamed from: a  reason: collision with other method in class */
    public JSONObject m183a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cost", this.f210a);
        jSONObject.put("size", this.c);
        jSONObject.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, this.b);
        jSONObject.put("wt", this.a);
        jSONObject.put("expt", this.f211a);
        return jSONObject;
    }

    public cc a(JSONObject jSONObject) {
        this.f210a = jSONObject.getLong("cost");
        this.c = jSONObject.getLong("size");
        this.b = jSONObject.getLong(TimeDisplaySetting.TIME_DISPLAY_SETTING);
        this.a = jSONObject.getInt("wt");
        this.f211a = jSONObject.optString("expt");
        return this;
    }
}