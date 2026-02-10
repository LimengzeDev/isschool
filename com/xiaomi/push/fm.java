package com.xiaomi.push;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class fm implements fq {
    private String a;

    /* renamed from: a  reason: collision with other field name */
    private List<fm> f485a;

    /* renamed from: a  reason: collision with other field name */
    private String[] f486a;
    private String b;

    /* renamed from: b  reason: collision with other field name */
    private String[] f487b;
    private String c;

    public fm(String str, String str2, String[] strArr, String[] strArr2) {
        this.f485a = null;
        this.a = str;
        this.b = str2;
        this.f486a = strArr;
        this.f487b = strArr2;
    }

    public fm(String str, String str2, String[] strArr, String[] strArr2, String str3, List<fm> list) {
        this.a = str;
        this.b = str2;
        this.f486a = strArr;
        this.f487b = strArr2;
        this.c = str3;
        this.f485a = list;
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m394a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        if (!TextUtils.isEmpty(this.c)) {
            return fy.b(this.c);
        }
        return this.c;
    }

    public String toString() {
        return d();
    }

    @Override // com.xiaomi.push.fq
    public String d() {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(this.a);
        if (!TextUtils.isEmpty(this.b)) {
            sb.append(" ");
            sb.append("xmlns=");
            sb.append("\"");
            sb.append(this.b);
            sb.append("\"");
        }
        String[] strArr = this.f486a;
        if (strArr != null && strArr.length > 0) {
            for (int i = 0; i < this.f486a.length; i++) {
                if (!TextUtils.isEmpty(this.f487b[i])) {
                    sb.append(" ");
                    sb.append(this.f486a[i]);
                    sb.append("=\"");
                    sb.append(fy.a(this.f487b[i]));
                    sb.append("\"");
                }
            }
        }
        if (!TextUtils.isEmpty(this.c)) {
            sb.append(">");
            sb.append(this.c);
            sb.append("</");
            sb.append(this.a);
            sb.append(">");
        } else {
            List<fm> list = this.f485a;
            if (list != null && list.size() > 0) {
                sb.append(">");
                for (fm fmVar : this.f485a) {
                    sb.append(fmVar.d());
                }
                sb.append("</");
                sb.append(this.a);
                sb.append(">");
            } else {
                sb.append("/>");
            }
        }
        return sb.toString();
    }

    public Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putString("ext_ele_name", this.a);
        bundle.putString("ext_ns", this.b);
        bundle.putString("ext_text", this.c);
        Bundle bundle2 = new Bundle();
        String[] strArr = this.f486a;
        if (strArr != null && strArr.length > 0) {
            int i = 0;
            while (true) {
                String[] strArr2 = this.f486a;
                if (i >= strArr2.length) {
                    break;
                }
                bundle2.putString(strArr2[i], this.f487b[i]);
                i++;
            }
        }
        bundle.putBundle("attributes", bundle2);
        List<fm> list = this.f485a;
        if (list != null && list.size() > 0) {
            bundle.putParcelableArray("children", a(this.f485a));
        }
        return bundle;
    }

    /* renamed from: a  reason: collision with other method in class */
    public Parcelable m393a() {
        return a();
    }

    public static Parcelable[] a(fm[] fmVarArr) {
        if (fmVarArr == null) {
            return null;
        }
        Parcelable[] parcelableArr = new Parcelable[fmVarArr.length];
        for (int i = 0; i < fmVarArr.length; i++) {
            parcelableArr[i] = fmVarArr[i].m393a();
        }
        return parcelableArr;
    }

    public static Parcelable[] a(List<fm> list) {
        return a((fm[]) list.toArray(new fm[list.size()]));
    }

    public static fm a(Bundle bundle) {
        ArrayList arrayList;
        String string = bundle.getString("ext_ele_name");
        String string2 = bundle.getString("ext_ns");
        String string3 = bundle.getString("ext_text");
        Bundle bundle2 = bundle.getBundle("attributes");
        Set<String> keySet = bundle2.keySet();
        String[] strArr = new String[keySet.size()];
        String[] strArr2 = new String[keySet.size()];
        int i = 0;
        for (String str : keySet) {
            strArr[i] = str;
            strArr2[i] = bundle2.getString(str);
            i++;
        }
        if (bundle.containsKey("children")) {
            Parcelable[] parcelableArray = bundle.getParcelableArray("children");
            ArrayList arrayList2 = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                arrayList2.add(a((Bundle) parcelable));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        return new fm(string, string2, strArr, strArr2, string3, arrayList);
    }

    public String a(String str) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        if (this.f486a == null) {
            return null;
        }
        int i = 0;
        while (true) {
            String[] strArr = this.f486a;
            if (i >= strArr.length) {
                return null;
            }
            if (str.equals(strArr[i])) {
                return this.f487b[i];
            }
            i++;
        }
    }

    public void a(fm fmVar) {
        if (this.f485a == null) {
            this.f485a = new ArrayList();
        }
        if (this.f485a.contains(fmVar)) {
            return;
        }
        this.f485a.add(fmVar);
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m395a(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.c = fy.a(str);
        } else {
            this.c = str;
        }
    }
}