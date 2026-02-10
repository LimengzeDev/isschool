package com.google.firebase;

import com.google.android.gms.common.internal.zzbp;

public class FirebaseException extends Exception {
    @Deprecated
    protected FirebaseException() {
    }

    public FirebaseException(String str) {
        super(zzbp.zzh(str, "Detail message must not be empty"));
    }

    public FirebaseException(String str, Throwable th) {
        super(zzbp.zzh(str, "Detail message must not be empty"), th);
    }
}