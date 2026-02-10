package com.loc;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.google.android.exoplayer2.C;
import com.heytap.mcssdk.constant.IntentConstant;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: Cache.java */
public final class ez {
    Hashtable<String, ArrayList<a>> a = new Hashtable<>();
    private long i = 0;
    private boolean j = false;
    private String k = "2.0.201501131131".replace(".", "");
    private String l = null;
    boolean b = true;
    long c = 0;
    String d = null;
    es e = null;
    private String m = null;
    private long n = 0;
    boolean f = true;
    boolean g = true;
    String h = String.valueOf(AMapLocationClientOption.GeoLanguage.DEFAULT);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Cache.java */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class a {
        private eo a = null;
        private String b = null;

        protected a() {
        }

        public final eo a() {
            return this.a;
        }

        public final void a(eo eoVar) {
            this.a = eoVar;
        }

        public final void a(String str) {
            this.b = TextUtils.isEmpty(str) ? null : str.replace("##", "#");
        }

        public final String b() {
            return this.b;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008c A[Catch: all -> 0x0095, TryCatch #0 {all -> 0x0095, blocks: (B:3:0x0001, B:5:0x0009, B:8:0x0013, B:10:0x001b, B:12:0x0023, B:14:0x0031, B:18:0x0049, B:20:0x0053, B:22:0x0065, B:25:0x0070, B:27:0x0074, B:29:0x007a, B:30:0x0086, B:32:0x008c, B:33:0x0090, B:16:0x0043), top: B:38:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private eo a(String str, StringBuilder sb, boolean z) {
        a a2;
        eo a3;
        Hashtable<String, ArrayList<a>> hashtable;
        try {
        } catch (Throwable th) {
            fj.a(th, "Cache", "get1");
        }
        if (!str.contains("cgiwifi") && !str.contains("wifi")) {
            a2 = (str.contains("cgi") && this.a.containsKey(str) && this.a.get(str).size() > 0) ? this.a.get(str).get(0) : null;
            if (a2 != null && fq.a(a2.a())) {
                a3 = a2.a();
                a3.e("mem");
                a3.h(a2.b());
                if (!z && !fi.a(a3.getTime())) {
                    hashtable = this.a;
                    if (hashtable != null && hashtable.containsKey(str)) {
                        this.a.get(str).remove(a2);
                    }
                }
                if (fq.a(a3)) {
                    this.c = 0L;
                }
                a3.setLocationType(4);
                return a3;
            }
            return null;
        }
        a2 = a(sb, str);
        if (a2 != null) {
            a3 = a2.a();
            a3.e("mem");
            a3.h(a2.b());
            if (!z) {
                hashtable = this.a;
                if (hashtable != null) {
                    this.a.get(str).remove(a2);
                }
            }
            if (fq.a(a3)) {
            }
            a3.setLocationType(4);
            return a3;
        }
        return null;
    }

    private a a(StringBuilder sb, String str) {
        a aVar;
        boolean z;
        a aVar2;
        if (this.a.isEmpty() || TextUtils.isEmpty(sb)) {
            return null;
        }
        if (this.a.containsKey(str)) {
            Hashtable hashtable = new Hashtable();
            Hashtable hashtable2 = new Hashtable();
            Hashtable hashtable3 = new Hashtable();
            ArrayList<a> arrayList = this.a.get(str);
            char c = 1;
            int size = arrayList.size() - 1;
            while (size >= 0) {
                a aVar3 = arrayList.get(size);
                if (!TextUtils.isEmpty(aVar3.b())) {
                    if (!a(aVar3.b(), sb)) {
                        z = false;
                    } else if (fq.a(aVar3.b(), sb.toString())) {
                        aVar2 = aVar3;
                        aVar = aVar2;
                        break;
                    } else {
                        z = true;
                    }
                    a(aVar3.b(), hashtable);
                    a(sb.toString(), hashtable2);
                    hashtable3.clear();
                    for (String str2 : hashtable.keySet()) {
                        hashtable3.put(str2, "");
                    }
                    for (String str3 : hashtable2.keySet()) {
                        hashtable3.put(str3, "");
                    }
                    Set keySet = hashtable3.keySet();
                    double[] dArr = new double[keySet.size()];
                    double[] dArr2 = new double[keySet.size()];
                    Iterator it = keySet.iterator();
                    int i = 0;
                    while (it != null && it.hasNext()) {
                        String str4 = (String) it.next();
                        double d = 1.0d;
                        dArr[i] = hashtable.containsKey(str4) ? 1.0d : 0.0d;
                        if (!hashtable2.containsKey(str4)) {
                            d = 0.0d;
                        }
                        dArr2[i] = d;
                        i++;
                    }
                    keySet.clear();
                    double[] a2 = a(dArr, dArr2);
                    if (a2[0] < 0.800000011920929d) {
                        aVar2 = aVar3;
                        if (a2[c] < Math.min(fi.g(), 0.618d)) {
                            if (z && a2[0] >= Math.min(fi.g(), 0.618d)) {
                            }
                        }
                        aVar = aVar2;
                        break;
                    }
                    aVar2 = aVar3;
                    aVar = aVar2;
                    break;
                }
                size--;
                c = 1;
            }
            aVar = null;
            hashtable.clear();
            hashtable2.clear();
            hashtable3.clear();
            return aVar;
        }
        return null;
    }

    private String a(String str, StringBuilder sb, Context context) {
        if (context == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            this.l = fq.l(context);
            if (str.contains(ContainerUtils.FIELD_DELIMITER)) {
                str = str.substring(0, str.indexOf(ContainerUtils.FIELD_DELIMITER));
            }
            String substring = str.substring(str.lastIndexOf("#") + 1);
            if (substring.equals("cgi")) {
                jSONObject.put("cgi", str.substring(0, str.length() - 12));
            } else if (!TextUtils.isEmpty(sb) && sb.indexOf(",access") != -1) {
                jSONObject.put("cgi", str.substring(0, str.length() - (substring.length() + 9)));
                String[] split = sb.toString().split(",access");
                jSONObject.put("mmac", split[0].contains("#") ? split[0].substring(split[0].lastIndexOf("#") + 1) : split[0]);
            }
            return p.b(ey.a(jSONObject.toString().getBytes(C.UTF8_NAME), this.l));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x029f A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02a4 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0263 A[EDGE_INSN: B:140:0x0263->B:91:0x0263 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x012a A[Catch: all -> 0x00c4, TRY_LEAVE, TryCatch #0 {all -> 0x00c4, blocks: (B:35:0x00bd, B:45:0x00e7, B:47:0x0101, B:48:0x0105, B:52:0x011a, B:54:0x012a, B:73:0x01b9, B:75:0x01bf, B:77:0x01eb, B:78:0x01f8, B:79:0x01fd, B:49:0x0109, B:51:0x010f, B:58:0x015a, B:59:0x016d, B:68:0x01a1, B:63:0x0177), top: B:127:0x00bd }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01a1 A[Catch: all -> 0x00c4, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00c4, blocks: (B:35:0x00bd, B:45:0x00e7, B:47:0x0101, B:48:0x0105, B:52:0x011a, B:54:0x012a, B:73:0x01b9, B:75:0x01bf, B:77:0x01eb, B:78:0x01f8, B:79:0x01fd, B:49:0x0109, B:51:0x010f, B:58:0x015a, B:59:0x016d, B:68:0x01a1, B:63:0x0177), top: B:127:0x00bd }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0273 A[LOOP:0: B:42:0x00cf->B:93:0x0273, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x027d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void a(Context context, String str, boolean z) throws Exception {
        Cursor cursor;
        int i;
        SQLiteDatabase openOrCreateDatabase;
        SQLiteDatabase sQLiteDatabase;
        String str2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        StringBuilder sb;
        String str3;
        StringBuilder sb2;
        if (fi.e() && context != null) {
            SQLiteDatabase sQLiteDatabase2 = null;
            try {
                i = 0;
                openOrCreateDatabase = context.openOrCreateDatabase("hmdb", 0, null);
                try {
                    try {
                    } catch (Throwable th) {
                        th = th;
                        cursor = null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    sQLiteDatabase = openOrCreateDatabase;
                    cursor = null;
                }
            } catch (Throwable th3) {
                th = th3;
                cursor = null;
            }
            if (!fq.a(openOrCreateDatabase, "hist")) {
                if (openOrCreateDatabase == null || !openOrCreateDatabase.isOpen()) {
                    return;
                }
                openOrCreateDatabase.close();
                return;
            }
            StringBuilder sb3 = new StringBuilder();
            if (z) {
                sb3.append("time >");
                sb3.append(fq.a() - 172800000);
                if (str != null) {
                    sb3.append(" and feature = '");
                    str2 = str + "'";
                    sb3.append(str2);
                }
                cursor = openOrCreateDatabase.query("hist" + this.k, new String[]{"feature", " nb", "loc"}, sb3.toString(), null, null, null, "time ASC", null);
                StringBuilder sb4 = new StringBuilder();
                if (this.l == null) {
                }
                if (cursor == null) {
                }
                sQLiteDatabase = openOrCreateDatabase;
                if (cursor != null) {
                }
                if (sQLiteDatabase == null) {
                    return;
                }
                return;
            }
            sb3.append("time >");
            sb3.append(fq.a() - fi.d());
            if (str != null) {
                sb3.append(" and feature = '");
                str2 = str + "'";
                sb3.append(str2);
            }
            cursor = openOrCreateDatabase.query("hist" + this.k, new String[]{"feature", " nb", "loc"}, sb3.toString(), null, null, null, "time ASC", null);
            try {
                StringBuilder sb42 = new StringBuilder();
                if (this.l == null) {
                    try {
                        this.l = fq.l(context);
                    } catch (Throwable th4) {
                        th = th4;
                        sQLiteDatabase2 = openOrCreateDatabase;
                        fj.a(th, "DB", "fetchHist p2");
                    }
                }
                if (cursor == null && cursor.moveToFirst()) {
                    while (true) {
                        String str4 = ",access";
                        if (cursor.getString(i).startsWith("{")) {
                            jSONObject2 = new JSONObject(cursor.getString(i));
                            sb42.delete(i, sb42.length());
                            if (TextUtils.isEmpty(cursor.getString(1))) {
                                if (fq.a(jSONObject2, "mmac")) {
                                    sb42.append("#");
                                    sb42.append(jSONObject2.getString("mmac"));
                                }
                                jSONObject = new JSONObject(cursor.getString(2));
                                if (fq.a(jSONObject, IntentConstant.TYPE)) {
                                    jSONObject.put(IntentConstant.TYPE, "new");
                                }
                            } else {
                                str4 = cursor.getString(1);
                            }
                            sb42.append(str4);
                            jSONObject = new JSONObject(cursor.getString(2));
                            if (fq.a(jSONObject, IntentConstant.TYPE)) {
                            }
                        } else {
                            JSONObject jSONObject3 = new JSONObject(new String(ey.b(p.b(cursor.getString(i)), this.l), C.UTF8_NAME));
                            sb42.delete(0, sb42.length());
                            if (TextUtils.isEmpty(cursor.getString(1))) {
                                if (fq.a(jSONObject3, "mmac")) {
                                    sb42.append("#");
                                    sb42.append(jSONObject3.getString("mmac"));
                                }
                                jSONObject = new JSONObject(new String(ey.b(p.b(cursor.getString(2)), this.l), C.UTF8_NAME));
                                if (fq.a(jSONObject, IntentConstant.TYPE)) {
                                    jSONObject.put(IntentConstant.TYPE, "new");
                                }
                                jSONObject2 = jSONObject3;
                            } else {
                                str4 = new String(ey.b(p.b(cursor.getString(1)), this.l), C.UTF8_NAME);
                            }
                            sb42.append(str4);
                            jSONObject = new JSONObject(new String(ey.b(p.b(cursor.getString(2)), this.l), C.UTF8_NAME));
                            if (fq.a(jSONObject, IntentConstant.TYPE)) {
                            }
                            jSONObject2 = jSONObject3;
                        }
                        eo eoVar = new eo("");
                        eoVar.b(jSONObject);
                        try {
                            if (fq.a(jSONObject2, "mmac") && fq.a(jSONObject2, "cgi")) {
                                String str5 = (jSONObject2.getString("cgi") + "#") + "network#";
                                if (jSONObject2.getString("cgi").contains("#")) {
                                    sb2 = new StringBuilder();
                                    sb2.append(str5);
                                    sb2.append("cgiwifi");
                                } else {
                                    sb2 = new StringBuilder();
                                    sb2.append(str5);
                                    sb2.append("wifi");
                                }
                                str3 = sb2.toString();
                            } else {
                                if (fq.a(jSONObject2, "cgi")) {
                                    String str6 = (jSONObject2.getString("cgi") + "#") + "network#";
                                    if (jSONObject2.getString("cgi").contains("#")) {
                                        str3 = str6 + "cgi";
                                    }
                                }
                                sb = sb3;
                                sQLiteDatabase = openOrCreateDatabase;
                                if (cursor.moveToNext()) {
                                    break;
                                }
                                sb3 = sb;
                                openOrCreateDatabase = sQLiteDatabase;
                                i = 0;
                            }
                            a(str3, sb42, eoVar, context, false);
                            if (cursor.moveToNext()) {
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                        sb = sb3;
                        sQLiteDatabase = openOrCreateDatabase;
                    }
                    sb42.delete(0, sb42.length());
                    sb.delete(0, sb.length());
                } else {
                    sQLiteDatabase = openOrCreateDatabase;
                }
                if (cursor != null) {
                    cursor.close();
                }
                if (sQLiteDatabase == null && sQLiteDatabase.isOpen()) {
                    sQLiteDatabase.close();
                    return;
                }
                return;
            } catch (Throwable th6) {
                th = th6;
                sQLiteDatabase = openOrCreateDatabase;
            }
            th = th2;
            sQLiteDatabase = openOrCreateDatabase;
            cursor = null;
            sQLiteDatabase2 = sQLiteDatabase;
            try {
                fj.a(th, "DB", "fetchHist p2");
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
                if (sQLiteDatabase2 != null && sQLiteDatabase2.isOpen()) {
                    sQLiteDatabase2.close();
                }
            }
        }
    }

    private void a(String str, AMapLocation aMapLocation, StringBuilder sb, Context context) throws Exception {
        if (context == null) {
            return;
        }
        if (this.l == null) {
            this.l = fq.l(context);
        }
        String a2 = a(str, sb, context);
        StringBuilder sb2 = new StringBuilder();
        SQLiteDatabase sQLiteDatabase = null;
        try {
            sQLiteDatabase = context.openOrCreateDatabase("hmdb", 0, null);
            sb2.append("CREATE TABLE IF NOT EXISTS hist");
            sb2.append(this.k);
            sb2.append(" (feature VARCHAR PRIMARY KEY, nb VARCHAR, loc VARCHAR, time VARCHAR);");
            sQLiteDatabase.execSQL(sb2.toString());
            sb2.delete(0, sb2.length());
            sb2.append("REPLACE INTO ");
            sb2.append("hist");
            sb2.append(this.k);
            sb2.append(" VALUES (?, ?, ?, ?)");
            Object[] objArr = new Object[4];
            objArr[0] = a2;
            byte[] a3 = ey.a(sb.toString().getBytes(C.UTF8_NAME), this.l);
            objArr[1] = a3;
            objArr[2] = ey.a(aMapLocation.toStr().getBytes(C.UTF8_NAME), this.l);
            objArr[3] = Long.valueOf(aMapLocation.getTime());
            for (int i = 1; i < 3; i++) {
                objArr[i] = p.b((byte[]) objArr[i]);
            }
            sQLiteDatabase.execSQL(sb2.toString(), objArr);
            sb2.delete(0, sb2.length());
        } catch (Throwable th) {
            try {
                fj.a(th, "DB", "updateHist");
                sb2.delete(0, sb2.length());
                if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
                    return;
                }
                sQLiteDatabase.close();
            } finally {
                sb2.delete(0, sb2.length());
                if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                    sQLiteDatabase.close();
                }
            }
        }
    }

    private static void a(String str, Hashtable<String, String> hashtable) {
        String[] split;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        hashtable.clear();
        for (String str2 : str.split("#")) {
            if (!TextUtils.isEmpty(str2) && !str2.contains(HiAnalyticsConstant.REPORT_VAL_SEPARATOR)) {
                hashtable.put(str2, "");
            }
        }
    }

    private boolean a(eo eoVar, boolean z) {
        if (a(z)) {
            return eoVar == null || fi.a(eoVar.getTime()) || z;
        }
        return false;
    }

    private static boolean a(String str, eo eoVar) {
        if (TextUtils.isEmpty(str) || !fq.a(eoVar) || str.startsWith("#")) {
            return false;
        }
        return str.contains("network");
    }

    private static boolean a(String str, StringBuilder sb) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(sb) || !str.contains(",access") || sb.indexOf(",access") == -1) {
            return false;
        }
        String[] split = str.split(",access");
        String substring = split[0].contains("#") ? split[0].substring(split[0].lastIndexOf("#") + 1) : split[0];
        if (TextUtils.isEmpty(substring)) {
            return false;
        }
        String sb2 = sb.toString();
        return sb2.contains(substring + ",access");
    }

    private boolean a(boolean z) {
        if (fi.e() || z) {
            return this.b || fi.f() || z;
        }
        return false;
    }

    private static double[] a(double[] dArr, double[] dArr2) {
        double[] dArr3 = new double[3];
        double d = 0.0d;
        double d2 = 0.0d;
        double d3 = 0.0d;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < dArr.length; i3++) {
            d2 += dArr[i3] * dArr[i3];
            d3 += dArr2[i3] * dArr2[i3];
            d += dArr[i3] * dArr2[i3];
            if (dArr2[i3] == 1.0d) {
                i2++;
                if (dArr[i3] == 1.0d) {
                    i++;
                }
            }
        }
        dArr3[0] = d / (Math.sqrt(d2) * Math.sqrt(d3));
        double d4 = i;
        dArr3[1] = (d4 * 1.0d) / i2;
        dArr3[2] = d4;
        for (int i4 = 0; i4 < 2; i4++) {
            if (dArr3[i4] > 1.0d) {
                dArr3[i4] = 1.0d;
            }
        }
        return dArr3;
    }

    private boolean b() {
        long b = fq.b();
        long j = this.i;
        long j2 = b - j;
        if (j == 0) {
            return false;
        }
        return this.a.size() > 360 || j2 > 172800000;
    }

    private void c() {
        this.i = 0L;
        if (!this.a.isEmpty()) {
            this.a.clear();
        }
        this.j = false;
    }

    private void c(Context context) throws Exception {
        if (context == null) {
            return;
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            SQLiteDatabase openOrCreateDatabase = context.openOrCreateDatabase("hmdb", 0, null);
            if (!fq.a(openOrCreateDatabase, "hist")) {
                if (openOrCreateDatabase == null || !openOrCreateDatabase.isOpen()) {
                    return;
                }
                openOrCreateDatabase.close();
                return;
            }
            String[] strArr = {String.valueOf(fq.a() - 172800000)};
            openOrCreateDatabase.delete("hist" + this.k, "time<?", strArr);
            if (openOrCreateDatabase == null || !openOrCreateDatabase.isOpen()) {
                return;
            }
            openOrCreateDatabase.close();
        } catch (Throwable th) {
            try {
                fj.a(th, "DB", "clearHist p2");
            } finally {
                if (0 != 0 && sQLiteDatabase.isOpen()) {
                    sQLiteDatabase.close();
                }
            }
        }
    }

    public final eo a(Context context, String str, StringBuilder sb, boolean z, boolean z2) {
        if (!TextUtils.isEmpty(str) && fi.e()) {
            String str2 = str + ContainerUtils.FIELD_DELIMITER + this.f + ContainerUtils.FIELD_DELIMITER + this.g + ContainerUtils.FIELD_DELIMITER + this.h;
            if (str2.contains("gps") || !fi.e() || sb == null) {
                return null;
            }
            if (b()) {
                c();
                return null;
            }
            if (z && !this.j) {
                try {
                    String a2 = a(str2, sb, context);
                    c();
                    a(context, a2, z2);
                } catch (Throwable unused) {
                }
            }
            if (this.a.isEmpty()) {
                return null;
            }
            return a(str2, sb, z2);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0029 A[Catch: all -> 0x00ec, TryCatch #0 {all -> 0x00ec, blocks: (B:5:0x000f, B:7:0x0015, B:17:0x0029, B:27:0x004b, B:31:0x0053, B:33:0x0061, B:45:0x0086, B:47:0x008f, B:49:0x0093, B:51:0x0099, B:53:0x00a4, B:63:0x00c5, B:66:0x00d4, B:75:0x00e5, B:54:0x00a8, B:55:0x00ac, B:56:0x00b1, B:58:0x00b5, B:59:0x00ba, B:46:0x008d, B:39:0x0073, B:41:0x0079, B:9:0x0019, B:11:0x001d), top: B:79:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0086 A[Catch: all -> 0x00ec, TryCatch #0 {all -> 0x00ec, blocks: (B:5:0x000f, B:7:0x0015, B:17:0x0029, B:27:0x004b, B:31:0x0053, B:33:0x0061, B:45:0x0086, B:47:0x008f, B:49:0x0093, B:51:0x0099, B:53:0x00a4, B:63:0x00c5, B:66:0x00d4, B:75:0x00e5, B:54:0x00a8, B:55:0x00ac, B:56:0x00b1, B:58:0x00b5, B:59:0x00ba, B:46:0x008d, B:39:0x0073, B:41:0x0079, B:9:0x0019, B:11:0x001d), top: B:79:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008d A[Catch: all -> 0x00ec, TryCatch #0 {all -> 0x00ec, blocks: (B:5:0x000f, B:7:0x0015, B:17:0x0029, B:27:0x004b, B:31:0x0053, B:33:0x0061, B:45:0x0086, B:47:0x008f, B:49:0x0093, B:51:0x0099, B:53:0x00a4, B:63:0x00c5, B:66:0x00d4, B:75:0x00e5, B:54:0x00a8, B:55:0x00ac, B:56:0x00b1, B:58:0x00b5, B:59:0x00ba, B:46:0x008d, B:39:0x0073, B:41:0x0079, B:9:0x0019, B:11:0x001d), top: B:79:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b5 A[Catch: all -> 0x00ec, TryCatch #0 {all -> 0x00ec, blocks: (B:5:0x000f, B:7:0x0015, B:17:0x0029, B:27:0x004b, B:31:0x0053, B:33:0x0061, B:45:0x0086, B:47:0x008f, B:49:0x0093, B:51:0x0099, B:53:0x00a4, B:63:0x00c5, B:66:0x00d4, B:75:0x00e5, B:54:0x00a8, B:55:0x00ac, B:56:0x00b1, B:58:0x00b5, B:59:0x00ba, B:46:0x008d, B:39:0x0073, B:41:0x0079, B:9:0x0019, B:11:0x001d), top: B:79:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ba A[Catch: all -> 0x00ec, TryCatch #0 {all -> 0x00ec, blocks: (B:5:0x000f, B:7:0x0015, B:17:0x0029, B:27:0x004b, B:31:0x0053, B:33:0x0061, B:45:0x0086, B:47:0x008f, B:49:0x0093, B:51:0x0099, B:53:0x00a4, B:63:0x00c5, B:66:0x00d4, B:75:0x00e5, B:54:0x00a8, B:55:0x00ac, B:56:0x00b1, B:58:0x00b5, B:59:0x00ba, B:46:0x008d, B:39:0x0073, B:41:0x0079, B:9:0x0019, B:11:0x001d), top: B:79:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d4 A[Catch: all -> 0x00ec, TryCatch #0 {all -> 0x00ec, blocks: (B:5:0x000f, B:7:0x0015, B:17:0x0029, B:27:0x004b, B:31:0x0053, B:33:0x0061, B:45:0x0086, B:47:0x008f, B:49:0x0093, B:51:0x0099, B:53:0x00a4, B:63:0x00c5, B:66:0x00d4, B:75:0x00e5, B:54:0x00a8, B:55:0x00ac, B:56:0x00b1, B:58:0x00b5, B:59:0x00ba, B:46:0x008d, B:39:0x0073, B:41:0x0079, B:9:0x0019, B:11:0x001d), top: B:79:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00df A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eo a(et etVar, boolean z, eo eoVar, ex exVar, StringBuilder sb, String str, Context context, boolean z2) {
        es e;
        es esVar;
        boolean z3;
        boolean z4;
        boolean z5;
        String str2;
        long a2;
        String str3;
        eo a3;
        String str4;
        if (!a(eoVar, z2)) {
            return null;
        }
        try {
            e = etVar.e();
        } catch (Throwable unused) {
        }
        if ((e == null && this.e == null) || ((esVar = this.e) != null && esVar.equals(e))) {
            z3 = false;
            if (eoVar == null) {
                z4 = eoVar.getAccuracy() > 299.0f && exVar.e().size() > 5;
            } else {
                z4 = false;
            }
            if (eoVar != null || (str4 = this.d) == null || z4 || z3) {
                z5 = false;
            } else {
                z5 = fq.a(str4, sb.toString());
                boolean z6 = this.c != 0 && fq.b() - this.c < 3000;
                if ((z5 || z6) && fq.a(eoVar)) {
                    eoVar.e("mem");
                    eoVar.setLocationType(2);
                    return eoVar;
                }
            }
            if (z5) {
                this.c = fq.b();
            } else {
                this.c = 0L;
            }
            str2 = this.m;
            if (str2 != null || str.equals(str2)) {
                if (this.m == null) {
                    this.n = fq.a();
                    str3 = str;
                    a3 = (!z4 || z) ? null : a(context, str3, sb, false, false);
                    if (!(z && !fq.a(a3)) || z4 || z) {
                        return null;
                    }
                    this.c = 0L;
                    a3.setLocationType(4);
                    return a3;
                }
                a2 = fq.a();
            } else if (fq.a() - this.n < 3000) {
                str3 = this.m;
                if (z4) {
                }
                if (z && !fq.a(a3)) {
                }
                return null;
            } else {
                a2 = fq.a();
            }
            this.n = a2;
            this.m = str;
            str3 = str;
            if (z4) {
            }
            if (z && !fq.a(a3)) {
            }
            return null;
        }
        z3 = true;
        if (eoVar == null) {
        }
        if (eoVar != null) {
        }
        z5 = false;
        if (z5) {
        }
        str2 = this.m;
        if (str2 != null) {
        }
        if (this.m == null) {
        }
    }

    public final void a() {
        this.c = 0L;
        this.d = null;
    }

    public final void a(Context context) {
        if (this.j) {
            return;
        }
        try {
            c();
            a(context, (String) null, false);
        } catch (Throwable th) {
            fj.a(th, "Cache", "loadDB");
        }
        this.j = true;
    }

    public final void a(AMapLocationClientOption aMapLocationClientOption) {
        this.g = aMapLocationClientOption.isNeedAddress();
        this.f = aMapLocationClientOption.isOffset();
        this.b = aMapLocationClientOption.isLocationCacheEnable();
        this.h = String.valueOf(aMapLocationClientOption.getGeoLanguage());
    }

    public final void a(es esVar) {
        this.e = esVar;
    }

    public final void a(String str) {
        this.d = str;
    }

    public final void a(String str, StringBuilder sb, eo eoVar, Context context, boolean z) {
        try {
            if (fq.a(eoVar)) {
                String str2 = str + ContainerUtils.FIELD_DELIMITER + eoVar.isOffset() + ContainerUtils.FIELD_DELIMITER + eoVar.i() + ContainerUtils.FIELD_DELIMITER + eoVar.j();
                if (!a(str2, eoVar) || eoVar.e().equals("mem") || eoVar.e().equals("file") || eoVar.e().equals("wifioff") || "-3".equals(eoVar.d())) {
                    return;
                }
                if (b()) {
                    c();
                }
                JSONObject f = eoVar.f();
                if (fq.a(f, "offpct")) {
                    f.remove("offpct");
                    eoVar.a(f);
                }
                if (str2.contains("wifi")) {
                    if (TextUtils.isEmpty(sb)) {
                        return;
                    }
                    if (eoVar.getAccuracy() >= 300.0f) {
                        int i = 0;
                        for (String str3 : sb.toString().split("#")) {
                            if (str3.contains(",")) {
                                i++;
                            }
                        }
                        if (i >= 8) {
                            return;
                        }
                    } else if (eoVar.getAccuracy() <= 3.0f) {
                        return;
                    }
                    if (str2.contains("cgiwifi") && !TextUtils.isEmpty(eoVar.g())) {
                        String replace = str2.replace("cgiwifi", "cgi");
                        eo h = eoVar.h();
                        if (fq.a(h)) {
                            a(replace, new StringBuilder(), h, context, true);
                        }
                    }
                } else if (str2.contains("cgi") && ((sb != null && sb.indexOf(",") != -1) || "4".equals(eoVar.d()))) {
                    return;
                }
                eo a2 = a(str2, sb, false);
                if (fq.a(a2) && a2.toStr().equals(eoVar.toStr(3))) {
                    return;
                }
                this.i = fq.b();
                a aVar = new a();
                aVar.a(eoVar);
                aVar.a(TextUtils.isEmpty(sb) ? null : sb.toString());
                if (this.a.containsKey(str2)) {
                    this.a.get(str2).add(aVar);
                } else {
                    ArrayList<a> arrayList = new ArrayList<>();
                    arrayList.add(aVar);
                    this.a.put(str2, arrayList);
                }
                if (z) {
                    a(str2, eoVar, sb, context);
                }
            }
        } catch (Throwable th) {
            fj.a(th, "Cache", "add");
        }
    }

    public final void b(Context context) {
        try {
            c();
            c(context);
            this.j = false;
            this.d = null;
            this.n = 0L;
        } catch (Throwable th) {
            fj.a(th, "Cache", "destroy part");
        }
    }
}