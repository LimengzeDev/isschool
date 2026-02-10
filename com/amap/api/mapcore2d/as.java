package com.amap.api.mapcore2d;

import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MapMessageQueue.java */
public class as {
    b a;
    private CopyOnWriteArrayList<m> b = new CopyOnWriteArrayList<>();
    private CopyOnWriteArrayList<MapMessage> c = new CopyOnWriteArrayList<>();

    public as(b bVar) {
        this.a = bVar;
    }

    public void a(m mVar) {
        this.b.add(mVar);
    }
}