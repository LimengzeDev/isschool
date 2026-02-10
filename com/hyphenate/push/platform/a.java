package com.hyphenate.push.platform;

import android.content.Context;
import com.hyphenate.push.EMPushConfig;
import com.hyphenate.push.EMPushType;
import com.hyphenate.push.PushListener;

public abstract class a {
    private static final String a = "IPush";
    private String b;

    public String a() {
        return this.b;
    }

    public abstract String a(EMPushConfig eMPushConfig);

    public void a(Context context) {
        b(context);
    }

    public void a(Context context, EMPushConfig eMPushConfig, PushListener pushListener) {
        this.b = a(eMPushConfig);
        b(context, eMPushConfig, pushListener);
    }

    public abstract EMPushType b();

    public abstract void b(Context context);

    public abstract void b(Context context, EMPushConfig eMPushConfig, PushListener pushListener);
}