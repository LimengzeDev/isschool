package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

public final class zzcnc implements Parcelable.Creator<zzcmw> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzcmw createFromParcel(Parcel parcel) {
        int zzd = zzbcl.zzd(parcel);
        String str = null;
        byte[] bArr = null;
        byte[][] bArr2 = null;
        byte[][] bArr3 = null;
        byte[][] bArr4 = null;
        byte[][] bArr5 = null;
        int[] iArr = null;
        byte[][] bArr6 = null;
        while (parcel.dataPosition() < zzd) {
            int readInt = parcel.readInt();
            switch (65535 & readInt) {
                case 2:
                    str = zzbcl.zzq(parcel, readInt);
                    break;
                case 3:
                    bArr = zzbcl.zzt(parcel, readInt);
                    break;
                case 4:
                    bArr2 = zzbcl.zzu(parcel, readInt);
                    break;
                case 5:
                    bArr3 = zzbcl.zzu(parcel, readInt);
                    break;
                case 6:
                    bArr4 = zzbcl.zzu(parcel, readInt);
                    break;
                case 7:
                    bArr5 = zzbcl.zzu(parcel, readInt);
                    break;
                case 8:
                    iArr = zzbcl.zzw(parcel, readInt);
                    break;
                case 9:
                    bArr6 = zzbcl.zzu(parcel, readInt);
                    break;
                default:
                    zzbcl.zzb(parcel, readInt);
                    break;
            }
        }
        zzbcl.zzaf(parcel, zzd);
        return new zzcmw(str, bArr, bArr2, bArr3, bArr4, bArr5, iArr, bArr6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzcmw[] newArray(int i) {
        return new zzcmw[i];
    }
}