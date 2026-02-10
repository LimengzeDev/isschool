package com.ta.utdid2.b.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import com.ta.utdid2.a.a.g;
import com.ta.utdid2.b.a.b;
import java.io.File;
import java.util.Map;

public class c {

    /* renamed from: a  reason: collision with other field name */
    private SharedPreferences f11a;

    /* renamed from: a  reason: collision with other field name */
    private b f13a;

    /* renamed from: a  reason: collision with other field name */
    private d f14a;
    private String b;
    private String c;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private Context mContext;
    private SharedPreferences.Editor a = null;

    /* renamed from: a  reason: collision with other field name */
    private b.a f12a = null;

    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x016b A[Catch: Exception -> 0x0175, TRY_LEAVE, TryCatch #3 {Exception -> 0x0175, blocks: (B:78:0x0167, B:80:0x016b), top: B:93:0x0167 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c(Context context, String str, String str2, boolean z, boolean z2) {
        long j;
        long j2;
        boolean z3;
        SharedPreferences sharedPreferences;
        b bVar;
        this.g = false;
        this.h = false;
        String str3 = null;
        this.f11a = null;
        this.f13a = null;
        this.f14a = null;
        this.f = z;
        this.i = z2;
        this.b = str2;
        this.c = str;
        this.mContext = context;
        if (context != null) {
            SharedPreferences sharedPreferences2 = context.getSharedPreferences(str2, 0);
            this.f11a = sharedPreferences2;
            j = sharedPreferences2.getLong("t", 0L);
        } else {
            j = 0;
        }
        try {
            str3 = Environment.getExternalStorageState();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (g.m2a(str3)) {
            this.h = false;
            this.g = false;
        } else if (str3.equals("mounted")) {
            this.h = true;
            this.g = true;
        } else if (str3.equals("mounted_ro")) {
            this.g = true;
            this.h = false;
        } else {
            this.h = false;
            this.g = false;
        }
        try {
            if ((this.g || this.h) && context != null && !g.m2a(str)) {
                d a = a(str);
                this.f14a = a;
                if (a != null) {
                    try {
                        b a2 = a.a(str2, 0);
                        this.f13a = a2;
                        j2 = a2.getLong("t", 0L);
                    } catch (Exception unused) {
                    }
                    if (z2) {
                        long j3 = this.f11a.getLong("t2", 0L);
                        try {
                            j2 = this.f13a.getLong("t2", 0L);
                            int i = (j3 > j2 ? 1 : (j3 == j2 ? 0 : -1));
                            if (i < 0 && j3 > 0) {
                                a(this.f11a, this.f13a);
                                this.f13a = this.f14a.a(str2, 0);
                            } else if (i <= 0 || j2 <= 0) {
                                int i2 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                                if (i2 == 0 && j2 > 0) {
                                    a(this.f13a, this.f11a);
                                    this.f11a = context.getSharedPreferences(str2, 0);
                                } else if (j2 == 0 && i2 > 0) {
                                    a(this.f11a, this.f13a);
                                    this.f13a = this.f14a.a(str2, 0);
                                } else if (i == 0) {
                                    a(this.f11a, this.f13a);
                                    this.f13a = this.f14a.a(str2, 0);
                                }
                            } else {
                                a(this.f13a, this.f11a);
                                this.f11a = context.getSharedPreferences(str2, 0);
                            }
                        } catch (Exception unused2) {
                        }
                        j = j3;
                    } else {
                        int i3 = (j > j2 ? 1 : (j == j2 ? 0 : -1));
                        if (i3 > 0) {
                            a(this.f11a, this.f13a);
                            this.f13a = this.f14a.a(str2, 0);
                        } else if (i3 >= 0) {
                            if (i3 == 0) {
                                a(this.f11a, this.f13a);
                                this.f13a = this.f14a.a(str2, 0);
                            }
                            if (j == j2 || (j == 0 && j2 == 0)) {
                                long currentTimeMillis = System.currentTimeMillis();
                                z3 = this.i;
                                if (z3 || (z3 && j == 0 && j2 == 0)) {
                                    sharedPreferences = this.f11a;
                                    if (sharedPreferences != null) {
                                        SharedPreferences.Editor edit = sharedPreferences.edit();
                                        edit.putLong("t2", currentTimeMillis);
                                        edit.commit();
                                    }
                                    bVar = this.f13a;
                                    if (bVar != null) {
                                        b.a a3 = bVar.a();
                                        a3.a("t2", currentTimeMillis);
                                        a3.commit();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        } else {
                            a(this.f13a, this.f11a);
                            this.f11a = context.getSharedPreferences(str2, 0);
                        }
                    }
                    if (j == j2) {
                    }
                    long currentTimeMillis2 = System.currentTimeMillis();
                    z3 = this.i;
                    if (z3) {
                    }
                    sharedPreferences = this.f11a;
                    if (sharedPreferences != null) {
                    }
                    bVar = this.f13a;
                    if (bVar != null) {
                    }
                }
            }
            bVar = this.f13a;
            if (bVar != null) {
            }
        } catch (Exception unused3) {
            return;
        }
        j2 = 0;
        if (j == j2) {
        }
        long currentTimeMillis22 = System.currentTimeMillis();
        z3 = this.i;
        if (z3) {
        }
        sharedPreferences = this.f11a;
        if (sharedPreferences != null) {
        }
    }

    private d a(String str) {
        File m3a = m3a(str);
        if (m3a != null) {
            d dVar = new d(m3a.getAbsolutePath());
            this.f14a = dVar;
            return dVar;
        }
        return null;
    }

    /* renamed from: a  reason: collision with other method in class */
    private File m3a(String str) {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory != null) {
            File file = new File(String.format("%s%s%s", externalStorageDirectory.getAbsolutePath(), File.separator, str));
            if (!file.exists()) {
                file.mkdirs();
            }
            return file;
        }
        return null;
    }

    private void a(SharedPreferences sharedPreferences, b bVar) {
        b.a a;
        if (sharedPreferences == null || bVar == null || (a = bVar.a()) == null) {
            return;
        }
        a.b();
        for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                a.a(key, (String) value);
            } else if (value instanceof Integer) {
                a.a(key, ((Integer) value).intValue());
            } else if (value instanceof Long) {
                a.a(key, ((Long) value).longValue());
            } else if (value instanceof Float) {
                a.a(key, ((Float) value).floatValue());
            } else if (value instanceof Boolean) {
                a.a(key, ((Boolean) value).booleanValue());
            }
        }
        try {
            a.commit();
        } catch (Exception unused) {
        }
    }

    private void a(b bVar, SharedPreferences sharedPreferences) {
        SharedPreferences.Editor edit;
        if (bVar == null || sharedPreferences == null || (edit = sharedPreferences.edit()) == null) {
            return;
        }
        edit.clear();
        for (Map.Entry<String, ?> entry : bVar.getAll().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                edit.putString(key, (String) value);
            } else if (value instanceof Integer) {
                edit.putInt(key, ((Integer) value).intValue());
            } else if (value instanceof Long) {
                edit.putLong(key, ((Long) value).longValue());
            } else if (value instanceof Float) {
                edit.putFloat(key, ((Float) value).floatValue());
            } else if (value instanceof Boolean) {
                edit.putBoolean(key, ((Boolean) value).booleanValue());
            }
        }
        edit.commit();
    }

    private boolean c() {
        b bVar = this.f13a;
        if (bVar != null) {
            boolean b = bVar.b();
            if (!b) {
                commit();
            }
            return b;
        }
        return false;
    }

    private void b() {
        b bVar;
        SharedPreferences sharedPreferences;
        if (this.a == null && (sharedPreferences = this.f11a) != null) {
            this.a = sharedPreferences.edit();
        }
        if (this.h && this.f12a == null && (bVar = this.f13a) != null) {
            this.f12a = bVar.a();
        }
        c();
    }

    public void putString(String str, String str2) {
        if (g.m2a(str) || str.equals("t")) {
            return;
        }
        b();
        SharedPreferences.Editor editor = this.a;
        if (editor != null) {
            editor.putString(str, str2);
        }
        b.a aVar = this.f12a;
        if (aVar != null) {
            aVar.a(str, str2);
        }
    }

    public void remove(String str) {
        if (g.m2a(str) || str.equals("t")) {
            return;
        }
        b();
        SharedPreferences.Editor editor = this.a;
        if (editor != null) {
            editor.remove(str);
        }
        b.a aVar = this.f12a;
        if (aVar != null) {
            aVar.a(str);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:1|(4:3|(1:7)|8|(9:10|11|(1:15)|16|17|18|19|(4:21|(2:23|(2:25|(3:27|(1:29)(1:31)|30))(3:32|33|(1:35)))|40|(3:46|47|(1:49)))|52))|57|11|(2:13|15)|16|17|18|19|(0)|52|(1:(7:37|40|(2:42|44)|46|47|(0)|52))) */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0037, code lost:
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0038, code lost:
        r2.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007d, code lost:
        if (r4.commit() == false) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096 A[Catch: Exception -> 0x009e, TRY_LEAVE, TryCatch #1 {Exception -> 0x009e, blocks: (B:47:0x0092, B:49:0x0096), top: B:55:0x0092 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean commit() {
        boolean z;
        String str;
        d dVar;
        Context context;
        long currentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editor = this.a;
        if (editor != null) {
            if (!this.i && this.f11a != null) {
                editor.putLong("t", currentTimeMillis);
            }
            if (!this.a.commit()) {
                z = false;
                if (this.f11a != null && (context = this.mContext) != null) {
                    this.f11a = context.getSharedPreferences(this.b, 0);
                }
                str = null;
                str = Environment.getExternalStorageState();
                if (!g.m2a(str)) {
                    if (str.equals("mounted")) {
                        if (this.f13a == null) {
                            d a = a(this.c);
                            if (a != null) {
                                b a2 = a.a(this.b, 0);
                                this.f13a = a2;
                                if (!this.i) {
                                    a(this.f11a, a2);
                                } else {
                                    a(a2, this.f11a);
                                }
                                this.f12a = this.f13a.a();
                            }
                        } else {
                            try {
                                b.a aVar = this.f12a;
                                if (aVar != null) {
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                    if (!str.equals("mounted") || (str.equals("mounted_ro") && this.f13a != null)) {
                        try {
                            dVar = this.f14a;
                            if (dVar != null) {
                                this.f13a = dVar.a(this.b, 0);
                            }
                        } catch (Exception unused2) {
                        }
                    }
                }
                return z;
            }
        }
        z = true;
        if (this.f11a != null) {
            this.f11a = context.getSharedPreferences(this.b, 0);
        }
        str = null;
        str = Environment.getExternalStorageState();
        if (!g.m2a(str)) {
        }
        return z;
        z = false;
        if (!str.equals("mounted")) {
        }
        dVar = this.f14a;
        if (dVar != null) {
        }
        return z;
    }

    public String getString(String str) {
        c();
        SharedPreferences sharedPreferences = this.f11a;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString(str, "");
            if (!g.m2a(string)) {
                return string;
            }
        }
        b bVar = this.f13a;
        return bVar != null ? bVar.getString(str, "") : "";
    }
}