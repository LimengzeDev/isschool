package com.google.android.gms.common.data;

import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.CursorIndexOutOfBoundsException;
import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.internal.zzbp;
import com.google.android.gms.internal.zzbck;
import com.google.android.gms.internal.zzbcn;
import com.hikvision.netsdk.NET_DVR_LOG_TYPE;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public final class DataHolder extends zzbck implements Closeable {
    public static final Parcelable.Creator<DataHolder> CREATOR = new zzf();
    private static final zza zzfqr = new zze(new String[0], null);
    private boolean mClosed;
    private int zzdxr;
    private final int zzfab;
    private final String[] zzfqk;
    private Bundle zzfql;
    private final CursorWindow[] zzfqm;
    private final Bundle zzfqn;
    private int[] zzfqo;
    int zzfqp;
    private boolean zzfqq;

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class zza {
        private final String[] zzfqk;
        private final ArrayList<HashMap<String, Object>> zzfqs;
        private final String zzfqt;
        private final HashMap<Object, Integer> zzfqu;
        private boolean zzfqv;
        private String zzfqw;

        private zza(String[] strArr, String str) {
            this.zzfqk = (String[]) zzbp.zzu(strArr);
            this.zzfqs = new ArrayList<>();
            this.zzfqt = str;
            this.zzfqu = new HashMap<>();
            this.zzfqv = false;
            this.zzfqw = null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public /* synthetic */ zza(String[] strArr, String str, zze zzeVar) {
            this(strArr, null);
        }

        public zza zza(ContentValues contentValues) {
            com.google.android.gms.common.internal.zzc.zzr(contentValues);
            HashMap<String, Object> hashMap = new HashMap<>(contentValues.size());
            for (Map.Entry<String, Object> entry : contentValues.valueSet()) {
                hashMap.put(entry.getKey(), entry.getValue());
            }
            return zza(hashMap);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public zza zza(HashMap<String, Object> hashMap) {
            Object obj;
            int intValue;
            com.google.android.gms.common.internal.zzc.zzr(hashMap);
            String str = this.zzfqt;
            if (str != null && (obj = hashMap.get(str)) != null) {
                Integer num = this.zzfqu.get(obj);
                if (num != null) {
                    intValue = num.intValue();
                    if (intValue != -1) {
                        this.zzfqs.add(hashMap);
                    } else {
                        this.zzfqs.remove(intValue);
                        this.zzfqs.add(intValue, hashMap);
                    }
                    this.zzfqv = false;
                    return this;
                }
                this.zzfqu.put(obj, Integer.valueOf(this.zzfqs.size()));
            }
            intValue = -1;
            if (intValue != -1) {
            }
            this.zzfqv = false;
            return this;
        }

        public final DataHolder zzbz(int i) {
            return new DataHolder(this, 0, (Bundle) null, (zze) null);
        }
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public static class zzb extends RuntimeException {
        public zzb(String str) {
            super(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DataHolder(int i, String[] strArr, CursorWindow[] cursorWindowArr, int i2, Bundle bundle) {
        this.mClosed = false;
        this.zzfqq = true;
        this.zzdxr = i;
        this.zzfqk = strArr;
        this.zzfqm = cursorWindowArr;
        this.zzfab = i2;
        this.zzfqn = bundle;
    }

    private DataHolder(zza zzaVar, int i, Bundle bundle) {
        this(zzaVar.zzfqk, zza(zzaVar, -1), i, (Bundle) null);
    }

    /* synthetic */ DataHolder(zza zzaVar, int i, Bundle bundle, zze zzeVar) {
        this(zzaVar, 0, null);
    }

    private DataHolder(String[] strArr, CursorWindow[] cursorWindowArr, int i, Bundle bundle) {
        this.mClosed = false;
        this.zzfqq = true;
        this.zzdxr = 1;
        this.zzfqk = (String[]) zzbp.zzu(strArr);
        this.zzfqm = (CursorWindow[]) zzbp.zzu(cursorWindowArr);
        this.zzfab = i;
        this.zzfqn = bundle;
        zzaiw();
    }

    public static zza zza(String[] strArr) {
        return new zza(strArr, null, null);
    }

    private static CursorWindow[] zza(zza zzaVar, int i) {
        long j;
        if (zzaVar.zzfqk.length == 0) {
            return new CursorWindow[0];
        }
        ArrayList arrayList = zzaVar.zzfqs;
        int size = arrayList.size();
        CursorWindow cursorWindow = new CursorWindow(false);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(cursorWindow);
        cursorWindow.setNumColumns(zzaVar.zzfqk.length);
        int i2 = 0;
        boolean z = false;
        while (i2 < size) {
            try {
                if (!cursorWindow.allocRow()) {
                    StringBuilder sb = new StringBuilder(72);
                    sb.append("Allocating additional cursor window for large data set (row ");
                    sb.append(i2);
                    sb.append(")");
                    Log.d("DataHolder", sb.toString());
                    cursorWindow = new CursorWindow(false);
                    cursorWindow.setStartPosition(i2);
                    cursorWindow.setNumColumns(zzaVar.zzfqk.length);
                    arrayList2.add(cursorWindow);
                    if (!cursorWindow.allocRow()) {
                        Log.e("DataHolder", "Unable to allocate row to hold data.");
                        arrayList2.remove(cursorWindow);
                        return (CursorWindow[]) arrayList2.toArray(new CursorWindow[arrayList2.size()]);
                    }
                }
                Map map = (Map) arrayList.get(i2);
                boolean z2 = true;
                for (int i3 = 0; i3 < zzaVar.zzfqk.length && z2; i3++) {
                    String str = zzaVar.zzfqk[i3];
                    Object obj = map.get(str);
                    if (obj == null) {
                        z2 = cursorWindow.putNull(i2, i3);
                    } else if (obj instanceof String) {
                        z2 = cursorWindow.putString((String) obj, i2, i3);
                    } else {
                        if (obj instanceof Long) {
                            j = ((Long) obj).longValue();
                        } else if (obj instanceof Integer) {
                            z2 = cursorWindow.putLong(((Integer) obj).intValue(), i2, i3);
                        } else if (obj instanceof Boolean) {
                            j = ((Boolean) obj).booleanValue() ? 1L : 0L;
                        } else if (obj instanceof byte[]) {
                            z2 = cursorWindow.putBlob((byte[]) obj, i2, i3);
                        } else if (obj instanceof Double) {
                            z2 = cursorWindow.putDouble(((Double) obj).doubleValue(), i2, i3);
                        } else if (!(obj instanceof Float)) {
                            String valueOf = String.valueOf(obj);
                            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 32 + String.valueOf(valueOf).length());
                            sb2.append("Unsupported object for column ");
                            sb2.append(str);
                            sb2.append(": ");
                            sb2.append(valueOf);
                            throw new IllegalArgumentException(sb2.toString());
                        } else {
                            z2 = cursorWindow.putDouble(((Float) obj).floatValue(), i2, i3);
                        }
                        z2 = cursorWindow.putLong(j, i2, i3);
                    }
                }
                if (z2) {
                    z = false;
                } else if (z) {
                    throw new zzb("Could not add the value to a new CursorWindow. The size of value may be larger than what a CursorWindow can handle.");
                } else {
                    StringBuilder sb3 = new StringBuilder(74);
                    sb3.append("Couldn't populate window data for row ");
                    sb3.append(i2);
                    sb3.append(" - allocating new window.");
                    Log.d("DataHolder", sb3.toString());
                    cursorWindow.freeLastRow();
                    cursorWindow = new CursorWindow(false);
                    cursorWindow.setStartPosition(i2);
                    cursorWindow.setNumColumns(zzaVar.zzfqk.length);
                    arrayList2.add(cursorWindow);
                    i2--;
                    z = true;
                }
                i2++;
            } catch (RuntimeException e) {
                int size2 = arrayList2.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    ((CursorWindow) arrayList2.get(i4)).close();
                }
                throw e;
            }
        }
        return (CursorWindow[]) arrayList2.toArray(new CursorWindow[arrayList2.size()]);
    }

    public static DataHolder zzby(int i) {
        return new DataHolder(zzfqr, i, null);
    }

    private final void zzh(String str, int i) {
        Bundle bundle = this.zzfql;
        if (bundle == null || !bundle.containsKey(str)) {
            String valueOf = String.valueOf(str);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "No such column: ".concat(valueOf) : new String("No such column: "));
        } else if (isClosed()) {
            throw new IllegalArgumentException("Buffer is closed.");
        } else {
            if (i < 0 || i >= this.zzfqp) {
                throw new CursorIndexOutOfBoundsException(i, this.zzfqp);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            if (!this.mClosed) {
                this.mClosed = true;
                int i = 0;
                while (true) {
                    CursorWindow[] cursorWindowArr = this.zzfqm;
                    if (i >= cursorWindowArr.length) {
                        break;
                    }
                    cursorWindowArr[i].close();
                    i++;
                }
            }
        }
    }

    protected final void finalize() throws Throwable {
        try {
            if (this.zzfqq && this.zzfqm.length > 0 && !isClosed()) {
                close();
                String obj = toString();
                StringBuilder sb = new StringBuilder(String.valueOf(obj).length() + NET_DVR_LOG_TYPE.MINOR_GET_CYC_CFG);
                sb.append("Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (internal object: ");
                sb.append(obj);
                sb.append(")");
                Log.e("DataBuffer", sb.toString());
            }
        } finally {
            super.finalize();
        }
    }

    public final int getCount() {
        return this.zzfqp;
    }

    public final int getStatusCode() {
        return this.zzfab;
    }

    public final boolean isClosed() {
        boolean z;
        synchronized (this) {
            z = this.mClosed;
        }
        return z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int zze = zzbcn.zze(parcel);
        zzbcn.zza(parcel, 1, this.zzfqk, false);
        zzbcn.zza(parcel, 2, (Parcelable[]) this.zzfqm, i, false);
        zzbcn.zzc(parcel, 3, this.zzfab);
        zzbcn.zza(parcel, 4, this.zzfqn, false);
        zzbcn.zzc(parcel, 1000, this.zzdxr);
        zzbcn.zzai(parcel, zze);
        if ((i & 1) != 0) {
            close();
        }
    }

    public final void zza(String str, int i, int i2, CharArrayBuffer charArrayBuffer) {
        zzh(str, i);
        this.zzfqm[i2].copyStringToBuffer(i, this.zzfql.getInt(str), charArrayBuffer);
    }

    public final Bundle zzafi() {
        return this.zzfqn;
    }

    public final void zzaiw() {
        this.zzfql = new Bundle();
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = this.zzfqk;
            if (i2 >= strArr.length) {
                break;
            }
            this.zzfql.putInt(strArr[i2], i2);
            i2++;
        }
        this.zzfqo = new int[this.zzfqm.length];
        int i3 = 0;
        while (true) {
            CursorWindow[] cursorWindowArr = this.zzfqm;
            if (i >= cursorWindowArr.length) {
                this.zzfqp = i3;
                return;
            }
            this.zzfqo[i] = i3;
            i3 += this.zzfqm[i].getNumRows() - (i3 - cursorWindowArr[i].getStartPosition());
            i++;
        }
    }

    public final long zzb(String str, int i, int i2) {
        zzh(str, i);
        return this.zzfqm[i2].getLong(i, this.zzfql.getInt(str));
    }

    public final int zzbx(int i) {
        int[] iArr;
        int i2 = 0;
        zzbp.zzbg(i >= 0 && i < this.zzfqp);
        while (true) {
            iArr = this.zzfqo;
            if (i2 >= iArr.length) {
                break;
            } else if (i < iArr[i2]) {
                i2--;
                break;
            } else {
                i2++;
            }
        }
        return i2 == iArr.length ? i2 - 1 : i2;
    }

    public final int zzc(String str, int i, int i2) {
        zzh(str, i);
        return this.zzfqm[i2].getInt(i, this.zzfql.getInt(str));
    }

    public final String zzd(String str, int i, int i2) {
        zzh(str, i);
        return this.zzfqm[i2].getString(i, this.zzfql.getInt(str));
    }

    public final boolean zze(String str, int i, int i2) {
        zzh(str, i);
        return Long.valueOf(this.zzfqm[i2].getLong(i, this.zzfql.getInt(str))).longValue() == 1;
    }

    public final float zzf(String str, int i, int i2) {
        zzh(str, i);
        return this.zzfqm[i2].getFloat(i, this.zzfql.getInt(str));
    }

    public final boolean zzfu(String str) {
        return this.zzfql.containsKey(str);
    }

    public final byte[] zzg(String str, int i, int i2) {
        zzh(str, i);
        return this.zzfqm[i2].getBlob(i, this.zzfql.getInt(str));
    }

    public final boolean zzh(String str, int i, int i2) {
        zzh(str, i);
        return this.zzfqm[i2].isNull(i, this.zzfql.getInt(str));
    }
}