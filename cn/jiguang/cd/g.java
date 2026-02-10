package cn.jiguang.cd;

public final class g {
    private volatile cn.jiguang.ce.h a;
    private final Object b = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static final class a {
        private final cn.jiguang.ce.h a;
        private final cn.jiguang.ce.h b;

        public a(cn.jiguang.ce.h hVar, cn.jiguang.ce.h hVar2) {
            this.b = hVar;
            this.a = hVar2;
        }
    }

    public cn.jiguang.ce.h a() {
        cn.jiguang.ce.h clone;
        synchronized (this.b) {
            clone = this.a != null ? this.a.clone() : null;
        }
        return clone;
    }

    public a b() {
        a aVar;
        synchronized (this.b) {
            if (this.a != null) {
                this.a.i();
            }
            cn.jiguang.ce.h hVar = this.a;
            this.a = new cn.jiguang.ce.h();
            aVar = new a(this.a.clone(), hVar != null ? hVar.clone() : null);
        }
        return aVar;
    }
}