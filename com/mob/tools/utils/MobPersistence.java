package com.mob.tools.utils;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.text.TextUtils;
import com.mob.commons.a.l;
import com.mob.commons.o;
import com.mob.commons.p;
import com.mob.commons.v;
import com.mob.commons.z;
import com.mob.tools.MobLog;
import com.mob.tools.proguard.EverythingKeeper;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class MobPersistence {
    private static final int h = Process.myPid();
    private final i a;
    private final ScheduledExecutorService b;
    private final Map<String, j> c = new HashMap();
    private final ReentrantReadWriteLock d;
    private final ReentrantReadWriteLock.WriteLock e;
    private final ReentrantReadWriteLock.ReadLock f;
    private final f g;

    public MobPersistence(Context context, final String str, String str2) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.d = reentrantReadWriteLock;
        this.e = reentrantReadWriteLock.writeLock();
        this.f = reentrantReadWriteLock.readLock();
        f fVar = new f(str2);
        this.g = fVar;
        this.a = new i(context, str, fVar);
        if (str != null && str.startsWith(".") && str.length() > 1) {
            str = str.substring(1);
        }
        ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: com.mob.tools.utils.MobPersistence.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, z.b + "MP-" + str);
            }
        });
        this.b = newSingleThreadScheduledExecutor;
        newSingleThreadScheduledExecutor.schedule(new d(), 3000L, TimeUnit.MILLISECONDS);
    }

    public static synchronized boolean a(Context context, String str) {
        boolean z;
        synchronized (MobPersistence.class) {
            File file = new File(a(context), str);
            if (file.exists()) {
                z = file.length() > 0;
            }
        }
        return z;
    }

    public static synchronized File a(Context context) {
        File file;
        synchronized (MobPersistence.class) {
            file = new File(context.getFilesDir(), l.a("0077idelgghmQg)ekgj"));
        }
        return file;
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    private class d implements Runnable {
        private d() {
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x00a2 A[Catch: all -> 0x00ec, TRY_LEAVE, TryCatch #9 {all -> 0x013b, blocks: (B:46:0x00fb, B:3:0x0002, B:28:0x008c, B:42:0x00de, B:14:0x0047, B:21:0x0064, B:22:0x0071, B:30:0x0092, B:32:0x00a2, B:38:0x00c9, B:40:0x00d4, B:41:0x00dd), top: B:67:0x0002 }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            ArrayList arrayList;
            Throwable th;
            List<j> a;
            try {
                MobPersistence.this.e.lock();
                ArrayList arrayList2 = null;
                try {
                    if (!MobPersistence.this.c.isEmpty()) {
                        arrayList = new ArrayList(MobPersistence.this.c.values());
                        try {
                            MobPersistence.this.c.clear();
                            if (!arrayList.isEmpty()) {
                                MobPersistence.this.a.b().lock();
                            }
                            arrayList2 = arrayList;
                        } catch (Throwable th2) {
                            th = th2;
                            MobPersistence.b(th, MobPersistence.this.a.j);
                            MobPersistence.this.e.unlock();
                            arrayList2 = arrayList;
                            if (arrayList2 != null) {
                                a = MobPersistence.this.a.a(arrayList2);
                                if (!a.isEmpty()) {
                                }
                                MobPersistence.this.a.b().unlock();
                            }
                            MobPersistence.this.b.schedule(this, 3000L, TimeUnit.MILLISECONDS);
                        }
                    }
                } catch (Throwable th3) {
                    arrayList = null;
                    th = th3;
                }
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    a = MobPersistence.this.a.a(arrayList2);
                    if (!a.isEmpty()) {
                        MobPersistence.this.e.lock();
                        try {
                            for (j jVar : a) {
                                MobPersistence.this.c.put(jVar.a, jVar);
                            }
                            MobPersistence.this.e.unlock();
                        } finally {
                            MobPersistence.this.e.unlock();
                        }
                    }
                    MobPersistence.this.a.b().unlock();
                }
                MobPersistence.this.b.schedule(this, 3000L, TimeUnit.MILLISECONDS);
            } catch (Throwable th4) {
                MobPersistence.b(th4, MobPersistence.this.a.j);
            }
        }
    }

    public void a(j jVar) {
        if (jVar == null) {
            throw new IllegalArgumentException("dataEntry is null");
        }
        String a2 = jVar.a();
        long d2 = jVar.d();
        if (TextUtils.isEmpty(a2) || d2 < 0) {
            throw new IllegalArgumentException("Key: " + a2 + ", expAt: " + d2);
        }
        jVar.a(Data.rawMD5(a2));
        this.e.lock();
        try {
            this.c.put(a2, jVar);
        } finally {
            try {
            } finally {
            }
        }
    }

    public boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Key: " + str);
        }
        byte[] rawMD5 = Data.rawMD5(str);
        boolean[] zArr = {false};
        String[] strArr = {"f"};
        this.e.lock();
        try {
            if (!this.c.isEmpty() && this.c.containsKey(str)) {
                this.c.remove(str);
                zArr[0] = true;
                strArr[0] = "m";
            }
        } finally {
            try {
                zArr[0] = this.a.a(new g(rawMD5), true);
                d("rmv: " + str + ", from: " + strArr[0] + ", succ is " + zArr[0], this.a.j);
                return zArr[0];
            } finally {
            }
        }
        zArr[0] = this.a.a(new g(rawMD5), true);
        d("rmv: " + str + ", from: " + strArr[0] + ", succ is " + zArr[0], this.a.j);
        return zArr[0];
    }

    public boolean a() {
        d("cln", this.a.j);
        this.e.lock();
        try {
            if (!this.c.isEmpty()) {
                this.c.clear();
            }
        } finally {
            try {
                return this.a.d();
            } finally {
            }
        }
        return this.a.d();
    }

    public <T> T a(e<T> eVar) throws NoValidDataException {
        if (eVar == null) {
            throw new IllegalArgumentException("deserializer is null");
        }
        String a2 = eVar.a();
        if (TextUtils.isEmpty(a2)) {
            throw new IllegalArgumentException("Key: " + a2);
        }
        this.f.lock();
        try {
            try {
                if (!this.c.isEmpty() && this.c.containsKey(a2)) {
                    j jVar = this.c.get(a2);
                    if (!jVar.e()) {
                        return (T) jVar.b();
                    }
                    this.c.remove(a2);
                    d("Get done, exp-m: " + a2, this.a.j);
                    throw new NoValidDataException();
                }
            } finally {
                this.f.unlock();
            }
        } catch (NoValidDataException e2) {
            throw e2;
        } catch (Throwable th) {
            b(th, this.a.j);
        }
        return (T) this.a.a(new g(Data.rawMD5(a2)), eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0174 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c4 A[Catch: all -> 0x00d1, TRY_LEAVE, TryCatch #0 {all -> 0x00d1, blocks: (B:32:0x00ab, B:34:0x00b0, B:36:0x00b3, B:37:0x00c1, B:39:0x00c4), top: B:96:0x00ab }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e5 A[Catch: all -> 0x0114, TryCatch #2 {all -> 0x0114, blocks: (B:45:0x00d6, B:47:0x00db, B:49:0x00e1, B:51:0x00e5, B:56:0x00fa, B:57:0x00fe, B:59:0x0104, B:52:0x00eb, B:54:0x00ef, B:55:0x00f5), top: B:100:0x00d6 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00eb A[Catch: all -> 0x0114, TryCatch #2 {all -> 0x0114, blocks: (B:45:0x00d6, B:47:0x00db, B:49:0x00e1, B:51:0x00e5, B:56:0x00fa, B:57:0x00fe, B:59:0x0104, B:52:0x00eb, B:54:0x00ef, B:55:0x00f5), top: B:100:0x00d6 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0104 A[Catch: all -> 0x0114, LOOP:3: B:57:0x00fe->B:59:0x0104, LOOP_END, TRY_LEAVE, TryCatch #2 {all -> 0x0114, blocks: (B:45:0x00d6, B:47:0x00db, B:49:0x00e1, B:51:0x00e5, B:56:0x00fa, B:57:0x00fe, B:59:0x0104, B:52:0x00eb, B:54:0x00ef, B:55:0x00f5), top: B:100:0x00d6 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0128 A[Catch: all -> 0x016f, TryCatch #5 {all -> 0x016f, blocks: (B:65:0x0119, B:67:0x011e, B:69:0x0124, B:71:0x0128, B:79:0x0147, B:80:0x014f, B:82:0x0155, B:72:0x012e, B:74:0x0132, B:75:0x0138, B:77:0x013c, B:78:0x0142), top: B:106:0x0119 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x012e A[Catch: all -> 0x016f, TryCatch #5 {all -> 0x016f, blocks: (B:65:0x0119, B:67:0x011e, B:69:0x0124, B:71:0x0128, B:79:0x0147, B:80:0x014f, B:82:0x0155, B:72:0x012e, B:74:0x0132, B:75:0x0138, B:77:0x013c, B:78:0x0142), top: B:106:0x0119 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0155 A[Catch: all -> 0x016f, LOOP:4: B:80:0x014f->B:82:0x0155, LOOP_END, TRY_LEAVE, TryCatch #5 {all -> 0x016f, blocks: (B:65:0x0119, B:67:0x011e, B:69:0x0124, B:71:0x0128, B:79:0x0147, B:80:0x014f, B:82:0x0155, B:72:0x012e, B:74:0x0132, B:75:0x0138, B:77:0x013c, B:78:0x0142), top: B:106:0x0119 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0173  */
    /* JADX WARN: Type inference failed for: r10v13, types: [android.os.Parcelable[]] */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.util.LinkedList] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.TreeMap] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HashMap<String, Object> b() {
        List<byte[]> e2;
        a a2;
        ArrayList a3;
        Map map;
        HashMap hashMap;
        List<b> list;
        ArrayList arrayList;
        b[] bVarArr;
        int i2;
        ?? r10;
        HashMap hashMap2 = new HashMap();
        this.f.lock();
        try {
            if (!this.c.isEmpty()) {
                for (Map.Entry<String, j> entry : this.c.entrySet()) {
                    j value = entry.getValue();
                    if (!value.e()) {
                        hashMap2.put(value.a(), value.b());
                    }
                }
            }
        } finally {
            try {
                HashMap<String, Object> hashMap3 = new HashMap<>();
                HashMap hashMap4 = new HashMap();
                e2 = this.a.e();
                if (e2.size() > 0) {
                }
                hashMap3.putAll(hashMap4);
                hashMap3.putAll(hashMap2);
                d("GetA done: " + hashMap3.size(), this.a.j);
                return hashMap3;
            } finally {
            }
        }
        HashMap<String, Object> hashMap32 = new HashMap<>();
        HashMap hashMap42 = new HashMap();
        e2 = this.a.e();
        if (e2.size() > 0) {
            for (byte[] bArr : e2) {
                Object a4 = this.g.a(bArr, (Object) null);
                if (a4 instanceof KVEntry) {
                    KVEntry kVEntry = (KVEntry) a4;
                    a2 = new a(kVEntry.getKey(), kVEntry.getValue());
                } else {
                    a2 = a.a((HashMap) a4);
                }
                Object a5 = a2.a();
                if (a5 != null) {
                    try {
                        a3 = ((b) a5).a((b) null);
                    } catch (Throwable unused) {
                    }
                    if (a5 != null && a3 == null) {
                        try {
                            bVarArr = (b[]) a5;
                            if (bVarArr != null && bVarArr.length > 0) {
                                r10 = (Parcelable[]) Array.newInstance(bVarArr[0].a(), bVarArr.length);
                                for (i2 = 0; i2 < r10.length; i2++) {
                                    r10[i2] = bVarArr[i2].a((b) null);
                                }
                                a3 = r10;
                            }
                        } catch (Throwable unused2) {
                        }
                    }
                    if (a5 != null && a3 == null) {
                        try {
                            list = (List) a5;
                            if (list != null && !list.isEmpty()) {
                                if (!(list instanceof ArrayList)) {
                                    arrayList = new ArrayList();
                                } else if (list instanceof LinkedList) {
                                    arrayList = new LinkedList();
                                } else {
                                    arrayList = new ArrayList();
                                }
                                for (b bVar : list) {
                                    arrayList.add(bVar.a((b) null));
                                }
                                a3 = arrayList;
                            }
                        } catch (Throwable unused3) {
                        }
                    }
                    if (a5 != null && a3 == null) {
                        try {
                            map = (Map) a5;
                            if (map != null && !map.isEmpty()) {
                                if (!(map instanceof HashMap)) {
                                    hashMap = new HashMap();
                                } else if (map instanceof Hashtable) {
                                    hashMap = new Hashtable();
                                } else if (map instanceof TreeMap) {
                                    hashMap = new TreeMap();
                                } else {
                                    hashMap = new HashMap();
                                }
                                for (Map.Entry entry2 : map.entrySet()) {
                                    hashMap.put(entry2.getKey(), ((b) entry2.getValue()).a((b) null));
                                }
                                a3 = hashMap;
                            }
                        } catch (Throwable unused4) {
                        }
                    }
                    if (a3 == null) {
                        a5 = a3;
                    }
                    hashMap42.put(a2.a, a5);
                }
                a3 = null;
                if (a5 != null) {
                    bVarArr = (b[]) a5;
                    if (bVarArr != null) {
                        r10 = (Parcelable[]) Array.newInstance(bVarArr[0].a(), bVarArr.length);
                        while (i2 < r10.length) {
                        }
                        a3 = r10;
                    }
                }
                if (a5 != null) {
                    list = (List) a5;
                    if (list != null) {
                        if (!(list instanceof ArrayList)) {
                        }
                        while (r8.hasNext()) {
                        }
                        a3 = arrayList;
                    }
                }
                if (a5 != null) {
                    map = (Map) a5;
                    if (map != null) {
                        if (!(map instanceof HashMap)) {
                        }
                        while (r8.hasNext()) {
                        }
                        a3 = hashMap;
                    }
                }
                if (a3 == null) {
                }
                hashMap42.put(a2.a, a5);
            }
        }
        hashMap32.putAll(hashMap42);
        hashMap32.putAll(hashMap2);
        d("GetA done: " + hashMap32.size(), this.a.j);
        return hashMap32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class i {
        private final ReentrantReadWriteLock a;
        private final ReentrantReadWriteLock.WriteLock b;
        private final ReentrantReadWriteLock.ReadLock c;
        private File d;
        private volatile RandomAccessFile e;
        private volatile long f;
        private volatile LinkedList<a> g;
        private volatile HashMap<g, a> h;
        private final Context i;
        private final String j;
        private final File k;
        private final f l;
        private final h m;

        public i(Context context, String str, f fVar) {
            ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
            this.a = reentrantReadWriteLock;
            this.b = reentrantReadWriteLock.writeLock();
            this.c = reentrantReadWriteLock.readLock();
            this.i = context;
            this.j = str;
            this.k = p.a(p.h + str);
            this.l = fVar;
            this.m = new h(60);
            f();
        }

        public String a() {
            return this.j;
        }

        public ReentrantReadWriteLock.WriteLock b() {
            return this.b;
        }

        private void f() {
            this.b.lock();
            try {
                p.a(this.k.getAbsolutePath(), true, 1500L, 50L, new o() { // from class: com.mob.tools.utils.MobPersistence.i.1
                    @Override // com.mob.commons.o
                    public boolean a(FileLocker fileLocker) {
                        try {
                            if (i.this.i != null) {
                                File a2 = MobPersistence.a(i.this.i);
                                i.this.d = new File(a2, i.this.j);
                                if (!i.this.d.getParentFile().exists()) {
                                    i.this.d.getParentFile().mkdirs();
                                }
                                if (i.this.d.exists() && i.this.d.length() < 43008) {
                                    MobPersistence.c("Del dirty, size: " + i.this.d.length() + ", min: 43008", i.this.j);
                                    i.this.d.delete();
                                }
                                if (!i.this.d.exists()) {
                                    i.this.d.createNewFile();
                                    i.this.e = new RandomAccessFile(i.this.d, l.a("002?ekgh"));
                                    i.this.b(1024);
                                    return false;
                                }
                                i.this.e = new RandomAccessFile(i.this.d, l.a("002'ekgh"));
                                i.this.i();
                                MobPersistence.d("ava sz " + i.this.g.size() + " useds " + i.this.h.size(), i.this.j);
                                return false;
                            }
                            return false;
                        } catch (Throwable th) {
                            MobPersistence.b(th, i.this.j);
                            return false;
                        }
                    }
                });
            } finally {
                this.b.unlock();
            }
        }

        public void a(a aVar) {
            try {
                c(aVar.a);
                this.e.seek(aVar.a());
                aVar.a(this.e.readByte());
                aVar.a(a(aVar.g));
                aVar.a(b(aVar.g));
                aVar.b(c(aVar.g));
                aVar.c(d(aVar.g));
            } catch (Throwable th) {
                MobPersistence.b(th, this.j);
            }
        }

        private byte[] a(long j) throws Throwable {
            byte[] bArr = new byte[16];
            this.e.seek(j + 1);
            this.e.read(bArr, 0, 16);
            return bArr;
        }

        private long b(long j) throws Throwable {
            try {
                this.e.seek(j + 17);
                return this.e.readLong();
            } catch (Throwable th) {
                MobPersistence.b(th, a());
                return -1L;
            }
        }

        private long c(long j) throws Throwable {
            try {
                this.e.seek(j + 25);
                return this.e.readLong();
            } catch (Throwable th) {
                MobPersistence.b(th, a());
                return -1L;
            }
        }

        private long d(long j) throws Throwable {
            try {
                this.e.seek(j + 33);
                return this.e.readLong();
            } catch (Throwable th) {
                MobPersistence.b(th, a());
                return 0L;
            }
        }

        private void g() throws Throwable {
            long c;
            MobPersistence.d(" [trim] try ", this.j);
            long size = ((this.h.size() + this.g.size()) * 41) + ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS;
            long length = this.e.length();
            double d = 0.0d;
            for (a aVar : this.h.values()) {
                d += aVar.c();
            }
            long j = length - size;
            if (d / j <= 0.5d) {
                Iterator<a> it = h().iterator();
                long j2 = size;
                while (it.hasNext()) {
                    a next = it.next();
                    if (next.e()) {
                        e(next);
                    } else {
                        if (next.b() == j2) {
                            c = next.c();
                        } else if (next.b() > j2) {
                            a(next, j2);
                            c = next.c();
                        }
                        j2 += c;
                    }
                }
                this.e.setLength(j2);
                MobPersistence.d(" [trim] real over  before dataBlockSize " + j + " cur " + (j2 - size), this.j);
            }
        }

        private ArrayList<a> h() {
            ArrayList<a> arrayList = new ArrayList<>(this.h.values());
            Collections.sort(arrayList);
            return arrayList;
        }

        private void a(a aVar, long j) throws Throwable {
            byte[] bArr = new byte[(int) aVar.e];
            this.e.seek(aVar.d);
            this.e.readFully(bArr);
            this.e.seek(j);
            this.e.write(bArr);
            this.e.seek(aVar.g + 17);
            this.e.writeLong(j);
            aVar.a(j);
            this.h.put(new g(aVar.c), aVar);
        }

        public int c() {
            try {
                this.e.seek(8L);
                return this.e.readInt();
            } catch (Throwable th) {
                MobPersistence.b(th, this.j);
                return 0;
            }
        }

        public void a(int i) {
            if (i <= 0) {
                throw new IllegalArgumentException("indexNum : " + i);
            }
            try {
                this.e.seek(8L);
                this.e.writeInt(i);
            } catch (Throwable th) {
                try {
                    MobPersistence.b(th, this.j);
                } catch (Throwable th2) {
                    MobPersistence.b(th2, this.j);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(int i) throws Throwable {
            this.g = new LinkedList<>();
            this.h = new HashMap<>();
            a(0, i);
            a(i);
            this.f = System.currentTimeMillis();
            this.e.seek(0L);
            this.e.writeLong(this.f);
            MobPersistence.d("new a " + this.g.size() + " u " + this.h.size(), this.j);
        }

        private void a(int i, int i2) {
            while (i < i2) {
                a aVar = new a(i);
                this.g.add(aVar);
                a(aVar.g, (byte) 1);
                i++;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean i() throws Throwable {
            boolean[] zArr = {false};
            long l = l();
            if (l != this.f) {
                this.b.lock();
                try {
                    this.m.a();
                    this.f = l;
                    this.g = new LinkedList<>();
                    this.h = new HashMap<>();
                    int c = c();
                    for (int i = 0; i < c; i++) {
                        a aVar = new a(i);
                        if (b(aVar) == 1) {
                            this.g.add(aVar);
                        } else {
                            a(aVar);
                            this.h.put(new g(aVar.c), aVar);
                        }
                    }
                    MobPersistence.d("update lstt " + this.f + " a " + this.g.size() + " u " + this.h.size(), this.j);
                    zArr[0] = true;
                } finally {
                    this.b.unlock();
                }
            }
            return zArr[0];
        }

        public byte b(a aVar) throws Throwable {
            try {
                this.e.seek(aVar.g);
                return this.e.readByte();
            } catch (Throwable th) {
                MobPersistence.b(th, this.j);
                return (byte) 0;
            }
        }

        public void a(long j, byte b) {
            try {
                this.e.seek(j);
                this.e.writeByte(b);
            } catch (Throwable unused) {
            }
        }

        private void c(int i) {
            if (i < 0) {
                throw new IllegalArgumentException("index : " + i);
            }
            int c = c();
            if (i >= c) {
                throw new IndexOutOfBoundsException(b(i, c));
            }
        }

        private String b(int i, int i2) {
            return "Index: " + i + ", Size: " + i2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(a aVar, j jVar) throws Throwable {
            FileOutputStream fileOutputStream;
            byte[] a2 = this.l.a(new a(jVar.a(), jVar.c()).b());
            long length = this.e.length();
            BufferedOutputStream bufferedOutputStream = null;
            try {
                fileOutputStream = new FileOutputStream(this.e.getFD());
                try {
                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(fileOutputStream);
                    try {
                        this.e.seek(length);
                        bufferedOutputStream2.write(a2);
                        bufferedOutputStream2.flush();
                        v.a(bufferedOutputStream2, fileOutputStream);
                        aVar.a((byte) 0, jVar.d, a2.length, jVar.c);
                        aVar.d = length;
                        c(aVar);
                    } catch (Throwable th) {
                        th = th;
                        bufferedOutputStream = bufferedOutputStream2;
                        v.a(bufferedOutputStream, fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public a a(g gVar) throws Throwable {
            a aVar = this.h.get(gVar);
            if (aVar == null) {
                if (this.g.isEmpty()) {
                    j();
                }
                a removeFirst = this.g.removeFirst();
                removeFirst.a((byte) 0);
                this.h.put(gVar, removeFirst);
                return removeFirst;
            }
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public List<j> a(final List<j> list) {
            this.b.lock();
            final ArrayList arrayList = new ArrayList();
            try {
                p.a(this.k.getAbsolutePath(), true, 2000L, 50L, new o() { // from class: com.mob.tools.utils.MobPersistence.i.2
                    /* JADX WARN: Removed duplicated region for block: B:34:0x014d  */
                    @Override // com.mob.commons.o
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public boolean a(FileLocker fileLocker) {
                        long j;
                        BufferedOutputStream bufferedOutputStream;
                        FileOutputStream fileOutputStream;
                        boolean z;
                        try {
                            long currentTimeMillis = System.currentTimeMillis();
                            i.this.i();
                            if (list.size() > 1) {
                                LinkedList linkedList = new LinkedList();
                                int size = list.size();
                                byte[][] bArr = new byte[size];
                                int size2 = list.size();
                                int i = 0;
                                while (true) {
                                    bufferedOutputStream = null;
                                    if (i >= size2) {
                                        break;
                                    }
                                    j jVar = (j) list.get(i);
                                    g gVar = new g(jVar.d);
                                    byte[] a2 = i.this.l.a(new a(jVar.a(), jVar.c()).b());
                                    a a3 = i.this.a(gVar);
                                    a3.a((byte) 0, jVar.d, a2.length, jVar.c);
                                    i.this.m.a(new g(jVar.f()), new c(jVar.c, jVar.b));
                                    linkedList.add(a3);
                                    bArr[i] = a2;
                                    i++;
                                    currentTimeMillis = currentTimeMillis;
                                }
                                j = currentTimeMillis;
                                long length = i.this.e.length();
                                try {
                                    fileOutputStream = new FileOutputStream(i.this.e.getFD());
                                    try {
                                        BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(fileOutputStream);
                                        try {
                                            i.this.e.seek(i.this.e.length());
                                            for (int i2 = 0; i2 < size; i2++) {
                                                byte[] bArr2 = bArr[i2];
                                                bufferedOutputStream2.write(bArr2, 0, bArr2.length);
                                            }
                                            bufferedOutputStream2.flush();
                                            v.a(bufferedOutputStream2, fileOutputStream);
                                            z = true;
                                        } catch (Throwable th) {
                                            th = th;
                                            bufferedOutputStream = bufferedOutputStream2;
                                            MobPersistence.b(th, i.this.j);
                                            MobPersistence.c("sta err sz " + list.size(), i.this.j);
                                            Iterator it = linkedList.iterator();
                                            while (it.hasNext()) {
                                                a aVar = (a) it.next();
                                                if (aVar.b == 0) {
                                                    i.this.d(aVar);
                                                }
                                            }
                                            arrayList.addAll(list);
                                            v.a(bufferedOutputStream, fileOutputStream);
                                            z = false;
                                            if (z) {
                                            }
                                            linkedList.clear();
                                            i.this.k();
                                            MobPersistence.d(" all cost " + (System.currentTimeMillis() - j) + " size " + list.size(), i.this.j);
                                            return false;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    fileOutputStream = null;
                                }
                                if (z) {
                                    for (int i3 = 0; i3 < size2; i3++) {
                                        a aVar2 = (a) linkedList.get(i3);
                                        aVar2.d = length;
                                        if (!i.this.c(aVar2)) {
                                            i.this.d(aVar2);
                                            arrayList.add(list.get(i3));
                                        } else {
                                            length += bArr[i3].length;
                                        }
                                    }
                                }
                                linkedList.clear();
                            } else {
                                j = currentTimeMillis;
                                j jVar2 = (j) list.get(0);
                                i.this.a(i.this.a(new g(jVar2.d)), jVar2);
                            }
                            i.this.k();
                            MobPersistence.d(" all cost " + (System.currentTimeMillis() - j) + " size " + list.size(), i.this.j);
                            return false;
                        } catch (Throwable th4) {
                            MobPersistence.b(th4, i.this.j);
                            return false;
                        }
                    }
                });
                return arrayList;
            } finally {
                this.b.unlock();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean c(a aVar) {
            try {
                byte[] bArr = new byte[41];
                bArr[0] = 0;
                System.arraycopy(aVar.c, 0, bArr, 1, 16);
                a(aVar.d, bArr, 17);
                a(aVar.e, bArr, 25);
                a(aVar.f, bArr, 33);
                this.e.seek(aVar.g);
                this.e.write(bArr);
                return true;
            } catch (Throwable th) {
                MobPersistence.b(th, this.j);
                return false;
            }
        }

        private void a(long j, byte[] bArr, int i) {
            for (int i2 = i + 7; i2 >= i; i2--) {
                bArr[i2] = (byte) (255 & j);
                j >>= 8;
            }
        }

        public boolean d() {
            this.b.lock();
            final boolean[] zArr = new boolean[1];
            try {
                p.a(this.k.getAbsolutePath(), true, 1500L, 50L, new o() { // from class: com.mob.tools.utils.MobPersistence.i.3
                    @Override // com.mob.commons.o
                    public boolean a(FileLocker fileLocker) {
                        try {
                            for (a aVar : i.this.h.values()) {
                                i.this.e.seek(aVar.a());
                                i.this.e.writeByte(1);
                                aVar.f();
                            }
                            i.this.g.addAll(i.this.h.values());
                            i.this.h.clear();
                            i.this.e.setLength((i.this.g.size() * 41) + ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS);
                            zArr[0] = true;
                            i.this.k();
                            MobPersistence.d("Clear done, new size: ", i.this.j);
                        } catch (Throwable th) {
                            MobPersistence.b(th, i.this.j);
                        }
                        return false;
                    }
                });
                this.b.unlock();
                return zArr[0];
            } catch (Throwable th) {
                this.b.unlock();
                throw th;
            }
        }

        private void j() throws Throwable {
            int c = c();
            int i = c + 1024;
            MobPersistence.d("[exp] old " + c + " new " + i, this.j);
            long j = (((long) i) * 41) + ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS;
            if (((this.h.size() + this.g.size()) * 41) + ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS < j) {
                Iterator<a> it = h().iterator();
                while (it.hasNext()) {
                    a next = it.next();
                    if (next.b() >= j) {
                        break;
                    }
                    long b = next.b() + next.c();
                    if (next.e()) {
                        e(next);
                    } else {
                        a(next, this.e.length());
                    }
                    if (b >= j) {
                        break;
                    }
                }
            }
            this.e.seek(j);
            for (int i2 = c - 1; i2 < i; i2++) {
                a aVar = new a(i2);
                this.g.add(aVar);
                a(aVar.g, (byte) 1);
            }
            MobPersistence.d("[exp] ovr", this.j);
            a(i);
        }

        public <T> T a(final g gVar, e<T> eVar) throws Throwable {
            a a2;
            final byte[][] bArr = new byte[1];
            final long[] jArr = new long[1];
            final int[] iArr = new int[1];
            final Object[] objArr = new Object[1];
            this.b.lock();
            try {
                p.a(this.k.getAbsolutePath(), true, 1500L, 50L, new o() { // from class: com.mob.tools.utils.MobPersistence.i.4
                    @Override // com.mob.commons.o
                    public boolean a(FileLocker fileLocker) {
                        c a3;
                        try {
                            if (!i.this.i() && (a3 = i.this.m.a(gVar)) != null && a3.b != null) {
                                if (a3.a()) {
                                    i.this.a(gVar, false);
                                    iArr[0] = 2;
                                } else {
                                    iArr[0] = 4;
                                    objArr[0] = a3.b;
                                }
                            }
                            a aVar = (a) i.this.h.get(gVar);
                            if (aVar != null) {
                                if (aVar.e()) {
                                    i.this.d(aVar);
                                    iArr[0] = 2;
                                } else {
                                    jArr[0] = aVar.f;
                                    bArr[0] = i.this.f(aVar);
                                    iArr[0] = 3;
                                }
                            } else {
                                iArr[0] = 1;
                            }
                        } catch (Throwable th) {
                            MobPersistence.b(th, i.this.j);
                        }
                        return false;
                    }
                });
                this.b.unlock();
                if (iArr[0] == 4) {
                    return (T) objArr[0];
                }
                if (iArr[0] != 3) {
                    throw new NoValidDataException();
                }
                Object a3 = this.l.a(bArr[0], (Object) null);
                if (a3 instanceof KVEntry) {
                    KVEntry kVEntry = (KVEntry) a3;
                    a2 = new a(kVEntry.getKey(), kVEntry.getValue());
                } else {
                    a2 = a.a((HashMap) a3);
                }
                if (a2 != null) {
                    T a4 = eVar.a(a2.a());
                    this.m.a(gVar, new c(Long.valueOf(jArr[0]).longValue(), a4));
                    return a4;
                }
                throw new NoValidDataException();
            } catch (Throwable th) {
                this.b.unlock();
                throw th;
            }
        }

        public List<byte[]> e() {
            this.b.lock();
            final ArrayList arrayList = new ArrayList();
            try {
                p.a(this.k.getAbsolutePath(), true, 1500L, 50L, new o() { // from class: com.mob.tools.utils.MobPersistence.i.5
                    @Override // com.mob.commons.o
                    public boolean a(FileLocker fileLocker) {
                        try {
                            i.this.i();
                            if (i.this.h != null) {
                                for (a aVar : i.this.h.values()) {
                                    arrayList.add(i.this.f(aVar));
                                }
                                return false;
                            }
                            return false;
                        } catch (Throwable th) {
                            MobPersistence.b(th, i.this.a());
                            return false;
                        }
                    }
                });
                return arrayList;
            } finally {
                this.b.unlock();
            }
        }

        public boolean a(final g gVar, boolean z) {
            this.b.lock();
            final boolean[] zArr = new boolean[1];
            try {
                if (z) {
                    p.a(this.k.getAbsolutePath(), true, 1500L, 50L, new o() { // from class: com.mob.tools.utils.MobPersistence.i.6
                        @Override // com.mob.commons.o
                        public boolean a(FileLocker fileLocker) {
                            zArr[0] = i.this.b(gVar);
                            return false;
                        }
                    });
                } else {
                    zArr[0] = b(gVar);
                }
                this.b.unlock();
                return zArr[0];
            } catch (Throwable th) {
                this.b.unlock();
                throw th;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean b(g gVar) {
            try {
                i();
                a aVar = this.h.get(gVar);
                if (aVar != null) {
                    d(aVar);
                }
                this.m.b(gVar);
                return true;
            } catch (Throwable th) {
                MobPersistence.b(th, a());
                return false;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(a aVar) throws Throwable {
            this.b.lock();
            try {
                e(aVar);
                k();
            } finally {
                this.b.unlock();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k() throws Throwable {
            if (new Random().nextInt(10) < 1) {
                g();
            }
            this.f = System.currentTimeMillis();
            this.e.seek(0L);
            this.e.writeLong(this.f);
        }

        private long l() throws Throwable {
            this.e.seek(0L);
            return this.e.readLong();
        }

        private void e(a aVar) throws Throwable {
            this.h.remove(new g(aVar.c));
            this.e.seek(aVar.a());
            this.e.writeByte(1);
            this.g.add(aVar);
            aVar.f();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public byte[] f(a aVar) throws Throwable {
            this.e.seek(aVar.b());
            byte[] bArr = new byte[(int) aVar.e];
            this.e.readFully(bArr);
            return bArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
        public static class a implements Comparable<a> {
            private int a;
            private byte b;
            private byte[] c;
            private long d;
            private long e;
            private long f;
            private long g;

            public a(int i) {
                this.a = i;
                this.g = (i * 41) + ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS;
            }

            public long a() {
                return this.g;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void a(byte b) {
                this.b = b;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void a(byte[] bArr) {
                this.c = bArr;
            }

            public long b() {
                return this.d;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void a(long j) {
                this.d = j;
            }

            public long c() {
                return this.e;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void b(long j) {
                this.e = j;
            }

            public long d() {
                return this.f;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void c(long j) {
                this.f = j;
            }

            public boolean e() {
                return d() != 0 && d() <= System.currentTimeMillis();
            }

            public void a(byte b, byte[] bArr, long j, long j2) {
                this.b = b;
                this.c = bArr;
                this.e = j;
                this.f = j2;
            }

            public void f() {
                this.b = (byte) 1;
                this.c = null;
                this.f = -1L;
                this.d = 0L;
                this.e = 0L;
            }

            @Override // java.lang.Comparable
            /* renamed from: a */
            public int compareTo(a aVar) {
                return Long.compare(b(), aVar.b());
            }
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class j {
        private String a;
        private Object b;
        private long c;
        private byte[] d;

        public j(String str, Object obj, long j) {
            this.a = str;
            this.b = obj;
            this.c = j;
        }

        public String a() {
            return this.a;
        }

        public Object b() {
            return this.b;
        }

        public Object c() {
            return this.b;
        }

        public long d() {
            return this.c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public byte[] f() {
            return this.d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(byte[] bArr) {
            this.d = bArr;
        }

        public boolean e() {
            return d() != 0 && d() <= System.currentTimeMillis();
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class e<T> {
        private String a;

        /* JADX WARN: Multi-variable type inference failed */
        public T a(Object obj) {
            return obj;
        }

        public e(String str) {
            this.a = str;
        }

        public String a() {
            return this.a;
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class NoValidDataException extends Exception {
        public NoValidDataException() {
            this(l.a("019>fheljgeeTeh+ejedjged+eje^jgfgelehYf$ed"));
        }

        public NoValidDataException(String str) {
            super(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static final class a<T> {
        private String a;
        private T b;

        public a(String str, T t) {
            this.a = str;
            this.b = t;
        }

        public T a() {
            return this.b;
        }

        public HashMap<Byte, Object> b() {
            HashMap<Byte, Object> hashMap = new HashMap<>();
            hashMap.put((byte) 0, this.a);
            hashMap.put((byte) 1, this.b);
            return hashMap;
        }

        public static <T> a<T> a(HashMap<Byte, Object> hashMap) {
            if (hashMap != null) {
                return new a<>((String) hashMap.get((byte) 0), hashMap.get((byte) 1));
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static final class KVEntry<T> implements EverythingKeeper, Serializable {
        private static final long serialVersionUID = -1538971823189206429L;
        private String key;
        private T value;

        public KVEntry(String str, T t) {
            this.key = str;
            this.value = t;
        }

        public String getKey() {
            return this.key;
        }

        public void setKey(String str) {
            this.key = str;
        }

        public T getValue() {
            return this.value;
        }

        public void setValue(T t) {
            this.value = t;
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static final class b<T extends Parcelable> {
        private Class<T> a;
        private byte[] b;

        public b(Parcelable parcelable) {
            this.a = (Class<T>) parcelable.getClass();
            this.b = b(parcelable);
        }

        public b(Class<T> cls, byte[] bArr) {
            this.a = cls;
            this.b = bArr;
        }

        public Class a() {
            return this.a;
        }

        public T a(T t) {
            return a(this.b, this.a, t);
        }

        public HashMap<Byte, Object> b() {
            HashMap<Byte, Object> hashMap = new HashMap<>();
            hashMap.put((byte) 0, this.a);
            hashMap.put((byte) 1, this.b);
            return hashMap;
        }

        public static <T extends Parcelable> b<T> a(HashMap<Byte, Object> hashMap) {
            if (hashMap != null) {
                return new b<>((Class) hashMap.get((byte) 0), (byte[]) hashMap.get((byte) 1));
            }
            return null;
        }

        private byte[] b(Parcelable parcelable) {
            if (parcelable != null) {
                Parcel obtain = Parcel.obtain();
                parcelable.writeToParcel(obtain, 0);
                return obtain.marshall();
            }
            return new byte[0];
        }

        private T a(byte[] bArr, Class<T> cls, T t) {
            if (bArr != null && bArr.length != 0) {
                try {
                    Parcel obtain = Parcel.obtain();
                    obtain.unmarshall(bArr, 0, bArr.length);
                    obtain.setDataPosition(0);
                    return (T) ((Parcelable.Creator) cls.getDeclaredField(l.a("0072fehkhjgegdhihk")).get(null)).createFromParcel(obtain);
                } catch (Throwable th) {
                    MobLog.getInstance().d(th);
                }
            }
            return t;
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static final class SerializableParcel<T extends Parcelable> implements EverythingKeeper, Serializable {
        private static final long serialVersionUID = -2769878423373647357L;
        private Class<T> clazz;
        private byte[] data;

        public SerializableParcel(Parcelable parcelable) {
            this.clazz = (Class<T>) parcelable.getClass();
            this.data = parcelable2Byte(parcelable);
        }

        public Class getClazz() {
            return this.clazz;
        }

        private void setClazz(Class cls) {
            this.clazz = cls;
        }

        public byte[] getData() {
            return this.data;
        }

        public T getParcel(T t) {
            return byte2Parcelable(this.data, this.clazz, t);
        }

        private void setData(byte[] bArr) {
            this.data = bArr;
        }

        private byte[] parcelable2Byte(Parcelable parcelable) {
            if (parcelable != null) {
                Parcel obtain = Parcel.obtain();
                parcelable.writeToParcel(obtain, 0);
                return obtain.marshall();
            }
            return new byte[0];
        }

        private T byte2Parcelable(byte[] bArr, Class<T> cls, T t) {
            if (bArr != null && bArr.length != 0) {
                try {
                    Parcel obtain = Parcel.obtain();
                    obtain.unmarshall(bArr, 0, bArr.length);
                    obtain.setDataPosition(0);
                    return (T) ((Parcelable.Creator) cls.getDeclaredField(l.a("007=fehkhjgegdhihk")).get(null)).createFromParcel(obtain);
                } catch (Throwable th) {
                    MobLog.getInstance().d(th);
                }
            }
            return t;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Throwable th, String str) {
        a(th, true, str);
    }

    private static void a(Throwable th, boolean z, String str) {
        if (z) {
            String str2 = "[MPF][" + h + "]";
            if (str != null) {
                str2 = str2 + "[" + str + "]";
            }
            MobLog.getInstance().d(th, str2, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(String str, String str2) {
        a(str, true, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(String str, String str2) {
        a(str, false, str2);
    }

    private static void a(String str, boolean z, String str2) {
        if (z) {
            String str3 = "[MPF][" + h + "]";
            if (str2 != null) {
                str3 = str3 + "[" + str2 + "]";
            }
            MobLog.getInstance().d(str3 + str, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static final class f {
        private byte[] a;
        private final boolean b;

        private f(String str) {
            if (TextUtils.isEmpty(str)) {
                this.b = false;
                return;
            }
            this.b = true;
            try {
                this.a = str.getBytes("utf-8");
            } catch (Throwable unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object a(byte[] bArr, Object obj) {
            try {
                return a(bArr);
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
                return obj;
            }
        }

        private Object a(byte[] bArr) throws Throwable {
            if (bArr == null || bArr.length == 0) {
                return null;
            }
            if (this.b) {
                if (bArr.length % 16 == 0) {
                    try {
                        return b(Data.paddingDecode(this.a, bArr));
                    } catch (Throwable unused) {
                        MobPersistence.d("decode fail ", "ENCIPER");
                        return b(bArr);
                    }
                }
                return b(bArr);
            }
            return b(bArr);
        }

        private static Object b(byte[] bArr) throws Throwable {
            ByteArrayInputStream byteArrayInputStream;
            Throwable th;
            ObjectInputStream objectInputStream;
            try {
                byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    objectInputStream = new ObjectInputStream(byteArrayInputStream);
                    try {
                        Object readObject = objectInputStream.readObject();
                        v.a(objectInputStream, byteArrayInputStream);
                        return readObject;
                    } catch (Throwable th2) {
                        th = th2;
                        v.a(objectInputStream, byteArrayInputStream);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    objectInputStream = null;
                }
            } catch (Throwable th4) {
                byteArrayInputStream = null;
                th = th4;
                objectInputStream = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public byte[] a(Object obj) throws Throwable {
            ByteArrayOutputStream byteArrayOutputStream;
            if (obj == null) {
                return new byte[0];
            }
            ObjectOutputStream objectOutputStream = null;
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(byteArrayOutputStream);
                    try {
                        objectOutputStream2.writeObject(obj);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        if (!this.b) {
                            v.a(objectOutputStream2, byteArrayOutputStream);
                            return byteArray;
                        }
                        byte[] AES128Encode = Data.AES128Encode(this.a, byteArray);
                        v.a(objectOutputStream2, byteArrayOutputStream);
                        return AES128Encode;
                    } catch (Throwable th) {
                        th = th;
                        objectOutputStream = objectOutputStream2;
                        v.a(objectOutputStream, byteArrayOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                byteArrayOutputStream = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static final class h {
        private final int a;
        private volatile LinkedHashMap<g, c> b;

        private h(int i) {
            this.a = i;
            this.b = new LinkedHashMap<g, c>(i, 0.75f, true) { // from class: com.mob.tools.utils.MobPersistence.h.1
                @Override // java.util.LinkedHashMap
                protected boolean removeEldestEntry(Map.Entry<g, c> entry) {
                    return size() > h.this.a;
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public c a(g gVar) {
            return this.b.get(gVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(g gVar, c cVar) {
            this.b.put(gVar, cVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(g gVar) {
            this.b.remove(gVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            this.b.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static final class g {
        private final byte[] a;

        public g(byte[] bArr) {
            this.a = bArr;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return Arrays.equals(this.a, ((g) obj).a);
        }

        public int hashCode() {
            return Arrays.hashCode(this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static final class c {
        private long a;
        private Object b;

        private c(long j, Object obj) {
            this.a = j;
            this.b = obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a() {
            long j = this.a;
            return j != 0 && j <= System.currentTimeMillis();
        }
    }
}