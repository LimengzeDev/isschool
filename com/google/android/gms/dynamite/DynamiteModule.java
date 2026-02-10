package com.google.android.gms.dynamite;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.zzbp;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

public final class DynamiteModule {
    private static Boolean zzgph;
    private static zzk zzgpi;
    private static zzm zzgpj;
    private static String zzgpk;
    private static final ThreadLocal<zza> zzgpl = new ThreadLocal<>();
    private static final zzi zzgpm = new com.google.android.gms.dynamite.zza();
    public static final zzd zzgpn = new com.google.android.gms.dynamite.zzb();
    private static zzd zzgpo = new com.google.android.gms.dynamite.zzc();
    public static final zzd zzgpp = new com.google.android.gms.dynamite.zzd();
    public static final zzd zzgpq = new zze();
    public static final zzd zzgpr = new zzf();
    public static final zzd zzgps = new zzg();
    private final Context zzgpt;

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class DynamiteLoaderClassLoader {
        public static ClassLoader sClassLoader;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class zza {
        public Cursor zzgpu;

        private zza() {
        }

        /* synthetic */ zza(com.google.android.gms.dynamite.zza zzaVar) {
            this();
        }
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    static class zzb implements zzi {
        private final int zzgpv;
        private final int zzgpw = 0;

        public zzb(int i, int i2) {
            this.zzgpv = i;
        }

        @Override // com.google.android.gms.dynamite.zzi
        public final int zzad(Context context, String str) {
            return this.zzgpv;
        }

        @Override // com.google.android.gms.dynamite.zzi
        public final int zzb(Context context, String str, boolean z) {
            return 0;
        }
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class zzc extends Exception {
        private zzc(String str) {
            super(str);
        }

        /* synthetic */ zzc(String str, com.google.android.gms.dynamite.zza zzaVar) {
            this(str);
        }

        private zzc(String str, Throwable th) {
            super(str, th);
        }

        /* synthetic */ zzc(String str, Throwable th, com.google.android.gms.dynamite.zza zzaVar) {
            this(str, th);
        }
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public interface zzd {
        zzj zza(Context context, String str, zzi zziVar) throws zzc;
    }

    private DynamiteModule(Context context) {
        this.zzgpt = (Context) zzbp.zzu(context);
    }

    private static Context zza(Context context, String str, int i, Cursor cursor, zzm zzmVar) {
        try {
            return (Context) com.google.android.gms.dynamic.zzn.zzx(zzmVar.zza(com.google.android.gms.dynamic.zzn.zzw(context), str, i, com.google.android.gms.dynamic.zzn.zzw(cursor)));
        } catch (Exception e) {
            String valueOf = String.valueOf(e.toString());
            Log.e("DynamiteModule", valueOf.length() != 0 ? "Failed to load DynamiteLoader: ".concat(valueOf) : new String("Failed to load DynamiteLoader: "));
            return null;
        }
    }

    public static DynamiteModule zza(Context context, zzd zzdVar, String str) throws zzc {
        ThreadLocal<zza> threadLocal = zzgpl;
        zza zzaVar = threadLocal.get();
        zza zzaVar2 = new zza(null);
        threadLocal.set(zzaVar2);
        try {
            zzj zza2 = zzdVar.zza(context, str, zzgpm);
            int i = zza2.zzgpx;
            int i2 = zza2.zzgpy;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 68 + String.valueOf(str).length());
            sb.append("Considering local module ");
            sb.append(str);
            sb.append(":");
            sb.append(i);
            sb.append(" and remote module ");
            sb.append(str);
            sb.append(":");
            sb.append(i2);
            Log.i("DynamiteModule", sb.toString());
            if (zza2.zzgpz == 0 || ((zza2.zzgpz == -1 && zza2.zzgpx == 0) || (zza2.zzgpz == 1 && zza2.zzgpy == 0))) {
                int i3 = zza2.zzgpx;
                int i4 = zza2.zzgpy;
                StringBuilder sb2 = new StringBuilder(91);
                sb2.append("No acceptable module found. Local version is ");
                sb2.append(i3);
                sb2.append(" and remote version is ");
                sb2.append(i4);
                sb2.append(".");
                throw new zzc(sb2.toString(), (com.google.android.gms.dynamite.zza) null);
            } else if (zza2.zzgpz == -1) {
                DynamiteModule zzaf = zzaf(context, str);
                if (zzaVar2.zzgpu != null) {
                    zzaVar2.zzgpu.close();
                }
                threadLocal.set(zzaVar);
                return zzaf;
            } else if (zza2.zzgpz != 1) {
                int i5 = zza2.zzgpz;
                StringBuilder sb3 = new StringBuilder(47);
                sb3.append("VersionPolicy returned invalid code:");
                sb3.append(i5);
                throw new zzc(sb3.toString(), (com.google.android.gms.dynamite.zza) null);
            } else {
                try {
                    DynamiteModule zza3 = zza(context, str, zza2.zzgpy);
                    if (zzaVar2.zzgpu != null) {
                        zzaVar2.zzgpu.close();
                    }
                    threadLocal.set(zzaVar);
                    return zza3;
                } catch (zzc e) {
                    String valueOf = String.valueOf(e.getMessage());
                    Log.w("DynamiteModule", valueOf.length() != 0 ? "Failed to load remote module: ".concat(valueOf) : new String("Failed to load remote module: "));
                    if (zza2.zzgpx == 0 || zzdVar.zza(context, str, new zzb(zza2.zzgpx, 0)).zzgpz != -1) {
                        throw new zzc("Remote load failed. No local fallback found.", e, null);
                    }
                    DynamiteModule zzaf2 = zzaf(context, str);
                    if (zzaVar2.zzgpu != null) {
                        zzaVar2.zzgpu.close();
                    }
                    zzgpl.set(zzaVar);
                    return zzaf2;
                }
            }
        } catch (Throwable th) {
            if (zzaVar2.zzgpu != null) {
                zzaVar2.zzgpu.close();
            }
            zzgpl.set(zzaVar);
            throw th;
        }
    }

    private static DynamiteModule zza(Context context, String str, int i) throws zzc {
        Boolean bool;
        synchronized (DynamiteModule.class) {
            bool = zzgph;
        }
        if (bool != null) {
            return bool.booleanValue() ? zzc(context, str, i) : zzb(context, str, i);
        }
        throw new zzc("Failed to determine which loading route to use.", (com.google.android.gms.dynamite.zza) null);
    }

    private static void zza(ClassLoader classLoader) throws zzc {
        zzm zznVar;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]);
            if (iBinder == null) {
                zznVar = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                zznVar = queryLocalInterface instanceof zzm ? (zzm) queryLocalInterface : new zzn(iBinder);
            }
            zzgpj = zznVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            throw new zzc("Failed to instantiate dynamite loader", e, null);
        }
    }

    public static int zzad(Context context, String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb = new StringBuilder("com.google.android.gms.dynamite.descriptors.".length() + 1 + String.valueOf(str).length() + "ModuleDescriptor".length());
            sb.append("com.google.android.gms.dynamite.descriptors.");
            sb.append(str);
            sb.append(".");
            sb.append("ModuleDescriptor");
            Class<?> loadClass = classLoader.loadClass(sb.toString());
            Field declaredField = loadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = loadClass.getDeclaredField("MODULE_VERSION");
            if (declaredField.get(null).equals(str)) {
                return declaredField2.getInt(null);
            }
            String valueOf = String.valueOf(declaredField.get(null));
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 51 + String.valueOf(str).length());
            sb2.append("Module descriptor id '");
            sb2.append(valueOf);
            sb2.append("' didn't match expected id '");
            sb2.append(str);
            sb2.append("'");
            Log.e("DynamiteModule", sb2.toString());
            return 0;
        } catch (ClassNotFoundException unused) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 45);
            sb3.append("Local module descriptor class for ");
            sb3.append(str);
            sb3.append(" not found.");
            Log.w("DynamiteModule", sb3.toString());
            return 0;
        } catch (Exception e) {
            String valueOf2 = String.valueOf(e.getMessage());
            Log.e("DynamiteModule", valueOf2.length() != 0 ? "Failed to load module descriptor class: ".concat(valueOf2) : new String("Failed to load module descriptor class: "));
            return 0;
        }
    }

    public static int zzae(Context context, String str) {
        return zzb(context, str, false);
    }

    private static DynamiteModule zzaf(Context context, String str) {
        String valueOf = String.valueOf(str);
        Log.i("DynamiteModule", valueOf.length() != 0 ? "Selected local version of ".concat(valueOf) : new String("Selected local version of "));
        return new DynamiteModule(context.getApplicationContext());
    }

    public static int zzb(Context context, String str, boolean z) {
        Class<?> loadClass;
        Field declaredField;
        Boolean bool;
        synchronized (DynamiteModule.class) {
            Boolean bool2 = zzgph;
            if (bool2 == null) {
                try {
                    loadClass = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName());
                    declaredField = loadClass.getDeclaredField("sClassLoader");
                } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e) {
                    String valueOf = String.valueOf(e);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 30);
                    sb.append("Failed to load module via V2: ");
                    sb.append(valueOf);
                    Log.w("DynamiteModule", sb.toString());
                    bool2 = Boolean.FALSE;
                }
                synchronized (loadClass) {
                    ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                    if (classLoader != null) {
                        if (classLoader != ClassLoader.getSystemClassLoader()) {
                            try {
                                zza(classLoader);
                            } catch (zzc unused) {
                            }
                            bool = Boolean.TRUE;
                            bool2 = bool;
                            zzgph = bool2;
                        }
                    } else if ("com.google.android.gms".equals(context.getApplicationContext().getPackageName())) {
                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                    } else {
                        try {
                            int zzd2 = zzd(context, str, z);
                            String str2 = zzgpk;
                            if (str2 != null && !str2.isEmpty()) {
                                zzh zzhVar = new zzh(zzgpk, ClassLoader.getSystemClassLoader());
                                zza(zzhVar);
                                declaredField.set(null, zzhVar);
                                zzgph = Boolean.TRUE;
                                return zzd2;
                            }
                            return zzd2;
                        } catch (zzc unused2) {
                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                        }
                    }
                    bool = Boolean.FALSE;
                    bool2 = bool;
                    zzgph = bool2;
                }
            }
            if (bool2.booleanValue()) {
                try {
                    return zzd(context, str, z);
                } catch (zzc e2) {
                    String valueOf2 = String.valueOf(e2.getMessage());
                    Log.w("DynamiteModule", valueOf2.length() != 0 ? "Failed to retrieve remote module version: ".concat(valueOf2) : new String("Failed to retrieve remote module version: "));
                    return 0;
                }
            }
            return zzc(context, str, z);
        }
    }

    private static DynamiteModule zzb(Context context, String str, int i) throws zzc {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 51);
        sb.append("Selected remote version of ");
        sb.append(str);
        sb.append(", version >= ");
        sb.append(i);
        Log.i("DynamiteModule", sb.toString());
        zzk zzcv = zzcv(context);
        if (zzcv != null) {
            try {
                IObjectWrapper zza2 = zzcv.zza(com.google.android.gms.dynamic.zzn.zzw(context), str, i);
                if (com.google.android.gms.dynamic.zzn.zzx(zza2) != null) {
                    return new DynamiteModule((Context) com.google.android.gms.dynamic.zzn.zzx(zza2));
                }
                throw new zzc("Failed to load remote module.", (com.google.android.gms.dynamite.zza) null);
            } catch (RemoteException e) {
                throw new zzc("Failed to load remote module.", e, null);
            }
        }
        throw new zzc("Failed to create IDynamiteLoader.", (com.google.android.gms.dynamite.zza) null);
    }

    private static int zzc(Context context, String str, boolean z) {
        zzk zzcv = zzcv(context);
        if (zzcv == null) {
            return 0;
        }
        try {
            return zzcv.zza(com.google.android.gms.dynamic.zzn.zzw(context), str, z);
        } catch (RemoteException e) {
            String valueOf = String.valueOf(e.getMessage());
            Log.w("DynamiteModule", valueOf.length() != 0 ? "Failed to retrieve remote module version: ".concat(valueOf) : new String("Failed to retrieve remote module version: "));
            return 0;
        }
    }

    private static DynamiteModule zzc(Context context, String str, int i) throws zzc {
        zzm zzmVar;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 51);
        sb.append("Selected remote version of ");
        sb.append(str);
        sb.append(", version >= ");
        sb.append(i);
        Log.i("DynamiteModule", sb.toString());
        synchronized (DynamiteModule.class) {
            zzmVar = zzgpj;
        }
        if (zzmVar != null) {
            zza zzaVar = zzgpl.get();
            if (zzaVar == null || zzaVar.zzgpu == null) {
                throw new zzc("No result cursor", (com.google.android.gms.dynamite.zza) null);
            }
            Context zza2 = zza(context.getApplicationContext(), str, i, zzaVar.zzgpu, zzmVar);
            if (zza2 != null) {
                return new DynamiteModule(zza2);
            }
            throw new zzc("Failed to get module context", (com.google.android.gms.dynamite.zza) null);
        }
        throw new zzc("DynamiteLoaderV2 was not cached.", (com.google.android.gms.dynamite.zza) null);
    }

    private static zzk zzcv(Context context) {
        zzk zzlVar;
        synchronized (DynamiteModule.class) {
            zzk zzkVar = zzgpi;
            if (zzkVar != null) {
                return zzkVar;
            }
            if (com.google.android.gms.common.zze.zzaex().isGooglePlayServicesAvailable(context) != 0) {
                return null;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    zzlVar = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    zzlVar = queryLocalInterface instanceof zzk ? (zzk) queryLocalInterface : new zzl(iBinder);
                }
                if (zzlVar != null) {
                    zzgpi = zzlVar;
                    return zzlVar;
                }
            } catch (Exception e) {
                String valueOf = String.valueOf(e.getMessage());
                Log.e("DynamiteModule", valueOf.length() != 0 ? "Failed to load IDynamiteLoader from GmsCore: ".concat(valueOf) : new String("Failed to load IDynamiteLoader from GmsCore: "));
            }
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int zzd(Context context, String str, boolean z) throws zzc {
        Cursor cursor;
        Cursor cursor2 = null;
        String str2 = z ? "api_force_staging" : "api";
        try {
            StringBuilder sb = new StringBuilder("content://com.google.android.gms.chimera/".length() + 1 + str2.length() + String.valueOf(str).length());
            sb.append("content://com.google.android.gms.chimera/");
            sb.append(str2);
            sb.append("/");
            sb.append(str);
            Cursor query = context.getContentResolver().query(Uri.parse(sb.toString()), null, null, null, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        int i = query.getInt(0);
                        if (i > 0) {
                            synchronized (DynamiteModule.class) {
                                zzgpk = query.getString(2);
                            }
                            zza zzaVar = zzgpl.get();
                            if (zzaVar != null && zzaVar.zzgpu == null) {
                                zzaVar.zzgpu = query;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                return i;
                            }
                        }
                        cursor2 = query;
                        if (cursor2 != null) {
                        }
                        return i;
                    }
                } catch (Exception e) {
                    cursor = query;
                    e = e;
                    try {
                        if (e instanceof zzc) {
                            throw e;
                        }
                        throw new zzc("V2 version check failed", e, null);
                    } catch (Throwable th) {
                        th = th;
                        cursor2 = cursor;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    cursor2 = query;
                    th = th2;
                    if (cursor2 != null) {
                    }
                    throw th;
                }
            }
            Log.w("DynamiteModule", "Failed to retrieve remote module version.");
            throw new zzc("Failed to connect to dynamite module ContentResolver.", (com.google.android.gms.dynamite.zza) null);
        } catch (Exception e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final Context zzaoh() {
        return this.zzgpt;
    }

    public final IBinder zzgv(String str) throws zzc {
        try {
            return (IBinder) this.zzgpt.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {
            String valueOf = String.valueOf(str);
            throw new zzc(valueOf.length() != 0 ? "Failed to instantiate module class: ".concat(valueOf) : new String("Failed to instantiate module class: "), e, null);
        }
    }
}