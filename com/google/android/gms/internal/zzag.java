package com.google.android.gms.internal;

import android.os.SystemClock;
import com.google.android.exoplayer2.C;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public final class zzag implements zzb {
    private final Map<String, zzai> zzbv;
    private long zzbw;
    private final File zzbx;
    private final int zzby;

    public zzag(File file) {
        this(file, 5242880);
    }

    private zzag(File file, int i) {
        this.zzbv = new LinkedHashMap(16, 0.75f, true);
        this.zzbw = 0L;
        this.zzbx = file;
        this.zzby = 5242880;
    }

    private final synchronized void remove(String str) {
        boolean delete = zze(str).delete();
        zzai zzaiVar = this.zzbv.get(str);
        if (zzaiVar != null) {
            this.zzbw -= zzaiVar.size;
            this.zzbv.remove(str);
        }
        if (!delete) {
            zzab.zzb("Could not delete cache entry for key=%s, filename=%s", str, zzd(str));
        }
    }

    private static int zza(InputStream inputStream) throws IOException {
        int read = inputStream.read();
        if (read != -1) {
            return read;
        }
        throw new EOFException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(OutputStream outputStream, int i) throws IOException {
        outputStream.write(i & 255);
        outputStream.write((i >> 8) & 255);
        outputStream.write((i >> 16) & 255);
        outputStream.write(i >>> 24);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(OutputStream outputStream, long j) throws IOException {
        outputStream.write((byte) j);
        outputStream.write((byte) (j >>> 8));
        outputStream.write((byte) (j >>> 16));
        outputStream.write((byte) (j >>> 24));
        outputStream.write((byte) (j >>> 32));
        outputStream.write((byte) (j >>> 40));
        outputStream.write((byte) (j >>> 48));
        outputStream.write((byte) (j >>> 56));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(OutputStream outputStream, String str) throws IOException {
        byte[] bytes = str.getBytes(C.UTF8_NAME);
        zza(outputStream, bytes.length);
        outputStream.write(bytes, 0, bytes.length);
    }

    private final void zza(String str, zzai zzaiVar) {
        if (this.zzbv.containsKey(str)) {
            this.zzbw += zzaiVar.size - this.zzbv.get(str).size;
        } else {
            this.zzbw += zzaiVar.size;
        }
        this.zzbv.put(str, zzaiVar);
    }

    private static byte[] zza(InputStream inputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int read = inputStream.read(bArr, i2, i - i2);
            if (read == -1) {
                break;
            }
            i2 += read;
        }
        if (i2 == i) {
            return bArr;
        }
        StringBuilder sb = new StringBuilder(50);
        sb.append("Expected ");
        sb.append(i);
        sb.append(" bytes, read ");
        sb.append(i2);
        sb.append(" bytes");
        throw new IOException(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzb(InputStream inputStream) throws IOException {
        return (zza(inputStream) << 24) | zza(inputStream) | 0 | (zza(inputStream) << 8) | (zza(inputStream) << 16);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long zzc(InputStream inputStream) throws IOException {
        return (zza(inputStream) & 255) | 0 | ((zza(inputStream) & 255) << 8) | ((zza(inputStream) & 255) << 16) | ((zza(inputStream) & 255) << 24) | ((zza(inputStream) & 255) << 32) | ((zza(inputStream) & 255) << 40) | ((zza(inputStream) & 255) << 48) | ((255 & zza(inputStream)) << 56);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String zzd(InputStream inputStream) throws IOException {
        return new String(zza(inputStream, (int) zzc(inputStream)), C.UTF8_NAME);
    }

    private static String zzd(String str) {
        int length = str.length() / 2;
        String valueOf = String.valueOf(String.valueOf(str.substring(0, length).hashCode()));
        String valueOf2 = String.valueOf(String.valueOf(str.substring(length).hashCode()));
        return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
    }

    private final File zze(String str) {
        return new File(this.zzbx, zzd(str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Map<String, String> zze(InputStream inputStream) throws IOException {
        int zzb = zzb(inputStream);
        Map<String, String> emptyMap = zzb == 0 ? Collections.emptyMap() : new HashMap<>(zzb);
        for (int i = 0; i < zzb; i++) {
            emptyMap.put(zzd(inputStream).intern(), zzd(inputStream).intern());
        }
        return emptyMap;
    }

    @Override // com.google.android.gms.internal.zzb
    public final synchronized void initialize() {
        BufferedInputStream bufferedInputStream;
        if (!this.zzbx.exists()) {
            if (!this.zzbx.mkdirs()) {
                zzab.zzc("Unable to create cache dir %s", this.zzbx.getAbsolutePath());
            }
            return;
        }
        File[] listFiles = this.zzbx.listFiles();
        if (listFiles == null) {
            return;
        }
        for (File file : listFiles) {
            BufferedInputStream bufferedInputStream2 = null;
            try {
                try {
                    bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                } catch (IOException unused) {
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                zzai zzf = zzai.zzf(bufferedInputStream);
                zzf.size = file.length();
                zza(zzf.key, zzf);
                try {
                    bufferedInputStream.close();
                } catch (IOException unused2) {
                }
            } catch (IOException unused3) {
                bufferedInputStream2 = bufferedInputStream;
                if (file != null) {
                    file.delete();
                }
                if (bufferedInputStream2 != null) {
                    bufferedInputStream2.close();
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream2 = bufferedInputStream;
                if (bufferedInputStream2 != null) {
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.gms.internal.zzb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized zzc zza(String str) {
        zzaj zzajVar;
        int i;
        zzai zzaiVar = this.zzbv.get(str);
        zzaj zzajVar2 = null;
        if (zzaiVar == null) {
            return null;
        }
        File zze = zze(str);
        try {
            try {
                zzajVar = new zzaj(new BufferedInputStream(new FileInputStream(zze)));
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                    try {
                        zzajVar2.close();
                    } catch (IOException unused) {
                        return null;
                    }
                }
                throw th;
            }
        } catch (IOException e) {
            e = e;
            zzajVar = null;
        } catch (NegativeArraySizeException e2) {
            e = e2;
            zzajVar = null;
        } catch (Throwable th2) {
            th = th2;
            if (0 != 0) {
            }
            throw th;
        }
        try {
            zzai.zzf(zzajVar);
            long length = zze.length();
            i = zzajVar.zzbz;
            byte[] zza = zza(zzajVar, (int) (length - i));
            zzc zzcVar = new zzc();
            zzcVar.data = zza;
            zzcVar.zza = zzaiVar.zza;
            zzcVar.zzb = zzaiVar.zzb;
            zzcVar.zzc = zzaiVar.zzc;
            zzcVar.zzd = zzaiVar.zzd;
            zzcVar.zze = zzaiVar.zze;
            zzcVar.zzf = zzaiVar.zzf;
            try {
                zzajVar.close();
                return zzcVar;
            } catch (IOException unused2) {
                return null;
            }
        } catch (IOException e3) {
            e = e3;
            zzab.zzb("%s: %s", zze.getAbsolutePath(), e.toString());
            remove(str);
            if (zzajVar != null) {
                try {
                    zzajVar.close();
                } catch (IOException unused3) {
                    return null;
                }
            }
            return null;
        } catch (NegativeArraySizeException e4) {
            e = e4;
            zzab.zzb("%s: %s", zze.getAbsolutePath(), e.toString());
            remove(str);
            if (zzajVar != null) {
                try {
                    zzajVar.close();
                } catch (IOException unused4) {
                    return null;
                }
            }
            return null;
        }
    }

    @Override // com.google.android.gms.internal.zzb
    public final synchronized void zza(String str, zzc zzcVar) {
        long j;
        Iterator<Map.Entry<String, zzai>> it;
        long length = zzcVar.data.length;
        if (this.zzbw + length >= this.zzby) {
            if (zzab.DEBUG) {
                zzab.zza("Pruning old cache entries.", new Object[0]);
            }
            long j2 = this.zzbw;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            Iterator<Map.Entry<String, zzai>> it2 = this.zzbv.entrySet().iterator();
            int i = 0;
            while (true) {
                if (!it2.hasNext()) {
                    j = j2;
                    break;
                }
                zzai value = it2.next().getValue();
                j = j2;
                if (zze(value.key).delete()) {
                    it = it2;
                    this.zzbw -= value.size;
                } else {
                    it = it2;
                    zzab.zzb("Could not delete cache entry for key=%s, filename=%s", value.key, zzd(value.key));
                }
                it.remove();
                i++;
                if (((float) (this.zzbw + length)) < this.zzby * 0.9f) {
                    break;
                }
                j2 = j;
                it2 = it;
            }
            if (zzab.DEBUG) {
                zzab.zza("pruned %d files, %d bytes, %d ms", Integer.valueOf(i), Long.valueOf(this.zzbw - j), Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
            }
        }
        File zze = zze(str);
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(zze));
            zzai zzaiVar = new zzai(str, zzcVar);
            if (!zzaiVar.zza(bufferedOutputStream)) {
                bufferedOutputStream.close();
                zzab.zzb("Failed to write header for %s", zze.getAbsolutePath());
                throw new IOException();
            }
            bufferedOutputStream.write(zzcVar.data);
            bufferedOutputStream.close();
            zza(str, zzaiVar);
        } catch (IOException unused) {
            if (zze.delete()) {
                return;
            }
            zzab.zzb("Could not clean up file %s", zze.getAbsolutePath());
        }
    }
}