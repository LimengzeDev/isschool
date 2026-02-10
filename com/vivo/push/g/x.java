package com.vivo.push.g;

/* compiled from: OnNotificationClickTask.java */
final class x extends aa {
    /* JADX INFO: Access modifiers changed from: package-private */
    public x(com.vivo.push.v vVar) {
        super(vVar);
    }

    @Override // com.vivo.push.s
    protected final void a(com.vivo.push.v vVar) {
        if (com.vivo.push.util.z.c(this.a, this.a.getPackageName())) {
            e eVar = new e(vVar);
            eVar.a(this.b);
            eVar.a(vVar);
            return;
        }
        d dVar = new d(vVar);
        dVar.a(this.b);
        dVar.a(vVar);
    }
}