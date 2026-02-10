package com.xiaomi.push;

import java.util.HashMap;
import java.util.Map;

public class at {
    public int a;

    /* renamed from: a  reason: collision with other field name */
    public String f159a;

    /* renamed from: a  reason: collision with other field name */
    public Map<String, String> f160a = new HashMap();

    public String toString() {
        return String.format("resCode = %1$d, headers = %2$s, response = %3$s", Integer.valueOf(this.a), this.f160a.toString(), this.f159a);
    }

    public String a() {
        return this.f159a;
    }
}