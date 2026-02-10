package com.vivo.push.g;

/* compiled from: ChangeNetPermissionTask.java */
final class b extends com.vivo.push.s {
    /* JADX INFO: Access modifiers changed from: package-private */
    public b(com.vivo.push.v vVar) {
        super(vVar);
    }

    @Override // com.vivo.push.s
    protected final void a(com.vivo.push.v vVar) {
        boolean b;
        com.vivo.push.model.a a = com.vivo.push.util.z.a(this.a, com.vivo.push.restructure.a.a().f());
        try {
            if (((com.vivo.push.b.d) vVar).d()) {
                b = j.a(this.a);
            } else {
                b = j.b(this.a);
            }
            if (b) {
                com.vivo.push.model.a a2 = com.vivo.push.util.z.a(this.a, com.vivo.push.restructure.a.a().f());
                if (a == null || a2 == null || a2.a() == null || !a2.a().equals(a.a())) {
                    if (a != null && a.a() != null) {
                        com.vivo.push.a.a.a(this.a, a.a(), new com.vivo.push.b.y(a.a()));
                    }
                    if (a2 == null || a2.a() == null) {
                        return;
                    }
                    com.vivo.push.b.f fVar = new com.vivo.push.b.f();
                    com.vivo.push.restructure.a.a();
                    fVar.d();
                    com.vivo.push.a.a.a(this.a, a2.a(), fVar);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}