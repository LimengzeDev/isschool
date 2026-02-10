package com.google.android.gms.common.data;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.zzbcl;

public final class zzf implements Parcelable.Creator<DataHolder> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataHolder createFromParcel(Parcel parcel) {
        int zzd = zzbcl.zzd(parcel);
        String[] strArr = null;
        CursorWindow[] cursorWindowArr = null;
        Bundle bundle = null;
        int i = 0;
        int i2 = 0;
        while (parcel.dataPosition() < zzd) {
            int readInt = parcel.readInt();
            int i3 = 65535 & readInt;
            if (i3 == 1) {
                strArr = zzbcl.zzaa(parcel, readInt);
            } else if (i3 == 2) {
                cursorWindowArr = (CursorWindow[]) zzbcl.zzb(parcel, readInt, CursorWindow.CREATOR);
            } else if (i3 == 3) {
                i2 = zzbcl.zzg(parcel, readInt);
            } else if (i3 == 4) {
                bundle = zzbcl.zzs(parcel, readInt);
            } else if (i3 != 1000) {
                zzbcl.zzb(parcel, readInt);
            } else {
                i = zzbcl.zzg(parcel, readInt);
            }
        }
        zzbcl.zzaf(parcel, zzd);
        DataHolder dataHolder = new DataHolder(i, strArr, cursorWindowArr, i2, bundle);
        dataHolder.zzaiw();
        return dataHolder;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataHolder[] newArray(int i) {
        return new DataHolder[i];
    }
}