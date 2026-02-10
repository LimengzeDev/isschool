package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public final class zzbdv implements Parcelable.Creator<zzbds> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbds createFromParcel(Parcel parcel) {
        int zzd = zzbcl.zzd(parcel);
        String str = null;
        ArrayList arrayList = null;
        int i = 0;
        while (parcel.dataPosition() < zzd) {
            int readInt = parcel.readInt();
            int i2 = 65535 & readInt;
            if (i2 == 1) {
                i = zzbcl.zzg(parcel, readInt);
            } else if (i2 == 2) {
                str = zzbcl.zzq(parcel, readInt);
            } else if (i2 != 3) {
                zzbcl.zzb(parcel, readInt);
            } else {
                arrayList = zzbcl.zzc(parcel, readInt, zzbdt.CREATOR);
            }
        }
        zzbcl.zzaf(parcel, zzd);
        return new zzbds(i, str, arrayList);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbds[] newArray(int i) {
        return new zzbds[i];
    }
}