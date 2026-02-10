package com.google.android.gms.internal;

import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;

public final class zzcpp {
    public static final Api<zzcpt> API;
    public static final Api.zza<zzcqc, zzcpt> zzdwp;
    private static Scope zzecc;
    private static Scope zzecd;
    private static Api<Object> zzgdm;
    private static Api.zza<zzcqc, Object> zzjnn;
    private static Api.zzf<zzcqc> zzdwo = new Api.zzf<>();
    private static Api.zzf<zzcqc> zzjnm = new Api.zzf<>();

    static {
        zzcpq zzcpqVar = new zzcpq();
        zzdwp = zzcpqVar;
        zzjnn = new zzcpr();
        zzecc = new Scope(Scopes.PROFILE);
        zzecd = new Scope(Scopes.EMAIL);
        API = new Api<>("SignIn.API", zzcpqVar, zzdwo);
        zzgdm = new Api<>("SignIn.INTERNAL_API", zzjnn, zzjnm);
    }
}