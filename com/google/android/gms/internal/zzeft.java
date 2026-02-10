package com.google.android.gms.internal;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zzeft {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static String zza(zzefq zzefqVar, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        zza(zzefqVar, sb, 0);
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x018d, code lost:
        if (((java.lang.Boolean) r9).booleanValue() == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x018f, code lost:
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x019f, code lost:
        if (((java.lang.Integer) r9).intValue() == 0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01b0, code lost:
        if (((java.lang.Float) r9).floatValue() == 0.0f) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01c2, code lost:
        if (((java.lang.Double) r9).doubleValue() == 0.0d) goto L64;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void zza(zzefq zzefqVar, StringBuilder sb, int i) {
        Method[] declaredMethods;
        boolean equals;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        TreeSet<String> treeSet = new TreeSet();
        for (Method method : zzefqVar.getClass().getDeclaredMethods()) {
            hashMap2.put(method.getName(), method);
            if (method.getParameterTypes().length == 0) {
                hashMap.put(method.getName(), method);
                if (method.getName().startsWith("get")) {
                    treeSet.add(method.getName());
                }
            }
        }
        for (String str : treeSet) {
            String replaceFirst = str.replaceFirst("get", "");
            boolean z = true;
            if (replaceFirst.endsWith("List") && !replaceFirst.endsWith("OrBuilderList")) {
                String valueOf = String.valueOf(replaceFirst.substring(0, 1).toLowerCase());
                String valueOf2 = String.valueOf(replaceFirst.substring(1, replaceFirst.length() - 4));
                String concat = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
                String valueOf3 = String.valueOf(replaceFirst);
                Method method2 = (Method) hashMap.get(valueOf3.length() != 0 ? "get".concat(valueOf3) : new String("get"));
                if (method2 != null && method2.getReturnType().equals(List.class)) {
                    zzb(sb, i, zzrm(concat), zzeev.zza(method2, zzefqVar, new Object[0]));
                }
            }
            String valueOf4 = String.valueOf(replaceFirst);
            if (((Method) hashMap2.get(valueOf4.length() != 0 ? "set".concat(valueOf4) : new String("set"))) != null) {
                if (replaceFirst.endsWith("Bytes")) {
                    String valueOf5 = String.valueOf(replaceFirst.substring(0, replaceFirst.length() - 5));
                    if (!hashMap.containsKey(valueOf5.length() != 0 ? "get".concat(valueOf5) : new String("get"))) {
                    }
                }
                String valueOf6 = String.valueOf(replaceFirst.substring(0, 1).toLowerCase());
                String valueOf7 = String.valueOf(replaceFirst.substring(1));
                String concat2 = valueOf7.length() != 0 ? valueOf6.concat(valueOf7) : new String(valueOf6);
                String valueOf8 = String.valueOf(replaceFirst);
                Method method3 = (Method) hashMap.get(valueOf8.length() != 0 ? "get".concat(valueOf8) : new String("get"));
                String valueOf9 = String.valueOf(replaceFirst);
                Method method4 = (Method) hashMap.get(valueOf9.length() != 0 ? "has".concat(valueOf9) : new String("has"));
                if (method3 != null) {
                    Object zza = zzeev.zza(method3, zzefqVar, new Object[0]);
                    if (method4 == null) {
                        if (!(zza instanceof Boolean)) {
                            if (!(zza instanceof Integer)) {
                                if (!(zza instanceof Float)) {
                                    if (!(zza instanceof Double)) {
                                        if (zza instanceof String) {
                                            equals = zza.equals("");
                                        } else if (zza instanceof zzeec) {
                                            equals = zza.equals(zzeec.zznbd);
                                        } else {
                                            equals = !(zza instanceof zzefq) ? false : false;
                                        }
                                    }
                                }
                            }
                        }
                        if (equals) {
                            z = false;
                        }
                    } else {
                        z = ((Boolean) zzeev.zza(method4, zzefqVar, new Object[0])).booleanValue();
                    }
                    if (z) {
                        zzb(sb, i, zzrm(concat2), zza);
                    }
                }
            }
        }
        if (zzefqVar instanceof zzefa) {
            Iterator<Map.Entry<Object, Object>> it = ((zzefa) zzefqVar).zzncl.iterator();
            if (it.hasNext()) {
                it.next().getKey();
                throw new NoSuchMethodError();
            }
        }
        zzeev zzeevVar = (zzeev) zzefqVar;
        if (zzeevVar.zznce != null) {
            zzeevVar.zznce.zzd(sb, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final void zzb(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            for (Object obj2 : (List) obj) {
                zzb(sb, i, str, obj2);
            }
            return;
        }
        sb.append('\n');
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(' ');
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(zzege.zzac(zzeec.zzri((String) obj)));
            sb.append('\"');
        } else if (obj instanceof zzeec) {
            sb.append(": \"");
            sb.append(zzege.zzac((zzeec) obj));
            sb.append('\"');
        } else if (!(obj instanceof zzeev)) {
            sb.append(": ");
            sb.append(obj.toString());
        } else {
            sb.append(" {");
            zza((zzeev) obj, sb, i + 2);
            sb.append("\n");
            for (int i3 = 0; i3 < i; i3++) {
                sb.append(' ');
            }
            sb.append("}");
        }
    }

    private static final String zzrm(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (Character.isUpperCase(charAt)) {
                sb.append("_");
            }
            sb.append(Character.toLowerCase(charAt));
        }
        return sb.toString();
    }
}