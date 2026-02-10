package com.google.android.gms.internal;

import android.os.SystemClock;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.conn.ConnectTimeoutException;
import org.apache.http.impl.cookie.DateUtils;

public final class zzad implements zzk {
    private static boolean DEBUG = zzab.DEBUG;
    private static int zzbm = 3000;
    private static int zzbn = 4096;
    private zzan zzbo;
    private zzae zzbp;

    public zzad(zzan zzanVar) {
        this(zzanVar, new zzae(zzbn));
    }

    private zzad(zzan zzanVar, zzae zzaeVar) {
        this.zzbo = zzanVar;
        this.zzbp = zzaeVar;
    }

    private static Map<String, String> zza(Header[] headerArr) {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (int i = 0; i < headerArr.length; i++) {
            treeMap.put(headerArr[i].getName(), headerArr[i].getValue());
        }
        return treeMap;
    }

    private static void zza(String str, zzp<?> zzpVar, zzaa zzaaVar) throws zzaa {
        zzx zzj = zzpVar.zzj();
        int zzi = zzpVar.zzi();
        try {
            zzj.zza(zzaaVar);
            zzpVar.zzb(String.format("%s-retry [timeout=%s]", str, Integer.valueOf(zzi)));
        } catch (zzaa e) {
            zzpVar.zzb(String.format("%s-timeout-giveup [timeout=%s]", str, Integer.valueOf(zzi)));
            throw e;
        }
    }

    private final byte[] zza(HttpEntity httpEntity) throws IOException, zzy {
        zzaq zzaqVar = new zzaq(this.zzbp, (int) httpEntity.getContentLength());
        try {
            InputStream content = httpEntity.getContent();
            if (content != null) {
                byte[] zzb = this.zzbp.zzb(1024);
                while (true) {
                    int read = content.read(zzb);
                    if (read == -1) {
                        break;
                    }
                    zzaqVar.write(zzb, 0, read);
                }
                byte[] byteArray = zzaqVar.toByteArray();
                try {
                    httpEntity.consumeContent();
                } catch (IOException unused) {
                    zzab.zza("Error occured when calling consumingContent", new Object[0]);
                }
                this.zzbp.zza(zzb);
                zzaqVar.close();
                return byteArray;
            }
            throw new zzy();
        } catch (Throwable th) {
            try {
                httpEntity.consumeContent();
            } catch (IOException unused2) {
                zzab.zza("Error occured when calling consumingContent", new Object[0]);
            }
            this.zzbp.zza(null);
            zzaqVar.close();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0197 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012f  */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // com.google.android.gms.internal.zzk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzn zza(zzp<?> zzpVar) throws zzaa {
        zzaa zzzVar;
        String str;
        Map<String, String> map;
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        Object[] objArr;
        Object obj;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            Map<String, String> emptyMap = Collections.emptyMap();
            HttpResponse httpResponse = 0;
            try {
                try {
                    HashMap hashMap = new HashMap();
                    zzc zze = zzpVar.zze();
                    if (zze != null) {
                        if (zze.zza != null) {
                            hashMap.put(HttpHeaders.IF_NONE_MATCH, zze.zza);
                        }
                        if (zze.zzc > 0) {
                            hashMap.put(HttpHeaders.IF_MODIFIED_SINCE, DateUtils.formatDate(new Date(zze.zzc)));
                        }
                    }
                    HttpResponse zza = this.zzbo.zza(zzpVar, hashMap);
                    try {
                        StatusLine statusLine = zza.getStatusLine();
                        int statusCode = statusLine.getStatusCode();
                        emptyMap = zza(zza.getAllHeaders());
                        if (statusCode == 304) {
                            zzc zze2 = zzpVar.zze();
                            if (zze2 == null) {
                                return new zzn(304, null, emptyMap, true, SystemClock.elapsedRealtime() - elapsedRealtime);
                            }
                            zze2.zzf.putAll(emptyMap);
                            return new zzn(304, zze2.data, zze2.zzf, true, SystemClock.elapsedRealtime() - elapsedRealtime);
                        }
                        byte[] zza2 = zza.getEntity() != null ? zza(zza.getEntity()) : new byte[0];
                        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                        try {
                            try {
                                if (DEBUG) {
                                    bArr2 = zza2;
                                } else {
                                    try {
                                        bArr2 = zza2;
                                        if (elapsedRealtime2 <= zzbm) {
                                            bArr3 = bArr2;
                                            if (statusCode < 200 || statusCode > 299) {
                                                break;
                                            }
                                            return new zzn(statusCode, bArr3, emptyMap, false, SystemClock.elapsedRealtime() - elapsedRealtime);
                                        }
                                    } catch (IOException e) {
                                        e = e;
                                        byte[] bArr4 = zza2;
                                        map = emptyMap;
                                        httpResponse = zza;
                                        bArr = bArr4;
                                        if (httpResponse != null) {
                                        }
                                    }
                                }
                                objArr[2] = obj;
                                objArr[3] = Integer.valueOf(statusLine.getStatusCode());
                                objArr[4] = Integer.valueOf(zzpVar.zzj().zzb());
                                zzab.zzb("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", objArr);
                                if (statusCode < 200) {
                                    break;
                                }
                                break;
                            } catch (IOException e2) {
                                e = e2;
                                httpResponse = bArr3;
                                map = emptyMap;
                                bArr = httpResponse;
                                httpResponse = zza;
                                if (httpResponse != null) {
                                    throw new zzo(e);
                                }
                                int statusCode2 = httpResponse.getStatusLine().getStatusCode();
                                zzab.zzc("Unexpected response code %d for %s", Integer.valueOf(statusCode2), zzpVar.getUrl());
                                if (bArr != null) {
                                    zzn zznVar = new zzn(statusCode2, bArr, map, false, SystemClock.elapsedRealtime() - elapsedRealtime);
                                    if (statusCode2 != 401 && statusCode2 != 403) {
                                        if (statusCode2 < 400 || statusCode2 > 499) {
                                            if (statusCode2 < 500 || statusCode2 > 599) {
                                                throw new zzy(zznVar);
                                            }
                                            throw new zzy(zznVar);
                                        }
                                        throw new zzf(zznVar);
                                    }
                                    zzzVar = new zza(zznVar);
                                    str = "auth";
                                } else {
                                    zzzVar = new zzm();
                                    str = "network";
                                }
                                zza(str, zzpVar, zzzVar);
                            }
                            objArr = new Object[5];
                            objArr[0] = zzpVar;
                            objArr[1] = Long.valueOf(elapsedRealtime2);
                            if (bArr2 != null) {
                                bArr3 = bArr2;
                                try {
                                    obj = Integer.valueOf(bArr3.length);
                                } catch (IOException e3) {
                                    e = e3;
                                    map = emptyMap;
                                    httpResponse = zza;
                                    bArr = bArr3;
                                    if (httpResponse != null) {
                                    }
                                }
                            } else {
                                bArr3 = bArr2;
                                obj = "null";
                            }
                        } catch (IOException e4) {
                            e = e4;
                            httpResponse = bArr2;
                            map = emptyMap;
                            bArr = httpResponse;
                            httpResponse = zza;
                            if (httpResponse != null) {
                            }
                        }
                    } catch (IOException e5) {
                        e = e5;
                    }
                } catch (IOException e6) {
                    e = e6;
                    map = emptyMap;
                    bArr = null;
                }
            } catch (MalformedURLException e7) {
                String valueOf = String.valueOf(zzpVar.getUrl());
                throw new RuntimeException(valueOf.length() != 0 ? "Bad URL ".concat(valueOf) : new String("Bad URL "), e7);
            } catch (SocketTimeoutException unused) {
                zzzVar = new zzz();
                str = "socket";
            } catch (ConnectTimeoutException unused2) {
                zzzVar = new zzz();
                str = "connection";
            }
            zza(str, zzpVar, zzzVar);
        }
        throw new IOException();
    }
}