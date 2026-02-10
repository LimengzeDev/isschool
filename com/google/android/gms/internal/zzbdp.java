package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

public final class zzbdp implements Parcelable.Creator<zzbdm> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbdm createFromParcel(Parcel parcel) {
        int zzd = zzbcl.zzd(parcel);
        String str = null;
        String str2 = null;
        zzbdf zzbdfVar = null;
        int i = 0;
        int i2 = 0;
        boolean z = false;
        int i3 = 0;
        boolean z2 = false;
        int i4 = 0;
        while (parcel.dataPosition() < zzd) {
            int readInt = parcel.readInt();
            switch (65535 & readInt) {
                case 1:
                    i = zzbcl.zzg(parcel, readInt);
                    break;
                case 2:
                    i2 = zzbcl.zzg(parcel, readInt);
                    break;
                case 3:
                    z = zzbcl.zzc(parcel, readInt);
                    break;
                case 4:
                    i3 = zzbcl.zzg(parcel, readInt);
                    break;
                case 5:
                    z2 = zzbcl.zzc(parcel, readInt);
                    break;
                case 6:
                    str = zzbcl.zzq(parcel, readInt);
                    break;
                case 7:
                    i4 = zzbcl.zzg(parcel, readInt);
                    break;
                case 8:
                    str2 = zzbcl.zzq(parcel, readInt);
                    break;
                case 9:
                    zzbdfVar = (zzbdf) zzbcl.zza(parcel, readInt, zzbdf.CREATOR);
                    break;
                default:
                    zzbcl.zzb(parcel, readInt);
                    break;
            }
        }
        zzbcl.zzaf(parcel, zzd);
        return new zzbdm(i, i2, z, i3, z2, str, i4, str2, zzbdfVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbdm[] newArray(int i) {
        return new zzbdm[i];
    }
}