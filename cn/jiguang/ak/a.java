package cn.jiguang.ak;

import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.X509TrustManager;

public class a {
    private String a;
    private Map<String, String> d;
    private Object f;
    private boolean g;
    private boolean h;
    private boolean i;
    private X509TrustManager m;
    private boolean n;
    private HostnameVerifier o;
    private boolean j = true;
    private boolean k = false;
    private boolean l = false;
    private int b = -1;
    private int c = -1;
    private Map<String, String> e = new HashMap();

    public a(String str) {
        this.a = str;
    }

    public String a() {
        return this.a;
    }

    public void a(Object obj) {
        this.f = obj;
    }

    public void a(String str, String str2) {
        this.e.put(str, str2);
    }

    public int b() {
        return this.b;
    }

    public int c() {
        return this.c;
    }

    public Object d() {
        return this.f;
    }

    public boolean e() {
        return this.g;
    }

    public boolean f() {
        return this.h;
    }

    public boolean g() {
        return this.i;
    }

    public boolean h() {
        return this.l;
    }

    public X509TrustManager i() {
        return this.m;
    }

    public boolean j() {
        return this.n;
    }

    public HostnameVerifier k() {
        return this.o;
    }

    public Map<String, String> l() {
        return this.d;
    }

    public Map<String, String> m() {
        return this.e;
    }

    public boolean n() {
        return this.j;
    }

    public boolean o() {
        return this.k;
    }
}