package com.xiaomi.push.service;

import android.content.Context;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import com.xiaomi.push.service.XMPushService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class am {
    private static am a;

    /* renamed from: a  reason: collision with other field name */
    private ConcurrentHashMap<String, HashMap<String, b>> f953a = new ConcurrentHashMap<>();

    /* renamed from: a  reason: collision with other field name */
    private List<a> f952a = new ArrayList();

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface a {
        void a();
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public enum c {
        unbind,
        binding,
        binded
    }

    public static synchronized am a() {
        am amVar;
        synchronized (am.class) {
            if (a == null) {
                a = new am();
            }
            amVar = a;
        }
        return amVar;
    }

    private am() {
    }

    public synchronized void a(b bVar) {
        HashMap<String, b> hashMap = this.f953a.get(bVar.g);
        if (hashMap == null) {
            hashMap = new HashMap<>();
            this.f953a.put(bVar.g, hashMap);
        }
        hashMap.put(a(bVar.f965b), bVar);
        com.xiaomi.channel.commonutils.logger.b.m14a("add active client. " + bVar.f962a);
        for (a aVar : this.f952a) {
            aVar.a();
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized void m664a(String str, String str2) {
        HashMap<String, b> hashMap = this.f953a.get(str);
        if (hashMap != null) {
            b bVar = hashMap.get(a(str2));
            if (bVar != null) {
                bVar.m666a();
            }
            hashMap.remove(a(str2));
            if (hashMap.isEmpty()) {
                this.f953a.remove(str);
            }
        }
        for (a aVar : this.f952a) {
            aVar.a();
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized void m663a(String str) {
        HashMap<String, b> hashMap = this.f953a.get(str);
        if (hashMap != null) {
            for (b bVar : hashMap.values()) {
                bVar.m666a();
            }
            hashMap.clear();
            this.f953a.remove(str);
        }
        for (a aVar : this.f952a) {
            aVar.a();
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized List<String> m661a(String str) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (HashMap<String, b> hashMap : this.f953a.values()) {
            for (b bVar : hashMap.values()) {
                if (str.equals(bVar.f962a)) {
                    arrayList.add(bVar.g);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized ArrayList<b> m659a() {
        ArrayList<b> arrayList;
        arrayList = new ArrayList<>();
        for (HashMap<String, b> hashMap : this.f953a.values()) {
            arrayList.addAll(hashMap.values());
        }
        return arrayList;
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized Collection<b> m660a(String str) {
        if (!this.f953a.containsKey(str)) {
            return new ArrayList();
        }
        return ((HashMap) this.f953a.get(str).clone()).values();
    }

    public synchronized b a(String str, String str2) {
        HashMap<String, b> hashMap = this.f953a.get(str);
        if (hashMap == null) {
            return null;
        }
        return hashMap.get(a(str2));
    }

    public synchronized void a(Context context, int i) {
        for (HashMap<String, b> hashMap : this.f953a.values()) {
            for (b bVar : hashMap.values()) {
                bVar.a(c.unbind, 2, i, (String) null, (String) null);
            }
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized int m658a() {
        return this.f953a.size();
    }

    /* renamed from: a  reason: collision with other method in class */
    public synchronized void m662a() {
        Iterator<b> it = m659a().iterator();
        while (it.hasNext()) {
            it.next().m666a();
        }
        this.f953a.clear();
    }

    public synchronized void a(Context context) {
        for (HashMap<String, b> hashMap : this.f953a.values()) {
            for (b bVar : hashMap.values()) {
                bVar.a(c.unbind, 1, 3, (String) null, (String) null);
            }
        }
    }

    private String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int indexOf = str.indexOf("@");
        return indexOf > 0 ? str.substring(0, indexOf) : str;
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class b {

        /* renamed from: a  reason: collision with other field name */
        public Context f954a;

        /* renamed from: a  reason: collision with other field name */
        Messenger f956a;

        /* renamed from: a  reason: collision with other field name */
        private XMPushService f958a;

        /* renamed from: a  reason: collision with other field name */
        public h f961a;

        /* renamed from: a  reason: collision with other field name */
        public String f962a;

        /* renamed from: a  reason: collision with other field name */
        public boolean f964a;

        /* renamed from: b  reason: collision with other field name */
        public String f965b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;
        public String i;

        /* renamed from: a  reason: collision with other field name */
        c f960a = c.unbind;
        private int a = 0;

        /* renamed from: a  reason: collision with other field name */
        private final CopyOnWriteArrayList<a> f963a = new CopyOnWriteArrayList<>();
        c b = null;

        /* renamed from: b  reason: collision with other field name */
        private boolean f966b = false;

        /* renamed from: a  reason: collision with other field name */
        private XMPushService.c f957a = new XMPushService.c(this);

        /* renamed from: a  reason: collision with other field name */
        IBinder.DeathRecipient f955a = null;

        /* renamed from: a  reason: collision with other field name */
        final C0084b f959a = new C0084b();

        /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
        public interface a {
            void a(c cVar, c cVar2, int i);
        }

        public String a(int i) {
            return i != 1 ? i != 2 ? i != 3 ? "unknown" : "KICK" : "CLOSE" : "OPEN";
        }

        public b() {
        }

        public b(XMPushService xMPushService) {
            this.f958a = xMPushService;
            a(new a() { // from class: com.xiaomi.push.service.am.b.1
                @Override // com.xiaomi.push.service.am.b.a
                public void a(c cVar, c cVar2, int i) {
                    if (cVar2 == c.binding) {
                        b.this.f958a.a(b.this.f957a, 60000L);
                    } else {
                        b.this.f958a.b(b.this.f957a);
                    }
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
        public class c implements IBinder.DeathRecipient {
            final Messenger a;

            /* renamed from: a  reason: collision with other field name */
            final b f969a;

            c(b bVar, Messenger messenger) {
                this.f969a = bVar;
                this.a = messenger;
            }

            @Override // android.os.IBinder.DeathRecipient
            public void binderDied() {
                com.xiaomi.channel.commonutils.logger.b.b("peer died, chid = " + this.f969a.g);
                b.this.f958a.a(new XMPushService.j(0) { // from class: com.xiaomi.push.service.am.b.c.1
                    @Override // com.xiaomi.push.service.XMPushService.j
                    public String a() {
                        return "clear peer job";
                    }

                    @Override // com.xiaomi.push.service.XMPushService.j
                    /* renamed from: a */
                    public void mo345a() {
                        if (c.this.a == c.this.f969a.f956a) {
                            com.xiaomi.channel.commonutils.logger.b.b("clean peer, chid = " + c.this.f969a.g);
                            c.this.f969a.f956a = null;
                        }
                    }
                }, 0L);
                if ("9".equals(this.f969a.g) && "com.xiaomi.xmsf".equals(b.this.f958a.getPackageName())) {
                    b.this.f958a.a(new XMPushService.j(0) { // from class: com.xiaomi.push.service.am.b.c.2
                        @Override // com.xiaomi.push.service.XMPushService.j
                        public String a() {
                            return "check peer job";
                        }

                        @Override // com.xiaomi.push.service.XMPushService.j
                        /* renamed from: a */
                        public void mo345a() {
                            if (am.a().a(c.this.f969a.g, c.this.f969a.f965b).f956a == null) {
                                b.this.f958a.a(c.this.f969a.g, c.this.f969a.f965b, 2, null, null);
                            }
                        }
                    }, 60000L);
                }
            }
        }

        /* renamed from: a  reason: collision with other method in class */
        void m666a() {
            try {
                Messenger messenger = this.f956a;
                if (messenger != null && this.f955a != null) {
                    messenger.getBinder().unlinkToDeath(this.f955a, 0);
                }
            } catch (Exception unused) {
            }
            this.b = null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(Messenger messenger) {
            m666a();
            try {
                if (messenger != null) {
                    this.f956a = messenger;
                    this.f966b = true;
                    this.f955a = new c(this, messenger);
                    messenger.getBinder().linkToDeath(this.f955a, 0);
                } else {
                    com.xiaomi.channel.commonutils.logger.b.b("peer linked with old sdk chid = " + this.g);
                }
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.b("peer linkToDeath err: " + e.getMessage());
                this.f956a = null;
                this.f966b = false;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.xiaomi.push.service.am$b$b  reason: collision with other inner class name */
        /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
        public class C0084b extends XMPushService.j {

            /* renamed from: a  reason: collision with other field name */
            String f967a;
            int b;

            /* renamed from: b  reason: collision with other field name */
            String f968b;
            int c;

            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "notify job";
            }

            public C0084b() {
                super(0);
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public void mo345a() {
                if (b.this.a(this.b, this.c, this.f968b)) {
                    b.this.a(this.b, this.c, this.f967a, this.f968b);
                    return;
                }
                com.xiaomi.channel.commonutils.logger.b.b(" ignore notify client :" + b.this.g);
            }

            public XMPushService.j a(int i, int i2, String str, String str2) {
                this.b = i;
                this.c = i2;
                this.f968b = str2;
                this.f967a = str;
                return this;
            }
        }

        public void a(c cVar, int i, int i2, String str, String str2) {
            boolean z;
            Iterator<a> it = this.f963a.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next != null) {
                    next.a(this.f960a, cVar, i2);
                }
            }
            c cVar2 = this.f960a;
            int i3 = 0;
            if (cVar2 != cVar) {
                com.xiaomi.channel.commonutils.logger.b.m14a(String.format("update the client %7$s status. %1$s->%2$s %3$s %4$s %5$s %6$s", cVar2, cVar, a(i), an.a(i2), str, str2, this.g));
                this.f960a = cVar;
            }
            if (this.f961a == null) {
                com.xiaomi.channel.commonutils.logger.b.d("status changed while the client dispatcher is missing");
            } else if (cVar == c.binding) {
            } else {
                if (this.b != null && (z = this.f966b)) {
                    i3 = (this.f956a == null || !z) ? 10100 : 1000;
                }
                this.f958a.b(this.f959a);
                if (b(i, i2, str2)) {
                    a(i, i2, str, str2);
                } else {
                    this.f958a.a(this.f959a.a(i, i2, str, str2), i3);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i, int i2, String str, String str2) {
            c cVar = this.f960a;
            this.b = cVar;
            if (i == 2) {
                this.f961a.a(this.f954a, this, i2);
            } else if (i == 3) {
                this.f961a.a(this.f954a, this, str2, str);
            } else if (i == 1) {
                boolean z = cVar == c.binded;
                if (!z && "wait".equals(str2)) {
                    this.a++;
                } else if (z) {
                    this.a = 0;
                    if (this.f956a != null) {
                        try {
                            this.f956a.send(Message.obtain(null, 16, this.f958a.f898a));
                        } catch (RemoteException unused) {
                        }
                    }
                }
                this.f961a.a(this.f958a, this, z, i2, str);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a(int i, int i2, String str) {
            boolean z;
            c cVar = this.b;
            if (cVar == null || !(z = this.f966b)) {
                return true;
            }
            if (cVar == this.f960a) {
                com.xiaomi.channel.commonutils.logger.b.b(" status recovered, don't notify client:" + this.g);
                return false;
            } else if (this.f956a != null && z) {
                com.xiaomi.channel.commonutils.logger.b.b("Peer alive notify status to client:" + this.g);
                return true;
            } else {
                com.xiaomi.channel.commonutils.logger.b.b("peer died, ignore notify " + this.g);
                return false;
            }
        }

        private boolean b(int i, int i2, String str) {
            if (i == 1) {
                return (this.f960a == c.binded || !this.f958a.m635c() || i2 == 21 || (i2 == 7 && "wait".equals(str))) ? false : true;
            } else if (i != 2) {
                if (i != 3) {
                    return false;
                }
                return !"wait".equals(str);
            } else {
                return this.f958a.m635c();
            }
        }

        public void a(a aVar) {
            this.f963a.add(aVar);
        }

        public void b(a aVar) {
            this.f963a.remove(aVar);
        }

        public long a() {
            return (((long) ((Math.random() * 20.0d) - 10.0d)) + ((this.a + 1) * 15)) * 1000;
        }

        public static String a(String str) {
            int lastIndexOf;
            return (TextUtils.isEmpty(str) || (lastIndexOf = str.lastIndexOf("/")) == -1) ? "" : str.substring(lastIndexOf + 1);
        }
    }

    public synchronized void a(a aVar) {
        this.f952a.add(aVar);
    }

    public synchronized void b() {
        this.f952a.clear();
    }
}