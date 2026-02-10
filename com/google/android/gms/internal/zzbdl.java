package com.google.android.gms.internal;

import com.google.android.gms.common.internal.zzbp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public abstract class zzbdl {
    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    public static <O, I> I zza(zzbdm<I, O> zzbdmVar, Object obj) {
        zzbdn zzbdnVar;
        zzbdnVar = ((zzbdm) zzbdmVar).zzfwy;
        return zzbdnVar != null ? zzbdmVar.convertBack(obj) : obj;
    }

    private static void zza(StringBuilder sb, zzbdm zzbdmVar, Object obj) {
        String str;
        if (zzbdmVar.zzfwp == 11) {
            str = zzbdmVar.zzfwv.cast(obj).toString();
        } else if (zzbdmVar.zzfwp != 7) {
            sb.append(obj);
            return;
        } else {
            str = "\"";
            sb.append("\"");
            sb.append(com.google.android.gms.common.util.zzn.zzgl((String) obj));
        }
        sb.append(str);
    }

    private static void zza(StringBuilder sb, zzbdm zzbdmVar, ArrayList<Object> arrayList) {
        sb.append("[");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(",");
            }
            Object obj = arrayList.get(i);
            if (obj != null) {
                zza(sb, zzbdmVar, obj);
            }
        }
        sb.append("]");
    }

    public String toString() {
        String encode;
        Map<String, zzbdm<?, ?>> zzzz = zzzz();
        StringBuilder sb = new StringBuilder(100);
        for (String str : zzzz.keySet()) {
            zzbdm<?, ?> zzbdmVar = zzzz.get(str);
            if (zza(zzbdmVar)) {
                Object zza = zza(zzbdmVar, zzb(zzbdmVar));
                sb.append(sb.length() == 0 ? "{" : ",");
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                if (zza != null) {
                    switch (zzbdmVar.zzfwr) {
                        case 8:
                            sb.append("\"");
                            encode = com.google.android.gms.common.util.zzb.encode((byte[]) zza);
                            sb.append(encode);
                            sb.append("\"");
                            break;
                        case 9:
                            sb.append("\"");
                            encode = com.google.android.gms.common.util.zzb.zzj((byte[]) zza);
                            sb.append(encode);
                            sb.append("\"");
                            break;
                        case 10:
                            com.google.android.gms.common.util.zzo.zza(sb, (HashMap) zza);
                            break;
                        default:
                            if (zzbdmVar.zzfwq) {
                                zza(sb, (zzbdm) zzbdmVar, (ArrayList<Object>) zza);
                                break;
                            } else {
                                zza(sb, zzbdmVar, zza);
                                break;
                            }
                    }
                } else {
                    sb.append("null");
                }
            }
        }
        sb.append(sb.length() > 0 ? "}" : "{}");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean zza(zzbdm zzbdmVar) {
        if (zzbdmVar.zzfwr == 11) {
            boolean z = zzbdmVar.zzfws;
            String str = zzbdmVar.zzfwt;
            if (z) {
                throw new UnsupportedOperationException("Concrete type arrays not supported");
            }
            throw new UnsupportedOperationException("Concrete types not supported");
        }
        return zzgj(zzbdmVar.zzfwt);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Object zzb(zzbdm zzbdmVar) {
        String str = zzbdmVar.zzfwt;
        if (zzbdmVar.zzfwv != null) {
            zzgi(zzbdmVar.zzfwt);
            zzbp.zza(true, "Concrete field shouldn't be value object: %s", zzbdmVar.zzfwt);
            boolean z = zzbdmVar.zzfws;
            try {
                char upperCase = Character.toUpperCase(str.charAt(0));
                String substring = str.substring(1);
                StringBuilder sb = new StringBuilder(String.valueOf(substring).length() + 4);
                sb.append("get");
                sb.append(upperCase);
                sb.append(substring);
                return getClass().getMethod(sb.toString(), new Class[0]).invoke(this, new Object[0]);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        return zzgi(zzbdmVar.zzfwt);
    }

    protected abstract Object zzgi(String str);

    protected abstract boolean zzgj(String str);

    public abstract Map<String, zzbdm<?, ?>> zzzz();
}