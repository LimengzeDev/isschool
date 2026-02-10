package com.google.android.gms.internal;

import com.google.android.gms.common.internal.zzbf;
import java.util.Arrays;

public final class zzeap {
    private String zzdxs;

    public zzeap(String str) {
        this.zzdxs = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzeap) {
            return zzbf.equal(this.zzdxs, ((zzeap) obj).zzdxs);
        }
        return false;
    }

    public final String getToken() {
        return this.zzdxs;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zzdxs});
    }

    public final String toString() {
        return zzbf.zzt(this).zzg("token", this.zzdxs).toString();
    }
}