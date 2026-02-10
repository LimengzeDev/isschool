package com.google.firebase;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import androidx.core.content.ContextCompat;
import com.google.android.gms.common.api.internal.zzk;
import com.google.android.gms.common.internal.zzbf;
import com.google.android.gms.common.internal.zzbp;
import com.google.android.gms.common.util.zzq;
import com.google.android.gms.internal.zzeam;
import com.google.android.gms.internal.zzean;
import com.google.android.gms.internal.zzeao;
import com.google.android.gms.internal.zzeap;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.GetTokenResult;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public class FirebaseApp {
    public static final String DEFAULT_APP_NAME = "[DEFAULT]";
    private final Context mApplicationContext;
    private final String mName;
    private final FirebaseOptions zzlge;
    private zzeao zzlgk;
    private static final List<String> zzlfz = Arrays.asList("com.google.firebase.auth.FirebaseAuth", "com.google.firebase.iid.FirebaseInstanceId");
    private static final List<String> zzlga = Collections.singletonList("com.google.firebase.crash.FirebaseCrash");
    private static final List<String> zzlgb = Arrays.asList("com.google.android.gms.measurement.AppMeasurement");
    private static final List<String> zzlgc = Arrays.asList(new String[0]);
    private static final Set<String> zzlgd = Collections.emptySet();
    private static final Object zzaqc = new Object();
    static final Map<String, FirebaseApp> zzhtm = new ArrayMap();
    private final AtomicBoolean zzlgf = new AtomicBoolean(false);
    private final AtomicBoolean zzlgg = new AtomicBoolean();
    private final List<zzb> zzlgh = new CopyOnWriteArrayList();
    private final List<zza> zzlgi = new CopyOnWriteArrayList();
    private final List<Object> zzlgj = new CopyOnWriteArrayList();
    private zzc zzlgl = new zzeam();

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public interface zza {
        void zzbe(boolean z);
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public interface zzb {
        void zzb(zzeap zzeapVar);
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public interface zzc {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class zzd extends BroadcastReceiver {
        private static AtomicReference<zzd> zzlgm = new AtomicReference<>();
        private final Context mApplicationContext;

        private zzd(Context context) {
            this.mApplicationContext = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void zzef(Context context) {
            if (zzlgm.get() == null) {
                zzd zzdVar = new zzd(context);
                if (zzlgm.compareAndSet(null, zzdVar)) {
                    context.registerReceiver(zzdVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            synchronized (FirebaseApp.zzaqc) {
                for (FirebaseApp firebaseApp : FirebaseApp.zzhtm.values()) {
                    firebaseApp.zzbnq();
                }
            }
            this.mApplicationContext.unregisterReceiver(this);
        }
    }

    private FirebaseApp(Context context, String str, FirebaseOptions firebaseOptions) {
        this.mApplicationContext = (Context) zzbp.zzu(context);
        this.mName = zzbp.zzgg(str);
        this.zzlge = (FirebaseOptions) zzbp.zzu(firebaseOptions);
    }

    public static List<FirebaseApp> getApps(Context context) {
        ArrayList arrayList;
        zzean.zzep(context);
        synchronized (zzaqc) {
            Map<String, FirebaseApp> map = zzhtm;
            arrayList = new ArrayList(map.values());
            zzean.zzbyu();
            Set<String> zzbyv = zzean.zzbyv();
            zzbyv.removeAll(map.keySet());
            for (String str : zzbyv) {
                zzean.zzql(str);
                arrayList.add(initializeApp(context, null, str));
            }
        }
        return arrayList;
    }

    public static FirebaseApp getInstance() {
        FirebaseApp firebaseApp;
        synchronized (zzaqc) {
            firebaseApp = zzhtm.get(DEFAULT_APP_NAME);
            if (firebaseApp == null) {
                String zzall = zzq.zzall();
                StringBuilder sb = new StringBuilder(String.valueOf(zzall).length() + 116);
                sb.append("Default FirebaseApp is not initialized in this process ");
                sb.append(zzall);
                sb.append(". Make sure to call FirebaseApp.initializeApp(Context) first.");
                throw new IllegalStateException(sb.toString());
            }
        }
        return firebaseApp;
    }

    public static FirebaseApp getInstance(String str) {
        FirebaseApp firebaseApp;
        String str2;
        synchronized (zzaqc) {
            firebaseApp = zzhtm.get(str.trim());
            if (firebaseApp == null) {
                List<String> zzbnp = zzbnp();
                if (zzbnp.isEmpty()) {
                    str2 = "";
                } else {
                    String valueOf = String.valueOf(TextUtils.join(", ", zzbnp));
                    str2 = valueOf.length() != 0 ? "Available app names: ".concat(valueOf) : new String("Available app names: ");
                }
                throw new IllegalStateException(String.format("FirebaseApp with name %s doesn't exist. %s", str, str2));
            }
        }
        return firebaseApp;
    }

    public static FirebaseApp initializeApp(Context context) {
        synchronized (zzaqc) {
            if (zzhtm.containsKey(DEFAULT_APP_NAME)) {
                return getInstance();
            }
            FirebaseOptions fromResource = FirebaseOptions.fromResource(context);
            if (fromResource == null) {
                return null;
            }
            return initializeApp(context, fromResource);
        }
    }

    public static FirebaseApp initializeApp(Context context, FirebaseOptions firebaseOptions) {
        return initializeApp(context, firebaseOptions, DEFAULT_APP_NAME);
    }

    public static FirebaseApp initializeApp(Context context, FirebaseOptions firebaseOptions, String str) {
        FirebaseApp firebaseApp;
        zzean.zzep(context);
        if (context.getApplicationContext() instanceof Application) {
            zzk.zza((Application) context.getApplicationContext());
            zzk.zzafz().zza(new com.google.firebase.zza());
        }
        String trim = str.trim();
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (zzaqc) {
            Map<String, FirebaseApp> map = zzhtm;
            boolean z = !map.containsKey(trim);
            StringBuilder sb = new StringBuilder(String.valueOf(trim).length() + 33);
            sb.append("FirebaseApp name ");
            sb.append(trim);
            sb.append(" already exists!");
            zzbp.zza(z, sb.toString());
            zzbp.zzb(context, "Application context cannot be null.");
            firebaseApp = new FirebaseApp(context, trim, firebaseOptions);
            map.put(trim, firebaseApp);
        }
        zzean.zze(firebaseApp);
        firebaseApp.zza(FirebaseApp.class, firebaseApp, zzlfz);
        if (firebaseApp.zzbnn()) {
            firebaseApp.zza(FirebaseApp.class, firebaseApp, zzlga);
            firebaseApp.zza(Context.class, firebaseApp.getApplicationContext(), zzlgb);
        }
        return firebaseApp;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T> void zza(Class<T> cls, T t, Iterable<String> iterable) {
        boolean isDeviceProtectedStorage = ContextCompat.isDeviceProtectedStorage(this.mApplicationContext);
        if (isDeviceProtectedStorage) {
            zzd.zzef(this.mApplicationContext);
        }
        for (String str : iterable) {
            if (isDeviceProtectedStorage) {
                try {
                } catch (ClassNotFoundException unused) {
                    if (zzlgd.contains(str)) {
                        throw new IllegalStateException(String.valueOf(str).concat(" is missing, but is required. Check if it has been removed by Proguard."));
                    }
                    Log.d("FirebaseApp", String.valueOf(str).concat(" is not linked. Skipping initialization."));
                } catch (IllegalAccessException e) {
                    String valueOf = String.valueOf(str);
                    Log.wtf("FirebaseApp", valueOf.length() != 0 ? "Failed to initialize ".concat(valueOf) : new String("Failed to initialize "), e);
                } catch (NoSuchMethodException unused2) {
                    throw new IllegalStateException(String.valueOf(str).concat("#getInstance has been removed by Proguard. Add keep rule to prevent it."));
                } catch (InvocationTargetException e2) {
                    Log.wtf("FirebaseApp", "Firebase API initialization failure.", e2);
                }
                if (zzlgc.contains(str)) {
                }
            }
            Method method = Class.forName(str).getMethod("getInstance", cls);
            int modifiers = method.getModifiers();
            if (Modifier.isPublic(modifiers) && Modifier.isStatic(modifiers)) {
                method.invoke(null, t);
            }
        }
    }

    public static void zzbe(boolean z) {
        synchronized (zzaqc) {
            ArrayList arrayList = new ArrayList(zzhtm.values());
            ArrayList arrayList2 = arrayList;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                FirebaseApp firebaseApp = (FirebaseApp) obj;
                if (firebaseApp.zzlgf.get()) {
                    firebaseApp.zzbz(z);
                }
            }
        }
    }

    private final void zzbnm() {
        zzbp.zza(!this.zzlgg.get(), "FirebaseApp was deleted");
    }

    private static List<String> zzbnp() {
        ArraySet arraySet = new ArraySet();
        synchronized (zzaqc) {
            for (FirebaseApp firebaseApp : zzhtm.values()) {
                arraySet.add(firebaseApp.getName());
            }
            if (zzean.zzbyu() != null) {
                arraySet.addAll(zzean.zzbyv());
            }
        }
        ArrayList arrayList = new ArrayList((Collection) arraySet);
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzbnq() {
        zza(FirebaseApp.class, this, zzlfz);
        if (zzbnn()) {
            zza(FirebaseApp.class, this, zzlga);
            zza(Context.class, this.mApplicationContext, zzlgb);
        }
    }

    private final void zzbz(boolean z) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        for (zza zzaVar : this.zzlgi) {
            zzaVar.zzbe(z);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof FirebaseApp) {
            return this.mName.equals(((FirebaseApp) obj).getName());
        }
        return false;
    }

    public Context getApplicationContext() {
        zzbnm();
        return this.mApplicationContext;
    }

    public String getName() {
        zzbnm();
        return this.mName;
    }

    public FirebaseOptions getOptions() {
        zzbnm();
        return this.zzlge;
    }

    public final Task<GetTokenResult> getToken(boolean z) {
        zzbnm();
        zzeao zzeaoVar = this.zzlgk;
        return zzeaoVar == null ? Tasks.forException(new FirebaseApiNotAvailableException("firebase-auth is not linked, please fall back to unauthenticated mode.")) : zzeaoVar.zzca(z);
    }

    public int hashCode() {
        return this.mName.hashCode();
    }

    public void setAutomaticResourceManagementEnabled(boolean z) {
        zzbnm();
        if (this.zzlgf.compareAndSet(!z, z)) {
            boolean zzaga = zzk.zzafz().zzaga();
            if (z && zzaga) {
                zzbz(true);
            } else if (z || !zzaga) {
            } else {
                zzbz(false);
            }
        }
    }

    public String toString() {
        return zzbf.zzt(this).zzg("name", this.mName).zzg("options", this.zzlge).toString();
    }

    public final void zza(zzeao zzeaoVar) {
        this.zzlgk = (zzeao) zzbp.zzu(zzeaoVar);
    }

    public final void zza(zzeap zzeapVar) {
        Log.d("FirebaseApp", "Notifying auth state listeners.");
        int i = 0;
        for (zzb zzbVar : this.zzlgh) {
            zzbVar.zzb(zzeapVar);
            i++;
        }
        Log.d("FirebaseApp", String.format("Notified %d auth state listeners.", Integer.valueOf(i)));
    }

    public final void zza(zza zzaVar) {
        zzbnm();
        if (this.zzlgf.get() && zzk.zzafz().zzaga()) {
            zzaVar.zzbe(true);
        }
        this.zzlgi.add(zzaVar);
    }

    public final void zza(zzb zzbVar) {
        zzbnm();
        zzbp.zzu(zzbVar);
        this.zzlgh.add(zzbVar);
        this.zzlgh.size();
    }

    public final boolean zzbnn() {
        return DEFAULT_APP_NAME.equals(getName());
    }

    public final String zzbno() {
        String zzk = com.google.android.gms.common.util.zzb.zzk(getName().getBytes());
        String zzk2 = com.google.android.gms.common.util.zzb.zzk(getOptions().getApplicationId().getBytes());
        StringBuilder sb = new StringBuilder(String.valueOf(zzk).length() + 1 + String.valueOf(zzk2).length());
        sb.append(zzk);
        sb.append("+");
        sb.append(zzk2);
        return sb.toString();
    }
}