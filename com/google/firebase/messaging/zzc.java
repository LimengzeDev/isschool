package com.google.firebase.messaging;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.zzehf;
import com.google.android.gms.internal.zzeid;
import com.google.android.gms.internal.zzeie;
import com.google.android.gms.measurement.AppMeasurement;
import com.hyphenate.util.HanziToPinyin;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

public final class zzc {
    private static Bundle zza(zzeie zzeieVar) {
        return zzay(zzeieVar.zznkh, zzeieVar.zznki);
    }

    private static Object zza(zzeie zzeieVar, String str, zzb zzbVar) {
        Object obj = null;
        try {
            Class<?> cls = Class.forName("com.google.android.gms.measurement.AppMeasurement$ConditionalUserProperty");
            Object zza = zza(zzeieVar);
            Object newInstance = cls.getConstructor(new Class[0]).newInstance(new Object[0]);
            try {
                cls.getField("mOrigin").set(newInstance, str);
                cls.getField("mCreationTimestamp").set(newInstance, Long.valueOf(zzeieVar.zznkj));
                cls.getField("mName").set(newInstance, zzeieVar.zznkh);
                cls.getField("mValue").set(newInstance, zzeieVar.zznki);
                if (!TextUtils.isEmpty(zzeieVar.zznkk)) {
                    obj = zzeieVar.zznkk;
                }
                cls.getField("mTriggerEventName").set(newInstance, obj);
                cls.getField("mTimedOutEventName").set(newInstance, !TextUtils.isEmpty(zzeieVar.zznkp) ? zzeieVar.zznkp : zzbVar.zzbnt());
                cls.getField("mTimedOutEventParams").set(newInstance, zza);
                cls.getField("mTriggerTimeout").set(newInstance, Long.valueOf(zzeieVar.zznkl));
                cls.getField("mTriggeredEventName").set(newInstance, !TextUtils.isEmpty(zzeieVar.zznkn) ? zzeieVar.zznkn : zzbVar.zzbns());
                cls.getField("mTriggeredEventParams").set(newInstance, zza);
                cls.getField("mTimeToLive").set(newInstance, Long.valueOf(zzeieVar.zzgcb));
                cls.getField("mExpiredEventName").set(newInstance, !TextUtils.isEmpty(zzeieVar.zznkq) ? zzeieVar.zznkq : zzbVar.zzbnu());
                cls.getField("mExpiredEventParams").set(newInstance, zza);
                return newInstance;
            } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException e) {
                e = e;
                obj = newInstance;
                Log.e("FirebaseAbtUtil", "Could not complete the operation due to an internal error.", e);
                return obj;
            }
        } catch (ClassNotFoundException e2) {
            e = e2;
        } catch (IllegalAccessException e3) {
            e = e3;
        } catch (InstantiationException e4) {
            e = e4;
        } catch (NoSuchFieldException e5) {
            e = e5;
        } catch (NoSuchMethodException e6) {
            e = e6;
        } catch (InvocationTargetException e7) {
            e = e7;
        }
    }

    private static String zza(zzeie zzeieVar, zzb zzbVar) {
        return (zzeieVar == null || TextUtils.isEmpty(zzeieVar.zznko)) ? zzbVar.zzbnv() : zzeieVar.zznko;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.util.List] */
    private static List<Object> zza(AppMeasurement appMeasurement, String str) {
        ArrayList arrayList = new ArrayList();
        try {
            Method declaredMethod = AppMeasurement.class.getDeclaredMethod("getConditionalUserProperties", String.class, String.class);
            declaredMethod.setAccessible(true);
            arrayList = (List) declaredMethod.invoke(appMeasurement, str, "");
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            Log.e("FirebaseAbtUtil", "Could not complete the operation due to an internal error.", e);
        }
        if (Log.isLoggable("FirebaseAbtUtil", 2)) {
            int size = arrayList.size();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 55);
            sb.append("Number of currently set _Es for origin: ");
            sb.append(str);
            sb.append(" is ");
            sb.append(size);
            Log.v("FirebaseAbtUtil", sb.toString());
        }
        return arrayList;
    }

    private static void zza(Context context, String str, String str2, String str3, String str4) {
        if (Log.isLoggable("FirebaseAbtUtil", 2)) {
            String valueOf = String.valueOf(str);
            Log.v("FirebaseAbtUtil", valueOf.length() != 0 ? "_CE(experimentId) called by ".concat(valueOf) : new String("_CE(experimentId) called by "));
        }
        if (zzeh(context)) {
            AppMeasurement zzcs = zzcs(context);
            try {
                Method declaredMethod = AppMeasurement.class.getDeclaredMethod("clearConditionalUserProperty", String.class, String.class, Bundle.class);
                declaredMethod.setAccessible(true);
                if (Log.isLoggable("FirebaseAbtUtil", 2)) {
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 17 + String.valueOf(str3).length());
                    sb.append("Clearing _E: [");
                    sb.append(str2);
                    sb.append(", ");
                    sb.append(str3);
                    sb.append("]");
                    Log.v("FirebaseAbtUtil", sb.toString());
                }
                declaredMethod.invoke(zzcs, str2, str4, zzay(str2, str3));
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                Log.e("FirebaseAbtUtil", "Could not complete the operation due to an internal error.", e);
            }
        }
    }

    public static void zza(Context context, String str, byte[] bArr, zzb zzbVar, int i) {
        boolean z;
        String str2;
        String str3 = "com.google.android.gms.measurement.AppMeasurement$ConditionalUserProperty";
        int i2 = 2;
        if (Log.isLoggable("FirebaseAbtUtil", 2)) {
            String valueOf = String.valueOf(str);
            Log.v("FirebaseAbtUtil", valueOf.length() != 0 ? "_SE called by ".concat(valueOf) : new String("_SE called by "));
        }
        if (zzeh(context)) {
            AppMeasurement zzcs = zzcs(context);
            zzeie zzak = zzak(bArr);
            if (zzak == null) {
                if (Log.isLoggable("FirebaseAbtUtil", 2)) {
                    Log.v("FirebaseAbtUtil", "_SE failed; either _P was not set, or we couldn't deserialize the _P.");
                    return;
                }
                return;
            }
            try {
                Class.forName("com.google.android.gms.measurement.AppMeasurement$ConditionalUserProperty");
                boolean z2 = false;
                for (Object obj : zza(zzcs, str)) {
                    String zzar = zzar(obj);
                    String zzas = zzas(obj);
                    long longValue = ((Long) Class.forName(str3).getField("mCreationTimestamp").get(obj)).longValue();
                    if (zzak.zznkh.equals(zzar) && zzak.zznki.equals(zzas)) {
                        if (Log.isLoggable("FirebaseAbtUtil", i2)) {
                            StringBuilder sb = new StringBuilder(String.valueOf(zzar).length() + 23 + String.valueOf(zzas).length());
                            sb.append("_E is already set. [");
                            sb.append(zzar);
                            sb.append(", ");
                            sb.append(zzas);
                            sb.append("]");
                            Log.v("FirebaseAbtUtil", sb.toString());
                        }
                        z2 = true;
                    } else {
                        zzeid[] zzeidVarArr = zzak.zznks;
                        int length = zzeidVarArr.length;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= length) {
                                z = false;
                                break;
                            } else if (zzeidVarArr[i3].zznkh.equals(zzar)) {
                                if (Log.isLoggable("FirebaseAbtUtil", 2)) {
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(zzar).length() + 33 + String.valueOf(zzas).length());
                                    sb2.append("_E is found in the _OE list. [");
                                    sb2.append(zzar);
                                    sb2.append(", ");
                                    sb2.append(zzas);
                                    sb2.append("]");
                                    Log.v("FirebaseAbtUtil", sb2.toString());
                                }
                                z = true;
                            } else {
                                i3++;
                            }
                        }
                        if (z) {
                            str2 = str3;
                        } else {
                            str2 = str3;
                            if (zzak.zznkj > longValue) {
                                if (Log.isLoggable("FirebaseAbtUtil", 2)) {
                                    StringBuilder sb3 = new StringBuilder(String.valueOf(zzar).length() + 115 + String.valueOf(zzas).length());
                                    sb3.append("Clearing _E as it was not in the _OE list, andits start time is older than the start time of the _E to be set. [");
                                    sb3.append(zzar);
                                    sb3.append(", ");
                                    sb3.append(zzas);
                                    sb3.append("]");
                                    Log.v("FirebaseAbtUtil", sb3.toString());
                                }
                                zza(context, str, zzar, zzas, zza(zzak, zzbVar));
                            } else if (Log.isLoggable("FirebaseAbtUtil", 2)) {
                                StringBuilder sb4 = new StringBuilder(String.valueOf(zzar).length() + 109 + String.valueOf(zzas).length());
                                sb4.append("_E was not found in the _OE list, but not clearing it as it has a new start time than the _E to be set.  [");
                                sb4.append(zzar);
                                sb4.append(", ");
                                sb4.append(zzas);
                                sb4.append("]");
                                Log.v("FirebaseAbtUtil", sb4.toString());
                            }
                        }
                        str3 = str2;
                        i2 = 2;
                    }
                }
                if (!z2) {
                    zza(zzcs, context, str, zzak, zzbVar, 1);
                } else if (Log.isLoggable("FirebaseAbtUtil", 2)) {
                    String str4 = zzak.zznkh;
                    String str5 = zzak.zznki;
                    StringBuilder sb5 = new StringBuilder(String.valueOf(str4).length() + 44 + String.valueOf(str5).length());
                    sb5.append("_E is already set. Not setting it again [");
                    sb5.append(str4);
                    sb5.append(", ");
                    sb5.append(str5);
                    sb5.append("]");
                    Log.v("FirebaseAbtUtil", sb5.toString());
                }
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e) {
                Log.e("FirebaseAbtUtil", "Could not complete the operation due to an internal error.", e);
            }
        }
    }

    private static void zza(AppMeasurement appMeasurement, Context context, String str, zzeie zzeieVar, zzb zzbVar, int i) {
        if (Log.isLoggable("FirebaseAbtUtil", 2)) {
            String str2 = zzeieVar.zznkh;
            String str3 = zzeieVar.zznki;
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 7 + String.valueOf(str3).length());
            sb.append("_SEI: ");
            sb.append(str2);
            sb.append(HanziToPinyin.Token.SEPARATOR);
            sb.append(str3);
            Log.v("FirebaseAbtUtil", sb.toString());
        }
        try {
            try {
                Class.forName("com.google.android.gms.measurement.AppMeasurement$ConditionalUserProperty");
                List<Object> zza = zza(appMeasurement, str);
                if (zza(appMeasurement, str).size() >= zzb(appMeasurement, str)) {
                    if ((zzeieVar.zznkr != 0 ? zzeieVar.zznkr : 1) != 1) {
                        if (Log.isLoggable("FirebaseAbtUtil", 2)) {
                            String str4 = zzeieVar.zznkh;
                            String str5 = zzeieVar.zznki;
                            StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 44 + String.valueOf(str5).length());
                            sb2.append("_E won't be set due to overflow policy. [");
                            sb2.append(str4);
                            sb2.append(", ");
                            sb2.append(str5);
                            sb2.append("]");
                            Log.v("FirebaseAbtUtil", sb2.toString());
                            return;
                        }
                        return;
                    }
                    Object obj = zza.get(0);
                    String zzar = zzar(obj);
                    String zzas = zzas(obj);
                    if (Log.isLoggable("FirebaseAbtUtil", 2)) {
                        StringBuilder sb3 = new StringBuilder(String.valueOf(zzar).length() + 38);
                        sb3.append("Clearing _E due to overflow policy: [");
                        sb3.append(zzar);
                        sb3.append("]");
                        Log.v("FirebaseAbtUtil", sb3.toString());
                    }
                    zza(context, str, zzar, zzas, zza(zzeieVar, zzbVar));
                }
                for (Object obj2 : zza) {
                    String zzar2 = zzar(obj2);
                    String zzas2 = zzas(obj2);
                    if (zzar2.equals(zzeieVar.zznkh) && !zzas2.equals(zzeieVar.zznki) && Log.isLoggable("FirebaseAbtUtil", 2)) {
                        StringBuilder sb4 = new StringBuilder(String.valueOf(zzar2).length() + 77 + String.valueOf(zzas2).length());
                        sb4.append("Clearing _E, as only one _V of the same _E can be set atany given time: [");
                        sb4.append(zzar2);
                        sb4.append(", ");
                        sb4.append(zzas2);
                        sb4.append("].");
                        Log.v("FirebaseAbtUtil", sb4.toString());
                        zza(context, str, zzar2, zzas2, zza(zzeieVar, zzbVar));
                    }
                }
                Object zza2 = zza(zzeieVar, str, zzbVar);
                if (zza2 == null) {
                    if (Log.isLoggable("FirebaseAbtUtil", 2)) {
                        String str6 = zzeieVar.zznkh;
                        String str7 = zzeieVar.zznki;
                        StringBuilder sb5 = new StringBuilder(String.valueOf(str6).length() + 42 + String.valueOf(str7).length());
                        sb5.append("Could not create _CUP for: [");
                        sb5.append(str6);
                        sb5.append(", ");
                        sb5.append(str7);
                        sb5.append("]. Skipping.");
                        Log.v("FirebaseAbtUtil", sb5.toString());
                        return;
                    }
                    return;
                }
                if (Log.isLoggable("FirebaseAbtUtil", 2)) {
                    String str8 = zzeieVar.zznkh;
                    String str9 = zzeieVar.zznki;
                    String str10 = zzeieVar.zznkk;
                    StringBuilder sb6 = new StringBuilder(String.valueOf(str8).length() + 27 + String.valueOf(str9).length() + String.valueOf(str10).length());
                    sb6.append("Setting _CUP for _E: [");
                    sb6.append(str8);
                    sb6.append(", ");
                    sb6.append(str9);
                    sb6.append(", ");
                    sb6.append(str10);
                    sb6.append("]");
                    Log.v("FirebaseAbtUtil", sb6.toString());
                }
                try {
                    Method declaredMethod = AppMeasurement.class.getDeclaredMethod("setConditionalUserProperty", Class.forName("com.google.android.gms.measurement.AppMeasurement$ConditionalUserProperty"));
                    declaredMethod.setAccessible(true);
                    appMeasurement.logEventInternal(str, !TextUtils.isEmpty(zzeieVar.zznkm) ? zzeieVar.zznkm : zzbVar.zzbnr(), zza(zzeieVar));
                    declaredMethod.invoke(appMeasurement, zza2);
                } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                    Log.e("FirebaseAbtUtil", "Could not complete the operation due to an internal error.", e);
                }
            } catch (NoSuchFieldException e2) {
                e = e2;
                Log.e("FirebaseAbtUtil", "Could not complete the operation due to an internal error.", e);
            }
        } catch (ClassNotFoundException e3) {
            e = e3;
            Log.e("FirebaseAbtUtil", "Could not complete the operation due to an internal error.", e);
        } catch (IllegalAccessException e4) {
            e = e4;
            Log.e("FirebaseAbtUtil", "Could not complete the operation due to an internal error.", e);
        }
    }

    private static zzeie zzak(byte[] bArr) {
        try {
            return zzeie.zzaz(bArr);
        } catch (zzehf unused) {
            return null;
        }
    }

    private static String zzar(Object obj) throws ClassNotFoundException, NoSuchFieldException, IllegalAccessException {
        return (String) Class.forName("com.google.android.gms.measurement.AppMeasurement$ConditionalUserProperty").getField("mName").get(obj);
    }

    private static String zzas(Object obj) throws ClassNotFoundException, NoSuchFieldException, IllegalAccessException {
        return (String) Class.forName("com.google.android.gms.measurement.AppMeasurement$ConditionalUserProperty").getField("mValue").get(obj);
    }

    private static Bundle zzay(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(str, str2);
        return bundle;
    }

    private static int zzb(AppMeasurement appMeasurement, String str) {
        try {
            Method declaredMethod = AppMeasurement.class.getDeclaredMethod("getMaxUserProperties", String.class);
            declaredMethod.setAccessible(true);
            return ((Integer) declaredMethod.invoke(appMeasurement, str)).intValue();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            Log.e("FirebaseAbtUtil", "Could not complete the operation due to an internal error.", e);
            return 20;
        }
    }

    private static AppMeasurement zzcs(Context context) {
        try {
            return AppMeasurement.getInstance(context);
        } catch (NoClassDefFoundError unused) {
            return null;
        }
    }

    private static boolean zzeh(Context context) {
        if (zzcs(context) == null) {
            if (Log.isLoggable("FirebaseAbtUtil", 2)) {
                Log.v("FirebaseAbtUtil", "Firebase Analytics not available");
            }
            return false;
        }
        try {
            Class.forName("com.google.android.gms.measurement.AppMeasurement$ConditionalUserProperty");
            return true;
        } catch (ClassNotFoundException unused) {
            if (Log.isLoggable("FirebaseAbtUtil", 2)) {
                Log.v("FirebaseAbtUtil", "Firebase Analytics library is missing support for abt. Please update to a more recent version.");
            }
            return false;
        }
    }
}