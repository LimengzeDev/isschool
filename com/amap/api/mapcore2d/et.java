package com.amap.api.mapcore2d;

/* compiled from: DownloadManager.java */
public class et {
    private eu a;
    private ew b;

    /* compiled from: DownloadManager.java */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public interface a {
        void a(Throwable th);

        void a(byte[] bArr, long j);

        void b();

        void c();
    }

    public et(ew ewVar) {
        this(ewVar, 0L, -1L);
    }

    public et(ew ewVar, long j, long j2) {
        this(ewVar, j, j2, false);
    }

    public et(ew ewVar, long j, long j2, boolean z) {
        this.b = ewVar;
        eu euVar = new eu(this.b.c, this.b.d, ewVar.e == null ? null : ewVar.e, z);
        this.a = euVar;
        euVar.b(j2);
        this.a.a(j);
    }

    public void a(a aVar) {
        this.a.a(this.b.h(), this.b.n(), this.b.m(), this.b.f(), this.b.g(), this.b.a_(), aVar);
    }
}