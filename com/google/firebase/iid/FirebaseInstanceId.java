package com.google.firebase.iid;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import androidx.collection.ArrayMap;
import com.google.common.base.Ascii;
import com.google.firebase.FirebaseApp;
import java.io.IOException;
import java.security.KeyPair;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

public class FirebaseInstanceId {
    private static Map<String, FirebaseInstanceId> zzhtm = new ArrayMap();
    private static zzk zzmlj;
    private final FirebaseApp zzmlk;
    private final zzj zzmll;
    private final String zzmlm;

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
        if (r5.isEmpty() != false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private FirebaseInstanceId(FirebaseApp firebaseApp, zzj zzjVar) {
        this.zzmlk = firebaseApp;
        this.zzmll = zzjVar;
        String gcmSenderId = firebaseApp.getOptions().getGcmSenderId();
        if (gcmSenderId == null) {
            gcmSenderId = firebaseApp.getOptions().getApplicationId();
            if (gcmSenderId.startsWith("1:")) {
                String[] split = gcmSenderId.split(":");
                if (split.length >= 2) {
                    gcmSenderId = split[1];
                }
                gcmSenderId = null;
            }
        }
        this.zzmlm = gcmSenderId;
        if (gcmSenderId == null) {
            throw new IllegalStateException("IID failing to initialize, FirebaseApp is missing project ID");
        }
        FirebaseInstanceIdService.zza(firebaseApp.getApplicationContext(), this);
    }

    public static FirebaseInstanceId getInstance() {
        return getInstance(FirebaseApp.getInstance());
    }

    public static synchronized FirebaseInstanceId getInstance(FirebaseApp firebaseApp) {
        FirebaseInstanceId firebaseInstanceId;
        synchronized (FirebaseInstanceId.class) {
            firebaseInstanceId = zzhtm.get(firebaseApp.getOptions().getApplicationId());
            if (firebaseInstanceId == null) {
                zzj zza = zzj.zza(firebaseApp.getApplicationContext(), null);
                if (zzmlj == null) {
                    zzmlj = new zzk(zzj.zzbyo());
                }
                FirebaseInstanceId firebaseInstanceId2 = new FirebaseInstanceId(firebaseApp, zza);
                zzhtm.put(firebaseApp.getOptions().getApplicationId(), firebaseInstanceId2);
                firebaseInstanceId = firebaseInstanceId2;
            }
        }
        return firebaseInstanceId;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String zza(KeyPair keyPair) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA1").digest(keyPair.getPublic().getEncoded());
            digest[0] = (byte) ((digest[0] & Ascii.SI) + 112);
            return Base64.encodeToString(digest, 0, 8, 11);
        } catch (NoSuchAlgorithmException unused) {
            Log.w("FirebaseInstanceId", "Unexpected error, device missing required alghorithms");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(Context context, zzr zzrVar) {
        zzrVar.zzasw();
        Intent intent = new Intent();
        intent.putExtra("CMD", "RST");
        zzq.zzbys().zze(context, intent);
    }

    private final void zzac(Bundle bundle) {
        bundle.putString("gmp_app_id", this.zzmlk.getOptions().getApplicationId());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzao(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            String valueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 23);
            sb.append("Failed to find package ");
            sb.append(valueOf);
            Log.w("FirebaseInstanceId", sb.toString());
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzk zzbyn() {
        return zzmlj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String zzdd(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            String valueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 38);
            sb.append("Never happens: can't find own package ");
            sb.append(valueOf);
            Log.w("FirebaseInstanceId", sb.toString());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzej(Context context) {
        return zzao(context, context.getPackageName());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zzek(Context context) {
        Intent intent = new Intent();
        intent.putExtra("CMD", "SYNC");
        zzq.zzbys().zze(context, intent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String zzm(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    public void deleteInstanceId() throws IOException {
        this.zzmll.zza("*", "*", null);
        this.zzmll.zzass();
    }

    public void deleteToken(String str, String str2) throws IOException {
        Bundle bundle = new Bundle();
        zzac(bundle);
        this.zzmll.zza(str, str2, bundle);
    }

    public long getCreationTime() {
        return this.zzmll.getCreationTime();
    }

    public String getId() {
        return zza(this.zzmll.zzasr());
    }

    public String getToken() {
        zzs zzbyl = zzbyl();
        if (zzbyl == null || zzbyl.zzqk(zzj.zzhts)) {
            FirebaseInstanceIdService.zzem(this.zzmlk.getApplicationContext());
        }
        if (zzbyl != null) {
            return zzbyl.zzkoo;
        }
        return null;
    }

    public String getToken(String str, String str2) throws IOException {
        Bundle bundle = new Bundle();
        zzac(bundle);
        return this.zzmll.getToken(str, str2, bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzs zzbyl() {
        return zzj.zzbyo().zzo("", this.zzmlm, "*");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zzbym() throws IOException {
        return getToken(this.zzmlm, "*");
    }

    public final void zzqa(String str) {
        zzmlj.zzqa(str);
        FirebaseInstanceIdService.zzem(this.zzmlk.getApplicationContext());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzqb(String str) throws IOException {
        zzs zzbyl = zzbyl();
        if (zzbyl == null || zzbyl.zzqk(zzj.zzhts)) {
            throw new IOException("token not available");
        }
        Bundle bundle = new Bundle();
        String valueOf = String.valueOf(str);
        bundle.putString("gcm.topic", valueOf.length() != 0 ? "/topics/".concat(valueOf) : new String("/topics/"));
        String str2 = zzbyl.zzkoo;
        String valueOf2 = String.valueOf(str);
        String concat = valueOf2.length() != 0 ? "/topics/".concat(valueOf2) : new String("/topics/");
        zzac(bundle);
        this.zzmll.zzb(str2, concat, bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzqc(String str) throws IOException {
        zzs zzbyl = zzbyl();
        if (zzbyl == null || zzbyl.zzqk(zzj.zzhts)) {
            throw new IOException("token not available");
        }
        Bundle bundle = new Bundle();
        String valueOf = String.valueOf(str);
        bundle.putString("gcm.topic", valueOf.length() != 0 ? "/topics/".concat(valueOf) : new String("/topics/"));
        zzj zzjVar = this.zzmll;
        String str2 = zzbyl.zzkoo;
        String valueOf2 = String.valueOf(str);
        zzjVar.zza(str2, valueOf2.length() != 0 ? "/topics/".concat(valueOf2) : new String("/topics/"), bundle);
    }
}