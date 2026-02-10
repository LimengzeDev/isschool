package com.google.android.gms.common.data;

import android.content.ContentValues;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.internal.zzbco;

public class zzd<T extends zzbco> extends AbstractDataBuffer<T> {
    private static final String[] zzfqi = {"data"};
    private final Parcelable.Creator<T> zzfqj;

    public zzd(DataHolder dataHolder, Parcelable.Creator<T> creator) {
        super(dataHolder);
        this.zzfqj = creator;
    }

    public static <T extends zzbco> void zza(DataHolder.zza zzaVar, T t) {
        Parcel obtain = Parcel.obtain();
        t.writeToParcel(obtain, 0);
        ContentValues contentValues = new ContentValues();
        contentValues.put("data", obtain.marshall());
        zzaVar.zza(contentValues);
        obtain.recycle();
    }

    public static DataHolder.zza zzaiv() {
        return DataHolder.zza(zzfqi);
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    /* renamed from: zzbw */
    public T get(int i) {
        byte[] zzg = this.zzfle.zzg("data", i, this.zzfle.zzbx(i));
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(zzg, 0, zzg.length);
        obtain.setDataPosition(0);
        T createFromParcel = this.zzfqj.createFromParcel(obtain);
        obtain.recycle();
        return createFromParcel;
    }
}