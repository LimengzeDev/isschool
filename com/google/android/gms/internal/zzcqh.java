package com.google.android.gms.internal;

import android.content.Context;
import android.os.PowerManager;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.zzbp;

public final class zzcqh {
    private static boolean DEBUG = false;
    private static String TAG = "WakeLock";
    private static String zzjnz = "*gcore*:";
    private final Context mContext;
    private final String zzfxy;
    private final String zzfya;
    private final PowerManager.WakeLock zzjoa;
    private WorkSource zzjob;
    private final int zzjoc;
    private final String zzjod;
    private boolean zzjoe;
    private int zzjof;
    private int zzjog;

    public zzcqh(Context context, int i, String str) {
        this(context, 1, str, null, context == null ? null : context.getPackageName());
    }

    private zzcqh(Context context, int i, String str, String str2, String str3) {
        this(context, 1, str, null, str3, null);
    }

    private zzcqh(Context context, int i, String str, String str2, String str3, String str4) {
        this.zzjoe = true;
        zzbp.zzh(str, "Wake lock name can NOT be empty");
        this.zzjoc = i;
        this.zzjod = null;
        this.zzfya = null;
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.zzfxy = str;
        } else {
            String valueOf = String.valueOf(zzjnz);
            String valueOf2 = String.valueOf(str);
            this.zzfxy = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
        }
        PowerManager.WakeLock newWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(i, str);
        this.zzjoa = newWakeLock;
        if (com.google.android.gms.common.util.zzw.zzco(applicationContext)) {
            WorkSource zzac = com.google.android.gms.common.util.zzw.zzac(context, com.google.android.gms.common.util.zzs.zzgm(str3) ? context.getPackageName() : str3);
            this.zzjob = zzac;
            if (zzac == null || !com.google.android.gms.common.util.zzw.zzco(applicationContext)) {
                return;
            }
            WorkSource workSource = this.zzjob;
            if (workSource != null) {
                workSource.add(zzac);
            } else {
                this.zzjob = zzac;
            }
            try {
                newWakeLock.setWorkSource(this.zzjob);
            } catch (IllegalArgumentException e) {
                Log.wtf(TAG, e.toString());
            }
        }
    }

    private final String zzg(String str, boolean z) {
        if (this.zzjoe && z) {
            return null;
        }
        return this.zzjod;
    }

    private final boolean zzlb(String str) {
        String str2 = null;
        return (TextUtils.isEmpty(null) || str2.equals(this.zzjod)) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
        if (r12 == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0031, code lost:
        if (r10.zzjog == 0) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void acquire(long j) {
        boolean zzlb = zzlb(null);
        String zzg = zzg(null, zzlb);
        synchronized (this) {
            if ((this.zzjof > 0 || this.zzjog > 0) && !this.zzjoa.isHeld()) {
                this.zzjof = 0;
                this.zzjog = 0;
            }
            boolean z = this.zzjoe;
            if (z) {
                int i = this.zzjof;
                this.zzjof = i + 1;
                if (i != 0) {
                }
                com.google.android.gms.common.stats.zze.zzalc();
                com.google.android.gms.common.stats.zze.zza(this.mContext, com.google.android.gms.common.stats.zzc.zza(this.zzjoa, zzg), 7, this.zzfxy, zzg, null, this.zzjoc, com.google.android.gms.common.util.zzw.zzb(this.zzjob), 1000L);
                this.zzjog++;
            }
            if (!z) {
            }
        }
        this.zzjoa.acquire(1000L);
    }

    public final boolean isHeld() {
        return this.zzjoa.isHeld();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
        if (r11.zzjog == 1) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
        if (r1 == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void release() {
        boolean zzlb = zzlb(null);
        String zzg = zzg(null, zzlb);
        synchronized (this) {
            boolean z = this.zzjoe;
            if (z) {
                int i = this.zzjof - 1;
                this.zzjof = i;
                if (i != 0) {
                }
                com.google.android.gms.common.stats.zze.zzalc();
                com.google.android.gms.common.stats.zze.zza(this.mContext, com.google.android.gms.common.stats.zzc.zza(this.zzjoa, zzg), 8, this.zzfxy, zzg, null, this.zzjoc, com.google.android.gms.common.util.zzw.zzb(this.zzjob));
                this.zzjog--;
            }
            if (!z) {
            }
        }
        this.zzjoa.release();
    }

    public final void setReferenceCounted(boolean z) {
        this.zzjoa.setReferenceCounted(false);
        this.zzjoe = false;
    }
}