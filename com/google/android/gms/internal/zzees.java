package com.google.android.gms.internal;

import com.google.android.gms.internal.zzeeu;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

final class zzees<FieldDescriptorType extends zzeeu<FieldDescriptorType>> {
    private static final zzees zzncb = new zzees(true);
    private boolean zzkff;
    private final zzefw<FieldDescriptorType, Object> zznbz;
    private boolean zznca;

    private zzees() {
        this.zznca = false;
        this.zznbz = zzefw.zzgv(16);
    }

    private zzees(boolean z) {
        this.zznca = false;
        zzefw<FieldDescriptorType, Object> zzgv = zzefw.zzgv(0);
        this.zznbz = zzgv;
        if (this.zzkff) {
            return;
        }
        zzgv.zzbht();
        this.zzkff = true;
    }

    private void zza(FieldDescriptorType fielddescriptortype, Object obj) {
        if (!fielddescriptortype.zzccu()) {
            zza(fielddescriptortype.zzcct(), obj);
        } else if (!(obj instanceof List)) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                zza(fielddescriptortype.zzcct(), obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof zzefl) {
            this.zznca = true;
        }
        this.zznbz.zza((zzefw<FieldDescriptorType, Object>) fielddescriptortype, (FieldDescriptorType) obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
        if ((r3 instanceof com.google.android.gms.internal.zzefg) == false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
        if ((r3 instanceof byte[]) == false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
        if ((r3 instanceof com.google.android.gms.internal.zzefl) == false) goto L7;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0046 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void zza(zzegr zzegrVar, Object obj) {
        zzeff.zzu(obj);
        boolean z = true;
        boolean z2 = false;
        switch (zzeet.zzncc[zzegrVar.zzcdy().ordinal()]) {
            case 1:
                z = obj instanceof Integer;
                z2 = z;
                if (z2) {
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                return;
            case 2:
                z = obj instanceof Long;
                z2 = z;
                if (z2) {
                }
                break;
            case 3:
                z = obj instanceof Float;
                z2 = z;
                if (z2) {
                }
                break;
            case 4:
                z = obj instanceof Double;
                z2 = z;
                if (z2) {
                }
                break;
            case 5:
                z = obj instanceof Boolean;
                z2 = z;
                if (z2) {
                }
                break;
            case 6:
                z = obj instanceof String;
                z2 = z;
                if (z2) {
                }
                break;
            case 7:
                if (!(obj instanceof zzeec)) {
                    break;
                }
                z2 = z;
                if (z2) {
                }
                break;
            case 8:
                if (!(obj instanceof Integer)) {
                    break;
                }
                z2 = z;
                if (z2) {
                }
                break;
            case 9:
                if (!(obj instanceof zzefq)) {
                    break;
                }
                z2 = z;
                if (z2) {
                }
                break;
            default:
                if (z2) {
                }
                break;
        }
    }

    public static <T extends zzeeu<T>> zzees<T> zzccs() {
        return new zzees<>();
    }

    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzees zzeesVar = new zzees();
        for (int i = 0; i < this.zznbz.zzcdi(); i++) {
            Map.Entry<FieldDescriptorType, Object> zzgw = this.zznbz.zzgw(i);
            zzeesVar.zza((zzees) zzgw.getKey(), zzgw.getValue());
        }
        for (Map.Entry<FieldDescriptorType, Object> entry : this.zznbz.zzcdj()) {
            zzeesVar.zza((zzees) entry.getKey(), entry.getValue());
        }
        zzeesVar.zznca = this.zznca;
        return zzeesVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzees) {
            return this.zznbz.equals(((zzees) obj).zznbz);
        }
        return false;
    }

    public final int hashCode() {
        return this.zznbz.hashCode();
    }

    public final Iterator<Map.Entry<FieldDescriptorType, Object>> iterator() {
        return this.zznca ? new zzefo(this.zznbz.entrySet().iterator()) : this.zznbz.entrySet().iterator();
    }
}