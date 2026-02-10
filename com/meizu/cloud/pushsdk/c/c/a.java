package com.meizu.cloud.pushsdk.c.c;

import com.meizu.cloud.pushsdk.c.a.c;
import com.meizu.cloud.pushsdk.c.f.d;
import com.meizu.cloud.pushsdk.c.f.e;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class a {
    private final List<com.meizu.cloud.pushsdk.c.a.b> a;
    private final long b;
    private final String c;

    /* renamed from: com.meizu.cloud.pushsdk.c.c.a$a  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static abstract class AbstractC0153a<T extends AbstractC0153a<T>> {
        private List<com.meizu.cloud.pushsdk.c.a.b> a = new LinkedList();
        private long b = System.currentTimeMillis();
        private String c = e.b();

        /* JADX INFO: Access modifiers changed from: protected */
        public abstract T a();

        public T a(long j) {
            this.b = j;
            return a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public a(AbstractC0153a<?> abstractC0153a) {
        d.a(((AbstractC0153a) abstractC0153a).a);
        d.a(((AbstractC0153a) abstractC0153a).c);
        d.a(!((AbstractC0153a) abstractC0153a).c.isEmpty(), "eventId cannot be empty");
        this.a = ((AbstractC0153a) abstractC0153a).a;
        this.b = ((AbstractC0153a) abstractC0153a).b;
        this.c = ((AbstractC0153a) abstractC0153a).c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public c a(c cVar) {
        cVar.a("ei", c());
        cVar.a("ts", Long.toString(b()));
        return cVar;
    }

    public List<com.meizu.cloud.pushsdk.c.a.b> a() {
        return new ArrayList(this.a);
    }

    public long b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }
}