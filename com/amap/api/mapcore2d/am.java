package com.amap.api.mapcore2d;

/* compiled from: InprocessingTiles.java */
class am extends bn<bs> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(bs bsVar) {
        remove(bsVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean b(bs bsVar) {
        if (contains(bsVar)) {
            return false;
        }
        a((am) bsVar);
        return true;
    }
}