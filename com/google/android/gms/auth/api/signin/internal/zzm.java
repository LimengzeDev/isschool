package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.zzbcl;

public final class zzm implements Parcelable.Creator<zzn> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzn createFromParcel(Parcel parcel) {
        int zzd = zzbcl.zzd(parcel);
        int i = 0;
        Bundle bundle = null;
        int i2 = 0;
        while (parcel.dataPosition() < zzd) {
            int readInt = parcel.readInt();
            int i3 = 65535 & readInt;
            if (i3 == 1) {
                i = zzbcl.zzg(parcel, readInt);
            } else if (i3 == 2) {
                i2 = zzbcl.zzg(parcel, readInt);
            } else if (i3 != 3) {
                zzbcl.zzb(parcel, readInt);
            } else {
                bundle = zzbcl.zzs(parcel, readInt);
            }
        }
        zzbcl.zzaf(parcel, zzd);
        return new zzn(i, i2, bundle);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzn[] newArray(int i) {
        return new zzn[i];
    }
}