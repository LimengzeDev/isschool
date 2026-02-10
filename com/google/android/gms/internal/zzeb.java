package com.google.android.gms.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public class zzeb implements IInterface {
    private final IBinder zzajw;
    private final String zzajx;

    /* JADX INFO: Access modifiers changed from: protected */
    public zzeb(IBinder iBinder, String str) {
        this.zzajw = iBinder;
        this.zzajx = str;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.zzajw;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Parcel zza(int i, Parcel parcel) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                this.zzajw.transact(i, parcel, obtain, 0);
                obtain.readException();
                return obtain;
            } catch (RuntimeException e) {
                obtain.recycle();
                throw e;
            }
        } finally {
            parcel.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Parcel zzax() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.zzajx);
        return obtain;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzb(int i, Parcel parcel) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        try {
            this.zzajw.transact(i, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzc(int i, Parcel parcel) throws RemoteException {
        try {
            this.zzajw.transact(i, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}