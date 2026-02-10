package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.internal.zzbcl;

public final class zzbv implements Parcelable.Creator<zzbu> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbu createFromParcel(Parcel parcel) {
        int zzd = zzbcl.zzd(parcel);
        int i = 0;
        Scope[] scopeArr = null;
        int i2 = 0;
        int i3 = 0;
        while (parcel.dataPosition() < zzd) {
            int readInt = parcel.readInt();
            int i4 = 65535 & readInt;
            if (i4 == 1) {
                i = zzbcl.zzg(parcel, readInt);
            } else if (i4 == 2) {
                i2 = zzbcl.zzg(parcel, readInt);
            } else if (i4 == 3) {
                i3 = zzbcl.zzg(parcel, readInt);
            } else if (i4 != 4) {
                zzbcl.zzb(parcel, readInt);
            } else {
                scopeArr = (Scope[]) zzbcl.zzb(parcel, readInt, Scope.CREATOR);
            }
        }
        zzbcl.zzaf(parcel, zzd);
        return new zzbu(i, i2, i3, scopeArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbu[] newArray(int i) {
        return new zzbu[i];
    }
}