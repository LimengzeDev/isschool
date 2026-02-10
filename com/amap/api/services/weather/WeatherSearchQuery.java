package com.amap.api.services.weather;

import com.amap.api.col.s.i;

public class WeatherSearchQuery implements Cloneable {
    public static final int WEATHER_TYPE_FORECAST = 2;
    public static final int WEATHER_TYPE_LIVE = 1;
    private String a;
    private int b;

    public WeatherSearchQuery(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public WeatherSearchQuery() {
        this.b = 1;
    }

    public String getCity() {
        return this.a;
    }

    public int getType() {
        return this.b;
    }

    /* renamed from: clone */
    public WeatherSearchQuery m27clone() {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            i.a(e, "WeatherSearchQuery", "clone");
        }
        return new WeatherSearchQuery(this.a, this.b);
    }
}