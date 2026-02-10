package com.vivo.push.g;

/* compiled from: OnClearCacheReceiveTask.java */
final class k extends aa {
    /* JADX INFO: Access modifiers changed from: package-private */
    public k(com.vivo.push.v vVar) {
        super(vVar);
    }

    @Override // com.vivo.push.s
    protected final void a(com.vivo.push.v vVar) {
        com.vivo.push.util.t.d("OnClearCacheTask", "delete push info " + this.a.getPackageName());
        com.vivo.push.util.ae.b(this.a).a();
    }
}