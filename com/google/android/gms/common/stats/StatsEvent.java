package com.google.android.gms.common.stats;

import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.zzbck;

public abstract class StatsEvent extends zzbck implements ReflectedParcelable {
    public abstract int getEventType();

    public abstract long getTimeMillis();

    public String toString() {
        long timeMillis = getTimeMillis();
        int eventType = getEventType();
        long zzala = zzala();
        String zzalb = zzalb();
        StringBuilder sb = new StringBuilder("\t".length() + 51 + "\t".length() + String.valueOf(zzalb).length());
        sb.append(timeMillis);
        sb.append("\t");
        sb.append(eventType);
        sb.append("\t");
        sb.append(zzala);
        sb.append(zzalb);
        return sb.toString();
    }

    public abstract long zzala();

    public abstract String zzalb();
}