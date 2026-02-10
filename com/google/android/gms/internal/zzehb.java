package com.google.android.gms.internal;

import com.google.android.gms.internal.zzeha;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

public final class zzehb<M extends zzeha<M>, T> {
    public final int tag;
    private int type;
    protected final Class<T> zzmju;
    private zzeev<?, ?> zzncg;
    protected final boolean zzngh;

    private zzehb(int i, Class<T> cls, int i2, boolean z) {
        this(11, cls, null, i2, false);
    }

    private zzehb(int i, Class<T> cls, zzeev<?, ?> zzeevVar, int i2, boolean z) {
        this.type = i;
        this.zzmju = cls;
        this.tag = i2;
        this.zzngh = false;
        this.zzncg = null;
    }

    public static <M extends zzeha<M>, T extends zzehg> zzehb<M, T> zza(int i, Class<T> cls, long j) {
        return new zzehb<>(11, cls, (int) j, false);
    }

    private final Object zzb(zzegx zzegxVar) {
        Class componentType = this.zzngh ? this.zzmju.getComponentType() : this.zzmju;
        try {
            int i = this.type;
            if (i == 10) {
                zzehg zzehgVar = (zzehg) componentType.newInstance();
                zzegxVar.zza(zzehgVar, this.tag >>> 3);
                return zzehgVar;
            } else if (i == 11) {
                zzehg zzehgVar2 = (zzehg) componentType.newInstance();
                zzegxVar.zza(zzehgVar2);
                return zzehgVar2;
            } else {
                int i2 = this.type;
                StringBuilder sb = new StringBuilder(24);
                sb.append("Unknown type ");
                sb.append(i2);
                throw new IllegalArgumentException(sb.toString());
            }
        } catch (IOException e) {
            throw new IllegalArgumentException("Error reading extension field", e);
        } catch (IllegalAccessException e2) {
            String valueOf = String.valueOf(componentType);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 33);
            sb2.append("Error creating instance of class ");
            sb2.append(valueOf);
            throw new IllegalArgumentException(sb2.toString(), e2);
        } catch (InstantiationException e3) {
            String valueOf2 = String.valueOf(componentType);
            StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf2).length() + 33);
            sb3.append("Error creating instance of class ");
            sb3.append(valueOf2);
            throw new IllegalArgumentException(sb3.toString(), e3);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzehb) {
            zzehb zzehbVar = (zzehb) obj;
            return this.type == zzehbVar.type && this.zzmju == zzehbVar.zzmju && this.tag == zzehbVar.tag && this.zzngh == zzehbVar.zzngh;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.type + 1147) * 31) + this.zzmju.hashCode()) * 31) + this.tag) * 31) + (this.zzngh ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zza(Object obj, zzegy zzegyVar) {
        try {
            zzegyVar.zzhf(this.tag);
            int i = this.type;
            if (i == 10) {
                ((zzehg) obj).zza(zzegyVar);
                zzegyVar.zzu(this.tag >>> 3, 4);
            } else if (i == 11) {
                zzegyVar.zzb((zzehg) obj);
            } else {
                int i2 = this.type;
                StringBuilder sb = new StringBuilder(24);
                sb.append("Unknown type ");
                sb.append(i2);
                throw new IllegalArgumentException(sb.toString());
            }
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final T zzav(List<zzehi> list) {
        if (list == null) {
            return null;
        }
        if (!this.zzngh) {
            if (list.isEmpty()) {
                return null;
            }
            return this.zzmju.cast(zzb(zzegx.zzav(list.get(list.size() - 1).zzjaw)));
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            zzehi zzehiVar = list.get(i);
            if (zzehiVar.zzjaw.length != 0) {
                arrayList.add(zzb(zzegx.zzav(zzehiVar.zzjaw)));
            }
        }
        int size = arrayList.size();
        if (size == 0) {
            return null;
        }
        Class<T> cls = this.zzmju;
        T cast = cls.cast(Array.newInstance(cls.getComponentType(), size));
        for (int i2 = 0; i2 < size; i2++) {
            Array.set(cast, i2, arrayList.get(i2));
        }
        return cast;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int zzbw(Object obj) {
        int i = this.tag >>> 3;
        int i2 = this.type;
        if (i2 != 10) {
            if (i2 == 11) {
                return zzegy.zzb(i, (zzehg) obj);
            }
            int i3 = this.type;
            StringBuilder sb = new StringBuilder(24);
            sb.append("Unknown type ");
            sb.append(i3);
            throw new IllegalArgumentException(sb.toString());
        }
        return (zzegy.zzgs(i) << 1) + ((zzehg) obj).zzhi();
    }
}