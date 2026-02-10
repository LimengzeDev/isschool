package com.mob.tools.b;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.location.Location;
import com.mob.tools.MobLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

public class f implements a {
    private HashMap<String, Object> a;

    public f(HashMap<String, Object> hashMap) {
        this.a = hashMap;
    }

    private Object a(String str, Object... objArr) {
        LinkedList<Object> a;
        try {
            HashMap<String, Object> hashMap = this.a;
            if (hashMap == null || !hashMap.containsKey(str) || (a = com.mob.commons.cc.a.a(this.a.get(str), objArr)) == null || a.isEmpty()) {
                return null;
            }
            return a.get(0);
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0076, code lost:
        if (r3 != java.lang.Boolean.TYPE) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007f, code lost:
        if (r3 != java.lang.Integer.TYPE) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0089, code lost:
        if (r3 != java.lang.Byte.TYPE) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0092, code lost:
        if (r3 != java.lang.Character.TYPE) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x009b, code lost:
        if (r3 != java.lang.Short.TYPE) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00a4, code lost:
        if (r3 != java.lang.Long.TYPE) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00af, code lost:
        if (r3 != java.lang.Float.TYPE) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00b9, code lost:
        if (r3 != java.lang.Double.TYPE) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00c1, code lost:
        return (T) java.lang.Double.valueOf(0.0d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
        return (T) false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:?, code lost:
        return (T) (-1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:?, code lost:
        return (T) (byte) 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:?, code lost:
        return (T) 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:?, code lost:
        return (T) 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:?, code lost:
        return (T) 0L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:?, code lost:
        return (T) java.lang.Float.valueOf(0.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:?, code lost:
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private <T> T a(Class<T> cls, Object obj) {
        T cast;
        T t = null;
        if (cls != null && obj != null && cls != Void.class) {
            try {
                if (cls == Boolean.TYPE) {
                    cast = (T) Boolean.class.cast(obj);
                } else if (cls == Integer.TYPE) {
                    cast = (T) Integer.class.cast(obj);
                } else if (cls == Byte.TYPE) {
                    cast = (T) Byte.class.cast(obj);
                } else if (cls == Character.TYPE) {
                    cast = (T) Character.class.cast(obj);
                } else if (cls == Short.TYPE) {
                    cast = (T) Short.class.cast(obj);
                } else if (cls == Long.TYPE) {
                    cast = (T) Long.class.cast(obj);
                } else if (cls == Float.TYPE) {
                    cast = (T) Float.class.cast(obj);
                } else if (cls == Double.TYPE) {
                    cast = (T) Double.class.cast(obj);
                } else {
                    cast = cls.cast(obj);
                }
                t = cast;
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }
        return t;
        return t;
    }

    @Override // com.mob.tools.b.a
    public boolean a() {
        return ((Boolean) a(Boolean.TYPE, a("cird", (Object[]) null))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public boolean b() {
        return ((Boolean) a(Boolean.TYPE, a("cx", (Object[]) null))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public boolean c() {
        return ((Boolean) a(Boolean.TYPE, a("ckpd", (Object[]) null))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public boolean d() {
        return ((Boolean) a(Boolean.TYPE, a("degb", (Object[]) null))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public boolean e() {
        return ((Boolean) a(Boolean.TYPE, a("vnmt", (Object[]) null))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public boolean f() {
        return ((Boolean) a(Boolean.TYPE, a("ckua", (Object[]) null))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public boolean g() {
        return ((Boolean) a(Boolean.TYPE, a("dvenbl", (Object[]) null))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public boolean h() {
        return ((Boolean) a(Boolean.TYPE, a("ubenbl", (Object[]) null))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public boolean i() {
        return ((Boolean) a(Boolean.TYPE, a("iwpxy", (Object[]) null))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public String j() {
        return (String) a(String.class, a("gavti", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String a(boolean z) {
        return (String) a(String.class, a("gsimtfce", Boolean.valueOf(z)));
    }

    @Override // com.mob.tools.b.a
    public String b(boolean z) {
        return (String) a(String.class, a("gbsifce", Boolean.valueOf(z)));
    }

    @Override // com.mob.tools.b.a
    public String c(boolean z) {
        return (String) a(String.class, a("gcriefce", Boolean.valueOf(z)));
    }

    @Override // com.mob.tools.b.a
    public String d(boolean z) {
        return (String) a(String.class, a("gcrnmfce", Boolean.valueOf(z)));
    }

    @Override // com.mob.tools.b.a
    public String k() {
        return (String) a(String.class, a("gmivsn", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String l() {
        return (String) a(String.class, a("bgmdl", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String m() {
        return (String) a(String.class, a("gmnft", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String n() {
        return (String) a(String.class, a("gbrd", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String o() {
        return (String) a(String.class, a("gdvtp", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public Object p() {
        return a(Object.class, a("gtecloc", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public ArrayList<HashMap<String, Object>> q() {
        return (ArrayList) a(ArrayList.class, a("gnbclin", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public HashMap<String, Object> r() {
        return e(false);
    }

    @Override // com.mob.tools.b.a
    public HashMap<String, Object> e(boolean z) {
        return (HashMap) a(HashMap.class, a("wmcwifce", Boolean.valueOf(z)));
    }

    @Override // com.mob.tools.b.a
    public int s() {
        return ((Integer) a(Integer.TYPE, a("govsit", (Object[]) null))).intValue();
    }

    @Override // com.mob.tools.b.a
    public String t() {
        return (String) a(String.class, a("govsnm", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String u() {
        return (String) a(String.class, a("golgu", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String v() {
        return (String) a(String.class, a("gocnty", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public HashMap<String, Object> w() {
        return (HashMap) a(HashMap.class, a("gcuin", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public ArrayList<ArrayList<String>> x() {
        return (ArrayList) a(ArrayList.class, a("gtydvin", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String y() {
        return (String) a(String.class, a("gqmkn", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public HashMap<String, HashMap<String, Long>> z() {
        return (HashMap) a(HashMap.class, a("gszin", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public HashMap<String, Long> A() {
        return (HashMap) a(HashMap.class, a("gmrin", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String B() {
        return (String) a(String.class, a("galgu", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String C() {
        return (String) a(String.class, a("gscsz", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String f(boolean z) {
        return (String) a(String.class, a("gneypfce", Boolean.valueOf(z)));
    }

    @Override // com.mob.tools.b.a
    public String D() {
        return (String) a(String.class, a("gneypnw", new Object[0]));
    }

    @Override // com.mob.tools.b.a
    public String E() {
        return (String) a(String.class, a("gnktpfs", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String F() {
        return (String) a(String.class, a("gdtlnktpfs", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public boolean G() {
        return ((Boolean) a(Boolean.TYPE, a("cknavbl", (Object[]) null))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public int H() {
        return ((Integer) a(Integer.TYPE, a("gdntp", (Object[]) null))).intValue();
    }

    @Override // com.mob.tools.b.a
    public String I() {
        return (String) a(String.class, a("gtmne", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String J() {
        return (String) a(String.class, a("gflv", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String K() {
        return (String) a(String.class, a("gbsbd", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String L() {
        return (String) a(String.class, a("gbfspy", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String M() {
        return (String) a(String.class, a("gbplfo", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String N() {
        return (String) a(String.class, a("giads", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public ArrayList<HashMap<String, String>> a(boolean z, boolean z2) {
        return (ArrayList) a(ArrayList.class, a("giafce", Boolean.valueOf(z), Boolean.valueOf(z2)));
    }

    @Override // com.mob.tools.b.a
    public ArrayList<HashMap<String, String>> O() {
        return (ArrayList) a(ArrayList.class, a("gal", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public ArrayList<HashMap<String, String>> P() {
        return (ArrayList) a(ArrayList.class, a("gsl", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public Location a(int i, int i2, boolean z) {
        return (Location) a(Location.class, a("glctn", Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z)));
    }

    @Override // com.mob.tools.b.a
    public String a(String str) {
        return (String) a(String.class, a("gstmpts", str));
    }

    @Override // com.mob.tools.b.a
    public String Q() {
        return (String) a(String.class, a("gdvk", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String g(boolean z) {
        return (String) a(String.class, a("gdvkfc", Boolean.valueOf(z)));
    }

    @Override // com.mob.tools.b.a
    public boolean b(String str) {
        return ((Boolean) a(Boolean.TYPE, a("ipgist", str))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public String R() {
        return (String) a(String.class, a("gscpt", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String S() {
        return (String) a(String.class, a("gsnmd", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String c(String str) {
        return (String) a(String.class, a("gsnmdfp", str));
    }

    @Override // com.mob.tools.b.a
    public String T() {
        return (String) a(String.class, a("gpgnm", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String U() {
        return (String) a(String.class, a("gpnmmt", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String d(String str) {
        return (String) a(String.class, a("gpnmfp", str));
    }

    @Override // com.mob.tools.b.a
    public int V() {
        return ((Integer) a(Integer.TYPE, a("gpvsnm", (Object[]) null))).intValue();
    }

    @Override // com.mob.tools.b.a
    public String W() {
        return (String) a(String.class, a("gpvsme", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public boolean X() {
        return ((Boolean) a(Boolean.TYPE, a("cinmnps", (Object[]) null))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public String Y() {
        return (String) a(String.class, a("gcrtpcnm", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public boolean Z() {
        return ((Boolean) a(Boolean.TYPE, a("ciafgd", (Object[]) null))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public boolean e(String str) {
        return ((Boolean) a(Boolean.TYPE, a("ckpmsi", str))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public Context aa() {
        return (Context) a(Context.class, a("gaplcn", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public List<ResolveInfo> a(Intent intent, int i) {
        return (List) a(List.class, a("qritsvc", intent, Integer.valueOf(i)));
    }

    @Override // com.mob.tools.b.a
    public ResolveInfo b(Intent intent, int i) {
        return (ResolveInfo) a(ResolveInfo.class, a("rsaciy", intent, Integer.valueOf(i)));
    }

    @Override // com.mob.tools.b.a
    public PackageInfo a(boolean z, int i, String str, int i2) {
        return (PackageInfo) a(PackageInfo.class, a("gpgiffist", Boolean.valueOf(z), Integer.valueOf(i), str, Integer.valueOf(i2)));
    }

    @Override // com.mob.tools.b.a
    public String ab() {
        return (String) a(String.class, a("gdvda", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String ac() {
        return (String) a(String.class, a("gdvdtnas", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public long ad() {
        return ((Long) a(Long.TYPE, a("galtut", (Object[]) null))).longValue();
    }

    @Override // com.mob.tools.b.a
    public String ae() {
        return (String) a(String.class, a("gdvme", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String af() {
        return (String) a(String.class, a("gcrup", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String ag() {
        return (String) a(String.class, a("gcifm", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String ah() {
        return (String) a(String.class, a("godm", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String ai() {
        return (String) a(String.class, a("godhm", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public HashMap<String, Object> aj() {
        return (HashMap) a(HashMap.class, a("galdm", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public ApplicationInfo ak() {
        return (ApplicationInfo) a(ApplicationInfo.class, a("gtaif", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public ArrayList<HashMap<String, Object>> al() {
        return (ArrayList) a(ArrayList.class, a("gtaifok", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public ApplicationInfo a(String str, int i) {
        return (ApplicationInfo) a(ApplicationInfo.class, a("gtaifprm", str, Integer.valueOf(i)));
    }

    @Override // com.mob.tools.b.a
    public ApplicationInfo a(boolean z, String str, int i) {
        return (ApplicationInfo) a(ApplicationInfo.class, a("gtaifprmfce", Boolean.valueOf(z), str, Integer.valueOf(i)));
    }

    @Override // com.mob.tools.b.a
    public long am() {
        return ((Long) a(Long.TYPE, a("gtbdt", (Object[]) null))).longValue();
    }

    @Override // com.mob.tools.b.a
    public double an() {
        return ((Double) a(Double.TYPE, a("gtscnin", (Object[]) null))).doubleValue();
    }

    @Override // com.mob.tools.b.a
    public int ao() {
        return ((Integer) a(Integer.TYPE, a("gtscnppi", (Object[]) null))).intValue();
    }

    @Override // com.mob.tools.b.a
    public boolean ap() {
        return ((Boolean) a(Boolean.TYPE, a("ishmos", (Object[]) null))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public String aq() {
        return (String) a(String.class, a("gthmosv", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String ar() {
        return (String) a(String.class, a("gthmosdtlv", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public int as() {
        return ((Integer) a(Integer.TYPE, a("gthmpmst", (Object[]) null))).intValue();
    }

    @Override // com.mob.tools.b.a
    public int at() {
        return ((Integer) a(Integer.TYPE, a("gthmepmst", (Object[]) null))).intValue();
    }

    @Override // com.mob.tools.b.a
    public String au() {
        return (String) a(String.class, a("gtinnerlangmt", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public int av() {
        return ((Integer) a(Integer.TYPE, a("gtgramgendt", (Object[]) null))).intValue();
    }

    @Override // com.mob.tools.b.a
    public List a(int i, int i2, boolean z, boolean z2) {
        return (List) a(List.class, a("gtelcmefce", Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z), Boolean.valueOf(z2)));
    }

    @Override // com.mob.tools.b.a
    public Object b(boolean z, int i, String str, int i2) {
        return a(Object.class, a("gpgiffist", Boolean.valueOf(z), Integer.valueOf(i), str, Integer.valueOf(i2)));
    }

    @Override // com.mob.tools.b.a
    public boolean aw() {
        return ((Boolean) a(Boolean.TYPE, a("ctedebbing", (Object[]) null))).booleanValue();
    }

    @Override // com.mob.tools.b.a
    public ArrayList<HashMap<String, Object>> ax() {
        return (ArrayList) a(ArrayList.class, a("gteacifo", (Object[]) null));
    }

    @Override // com.mob.tools.b.a
    public String h(boolean z) {
        return (String) a(String.class, a("gtdm", Boolean.valueOf(z)));
    }

    @Override // com.mob.tools.b.a
    public long f(String str) {
        return ((Long) a(Long.TYPE, a("gtlstactme", str))).longValue();
    }
}