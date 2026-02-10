package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class p {
    private static volatile p a;

    /* renamed from: a  reason: collision with other field name */
    private Context f93a;

    /* renamed from: a  reason: collision with other field name */
    private List<n> f94a = new ArrayList();

    private p(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f93a = applicationContext;
        if (applicationContext == null) {
            this.f93a = context;
        }
    }

    public static p a(Context context) {
        if (a == null) {
            synchronized (p.class) {
                if (a == null) {
                    a = new p(context);
                }
            }
        }
        return a;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m70a(String str) {
        synchronized (this.f94a) {
            n nVar = new n();
            nVar.a = 0;
            nVar.f91a = str;
            if (this.f94a.contains(nVar)) {
                this.f94a.remove(nVar);
            }
            this.f94a.add(nVar);
        }
    }

    public void b(String str) {
        synchronized (this.f94a) {
            n nVar = new n();
            nVar.f91a = str;
            if (this.f94a.contains(nVar)) {
                Iterator<n> it = this.f94a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    n next = it.next();
                    if (nVar.equals(next)) {
                        nVar = next;
                        break;
                    }
                }
            }
            nVar.a++;
            this.f94a.remove(nVar);
            this.f94a.add(nVar);
        }
    }

    public int a(String str) {
        synchronized (this.f94a) {
            n nVar = new n();
            nVar.f91a = str;
            if (this.f94a.contains(nVar)) {
                for (n nVar2 : this.f94a) {
                    if (nVar2.equals(nVar)) {
                        return nVar2.a;
                    }
                }
            }
            return 0;
        }
    }

    public void c(String str) {
        synchronized (this.f94a) {
            n nVar = new n();
            nVar.f91a = str;
            if (this.f94a.contains(nVar)) {
                this.f94a.remove(nVar);
            }
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m71a(String str) {
        synchronized (this.f94a) {
            n nVar = new n();
            nVar.f91a = str;
            return this.f94a.contains(nVar);
        }
    }

    public synchronized String a(v vVar) {
        return this.f93a.getSharedPreferences("mipush_extra", 0).getString(vVar.name(), "");
    }

    public synchronized void a(v vVar, String str) {
        SharedPreferences sharedPreferences = this.f93a.getSharedPreferences("mipush_extra", 0);
        sharedPreferences.edit().putString(vVar.name(), str).apply();
    }
}