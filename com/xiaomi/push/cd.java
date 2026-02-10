package com.xiaomi.push;

import android.text.TextUtils;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.xckj.base.Constant.ISKeyConstant;
import com.xiaomi.mipush.sdk.Constants;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

public class cd {

    /* renamed from: a  reason: collision with other field name */
    private long f212a;

    /* renamed from: a  reason: collision with other field name */
    public String f213a;

    /* renamed from: b  reason: collision with other field name */
    public String f215b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    protected String h;
    private String i;

    /* renamed from: a  reason: collision with other field name */
    private ArrayList<ck> f214a = new ArrayList<>();
    private double a = 0.1d;
    private String j = "s.mi1.cc";
    private long b = 86400000;

    public cd(String str) {
        this.f213a = "";
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the host is empty");
        }
        this.f212a = System.currentTimeMillis();
        this.f214a.add(new ck(str, -1));
        this.f213a = ch.m193a();
        this.f215b = str;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m187a() {
        return TextUtils.equals(this.f213a, ch.m193a());
    }

    public boolean a(cd cdVar) {
        return TextUtils.equals(this.f213a, cdVar.f213a);
    }

    public boolean b() {
        return System.currentTimeMillis() - this.f212a < this.b;
    }

    public void a(long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("the duration is invalid " + j);
        }
        this.b = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c() {
        long j = this.b;
        if (864000000 >= j) {
            j = 864000000;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = this.f212a;
        return currentTimeMillis - j2 > j || (currentTimeMillis - j2 > this.b && this.f213a.startsWith("WIFI-"));
    }

    public ArrayList<String> a(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the url is empty.");
        }
        URL url = new URL(str);
        if (TextUtils.equals(url.getHost(), this.f215b)) {
            ArrayList<String> arrayList = new ArrayList<>();
            Iterator<String> it = a(true).iterator();
            while (it.hasNext()) {
                cf a = cf.a(it.next(), url.getPort());
                arrayList.add(new URL(url.getProtocol(), a.m192a(), a.a(), url.getFile()).toString());
            }
            return arrayList;
        }
        throw new IllegalArgumentException("the url is not supported by the fallback");
    }

    public void a(String str, long j, long j2) {
        try {
            b(new URL(str).getHost(), j, j2);
        } catch (MalformedURLException unused) {
        }
    }

    public void b(String str, long j, long j2) {
        a(str, 0, j, j2, null);
    }

    public void a(String str, long j, long j2, Exception exc) {
        try {
            b(new URL(str).getHost(), j, j2, exc);
        } catch (MalformedURLException unused) {
        }
    }

    public void b(String str, long j, long j2, Exception exc) {
        a(str, -1, j, j2, exc);
    }

    public void a(String str, int i, long j, long j2, Exception exc) {
        a(str, new cc(i, j, j2, exc));
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
        r1.a(r5);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void a(String str, cc ccVar) {
        Iterator<ck> it = this.f214a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ck next = it.next();
            if (TextUtils.equals(str, next.f231a)) {
                break;
            }
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized ArrayList<String> m184a() {
        return a(false);
    }

    public synchronized ArrayList<String> a(boolean z) {
        ArrayList<String> arrayList;
        int size = this.f214a.size();
        ck[] ckVarArr = new ck[size];
        this.f214a.toArray(ckVarArr);
        Arrays.sort(ckVarArr);
        arrayList = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            ck ckVar = ckVarArr[i];
            if (z) {
                arrayList.add(ckVar.f231a);
            } else {
                int indexOf = ckVar.f231a.indexOf(Constants.COLON_SEPARATOR);
                if (indexOf != -1) {
                    arrayList.add(ckVar.f231a.substring(0, indexOf));
                } else {
                    arrayList.add(ckVar.f231a);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized void m186a(String str) {
        a(new ck(str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(ck ckVar) {
        c(ckVar.f231a);
        this.f214a.add(ckVar);
    }

    public synchronized void a(String[] strArr) {
        int i;
        int size = this.f214a.size() - 1;
        while (true) {
            i = 0;
            if (size < 0) {
                break;
            }
            int length = strArr.length;
            while (true) {
                if (i < length) {
                    if (TextUtils.equals(this.f214a.get(size).f231a, strArr[i])) {
                        this.f214a.remove(size);
                        break;
                    }
                    i++;
                }
            }
            size--;
        }
        Iterator<ck> it = this.f214a.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            ck next = it.next();
            if (next.a > i2) {
                i2 = next.a;
            }
        }
        while (i < strArr.length) {
            a(new ck(strArr[i], (strArr.length + i2) - i));
            i++;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f213a);
        sb.append("\n");
        sb.append(a());
        Iterator<ck> it = this.f214a.iterator();
        while (it.hasNext()) {
            sb.append("\n");
            sb.append(it.next().toString());
        }
        sb.append("\n");
        return sb.toString();
    }

    public synchronized String a() {
        if (!TextUtils.isEmpty(this.i)) {
            return this.i;
        } else if (TextUtils.isEmpty(this.e)) {
            return "hardcode_isp";
        } else {
            String a = bc.a(new String[]{this.e, this.c, this.d, this.g, this.f}, "_");
            this.i = a;
            return a;
        }
    }

    public void b(String str) {
        this.j = str;
    }

    public void a(double d) {
        this.a = d;
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized JSONObject m185a() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put("net", this.f213a);
        jSONObject.put("ttl", this.b);
        jSONObject.put("pct", this.a);
        jSONObject.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, this.f212a);
        jSONObject.put("city", this.d);
        jSONObject.put("prv", this.c);
        jSONObject.put("cty", this.g);
        jSONObject.put("isp", this.e);
        jSONObject.put(ISKeyConstant.HTTP_KEY_WIFI_MAC, this.f);
        jSONObject.put("host", this.f215b);
        jSONObject.put("xf", this.h);
        JSONArray jSONArray = new JSONArray();
        Iterator<ck> it = this.f214a.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().a());
        }
        jSONObject.put("fbs", jSONArray);
        return jSONObject;
    }

    public synchronized cd a(JSONObject jSONObject) {
        this.f213a = jSONObject.optString("net");
        this.b = jSONObject.getLong("ttl");
        this.a = jSONObject.getDouble("pct");
        this.f212a = jSONObject.getLong(TimeDisplaySetting.TIME_DISPLAY_SETTING);
        this.d = jSONObject.optString("city");
        this.c = jSONObject.optString("prv");
        this.g = jSONObject.optString("cty");
        this.e = jSONObject.optString("isp");
        this.f = jSONObject.optString(ISKeyConstant.HTTP_KEY_WIFI_MAC);
        this.f215b = jSONObject.optString("host");
        this.h = jSONObject.optString("xf");
        JSONArray jSONArray = jSONObject.getJSONArray("fbs");
        for (int i = 0; i < jSONArray.length(); i++) {
            a(new ck().a(jSONArray.getJSONObject(i)));
        }
        return this;
    }

    private synchronized void c(String str) {
        Iterator<ck> it = this.f214a.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().f231a, str)) {
                it.remove();
            }
        }
    }
}