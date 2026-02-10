package com.xiaomi.push;

import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
public class ck implements Comparable<ck> {
    protected int a;

    /* renamed from: a  reason: collision with other field name */
    private long f230a;

    /* renamed from: a  reason: collision with other field name */
    String f231a;

    /* renamed from: a  reason: collision with other field name */
    private final LinkedList<cc> f232a;

    public ck() {
        this(null, 0);
    }

    public ck(String str) {
        this(str, 0);
    }

    public ck(String str, int i) {
        this.f232a = new LinkedList<>();
        this.f230a = 0L;
        this.f231a = str;
        this.a = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public synchronized void a(cc ccVar) {
        if (ccVar != null) {
            this.f232a.add(ccVar);
            int a = ccVar.a();
            if (a > 0) {
                this.a += ccVar.a();
            } else {
                int i = 0;
                for (int size = this.f232a.size() - 1; size >= 0 && this.f232a.get(size).a() < 0; size--) {
                    i++;
                }
                this.a += a * i;
            }
            if (this.f232a.size() > 30) {
                this.a -= this.f232a.remove().a();
            }
        }
    }

    public String toString() {
        return this.f231a + Constants.COLON_SEPARATOR + this.a;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(ck ckVar) {
        if (ckVar == null) {
            return 1;
        }
        return ckVar.a - this.a;
    }

    public synchronized JSONObject a() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put("tt", this.f230a);
        jSONObject.put("wt", this.a);
        jSONObject.put("host", this.f231a);
        JSONArray jSONArray = new JSONArray();
        Iterator<cc> it = this.f232a.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().m183a());
        }
        jSONObject.put("ah", jSONArray);
        return jSONObject;
    }

    public synchronized ck a(JSONObject jSONObject) {
        this.f230a = jSONObject.getLong("tt");
        this.a = jSONObject.getInt("wt");
        this.f231a = jSONObject.getString("host");
        JSONArray jSONArray = jSONObject.getJSONArray("ah");
        for (int i = 0; i < jSONArray.length(); i++) {
            this.f232a.add(new cc().a(jSONArray.getJSONObject(i)));
        }
        return this;
    }
}