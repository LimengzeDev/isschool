package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public final class zzbdj implements Parcelable.Creator<zzbdh> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbdh createFromParcel(Parcel parcel) {
        int zzd = zzbcl.zzd(parcel);
        int i = 0;
        ArrayList arrayList = null;
        while (parcel.dataPosition() < zzd) {
            int readInt = parcel.readInt();
            int i2 = 65535 & readInt;
            if (i2 == 1) {
                i = zzbcl.zzg(parcel, readInt);
            } else if (i2 != 2) {
                zzbcl.zzb(parcel, readInt);
            } else {
                arrayList = zzbcl.zzc(parcel, readInt, zzbdi.CREATOR);
            }
        }
        zzbcl.zzaf(parcel, zzd);
        return new zzbdh(i, arrayList);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbdh[] newArray(int i) {
        return new zzbdh[i];
    }
}