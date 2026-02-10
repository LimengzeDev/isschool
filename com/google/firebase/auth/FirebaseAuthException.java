package com.google.firebase.auth;

import com.google.android.gms.common.internal.zzbp;
import com.google.firebase.FirebaseException;

public class FirebaseAuthException extends FirebaseException {
    private final String zzliw;

    public FirebaseAuthException(String str, String str2) {
        super(str2);
        this.zzliw = zzbp.zzgg(str);
    }

    public String getErrorCode() {
        return this.zzliw;
    }
}