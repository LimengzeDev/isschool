package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.common.api.Scope;
import com.huawei.hms.api.HuaweiApiClientImpl;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.hyphenate.util.HanziToPinyin;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class zzd<T extends IInterface> {
    private static String[] zzfti = {"service_esmobile", "service_googleme"};
    private final Context mContext;
    final Handler mHandler;
    private final Object mLock;
    private final Looper zzakf;
    private final com.google.android.gms.common.zze zzfkn;
    private int zzfsn;
    private long zzfso;
    private long zzfsp;
    private int zzfsq;
    private long zzfsr;
    private zzal zzfss;
    private final zzaf zzfst;
    private final Object zzfsu;
    private zzax zzfsv;
    protected zzj zzfsw;
    private T zzfsx;
    private final ArrayList<zzi<?>> zzfsy;
    private zzl zzfsz;
    private int zzfta;
    private final zzf zzftb;
    private final zzg zzftc;
    private final int zzftd;
    private final String zzfte;
    private ConnectionResult zzftf;
    private boolean zzftg;
    protected AtomicInteger zzfth;

    protected zzd(Context context, Looper looper, int i, zzf zzfVar, zzg zzgVar, String str) {
        this(context, looper, zzaf.zzce(context), com.google.android.gms.common.zze.zzaex(), i, (zzf) zzbp.zzu(zzfVar), (zzg) zzbp.zzu(zzgVar), null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zzd(Context context, Looper looper, zzaf zzafVar, com.google.android.gms.common.zze zzeVar, int i, zzf zzfVar, zzg zzgVar, String str) {
        this.mLock = new Object();
        this.zzfsu = new Object();
        this.zzfsy = new ArrayList<>();
        this.zzfta = 1;
        this.zzftf = null;
        this.zzftg = false;
        this.zzfth = new AtomicInteger(0);
        this.mContext = (Context) zzbp.zzb(context, "Context must not be null");
        this.zzakf = (Looper) zzbp.zzb(looper, "Looper must not be null");
        this.zzfst = (zzaf) zzbp.zzb(zzafVar, "Supervisor must not be null");
        this.zzfkn = (com.google.android.gms.common.zze) zzbp.zzb(zzeVar, "API availability must not be null");
        this.mHandler = new zzh(this, looper);
        this.zzftd = i;
        this.zzftb = zzfVar;
        this.zzftc = zzgVar;
        this.zzfte = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(int i, T t) {
        zzal zzalVar;
        zzbp.zzbh((i == 4) == (t != null));
        synchronized (this.mLock) {
            this.zzfta = i;
            this.zzfsx = t;
            if (i != 1) {
                if (i == 2 || i == 3) {
                    if (this.zzfsz != null && (zzalVar = this.zzfss) != null) {
                        String zzakl = zzalVar.zzakl();
                        String packageName = this.zzfss.getPackageName();
                        StringBuilder sb = new StringBuilder(String.valueOf(zzakl).length() + 70 + String.valueOf(packageName).length());
                        sb.append("Calling connect() while still connected, missing disconnect() for ");
                        sb.append(zzakl);
                        sb.append(" on ");
                        sb.append(packageName);
                        Log.e("GmsClient", sb.toString());
                        this.zzfst.zza(this.zzfss.zzakl(), this.zzfss.getPackageName(), this.zzfss.zzakh(), this.zzfsz, zzajf());
                        this.zzfth.incrementAndGet();
                    }
                    this.zzfsz = new zzl(this, this.zzfth.get());
                    zzal zzalVar2 = new zzal(zzaje(), zzhc(), false, 129);
                    this.zzfss = zzalVar2;
                    if (!this.zzfst.zza(new zzag(zzalVar2.zzakl(), this.zzfss.getPackageName(), this.zzfss.zzakh()), this.zzfsz, zzajf())) {
                        String zzakl2 = this.zzfss.zzakl();
                        String packageName2 = this.zzfss.getPackageName();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(zzakl2).length() + 34 + String.valueOf(packageName2).length());
                        sb2.append("unable to connect to service: ");
                        sb2.append(zzakl2);
                        sb2.append(" on ");
                        sb2.append(packageName2);
                        Log.e("GmsClient", sb2.toString());
                        zza(16, (Bundle) null, this.zzfth.get());
                    }
                } else if (i == 4) {
                    zza((zzd<T>) t);
                }
            } else if (this.zzfsz != null) {
                this.zzfst.zza(zzhc(), zzaje(), 129, this.zzfsz, zzajf());
                this.zzfsz = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zza(int i, int i2, T t) {
        synchronized (this.mLock) {
            if (this.zzfta != i) {
                return false;
            }
            zza(i2, (int) t);
            return true;
        }
    }

    private final String zzajf() {
        String str = this.zzfte;
        return str == null ? this.mContext.getClass().getName() : str;
    }

    private final boolean zzajh() {
        boolean z;
        synchronized (this.mLock) {
            z = this.zzfta == 3;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zzajn() {
        if (this.zzftg || TextUtils.isEmpty(zzhd()) || TextUtils.isEmpty(null)) {
            return false;
        }
        try {
            Class.forName(zzhd());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzcd(int i) {
        int i2;
        if (zzajh()) {
            i2 = 5;
            this.zzftg = true;
        } else {
            i2 = 4;
        }
        Handler handler = this.mHandler;
        handler.sendMessage(handler.obtainMessage(i2, this.zzfth.get(), 16));
    }

    public void disconnect() {
        this.zzfth.incrementAndGet();
        synchronized (this.zzfsy) {
            int size = this.zzfsy.size();
            for (int i = 0; i < size; i++) {
                this.zzfsy.get(i).removeListener();
            }
            this.zzfsy.clear();
        }
        synchronized (this.zzfsu) {
            this.zzfsv = null;
        }
        zza(1, (int) null);
    }

    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int i;
        T t;
        zzax zzaxVar;
        synchronized (this.mLock) {
            i = this.zzfta;
            t = this.zzfsx;
        }
        synchronized (this.zzfsu) {
            zzaxVar = this.zzfsv;
        }
        printWriter.append((CharSequence) str).append("mConnectState=");
        printWriter.print(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? GrsBaseInfo.CountryCodeSource.UNKNOWN : "DISCONNECTING" : "CONNECTED" : "LOCAL_CONNECTING" : "REMOTE_CONNECTING" : "DISCONNECTED");
        printWriter.append(" mService=");
        if (t == null) {
            printWriter.append("null");
        } else {
            printWriter.append((CharSequence) zzhd()).append("@").append((CharSequence) Integer.toHexString(System.identityHashCode(t.asBinder())));
        }
        printWriter.append(" mServiceBroker=");
        if (zzaxVar == null) {
            printWriter.println("null");
        } else {
            printWriter.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(zzaxVar.asBinder())));
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        if (this.zzfsp > 0) {
            PrintWriter append = printWriter.append((CharSequence) str).append("lastConnectedTime=");
            long j = this.zzfsp;
            String format = simpleDateFormat.format(new Date(this.zzfsp));
            StringBuilder sb = new StringBuilder(String.valueOf(format).length() + 21);
            sb.append(j);
            sb.append(HanziToPinyin.Token.SEPARATOR);
            sb.append(format);
            append.println(sb.toString());
        }
        if (this.zzfso > 0) {
            printWriter.append((CharSequence) str).append("lastSuspendedCause=");
            int i2 = this.zzfsn;
            printWriter.append((CharSequence) (i2 != 1 ? i2 != 2 ? String.valueOf(i2) : "CAUSE_NETWORK_LOST" : "CAUSE_SERVICE_DISCONNECTED"));
            PrintWriter append2 = printWriter.append(" lastSuspendedTime=");
            long j2 = this.zzfso;
            String format2 = simpleDateFormat.format(new Date(this.zzfso));
            StringBuilder sb2 = new StringBuilder(String.valueOf(format2).length() + 21);
            sb2.append(j2);
            sb2.append(HanziToPinyin.Token.SEPARATOR);
            sb2.append(format2);
            append2.println(sb2.toString());
        }
        if (this.zzfsr > 0) {
            printWriter.append((CharSequence) str).append("lastFailedStatus=").append((CharSequence) CommonStatusCodes.getStatusCodeString(this.zzfsq));
            PrintWriter append3 = printWriter.append(" lastFailedTime=");
            long j3 = this.zzfsr;
            String format3 = simpleDateFormat.format(new Date(this.zzfsr));
            StringBuilder sb3 = new StringBuilder(String.valueOf(format3).length() + 21);
            sb3.append(j3);
            sb3.append(HanziToPinyin.Token.SEPARATOR);
            sb3.append(format3);
            append3.println(sb3.toString());
        }
    }

    public Account getAccount() {
        return null;
    }

    public final Context getContext() {
        return this.mContext;
    }

    public final Looper getLooper() {
        return this.zzakf;
    }

    public final boolean isConnected() {
        boolean z;
        synchronized (this.mLock) {
            z = this.zzfta == 4;
        }
        return z;
    }

    public final boolean isConnecting() {
        boolean z;
        synchronized (this.mLock) {
            int i = this.zzfta;
            z = i == 2 || i == 3;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onConnectionFailed(ConnectionResult connectionResult) {
        this.zzfsq = connectionResult.getErrorCode();
        this.zzfsr = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void onConnectionSuspended(int i) {
        this.zzfsn = i;
        this.zzfso = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zza(int i, Bundle bundle, int i2) {
        Handler handler = this.mHandler;
        handler.sendMessage(handler.obtainMessage(7, i2, -1, new zzo(this, i, null)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void zza(int i, IBinder iBinder, Bundle bundle, int i2) {
        Handler handler = this.mHandler;
        handler.sendMessage(handler.obtainMessage(1, i2, -1, new zzn(this, i, iBinder, bundle)));
    }

    protected void zza(T t) {
        this.zzfsp = System.currentTimeMillis();
    }

    public final void zza(zzam zzamVar, Set<Scope> set) {
        Bundle zzzu = zzzu();
        zzy zzyVar = new zzy(this.zzftd);
        zzyVar.zzfud = this.mContext.getPackageName();
        zzyVar.zzfug = zzzu;
        if (set != null) {
            zzyVar.zzfuf = (Scope[]) set.toArray(new Scope[set.size()]);
        }
        if (zzaac()) {
            zzyVar.zzfuh = getAccount() != null ? getAccount() : new Account(HuaweiApiClientImpl.DEFAULT_ACCOUNT, "com.google");
            if (zzamVar != null) {
                zzyVar.zzfue = zzamVar.asBinder();
            }
        } else if (zzajl()) {
            zzyVar.zzfuh = getAccount();
        }
        zzyVar.zzfui = zzaji();
        try {
            synchronized (this.zzfsu) {
                zzax zzaxVar = this.zzfsv;
                if (zzaxVar != null) {
                    zzaxVar.zza(new zzk(this, this.zzfth.get()), zzyVar);
                } else {
                    Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                }
            }
        } catch (DeadObjectException e) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            zzcc(1);
        } catch (RemoteException e2) {
            e = e2;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            zza(8, (IBinder) null, (Bundle) null, this.zzfth.get());
        } catch (SecurityException e3) {
            throw e3;
        } catch (RuntimeException e4) {
            e = e4;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            zza(8, (IBinder) null, (Bundle) null, this.zzfth.get());
        }
    }

    public void zza(zzj zzjVar) {
        this.zzfsw = (zzj) zzbp.zzb(zzjVar, "Connection progress callbacks cannot be null.");
        zza(2, (int) null);
    }

    protected final void zza(zzj zzjVar, int i, PendingIntent pendingIntent) {
        this.zzfsw = (zzj) zzbp.zzb(zzjVar, "Connection progress callbacks cannot be null.");
        Handler handler = this.mHandler;
        handler.sendMessage(handler.obtainMessage(3, this.zzfth.get(), i, pendingIntent));
    }

    public boolean zzaac() {
        return false;
    }

    public boolean zzaal() {
        return false;
    }

    public Intent zzaam() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    public Bundle zzaeh() {
        return null;
    }

    public boolean zzaff() {
        return true;
    }

    public final IBinder zzafg() {
        synchronized (this.zzfsu) {
            zzax zzaxVar = this.zzfsv;
            if (zzaxVar == null) {
                return null;
            }
            return zzaxVar.asBinder();
        }
    }

    protected String zzaje() {
        return "com.google.android.gms";
    }

    public final void zzajg() {
        int isGooglePlayServicesAvailable = this.zzfkn.isGooglePlayServicesAvailable(this.mContext);
        if (isGooglePlayServicesAvailable == 0) {
            zza(new zzm(this));
            return;
        }
        zza(1, (int) null);
        zza(new zzm(this), isGooglePlayServicesAvailable, (PendingIntent) null);
    }

    public com.google.android.gms.common.zzc[] zzaji() {
        return new com.google.android.gms.common.zzc[0];
    }

    protected final void zzajj() {
        if (!isConnected()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    public final T zzajk() throws DeadObjectException {
        T t;
        synchronized (this.mLock) {
            if (this.zzfta == 5) {
                throw new DeadObjectException();
            }
            zzajj();
            zzbp.zza(this.zzfsx != null, "Client is connected but service is null");
            t = this.zzfsx;
        }
        return t;
    }

    public boolean zzajl() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Set<Scope> zzajm() {
        return Collections.EMPTY_SET;
    }

    public final void zzcc(int i) {
        Handler handler = this.mHandler;
        handler.sendMessage(handler.obtainMessage(6, this.zzfth.get(), i));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract T zzd(IBinder iBinder);

    protected abstract String zzhc();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract String zzhd();

    protected Bundle zzzu() {
        return new Bundle();
    }
}