package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.internal.zzbcl;

public final class zzbt implements Parcelable.Creator<zzbs> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbs createFromParcel(Parcel parcel) {
        int zzd = zzbcl.zzd(parcel);
        IBinder iBinder = null;
        ConnectionResult connectionResult = null;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (parcel.dataPosition() < zzd) {
            int readInt = parcel.readInt();
            int i2 = 65535 & readInt;
            if (i2 == 1) {
                i = zzbcl.zzg(parcel, readInt);
            } else if (i2 == 2) {
                iBinder = zzbcl.zzr(parcel, readInt);
            } else if (i2 == 3) {
                connectionResult = (ConnectionResult) zzbcl.zza(parcel, readInt, ConnectionResult.CREATOR);
            } else if (i2 == 4) {
                z = zzbcl.zzc(parcel, readInt);
            } else if (i2 != 5) {
                zzbcl.zzb(parcel, readInt);
            } else {
                z2 = zzbcl.zzc(parcel, readInt);
            }
        }
        zzbcl.zzaf(parcel, zzd);
        return new zzbs(i, iBinder, connectionResult, z, z2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzbs[] newArray(int i) {
        return new zzbs[i];
    }
}