package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public final class zzbdu implements Parcelable.Creator<zzbdr> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbdr createFromParcel(Parcel parcel) {
        int zzd = zzbcl.zzd(parcel);
        ArrayList arrayList = null;
        String str = null;
        int i = 0;
        while (parcel.dataPosition() < zzd) {
            int readInt = parcel.readInt();
            int i2 = 65535 & readInt;
            if (i2 == 1) {
                i = zzbcl.zzg(parcel, readInt);
            } else if (i2 == 2) {
                arrayList = zzbcl.zzc(parcel, readInt, zzbds.CREATOR);
            } else if (i2 != 3) {
                zzbcl.zzb(parcel, readInt);
            } else {
                str = zzbcl.zzq(parcel, readInt);
            }
        }
        zzbcl.zzaf(parcel, zzd);
        return new zzbdr(i, arrayList, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbdr[] newArray(int i) {
        return new zzbdr[i];
    }
}