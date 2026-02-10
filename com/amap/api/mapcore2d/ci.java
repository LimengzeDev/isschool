package com.amap.api.mapcore2d;

import com.amap.api.maps2d.model.LatLng;

/* compiled from: MapbarCoordConver.java */
public class ci {
    static double a = 3.141592653589793d;

    public static LatLng a(LatLng latLng) {
        if (latLng == null) {
            return null;
        }
        return cj.a(c(latLng.longitude, latLng.latitude));
    }

    public static double a(double d, double d2) {
        return (Math.cos(d2 / 100000.0d) * (d / 18000.0d)) + (Math.sin(d / 100000.0d) * (d2 / 9000.0d));
    }

    public static double b(double d, double d2) {
        return (Math.sin(d2 / 100000.0d) * (d / 18000.0d)) + (Math.cos(d / 100000.0d) * (d2 / 9000.0d));
    }

    private static LatLng c(double d, double d2) {
        double d3;
        double d4;
        double d5 = ((long) (d * 100000.0d)) % 36000000;
        double d6 = ((long) (d2 * 100000.0d)) % 36000000;
        return new LatLng(((int) (((-b(d4, d3)) + d6) + (d6 <= 0.0d ? -1 : 1))) / 100000.0d, ((int) (((-a((int) ((-a(d5, d6)) + d5), (int) ((-b(d5, d6)) + d6))) + d5) + (d5 > 0.0d ? 1 : -1))) / 100000.0d);
    }
}