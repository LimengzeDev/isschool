package com.mob.tools.utils;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.mob.commons.s;
import com.mob.tools.MobLog;
import com.mob.tools.proguard.PublicMemberKeeper;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class SQLiteHelper implements PublicMemberKeeper {
    public static SingleTableDB getDatabase(Context context, String str) {
        return getDatabase(context != null ? context.getDatabasePath(str).getPath() : null, str);
    }

    public static SingleTableDB getDatabase(String str, String str2) {
        return new SingleTableDB(str, str2);
    }

    public static long insert(SingleTableDB singleTableDB, ContentValues contentValues) throws Throwable {
        singleTableDB.a();
        return singleTableDB.c.replace(singleTableDB.c(), null, contentValues);
    }

    public static int delete(SingleTableDB singleTableDB, String str, String[] strArr) throws Throwable {
        singleTableDB.a();
        return singleTableDB.c.delete(singleTableDB.c(), str, strArr);
    }

    public static int update(SingleTableDB singleTableDB, ContentValues contentValues, String str, String[] strArr) throws Throwable {
        singleTableDB.a();
        return singleTableDB.c.update(singleTableDB.c(), contentValues, str, strArr);
    }

    public static Cursor query(SingleTableDB singleTableDB, String[] strArr, String str, String[] strArr2, String str2) throws Throwable {
        singleTableDB.a();
        return singleTableDB.c.query(singleTableDB.c(), strArr, str, strArr2, null, null, str2);
    }

    public static void close(SingleTableDB singleTableDB) {
        singleTableDB.b();
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class SingleTableDB implements PublicMemberKeeper {
        private String a;
        private String b;
        private SQLiteDatabase c;
        private LinkedHashMap<String, String> d;
        private HashMap<String, Boolean> e;
        private String f;
        private boolean g;

        private SingleTableDB(String str, String str2) {
            this.a = str;
            this.b = str2;
            this.d = new LinkedHashMap<>();
            this.e = new HashMap<>();
        }

        public void addField(String str, String str2, boolean z) {
            if (this.c == null) {
                this.d.put(str, str2);
                this.e.put(str, Boolean.valueOf(z));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0096 A[DONT_GENERATE] */
        /* JADX WARN: Removed duplicated region for block: B:38:0x009b  */
        /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void a() throws Throwable {
            boolean z;
            if (TextUtils.isEmpty(this.a)) {
                throw new Throwable("path is null");
            }
            File file = new File(this.a);
            Cursor cursor = null;
            if (this.c != null && !file.exists()) {
                this.c.close();
                try {
                    File parentFile = file.getParentFile();
                    if (parentFile != null && (!parentFile.exists() || !parentFile.isDirectory())) {
                        parentFile.delete();
                        parentFile.mkdirs();
                    }
                } catch (Throwable unused) {
                }
                this.c = null;
            }
            if (this.c != null) {
                return;
            }
            if (!file.exists()) {
                try {
                    File parentFile2 = file.getParentFile();
                    if (parentFile2 != null && (!parentFile2.exists() || !parentFile2.isDirectory())) {
                        parentFile2.delete();
                        parentFile2.mkdirs();
                        file.createNewFile();
                    }
                } catch (Throwable unused2) {
                }
            }
            SQLiteDatabase openOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(file, (SQLiteDatabase.CursorFactory) null);
            this.c = openOrCreateDatabase;
            try {
                cursor = openOrCreateDatabase.query(s.a("013Dfide^g]diVifXdhdfEd-fi+if.dj"), null, s.a("017iRecRjf]iiihif6deHdcif$ed<df)f@iiih"), new String[]{s.a("005id-ffEgf"), this.b}, null, null, null);
                if (cursor != null) {
                    if (cursor.getCount() > 0) {
                        z = false;
                        if (z) {
                            return;
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append("create table  ");
                        sb.append(this.b);
                        sb.append("(");
                        for (Map.Entry<String, String> entry : this.d.entrySet()) {
                            String key = entry.getKey();
                            String value = entry.getValue();
                            boolean booleanValue = this.e.get(key).booleanValue();
                            boolean equals = key.equals(this.f);
                            boolean z2 = equals ? this.g : false;
                            sb.append(key);
                            sb.append(" ");
                            sb.append(value);
                            sb.append(booleanValue ? " not null" : "");
                            sb.append(equals ? " primary key" : "");
                            sb.append(z2 ? " autoincrement," : Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                        sb.replace(sb.length() - 1, sb.length(), ");");
                        try {
                            SQLiteDatabase.class.getMethod(s.a("007f9ei0fcPeljjfe"), String.class).invoke(this.c, sb.toString());
                            return;
                        } catch (Throwable th) {
                            MobLog.getInstance().d(th);
                            return;
                        }
                    }
                }
                z = true;
                if (z) {
                }
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b() {
            SQLiteDatabase sQLiteDatabase = this.c;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.close();
                this.c = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String c() {
            return this.b;
        }
    }
}