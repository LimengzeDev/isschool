package com.amap.api.mapcore2d;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: StopAnimObserver.java */
public class bm {
    private static bm a = new bm();
    private ArrayList<a> b = new ArrayList<>();

    /* compiled from: StopAnimObserver.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface a {
        void u();
    }

    bm() {
    }

    public static bm a() {
        return a;
    }

    public synchronized void b() {
        Iterator<a> it = this.b.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (next != null) {
                next.u();
            }
        }
    }

    public synchronized void a(a aVar) {
        if (aVar != null) {
            this.b.remove(aVar);
        }
    }
}