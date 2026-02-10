package com.amap.api.mapcore2d;

import android.graphics.Canvas;
import android.os.RemoteException;
import com.amap.api.interfaces.IOverlay;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: IOverlayDelegate.java */
public interface ad extends IOverlay {
    void a(Canvas canvas) throws RemoteException;

    boolean a();
}