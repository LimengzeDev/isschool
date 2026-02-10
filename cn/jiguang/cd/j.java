package cn.jiguang.cd;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
public final class j {
    private final k a;

    public j(k kVar) {
        this.a = kVar;
    }

    private cn.jiguang.ce.c a(Throwable th, cn.jiguang.ce.b bVar, Thread thread, boolean z) {
        Package r0 = th.getClass().getPackage();
        String name = th.getClass().getName();
        cn.jiguang.ce.c cVar = new cn.jiguang.ce.c();
        String message = th.getMessage();
        if (r0 != null) {
            name = name.replace(r0.getName() + ".", "");
        }
        String name2 = r0 != null ? r0.getName() : null;
        List<cn.jiguang.ce.e> a = this.a.a(th.getStackTrace());
        if (a != null && !a.isEmpty()) {
            if (!a(thread) && !a(a)) {
                return null;
            }
            cn.jiguang.ce.f fVar = new cn.jiguang.ce.f(a);
            if (z) {
                fVar.a(true);
            }
            cVar.a(fVar);
        }
        if (thread != null) {
            cVar.a(Long.valueOf(thread.getId()));
        }
        cVar.a(name);
        cVar.a(bVar);
        cVar.c(name2);
        cVar.b(message);
        return cVar;
    }

    private List<cn.jiguang.ce.c> a(Deque<cn.jiguang.ce.c> deque) {
        return new ArrayList(deque);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<cn.jiguang.ce.c> a(Throwable th) {
        return a(b(th));
    }

    boolean a(Thread thread) {
        if (thread.getName() != null) {
            return thread.getName().contains("jg");
        }
        return false;
    }

    boolean a(List<cn.jiguang.ce.e> list) {
        boolean z = false;
        for (cn.jiguang.ce.e eVar : list) {
            if (z || eVar.h().booleanValue()) {
                z = true;
                continue;
            } else {
                z = false;
                continue;
            }
            if (z) {
                break;
            }
        }
        return z;
    }

    Deque<cn.jiguang.ce.c> b(Throwable th) {
        Thread currentThread;
        cn.jiguang.ce.b bVar;
        boolean z;
        ArrayDeque arrayDeque = new ArrayDeque();
        HashSet hashSet = new HashSet();
        while (th != null && hashSet.add(th)) {
            if (th instanceof c) {
                c cVar = (c) th;
                bVar = cVar.a();
                Throwable b = cVar.b();
                currentThread = cVar.c();
                z = cVar.d();
                th = b;
            } else {
                currentThread = Thread.currentThread();
                bVar = null;
                z = false;
            }
            arrayDeque.addFirst(a(th, bVar, currentThread, z));
            th = th.getCause();
        }
        return arrayDeque;
    }
}