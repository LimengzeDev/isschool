package com.loc;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: DBOperation.java */
public final class ar {
    private static Map<Class<? extends aq>, aq> d = new HashMap();
    private au a;
    private SQLiteDatabase b;
    private aq c;

    public ar(Context context, aq aqVar) {
        try {
            this.a = new au(context.getApplicationContext(), aqVar.a(), aqVar);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.c = aqVar;
    }

    private static ContentValues a(Object obj, as asVar) {
        Field[] a;
        ContentValues contentValues = new ContentValues();
        for (Field field : a(obj.getClass(), asVar.b())) {
            field.setAccessible(true);
            a(obj, field, contentValues);
        }
        return contentValues;
    }

    private SQLiteDatabase a() {
        try {
            if (this.b == null) {
                this.b = this.a.getReadableDatabase();
            }
        } catch (Throwable th) {
            ak.a(th, "dbs", "grd");
        }
        return this.b;
    }

    public static synchronized aq a(Class<? extends aq> cls) throws IllegalAccessException, InstantiationException {
        aq aqVar;
        synchronized (ar.class) {
            if (d.get(cls) == null) {
                d.put(cls, cls.newInstance());
            }
            aqVar = d.get(cls);
        }
        return aqVar;
    }

    private static <T> T a(Cursor cursor, Class<T> cls, as asVar) throws IllegalAccessException, InstantiationException, NoSuchMethodException, InvocationTargetException {
        Object valueOf;
        Field[] a = a((Class<?>) cls, asVar.b());
        Constructor<T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
        declaredConstructor.setAccessible(true);
        T newInstance = declaredConstructor.newInstance(new Object[0]);
        for (Field field : a) {
            field.setAccessible(true);
            Annotation annotation = field.getAnnotation(at.class);
            if (annotation != null) {
                at atVar = (at) annotation;
                int b = atVar.b();
                int columnIndex = cursor.getColumnIndex(atVar.a());
                switch (b) {
                    case 1:
                        valueOf = Short.valueOf(cursor.getShort(columnIndex));
                        field.set(newInstance, valueOf);
                        break;
                    case 2:
                        valueOf = Integer.valueOf(cursor.getInt(columnIndex));
                        field.set(newInstance, valueOf);
                        break;
                    case 3:
                        valueOf = Float.valueOf(cursor.getFloat(columnIndex));
                        field.set(newInstance, valueOf);
                        break;
                    case 4:
                        valueOf = Double.valueOf(cursor.getDouble(columnIndex));
                        field.set(newInstance, valueOf);
                        break;
                    case 5:
                        valueOf = Long.valueOf(cursor.getLong(columnIndex));
                        field.set(newInstance, valueOf);
                        break;
                    case 6:
                        valueOf = cursor.getString(columnIndex);
                        field.set(newInstance, valueOf);
                        break;
                    case 7:
                        field.set(newInstance, cursor.getBlob(columnIndex));
                        break;
                }
            }
        }
        return newInstance;
    }

    private static <T> String a(as asVar) {
        if (asVar == null) {
            return null;
        }
        return asVar.a();
    }

    private static <T> void a(SQLiteDatabase sQLiteDatabase, T t) {
        as b = b((Class) t.getClass());
        String a = a(b);
        if (TextUtils.isEmpty(a) || t == null || sQLiteDatabase == null) {
            return;
        }
        sQLiteDatabase.insert(a, null, a(t, b));
    }

    private <T> void a(T t) {
        b((ar) t);
    }

    private static void a(Object obj, Field field, ContentValues contentValues) {
        Annotation annotation = field.getAnnotation(at.class);
        if (annotation == null) {
            return;
        }
        at atVar = (at) annotation;
        try {
            switch (atVar.b()) {
                case 1:
                    contentValues.put(atVar.a(), Short.valueOf(field.getShort(obj)));
                    return;
                case 2:
                    contentValues.put(atVar.a(), Integer.valueOf(field.getInt(obj)));
                    return;
                case 3:
                    contentValues.put(atVar.a(), Float.valueOf(field.getFloat(obj)));
                    return;
                case 4:
                    contentValues.put(atVar.a(), Double.valueOf(field.getDouble(obj)));
                    return;
                case 5:
                    contentValues.put(atVar.a(), Long.valueOf(field.getLong(obj)));
                    return;
                case 6:
                    contentValues.put(atVar.a(), (String) field.get(obj));
                    return;
                case 7:
                    contentValues.put(atVar.a(), (byte[]) field.get(obj));
                    return;
                default:
                    return;
            }
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
    }

    private <T> void a(String str, Object obj) {
        synchronized (this.c) {
            if (obj == null) {
                return;
            }
            as b = b((Class) obj.getClass());
            String a = a(b);
            if (TextUtils.isEmpty(a)) {
                return;
            }
            ContentValues a2 = a(obj, b);
            SQLiteDatabase b2 = b();
            this.b = b2;
            if (b2 == null) {
                return;
            }
            b2.update(a, a2, str, null);
            SQLiteDatabase sQLiteDatabase = this.b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.close();
                this.b = null;
            }
        }
    }

    private static Field[] a(Class<?> cls, boolean z) {
        if (cls == null) {
            return null;
        }
        return z ? cls.getSuperclass().getDeclaredFields() : cls.getDeclaredFields();
    }

    private SQLiteDatabase b() {
        try {
            SQLiteDatabase sQLiteDatabase = this.b;
            if (sQLiteDatabase == null || sQLiteDatabase.isReadOnly()) {
                SQLiteDatabase sQLiteDatabase2 = this.b;
                if (sQLiteDatabase2 != null) {
                    sQLiteDatabase2.close();
                }
                this.b = this.a.getWritableDatabase();
            }
        } catch (Throwable th) {
            ak.a(th, "dbs", "gwd");
        }
        return this.b;
    }

    private static <T> as b(Class<T> cls) {
        Annotation annotation = cls.getAnnotation(as.class);
        if (annotation != null) {
            return (as) annotation;
        }
        return null;
    }

    private <T> List<T> b(String str, Class<T> cls) {
        Cursor cursor;
        String str2;
        String str3;
        synchronized (this.c) {
            ArrayList arrayList = new ArrayList();
            as b = b((Class) cls);
            String a = a(b);
            if (this.b == null) {
                this.b = a();
            }
            if (this.b == null || TextUtils.isEmpty(a) || str == null) {
                return arrayList;
            }
            try {
                cursor = this.b.query(a, null, str, null, null, null, null);
            } catch (Throwable th) {
                th = th;
                cursor = null;
            }
            try {
            } catch (Throwable th2) {
                th = th2;
                ak.a(th, "dbs", "sld");
                if (cursor != null) {
                    cursor.close();
                }
                try {
                    SQLiteDatabase sQLiteDatabase = this.b;
                    if (sQLiteDatabase != null) {
                        sQLiteDatabase.close();
                        this.b = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str2 = "dbs";
                    str3 = "sld";
                    ak.a(th, str2, str3);
                    return arrayList;
                }
                return arrayList;
            }
            if (cursor == null) {
                this.b.close();
                this.b = null;
                if (cursor != null) {
                    cursor.close();
                }
                SQLiteDatabase sQLiteDatabase2 = this.b;
                if (sQLiteDatabase2 != null) {
                    sQLiteDatabase2.close();
                    this.b = null;
                }
                return arrayList;
            }
            while (cursor.moveToNext()) {
                arrayList.add(a(cursor, cls, b));
            }
            if (cursor != null) {
                cursor.close();
            }
            try {
                SQLiteDatabase sQLiteDatabase3 = this.b;
                if (sQLiteDatabase3 != null) {
                    sQLiteDatabase3.close();
                    this.b = null;
                }
            } catch (Throwable th4) {
                th = th4;
                str2 = "dbs";
                str3 = "sld";
                ak.a(th, str2, str3);
                return arrayList;
            }
            return arrayList;
        }
    }

    private <T> void b(T t) {
        synchronized (this.c) {
            SQLiteDatabase b = b();
            this.b = b;
            if (b == null) {
                return;
            }
            a(b, t);
            SQLiteDatabase sQLiteDatabase = this.b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.close();
                this.b = null;
            }
        }
    }

    private <T> void b(String str, Object obj) {
        a(str, obj);
    }

    public final <T> List<T> a(String str, Class<T> cls) {
        return b(str, (Class) cls);
    }

    public final void a(Object obj, String str) {
        synchronized (this.c) {
            List a = a(str, (Class) obj.getClass());
            if (a != null && a.size() != 0) {
                b(str, obj);
            }
            a((ar) obj);
        }
    }
}