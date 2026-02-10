package com.amap.api.mapcore2d;

import android.graphics.Point;
import com.amap.api.interfaces.MapCameraMessage;
import com.amap.api.maps2d.model.CameraPosition;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.LatLngBounds;

/* compiled from: CameraUpdateFactoryDelegate.java */
public class m extends MapCameraMessage {
    private float a;
    private float b;
    private ae c;

    private m() {
    }

    public static m a() {
        return new m();
    }

    public static m b() {
        m a = a();
        a.nowType = MapCameraMessage.Type.zoomIn;
        return a;
    }

    public static m c() {
        m a = a();
        a.nowType = MapCameraMessage.Type.zoomOut;
        return a;
    }

    public static m a(float f, float f2) {
        m a = a();
        a.nowType = MapCameraMessage.Type.scrollBy;
        a.xPixel = f;
        a.yPixel = f2;
        return a;
    }

    public static m a(float f) {
        m a = a();
        a.nowType = MapCameraMessage.Type.zoomTo;
        a.zoom = f;
        return a;
    }

    public static m b(float f) {
        return a(f, (Point) null);
    }

    public static m a(float f, Point point) {
        m a = a();
        a.nowType = MapCameraMessage.Type.zoomBy;
        a.amount = f;
        a.focus = point;
        return a;
    }

    public static m a(CameraPosition cameraPosition) {
        m a = a();
        a.nowType = MapCameraMessage.Type.newCameraPosition;
        a.cameraPosition = cameraPosition;
        return a;
    }

    public static m a(LatLng latLng) {
        m a = a();
        a.nowType = MapCameraMessage.Type.changeCenter;
        a.cameraPosition = new CameraPosition(latLng, 0.0f, 0.0f, 0.0f);
        return a;
    }

    public static m b(LatLng latLng) {
        return a(CameraPosition.builder().target(latLng).build());
    }

    public static m a(LatLng latLng, float f) {
        return a(CameraPosition.builder().target(latLng).zoom(f).build());
    }

    public static m a(LatLng latLng, float f, float f2, float f3) {
        return a(CameraPosition.builder().target(latLng).zoom(f).bearing(f2).tilt(f3).build());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static m a(ae aeVar, float f, float f2, float f3) {
        m a = a();
        a.nowType = MapCameraMessage.Type.changeGeoCenterZoomTiltBearing;
        a.c = aeVar;
        a.zoom = f;
        a.b = f2;
        a.a = f3;
        return a;
    }

    public static m a(LatLngBounds latLngBounds, int i) {
        m a = a();
        a.nowType = MapCameraMessage.Type.newLatLngBounds;
        a.bounds = latLngBounds;
        a.paddingLeft = i;
        a.paddingRight = i;
        a.paddingTop = i;
        a.paddingBottom = i;
        return a;
    }

    public static m a(LatLngBounds latLngBounds, int i, int i2, int i3) {
        m a = a();
        a.nowType = MapCameraMessage.Type.newLatLngBoundsWithSize;
        a.bounds = latLngBounds;
        a.paddingLeft = i3;
        a.paddingRight = i3;
        a.paddingTop = i3;
        a.paddingBottom = i3;
        a.width = i;
        a.height = i2;
        return a;
    }

    public static MapCameraMessage a(LatLngBounds latLngBounds, int i, int i2, int i3, int i4) {
        m a = a();
        a.nowType = MapCameraMessage.Type.newLatLngBounds;
        a.bounds = latLngBounds;
        a.paddingLeft = i;
        a.paddingRight = i2;
        a.paddingTop = i3;
        a.paddingBottom = i4;
        return a;
    }
}