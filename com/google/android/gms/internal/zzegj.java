package com.google.android.gms.internal;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

final class zzegj {
    private static final Logger logger = Logger.getLogger(zzegj.class.getName());
    private static final boolean zznbt;
    private static final Unsafe zzndy;
    private static final Class<?> zzndz;
    private static final boolean zznea;
    private static final boolean zzneb;
    private static final boolean zznec;
    private static final zzd zzned;
    private static final boolean zznee;
    private static final long zznef;
    private static final long zzneg;
    private static final long zzneh;
    private static final long zznei;
    private static final long zznej;
    private static final long zznek;
    private static final long zznel;
    private static final long zznem;
    private static final long zznen;
    private static final long zzneo;
    private static final long zznep;
    private static final long zzneq;
    private static final long zzner;
    private static final long zznes;
    private static final boolean zznet;

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    static final class zza extends zzd {
        zza(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.zzegj.zzd
        public final void zze(Object obj, long j, byte b) {
            if (zzegj.zznet) {
                zzegj.zza(obj, j, b);
            } else {
                zzegj.zzb(obj, j, b);
            }
        }

        @Override // com.google.android.gms.internal.zzegj.zzd
        public final byte zzf(Object obj, long j) {
            return zzegj.zznet ? zzegj.zzb(obj, j) : zzegj.zzc(obj, j);
        }
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    static final class zzb extends zzd {
        zzb(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.zzegj.zzd
        public final void zze(Object obj, long j, byte b) {
            if (zzegj.zznet) {
                zzegj.zza(obj, j, b);
            } else {
                zzegj.zzb(obj, j, b);
            }
        }

        @Override // com.google.android.gms.internal.zzegj.zzd
        public final byte zzf(Object obj, long j) {
            return zzegj.zznet ? zzegj.zzb(obj, j) : zzegj.zzc(obj, j);
        }
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    static final class zzc extends zzd {
        zzc(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.zzegj.zzd
        public final void zze(Object obj, long j, byte b) {
            this.zzneu.putByte(obj, j, b);
        }

        @Override // com.google.android.gms.internal.zzegj.zzd
        public final byte zzf(Object obj, long j) {
            return this.zzneu.getByte(obj, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static abstract class zzd {
        Unsafe zzneu;

        zzd(Unsafe unsafe) {
            this.zzneu = unsafe;
        }

        public abstract void zze(Object obj, long j, byte b);

        public abstract byte zzf(Object obj, long j);
    }

    static {
        Field zza2;
        Unsafe zzcdu = zzcdu();
        zzndy = zzcdu;
        zzndz = zzrn("libcore.io.Memory");
        zznea = zzrn("org.robolectric.Robolectric") != null;
        boolean zzi = zzi(Long.TYPE);
        zzneb = zzi;
        boolean zzi2 = zzi(Integer.TYPE);
        zznec = zzi2;
        zzd zzdVar = null;
        if (zzcdu != null) {
            if (!zzcdx()) {
                zzdVar = new zzc(zzcdu);
            } else if (zzi) {
                zzdVar = new zzb(zzcdu);
            } else if (zzi2) {
                zzdVar = new zza(zzcdu);
            }
        }
        zzned = zzdVar;
        zznee = zzcdw();
        zznbt = zzcdv();
        zznef = zzg(byte[].class);
        zzneg = zzg(boolean[].class);
        zzneh = zzh(boolean[].class);
        zznei = zzg(int[].class);
        zznej = zzh(int[].class);
        zznek = zzg(long[].class);
        zznel = zzh(long[].class);
        zznem = zzg(float[].class);
        zznen = zzh(float[].class);
        zzneo = zzg(double[].class);
        zznep = zzh(double[].class);
        zzneq = zzg(Object[].class);
        zzner = zzh(Object[].class);
        if (!zzcdx() || (zza2 = zza(Buffer.class, "effectiveDirectAddress")) == null) {
            zza2 = zza(Buffer.class, "address");
        }
        zznes = (zza2 == null || zzdVar == null) ? -1L : zzdVar.zzneu.objectFieldOffset(zza2);
        zznet = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private zzegj() {
    }

    private static int zza(Object obj, long j) {
        return zzned.zzneu.getInt(obj, j);
    }

    private static Field zza(Class<?> cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zza(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        int zza2 = zza(obj, j2);
        int i = ((~((int) j)) & 3) << 3;
        zza(obj, j2, ((255 & b) << i) | (zza2 & (~(255 << i))));
    }

    private static void zza(Object obj, long j, int i) {
        zzned.zzneu.putInt(obj, j, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(byte[] bArr, long j, byte b) {
        zzned.zze(bArr, zznef + j, b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte zzb(Object obj, long j) {
        return (byte) (zza(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte zzb(byte[] bArr, long j) {
        return zzned.zzf(bArr, zznef + j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzb(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        zza(obj, j2, ((255 & b) << i) | (zza(obj, j2) & (~(255 << i))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte zzc(Object obj, long j) {
        return (byte) (zza(obj, (-4) & j) >>> ((int) ((j & 3) << 3)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean zzcds() {
        return zznbt;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean zzcdt() {
        return zznee;
    }

    private static Unsafe zzcdu() {
        try {
            return (Unsafe) AccessController.doPrivileged(new zzegk());
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean zzcdv() {
        Unsafe unsafe = zzndy;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            cls.getMethod("getInt", Object.class, Long.TYPE);
            cls.getMethod("putInt", Object.class, Long.TYPE, Integer.TYPE);
            cls.getMethod("getLong", Object.class, Long.TYPE);
            cls.getMethod("putLong", Object.class, Long.TYPE, Long.TYPE);
            cls.getMethod("getObject", Object.class, Long.TYPE);
            cls.getMethod("putObject", Object.class, Long.TYPE, Object.class);
            if (zzcdx()) {
                return true;
            }
            cls.getMethod("getByte", Object.class, Long.TYPE);
            cls.getMethod("putByte", Object.class, Long.TYPE, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, Long.TYPE);
            cls.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, Long.TYPE);
            cls.getMethod("putFloat", Object.class, Long.TYPE, Float.TYPE);
            cls.getMethod("getDouble", Object.class, Long.TYPE);
            cls.getMethod("putDouble", Object.class, Long.TYPE, Double.TYPE);
            return true;
        } catch (Throwable th) {
            Logger logger2 = logger;
            Level level = Level.WARNING;
            String valueOf = String.valueOf(th);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 71);
            sb.append("platform method missing - proto runtime falling back to safer methods: ");
            sb.append(valueOf);
            logger2.logp(level, "com.google.protobuf.UnsafeUtil", "supportsUnsafeArrayOperations", sb.toString());
            return false;
        }
    }

    private static boolean zzcdw() {
        Unsafe unsafe = zzndy;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("getLong", Object.class, Long.TYPE);
            if (zzcdx()) {
                return true;
            }
            cls.getMethod("getByte", Long.TYPE);
            cls.getMethod("putByte", Long.TYPE, Byte.TYPE);
            cls.getMethod("getInt", Long.TYPE);
            cls.getMethod("putInt", Long.TYPE, Integer.TYPE);
            cls.getMethod("getLong", Long.TYPE);
            cls.getMethod("putLong", Long.TYPE, Long.TYPE);
            cls.getMethod("copyMemory", Long.TYPE, Long.TYPE, Long.TYPE);
            cls.getMethod("copyMemory", Object.class, Long.TYPE, Object.class, Long.TYPE, Long.TYPE);
            return true;
        } catch (Throwable th) {
            Logger logger2 = logger;
            Level level = Level.WARNING;
            String valueOf = String.valueOf(th);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 71);
            sb.append("platform method missing - proto runtime falling back to safer methods: ");
            sb.append(valueOf);
            logger2.logp(level, "com.google.protobuf.UnsafeUtil", "supportsUnsafeByteBufferOperations", sb.toString());
            return false;
        }
    }

    private static boolean zzcdx() {
        return (zzndz == null || zznea) ? false : true;
    }

    private static int zzg(Class<?> cls) {
        if (zznbt) {
            return zzned.zzneu.arrayBaseOffset(cls);
        }
        return -1;
    }

    private static int zzh(Class<?> cls) {
        if (zznbt) {
            return zzned.zzneu.arrayIndexScale(cls);
        }
        return -1;
    }

    private static boolean zzi(Class<?> cls) {
        if (zzcdx()) {
            try {
                Class<?> cls2 = zzndz;
                cls2.getMethod("peekLong", cls, Boolean.TYPE);
                cls2.getMethod("pokeLong", cls, Long.TYPE, Boolean.TYPE);
                cls2.getMethod("pokeInt", cls, Integer.TYPE, Boolean.TYPE);
                cls2.getMethod("peekInt", cls, Boolean.TYPE);
                cls2.getMethod("pokeByte", cls, Byte.TYPE);
                cls2.getMethod("peekByte", cls);
                cls2.getMethod("pokeByteArray", cls, byte[].class, Integer.TYPE, Integer.TYPE);
                cls2.getMethod("peekByteArray", cls, byte[].class, Integer.TYPE, Integer.TYPE);
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }
        return false;
    }

    private static <T> Class<T> zzrn(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}