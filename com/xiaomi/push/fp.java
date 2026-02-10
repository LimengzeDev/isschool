package com.xiaomi.push;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class fp {

    /* renamed from: a  reason: collision with other field name */
    public static final DateFormat f491a;
    private static long b;
    private static String c;

    /* renamed from: a  reason: collision with other field name */
    public long f493a;

    /* renamed from: a  reason: collision with other field name */
    private ft f494a;

    /* renamed from: a  reason: collision with other field name */
    private List<fm> f495a;

    /* renamed from: a  reason: collision with other field name */
    private final Map<String, Object> f496a;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    protected static final String a = Locale.getDefault().getLanguage().toLowerCase();

    /* renamed from: b  reason: collision with other field name */
    private static String f492b = null;

    /* renamed from: a */
    public abstract String mo397a();

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        f491a = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        c = fy.a(5) + Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        b = 0L;
    }

    public static synchronized String i() {
        String sb;
        synchronized (fp.class) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(c);
            long j = b;
            b = 1 + j;
            sb2.append(Long.toString(j));
            sb = sb2.toString();
        }
        return sb;
    }

    public fp() {
        this.d = f492b;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.f495a = new CopyOnWriteArrayList();
        this.f496a = new HashMap();
        this.f494a = null;
    }

    public fp(Bundle bundle) {
        this.d = f492b;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = null;
        this.f495a = new CopyOnWriteArrayList();
        this.f496a = new HashMap();
        this.f494a = null;
        this.f = bundle.getString("ext_to");
        this.g = bundle.getString("ext_from");
        this.h = bundle.getString("ext_chid");
        this.e = bundle.getString("ext_pkt_id");
        Parcelable[] parcelableArray = bundle.getParcelableArray("ext_exts");
        if (parcelableArray != null) {
            this.f495a = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                fm a2 = fm.a((Bundle) parcelable);
                if (a2 != null) {
                    this.f495a.add(a2);
                }
            }
        }
        Bundle bundle2 = bundle.getBundle("ext_ERROR");
        if (bundle2 != null) {
            this.f494a = new ft(bundle2);
        }
    }

    public String j() {
        if ("ID_NOT_AVAILABLE".equals(this.e)) {
            return null;
        }
        if (this.e == null) {
            this.e = i();
        }
        return this.e;
    }

    public void k(String str) {
        this.e = str;
    }

    public String k() {
        return this.h;
    }

    public void l(String str) {
        this.h = str;
    }

    public String l() {
        return this.f;
    }

    public void m(String str) {
        this.f = str;
    }

    public String m() {
        return this.g;
    }

    public void n(String str) {
        this.g = str;
    }

    public String n() {
        return this.i;
    }

    public void o(String str) {
        this.i = str;
    }

    /* renamed from: a  reason: collision with other method in class */
    public ft m398a() {
        return this.f494a;
    }

    public void a(ft ftVar) {
        this.f494a = ftVar;
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized Collection<fm> m400a() {
        if (this.f495a == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(new ArrayList(this.f495a));
    }

    public fm a(String str) {
        return a(str, null);
    }

    public fm a(String str, String str2) {
        for (fm fmVar : this.f495a) {
            if (str2 == null || str2.equals(fmVar.b())) {
                if (str.equals(fmVar.m394a())) {
                    return fmVar;
                }
            }
        }
        return null;
    }

    public void a(fm fmVar) {
        this.f495a.add(fmVar);
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized Object m399a(String str) {
        Map<String, Object> map = this.f496a;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public synchronized Collection<String> b() {
        if (this.f496a == null) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableSet(new HashSet(this.f496a.keySet()));
    }

    public Bundle a() {
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(this.d)) {
            bundle.putString("ext_ns", this.d);
        }
        if (!TextUtils.isEmpty(this.g)) {
            bundle.putString("ext_from", this.g);
        }
        if (!TextUtils.isEmpty(this.f)) {
            bundle.putString("ext_to", this.f);
        }
        if (!TextUtils.isEmpty(this.e)) {
            bundle.putString("ext_pkt_id", this.e);
        }
        if (!TextUtils.isEmpty(this.h)) {
            bundle.putString("ext_chid", this.h);
        }
        ft ftVar = this.f494a;
        if (ftVar != null) {
            bundle.putBundle("ext_ERROR", ftVar.a());
        }
        List<fm> list = this.f495a;
        if (list != null) {
            Bundle[] bundleArr = new Bundle[list.size()];
            int i = 0;
            for (fm fmVar : this.f495a) {
                Bundle a2 = fmVar.a();
                if (a2 != null) {
                    bundleArr[i] = a2;
                    i++;
                }
            }
            bundle.putParcelableArray("ext_exts", bundleArr);
        }
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized String o() {
        StringBuilder sb;
        ByteArrayOutputStream byteArrayOutputStream;
        ObjectOutputStream objectOutputStream;
        Exception e;
        sb = new StringBuilder();
        for (fm fmVar : m400a()) {
            sb.append(fmVar.d());
        }
        Map<String, Object> map = this.f496a;
        if (map != null && !map.isEmpty()) {
            sb.append(az.b("PHByb3BlcnRpZXMgeG1sbnM9Imh0dHA6Ly93d3cuaml2ZXNvZnR3YXJlLmNvbS94bWxucy94bXBwL3Byb3BlcnRpZXMiPg=="));
            for (String str : b()) {
                Object m399a = m399a(str);
                sb.append("<property>");
                sb.append("<name>");
                sb.append(fy.a(str));
                sb.append("</name>");
                sb.append("<value type=\"");
                if (m399a instanceof Integer) {
                    sb.append("integer\">");
                    sb.append(m399a);
                    sb.append("</value>");
                } else if (m399a instanceof Long) {
                    sb.append("long\">");
                    sb.append(m399a);
                    sb.append("</value>");
                } else if (m399a instanceof Float) {
                    sb.append("float\">");
                    sb.append(m399a);
                    sb.append("</value>");
                } else if (m399a instanceof Double) {
                    sb.append("double\">");
                    sb.append(m399a);
                    sb.append("</value>");
                } else if (m399a instanceof Boolean) {
                    sb.append("boolean\">");
                    sb.append(m399a);
                    sb.append("</value>");
                } else if (m399a instanceof String) {
                    sb.append("string\">");
                    sb.append(fy.a((String) m399a));
                    sb.append("</value>");
                } else {
                    ObjectOutputStream objectOutputStream2 = null;
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                            try {
                                try {
                                    objectOutputStream.writeObject(m399a);
                                    sb.append("java-object\">");
                                    sb.append(fy.a(byteArrayOutputStream.toByteArray()));
                                    sb.append("</value>");
                                    try {
                                        objectOutputStream.close();
                                    } catch (Exception unused) {
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    e.printStackTrace();
                                    if (objectOutputStream != null) {
                                        try {
                                            objectOutputStream.close();
                                        } catch (Exception unused2) {
                                        }
                                    }
                                    if (byteArrayOutputStream == null) {
                                        sb.append("</property>");
                                    }
                                    byteArrayOutputStream.close();
                                }
                            } catch (Throwable th) {
                                th = th;
                                objectOutputStream2 = objectOutputStream;
                                if (objectOutputStream2 != null) {
                                    try {
                                        objectOutputStream2.close();
                                    } catch (Exception unused3) {
                                    }
                                }
                                if (byteArrayOutputStream != null) {
                                    try {
                                        byteArrayOutputStream.close();
                                    } catch (Exception unused4) {
                                    }
                                }
                                throw th;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            objectOutputStream = null;
                            e = e;
                            e.printStackTrace();
                            if (objectOutputStream != null) {
                            }
                            if (byteArrayOutputStream == null) {
                            }
                            byteArrayOutputStream.close();
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        byteArrayOutputStream = null;
                        objectOutputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                        byteArrayOutputStream = null;
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (Exception unused5) {
                    }
                }
                sb.append("</property>");
            }
            sb.append("</properties>");
        }
        return sb.toString();
    }

    public String p() {
        return this.d;
    }

    public static String q() {
        return a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        fp fpVar = (fp) obj;
        ft ftVar = this.f494a;
        if (ftVar == null ? fpVar.f494a == null : ftVar.equals(fpVar.f494a)) {
            String str = this.g;
            if (str == null ? fpVar.g == null : str.equals(fpVar.g)) {
                if (this.f495a.equals(fpVar.f495a)) {
                    String str2 = this.e;
                    if (str2 == null ? fpVar.e == null : str2.equals(fpVar.e)) {
                        String str3 = this.h;
                        if (str3 == null ? fpVar.h == null : str3.equals(fpVar.h)) {
                            Map<String, Object> map = this.f496a;
                            if (map == null ? fpVar.f496a == null : map.equals(fpVar.f496a)) {
                                String str4 = this.f;
                                if (str4 == null ? fpVar.f == null : str4.equals(fpVar.f)) {
                                    String str5 = this.d;
                                    String str6 = fpVar.d;
                                    if (str5 != null) {
                                        if (str5.equals(str6)) {
                                            return true;
                                        }
                                    } else if (str6 == null) {
                                        return true;
                                    }
                                    return false;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        String str = this.d;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.e;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.g;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.h;
        int hashCode5 = (((((hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.f495a.hashCode()) * 31) + this.f496a.hashCode()) * 31;
        ft ftVar = this.f494a;
        return hashCode5 + (ftVar != null ? ftVar.hashCode() : 0);
    }
}