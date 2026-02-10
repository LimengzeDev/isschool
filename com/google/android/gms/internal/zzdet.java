package com.google.android.gms.internal;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

public class zzdet {
    private static HashMap<String, String> zzkxy;
    private static Object zzkyd;
    private static boolean zzkye;
    private static Uri CONTENT_URI = Uri.parse("content://com.google.android.gsf.gservices");
    private static Uri zzkxu = Uri.parse("content://com.google.android.gsf.gservices/prefix");
    private static Pattern zzkxv = Pattern.compile("^(1|true|t|on|yes|y)$", 2);
    private static Pattern zzkxw = Pattern.compile("^(0|false|f|off|no|n)$", 2);
    private static final AtomicBoolean zzkxx = new AtomicBoolean();
    private static HashMap<String, Boolean> zzkxz = new HashMap<>();
    private static HashMap<String, Integer> zzkya = new HashMap<>();
    private static HashMap<String, Long> zzkyb = new HashMap<>();
    private static HashMap<String, Float> zzkyc = new HashMap<>();
    private static String[] zzkyf = new String[0];

    public static long getLong(ContentResolver contentResolver, String str, long j) {
        Object zzb = zzb(contentResolver);
        long j2 = 0;
        Long l = (Long) zza((HashMap<String, long>) zzkyb, str, 0L);
        if (l != null) {
            return l.longValue();
        }
        String zza = zza(contentResolver, str, (String) null);
        if (zza != null) {
            try {
                long parseLong = Long.parseLong(zza);
                l = Long.valueOf(parseLong);
                j2 = parseLong;
            } catch (NumberFormatException unused) {
            }
        }
        HashMap<String, Long> hashMap = zzkyb;
        synchronized (zzdet.class) {
            if (zzb == zzkyd) {
                hashMap.put(str, l);
                zzkxy.remove(str);
            }
        }
        return j2;
    }

    private static <T> T zza(HashMap<String, T> hashMap, String str, T t) {
        synchronized (zzdet.class) {
            if (hashMap.containsKey(str)) {
                T t2 = hashMap.get(str);
                if (t2 != null) {
                    t = t2;
                }
                return t;
            }
            return null;
        }
    }

    public static String zza(ContentResolver contentResolver, String str, String str2) {
        synchronized (zzdet.class) {
            zza(contentResolver);
            Object obj = zzkyd;
            if (zzkxy.containsKey(str)) {
                String str3 = zzkxy.get(str);
                return str3 != null ? str3 : null;
            }
            for (String str4 : zzkyf) {
                if (str.startsWith(str4)) {
                    if (!zzkye || zzkxy.isEmpty()) {
                        zzc(contentResolver, zzkyf);
                        if (zzkxy.containsKey(str)) {
                            String str5 = zzkxy.get(str);
                            return str5 != null ? str5 : null;
                        }
                    }
                    return null;
                }
            }
            Cursor query = contentResolver.query(CONTENT_URI, null, null, new String[]{str}, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        String string = query.getString(1);
                        if (string != null && string.equals(null)) {
                            string = null;
                        }
                        zza(obj, str, string);
                        return string != null ? string : null;
                    }
                } finally {
                    if (query != null) {
                        query.close();
                    }
                }
            }
            zza(obj, str, (String) null);
            if (query != null) {
                query.close();
            }
            return null;
        }
    }

    private static Map<String, String> zza(ContentResolver contentResolver, String... strArr) {
        Cursor query = contentResolver.query(zzkxu, null, null, strArr, null);
        TreeMap treeMap = new TreeMap();
        if (query == null) {
            return treeMap;
        }
        while (query.moveToNext()) {
            try {
                treeMap.put(query.getString(0), query.getString(1));
            } finally {
                query.close();
            }
        }
        return treeMap;
    }

    private static void zza(ContentResolver contentResolver) {
        if (zzkxy == null) {
            zzkxx.set(false);
            zzkxy = new HashMap<>();
            zzkyd = new Object();
            zzkye = false;
            contentResolver.registerContentObserver(CONTENT_URI, true, new zzdeu(null));
        } else if (zzkxx.getAndSet(false)) {
            zzkxy.clear();
            zzkxz.clear();
            zzkya.clear();
            zzkyb.clear();
            zzkyc.clear();
            zzkyd = new Object();
            zzkye = false;
        }
    }

    private static void zza(Object obj, String str, String str2) {
        synchronized (zzdet.class) {
            if (obj == zzkyd) {
                zzkxy.put(str, str2);
            }
        }
    }

    private static Object zzb(ContentResolver contentResolver) {
        Object obj;
        synchronized (zzdet.class) {
            zza(contentResolver);
            obj = zzkyd;
        }
        return obj;
    }

    public static void zzb(ContentResolver contentResolver, String... strArr) {
        String[] strArr2;
        if (strArr.length == 0) {
            return;
        }
        synchronized (zzdet.class) {
            zza(contentResolver);
            HashSet hashSet = new HashSet((((zzkyf.length + strArr.length) << 2) / 3) + 1);
            hashSet.addAll(Arrays.asList(zzkyf));
            ArrayList arrayList = new ArrayList();
            for (String str : strArr) {
                if (hashSet.add(str)) {
                    arrayList.add(str);
                }
            }
            if (arrayList.isEmpty()) {
                strArr2 = new String[0];
            } else {
                zzkyf = (String[]) hashSet.toArray(new String[hashSet.size()]);
                strArr2 = (String[]) arrayList.toArray(new String[arrayList.size()]);
            }
            if (zzkye && !zzkxy.isEmpty()) {
                if (strArr2.length != 0) {
                    zzc(contentResolver, strArr2);
                }
            }
            zzc(contentResolver, zzkyf);
        }
    }

    private static void zzc(ContentResolver contentResolver, String[] strArr) {
        zzkxy.putAll(zza(contentResolver, strArr));
        zzkye = true;
    }
}