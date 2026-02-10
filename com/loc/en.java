package com.loc;

import android.text.TextUtils;
import com.amap.api.location.AMapLocation;

/* compiled from: LocFilter.java */
public final class en {
    eo a = null;
    long b = 0;
    long c = 0;
    private boolean h = true;
    int d = 0;
    long e = 0;
    AMapLocation f = null;
    long g = 0;

    private eo b(eo eoVar) {
        int i;
        if (fq.a(eoVar)) {
            if (!this.h || !fi.a(eoVar.getTime())) {
                i = this.d;
            } else if (eoVar.getLocationType() == 5 || eoVar.getLocationType() == 6) {
                i = 4;
            }
            eoVar.setLocationType(i);
        }
        return eoVar;
    }

    public final AMapLocation a(AMapLocation aMapLocation) {
        if (fq.a(aMapLocation)) {
            long b = fq.b() - this.g;
            this.g = fq.b();
            if (b > 5000) {
                return aMapLocation;
            }
            AMapLocation aMapLocation2 = this.f;
            if (aMapLocation2 == null) {
                this.f = aMapLocation;
                return aMapLocation;
            } else if (1 != aMapLocation2.getLocationType() && !"gps".equalsIgnoreCase(this.f.getProvider())) {
                this.f = aMapLocation;
                return aMapLocation;
            } else if (this.f.getAltitude() == aMapLocation.getAltitude() && this.f.getLongitude() == aMapLocation.getLongitude()) {
                this.f = aMapLocation;
                return aMapLocation;
            } else {
                long abs = Math.abs(aMapLocation.getTime() - this.f.getTime());
                if (30000 < abs) {
                    this.f = aMapLocation;
                    return aMapLocation;
                } else if (fq.a(aMapLocation, this.f) > (((this.f.getSpeed() + aMapLocation.getSpeed()) * ((float) abs)) / 2000.0f) + ((this.f.getAccuracy() + aMapLocation.getAccuracy()) * 2.0f) + 3000.0f) {
                    return this.f;
                } else {
                    this.f = aMapLocation;
                    return aMapLocation;
                }
            }
        }
        return aMapLocation;
    }

    public final eo a(eo eoVar) {
        if (fq.b() - this.e > 30000) {
            this.a = eoVar;
            this.e = fq.b();
            return this.a;
        }
        this.e = fq.b();
        if (!fq.a(this.a) || !fq.a(eoVar)) {
            this.b = fq.b();
            this.a = eoVar;
            return eoVar;
        } else if (eoVar.getTime() != this.a.getTime() || eoVar.getAccuracy() >= 300.0f) {
            if ("gps".equals(eoVar.getProvider())) {
                this.b = fq.b();
                this.a = eoVar;
                return eoVar;
            } else if (eoVar.c() != this.a.c()) {
                this.b = fq.b();
                this.a = eoVar;
                return eoVar;
            } else if (eoVar.getBuildingId() != null && !eoVar.getBuildingId().equals(this.a.getBuildingId()) && !TextUtils.isEmpty(eoVar.getBuildingId())) {
                this.b = fq.b();
                this.a = eoVar;
                return eoVar;
            } else {
                this.d = eoVar.getLocationType();
                float a = fq.a(eoVar, this.a);
                float accuracy = this.a.getAccuracy();
                float accuracy2 = eoVar.getAccuracy();
                float f = accuracy2 - accuracy;
                long b = fq.b();
                long j = b - this.b;
                boolean z = true;
                boolean z2 = accuracy <= 100.0f && accuracy2 > 299.0f;
                int i = (accuracy > 299.0f ? 1 : (accuracy == 299.0f ? 0 : -1));
                z = (i <= 0 || accuracy2 <= 299.0f) ? false : false;
                if (z2 || z) {
                    long j2 = this.c;
                    if (j2 == 0) {
                        this.c = b;
                    } else if (b - j2 > 30000) {
                        this.b = b;
                        this.a = eoVar;
                        this.c = 0L;
                        return eoVar;
                    }
                    eo b2 = b(this.a);
                    this.a = b2;
                    return b2;
                } else if (accuracy2 < 100.0f && i > 0) {
                    this.b = b;
                    this.a = eoVar;
                    this.c = 0L;
                    return eoVar;
                } else {
                    if (accuracy2 <= 299.0f) {
                        this.c = 0L;
                    }
                    if (a >= 10.0f || a <= 0.1d || accuracy2 <= 5.0f) {
                        if (f < 300.0f) {
                            this.b = fq.b();
                            this.a = eoVar;
                            return eoVar;
                        } else if (j >= 30000) {
                            this.b = fq.b();
                            this.a = eoVar;
                            return eoVar;
                        } else {
                            eo b3 = b(this.a);
                            this.a = b3;
                            return b3;
                        }
                    } else if (f >= -300.0f) {
                        eo b4 = b(this.a);
                        this.a = b4;
                        return b4;
                    } else if (accuracy / accuracy2 >= 2.0f) {
                        this.b = b;
                        this.a = eoVar;
                        return eoVar;
                    } else {
                        eo b5 = b(this.a);
                        this.a = b5;
                        return b5;
                    }
                }
            }
        } else {
            return eoVar;
        }
    }

    public final void a() {
        this.a = null;
        this.b = 0L;
        this.c = 0L;
        this.f = null;
        this.g = 0L;
    }

    public final void a(boolean z) {
        this.h = z;
    }
}