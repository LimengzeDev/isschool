package com.amap.api.col.s;

import android.content.Context;

/* compiled from: WeatherSearchHandler.java */
abstract class as<T, V> extends b<T, V> {
    public as(Context context, T t) {
        super(context, t);
    }

    public final T c_() {
        return this.b;
    }

    @Override // com.amap.api.col.s.dd
    public String h() {
        return h.a() + "/weather/weatherInfo?";
    }
}