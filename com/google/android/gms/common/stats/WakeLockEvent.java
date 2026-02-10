package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.zzbcn;
import java.util.List;

public final class WakeLockEvent extends StatsEvent {
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new zzd();
    private final long mTimeout;
    private int zzdxr;
    private final long zzfxw;
    private int zzfxx;
    private final String zzfxy;
    private final String zzfxz;
    private final String zzfya;
    private final int zzfyb;
    private final List<String> zzfyc;
    private final String zzfyd;
    private final long zzfye;
    private int zzfyf;
    private final String zzfyg;
    private final float zzfyh;
    private long zzfyi;

    /* JADX INFO: Access modifiers changed from: package-private */
    public WakeLockEvent(int i, long j, int i2, String str, int i3, List<String> list, String str2, long j2, int i4, String str3, String str4, float f, long j3, String str5) {
        this.zzdxr = i;
        this.zzfxw = j;
        this.zzfxx = i2;
        this.zzfxy = str;
        this.zzfxz = str3;
        this.zzfya = str5;
        this.zzfyb = i3;
        this.zzfyi = -1L;
        this.zzfyc = list;
        this.zzfyd = str2;
        this.zzfye = j2;
        this.zzfyf = i4;
        this.zzfyg = str4;
        this.zzfyh = f;
        this.mTimeout = j3;
    }

    public WakeLockEvent(long j, int i, String str, int i2, List<String> list, String str2, long j2, int i3, String str3, String str4, float f, long j3, String str5) {
        this(2, j, i, str, i2, list, str2, j2, i3, str3, str4, f, j3, str5);
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final int getEventType() {
        return this.zzfxx;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long getTimeMillis() {
        return this.zzfxw;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int zze = zzbcn.zze(parcel);
        zzbcn.zzc(parcel, 1, this.zzdxr);
        zzbcn.zza(parcel, 2, getTimeMillis());
        zzbcn.zza(parcel, 4, this.zzfxy, false);
        zzbcn.zzc(parcel, 5, this.zzfyb);
        zzbcn.zzb(parcel, 6, this.zzfyc, false);
        zzbcn.zza(parcel, 8, this.zzfye);
        zzbcn.zza(parcel, 10, this.zzfxz, false);
        zzbcn.zzc(parcel, 11, getEventType());
        zzbcn.zza(parcel, 12, this.zzfyd, false);
        zzbcn.zza(parcel, 13, this.zzfyg, false);
        zzbcn.zzc(parcel, 14, this.zzfyf);
        zzbcn.zza(parcel, 15, this.zzfyh);
        zzbcn.zza(parcel, 16, this.mTimeout);
        zzbcn.zza(parcel, 17, this.zzfya, false);
        zzbcn.zzai(parcel, zze);
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long zzala() {
        return this.zzfyi;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final String zzalb() {
        String str = this.zzfxy;
        int i = this.zzfyb;
        List<String> list = this.zzfyc;
        String join = list == null ? "" : TextUtils.join(",", list);
        int i2 = this.zzfyf;
        String str2 = this.zzfxz;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = this.zzfyg;
        if (str3 == null) {
            str3 = "";
        }
        float f = this.zzfyh;
        String str4 = this.zzfya;
        String str5 = str4 != null ? str4 : "";
        StringBuilder sb = new StringBuilder("\t".length() + 37 + String.valueOf(str).length() + "\t".length() + "\t".length() + String.valueOf(join).length() + "\t".length() + "\t".length() + String.valueOf(str2).length() + "\t".length() + String.valueOf(str3).length() + "\t".length() + "\t".length() + String.valueOf(str5).length());
        sb.append("\t");
        sb.append(str);
        sb.append("\t");
        sb.append(i);
        sb.append("\t");
        sb.append(join);
        sb.append("\t");
        sb.append(i2);
        sb.append("\t");
        sb.append(str2);
        sb.append("\t");
        sb.append(str3);
        sb.append("\t");
        sb.append(f);
        sb.append("\t");
        sb.append(str5);
        return sb.toString();
    }
}