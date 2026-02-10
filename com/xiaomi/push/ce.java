package com.xiaomi.push;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
public class ce {
    private String a;

    /* renamed from: a  reason: collision with other field name */
    private final ArrayList<cd> f216a = new ArrayList<>();

    public ce(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the host is empty");
        }
        this.a = str;
    }

    public ce() {
    }

    public synchronized void a(cd cdVar) {
        int i = 0;
        while (true) {
            if (i >= this.f216a.size()) {
                break;
            } else if (this.f216a.get(i).a(cdVar)) {
                this.f216a.set(i, cdVar);
                break;
            } else {
                i++;
            }
        }
        if (i >= this.f216a.size()) {
            this.f216a.add(cdVar);
        }
    }

    public synchronized cd a() {
        for (int size = this.f216a.size() - 1; size >= 0; size--) {
            cd cdVar = this.f216a.get(size);
            if (cdVar.m187a()) {
                ch.a().m198a(cdVar.a());
                return cdVar;
            }
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append("\n");
        Iterator<cd> it = this.f216a.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
        }
        return sb.toString();
    }

    /* renamed from: a  reason: collision with other method in class */
    public ArrayList<cd> m189a() {
        return this.f216a;
    }

    public synchronized void a(boolean z) {
        for (int size = this.f216a.size() - 1; size >= 0; size--) {
            cd cdVar = this.f216a.get(size);
            if (z) {
                if (cdVar.c()) {
                    this.f216a.remove(size);
                }
            } else if (!cdVar.b()) {
                this.f216a.remove(size);
            }
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m188a() {
        return this.a;
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized JSONObject m190a() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put("host", this.a);
        JSONArray jSONArray = new JSONArray();
        Iterator<cd> it = this.f216a.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().m185a());
        }
        jSONObject.put("fbs", jSONArray);
        return jSONObject;
    }

    public synchronized ce a(JSONObject jSONObject) {
        this.a = jSONObject.getString("host");
        JSONArray jSONArray = jSONObject.getJSONArray("fbs");
        for (int i = 0; i < jSONArray.length(); i++) {
            this.f216a.add(new cd(this.a).a(jSONArray.getJSONObject(i)));
        }
        return this;
    }
}