package com.google.android.gms.common.data;

import java.util.ArrayList;

public abstract class zzg<T> extends AbstractDataBuffer<T> {
    private boolean zzfqx;
    private ArrayList<Integer> zzfqy;

    protected zzg(DataHolder dataHolder) {
        super(dataHolder);
        this.zzfqx = false;
    }

    private final void zzaiy() {
        synchronized (this) {
            if (!this.zzfqx) {
                int i = this.zzfle.zzfqp;
                ArrayList<Integer> arrayList = new ArrayList<>();
                this.zzfqy = arrayList;
                if (i > 0) {
                    arrayList.add(0);
                    String zzaix = zzaix();
                    String zzd = this.zzfle.zzd(zzaix, 0, this.zzfle.zzbx(0));
                    for (int i2 = 1; i2 < i; i2++) {
                        int zzbx = this.zzfle.zzbx(i2);
                        String zzd2 = this.zzfle.zzd(zzaix, i2, zzbx);
                        if (zzd2 == null) {
                            StringBuilder sb = new StringBuilder(String.valueOf(zzaix).length() + 78);
                            sb.append("Missing value for markerColumn: ");
                            sb.append(zzaix);
                            sb.append(", at row: ");
                            sb.append(i2);
                            sb.append(", for window: ");
                            sb.append(zzbx);
                            throw new NullPointerException(sb.toString());
                        }
                        if (!zzd2.equals(zzd)) {
                            this.zzfqy.add(Integer.valueOf(i2));
                            zzd = zzd2;
                        }
                    }
                }
                this.zzfqx = true;
            }
        }
    }

    private final int zzca(int i) {
        if (i < 0 || i >= this.zzfqy.size()) {
            StringBuilder sb = new StringBuilder(53);
            sb.append("Position ");
            sb.append(i);
            sb.append(" is out of bounds for this buffer");
            throw new IllegalArgumentException(sb.toString());
        }
        return this.zzfqy.get(i).intValue();
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    public final T get(int i) {
        int i2;
        zzaiy();
        int zzca = zzca(i);
        if (i < 0 || i == this.zzfqy.size()) {
            i2 = 0;
        } else {
            i2 = (i == this.zzfqy.size() - 1 ? this.zzfle.zzfqp : this.zzfqy.get(i + 1).intValue()) - this.zzfqy.get(i).intValue();
            if (i2 == 1) {
                this.zzfle.zzbx(zzca(i));
            }
        }
        return zzk(zzca, i2);
    }

    @Override // com.google.android.gms.common.data.AbstractDataBuffer, com.google.android.gms.common.data.DataBuffer
    public int getCount() {
        zzaiy();
        return this.zzfqy.size();
    }

    protected abstract String zzaix();

    protected abstract T zzk(int i, int i2);
}