package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.xiaomi.push.af;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class bx {
    private static volatile bx a;

    /* renamed from: a  reason: collision with other field name */
    private Context f192a;

    /* renamed from: a  reason: collision with other field name */
    private bw f193a;

    /* renamed from: a  reason: collision with other field name */
    private final HashMap<String, bv> f195a = new HashMap<>();

    /* renamed from: a  reason: collision with other field name */
    private ThreadPoolExecutor f196a = new ThreadPoolExecutor(1, 1, 15, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* renamed from: a  reason: collision with other field name */
    private final ArrayList<a> f194a = new ArrayList<>();

    private bx(Context context) {
        this.f192a = context;
    }

    public static bx a(Context context) {
        if (a == null) {
            synchronized (bx.class) {
                if (a == null) {
                    a = new bx(context);
                }
            }
        }
        return a;
    }

    private void a() {
        af.a(this.f192a).b(new af.a() { // from class: com.xiaomi.push.bx.1
            @Override // com.xiaomi.push.af.a
            /* renamed from: a */
            public String mo149a() {
                return "100957";
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (bx.this.f194a) {
                    if (bx.this.f194a.size() > 0) {
                        if (bx.this.f194a.size() > 1) {
                            bx bxVar = bx.this;
                            bxVar.a(bxVar.f194a);
                        } else {
                            bx bxVar2 = bx.this;
                            bxVar2.b((a) bxVar2.f194a.get(0));
                        }
                        bx.this.f194a.clear();
                        System.gc();
                    }
                }
            }
        }, com.xiaomi.push.service.ah.a(this.f192a).a(gl.StatDataProcessFrequency.a(), 5));
    }

    public void a(a aVar) {
        bv bvVar;
        if (aVar == null) {
            return;
        }
        if (this.f193a == null) {
            throw new IllegalStateException("should exec init method first!");
        }
        String m160a = aVar.m160a();
        synchronized (this.f195a) {
            bvVar = this.f195a.get(m160a);
            if (bvVar == null) {
                bvVar = this.f193a.a(this.f192a, m160a);
                this.f195a.put(m160a, bvVar);
            }
        }
        if (this.f196a.isShutdown()) {
            return;
        }
        aVar.a(bvVar, this.f192a);
        synchronized (this.f194a) {
            this.f194a.add(aVar);
            a();
        }
    }

    public void b(a aVar) {
        bv bvVar;
        if (aVar == null) {
            return;
        }
        if (this.f193a == null) {
            throw new IllegalStateException("should exec init method first!");
        }
        String m160a = aVar.m160a();
        synchronized (this.f195a) {
            bvVar = this.f195a.get(m160a);
            if (bvVar == null) {
                bvVar = this.f193a.a(this.f192a, m160a);
                this.f195a.put(m160a, bvVar);
            }
        }
        if (this.f196a.isShutdown()) {
            return;
        }
        aVar.a(bvVar, this.f192a);
        a((Runnable) aVar);
    }

    public void a(Runnable runnable) {
        if (this.f196a.isShutdown()) {
            return;
        }
        this.f196a.execute(runnable);
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m158a(String str) {
        return a(str).a();
    }

    public void a(ArrayList<a> arrayList) {
        if (this.f193a == null) {
            throw new IllegalStateException("should exec setDbHelperFactory method first!");
        }
        HashMap hashMap = new HashMap();
        if (this.f196a.isShutdown()) {
            return;
        }
        Iterator<a> it = arrayList.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (next.m161a()) {
                next.a(a(next.m160a()), this.f192a);
            }
            ArrayList arrayList2 = (ArrayList) hashMap.get(next.m160a());
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                hashMap.put(next.m160a(), arrayList2);
            }
            arrayList2.add(next);
        }
        for (String str : hashMap.keySet()) {
            ArrayList arrayList3 = (ArrayList) hashMap.get(str);
            if (arrayList3 != null && arrayList3.size() > 0) {
                c cVar = new c(str, arrayList3);
                cVar.a(((a) arrayList3.get(0)).f197a, this.f192a);
                this.f196a.execute(cVar);
            }
        }
    }

    private bv a(String str) {
        bv bvVar = this.f195a.get(str);
        if (bvVar == null) {
            synchronized (this.f195a) {
                if (bvVar == null) {
                    bvVar = this.f193a.a(this.f192a, str);
                    this.f195a.put(str, bvVar);
                }
            }
        }
        return bvVar;
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class c extends a {
        private ArrayList<a> a;

        public c(String str, ArrayList<a> arrayList) {
            super(str);
            ArrayList<a> arrayList2 = new ArrayList<>();
            this.a = arrayList2;
            arrayList2.addAll(arrayList);
        }

        @Override // com.xiaomi.push.bx.a
        public void a(Context context, SQLiteDatabase sQLiteDatabase) {
            Iterator<a> it = this.a.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next != null) {
                    next.a(context, sQLiteDatabase);
                }
            }
        }

        @Override // com.xiaomi.push.bx.a
        public final void a(Context context) {
            super.a(context);
            Iterator<a> it = this.a.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next != null) {
                    next.a(context);
                }
            }
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static abstract class a implements Runnable {

        /* renamed from: a  reason: collision with other field name */
        private a f198a;

        /* renamed from: a  reason: collision with other field name */
        private String f199a;

        /* renamed from: a  reason: collision with other field name */
        private WeakReference<Context> f200a;
        protected String b;

        /* renamed from: a  reason: collision with other field name */
        protected bv f197a = null;

        /* renamed from: a  reason: collision with other field name */
        private Random f201a = new Random();
        private int a = 0;

        /* renamed from: a  reason: collision with other method in class */
        public Object mo159a() {
            return null;
        }

        public abstract void a(Context context, SQLiteDatabase sQLiteDatabase);

        public void b(Context context) {
        }

        public a(String str) {
            this.f199a = str;
        }

        void a(bv bvVar, Context context) {
            this.f197a = bvVar;
            this.b = bvVar.a();
            this.f200a = new WeakReference<>(context);
        }

        /* renamed from: a  reason: collision with other method in class */
        public boolean m161a() {
            return this.f197a == null || TextUtils.isEmpty(this.b) || this.f200a == null;
        }

        public void a(a aVar) {
            this.f198a = aVar;
        }

        public void a(Context context, Object obj) {
            bx.a(context).a(this);
        }

        /* renamed from: a  reason: collision with other method in class */
        public String m160a() {
            return this.f199a;
        }

        @Override // java.lang.Runnable
        public final void run() {
            final Context context;
            WeakReference<Context> weakReference = this.f200a;
            if (weakReference == null || (context = weakReference.get()) == null || context.getFilesDir() == null || this.f197a == null || TextUtils.isEmpty(this.f199a)) {
                return;
            }
            File file = new File(this.f199a);
            v.a(context, new File(file.getParentFile(), bb.b(file.getAbsolutePath())), new Runnable() { // from class: com.xiaomi.push.bx.a.1
                @Override // java.lang.Runnable
                public void run() {
                    SQLiteDatabase sQLiteDatabase = null;
                    try {
                        try {
                            sQLiteDatabase = a.this.a();
                            if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                                sQLiteDatabase.beginTransaction();
                                a.this.a(context, sQLiteDatabase);
                                sQLiteDatabase.setTransactionSuccessful();
                            }
                            if (sQLiteDatabase != null) {
                                try {
                                    sQLiteDatabase.endTransaction();
                                } catch (Exception e) {
                                    e = e;
                                    com.xiaomi.channel.commonutils.logger.b.a(e);
                                    a.this.a(context);
                                }
                            }
                            if (a.this.f197a != null) {
                                a.this.f197a.close();
                            }
                        } catch (Throwable th) {
                            if (sQLiteDatabase != null) {
                                try {
                                    sQLiteDatabase.endTransaction();
                                } catch (Exception e2) {
                                    com.xiaomi.channel.commonutils.logger.b.a(e2);
                                    a.this.a(context);
                                    throw th;
                                }
                            }
                            if (a.this.f197a != null) {
                                a.this.f197a.close();
                            }
                            a.this.a(context);
                            throw th;
                        }
                    } catch (Exception e3) {
                        com.xiaomi.channel.commonutils.logger.b.a(e3);
                        if (sQLiteDatabase != null) {
                            try {
                                sQLiteDatabase.endTransaction();
                            } catch (Exception e4) {
                                e = e4;
                                com.xiaomi.channel.commonutils.logger.b.a(e);
                                a.this.a(context);
                            }
                        }
                        if (a.this.f197a != null) {
                            a.this.f197a.close();
                        }
                    }
                    a.this.a(context);
                }
            });
        }

        public SQLiteDatabase a() {
            return this.f197a.getWritableDatabase();
        }

        void a(Context context) {
            a aVar = this.f198a;
            if (aVar != null) {
                aVar.a(context, mo159a());
            }
            b(context);
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static abstract class b<T> extends a {
        private int a;

        /* renamed from: a  reason: collision with other field name */
        private String f203a;

        /* renamed from: a  reason: collision with other field name */
        private List<String> f204a;

        /* renamed from: a  reason: collision with other field name */
        private String[] f205a;
        private List<T> b;
        private String c;
        private String d;
        private String e;

        public abstract T a(Context context, Cursor cursor);

        public abstract void a(Context context, List<T> list);

        public b(String str, List<String> list, String str2, String[] strArr, String str3, String str4, String str5, int i) {
            super(str);
            this.b = new ArrayList();
            this.f204a = list;
            this.f203a = str2;
            this.f205a = strArr;
            this.c = str3;
            this.d = str4;
            this.e = str5;
            this.a = i;
        }

        @Override // com.xiaomi.push.bx.a
        public void a(Context context, SQLiteDatabase sQLiteDatabase) {
            String[] strArr;
            this.b.clear();
            List<String> list = this.f204a;
            if (list == null || list.size() <= 0) {
                strArr = null;
            } else {
                String[] strArr2 = new String[this.f204a.size()];
                this.f204a.toArray(strArr2);
                strArr = strArr2;
            }
            int i = this.a;
            Cursor query = sQLiteDatabase.query(this.b, strArr, this.f203a, this.f205a, this.c, this.d, this.e, i > 0 ? String.valueOf(i) : null);
            if (query != null && query.moveToFirst()) {
                do {
                    T a = a(context, query);
                    if (a != null) {
                        this.b.add(a);
                    }
                } while (query.moveToNext());
                query.close();
            }
            a(context, (List) this.b);
        }

        @Override // com.xiaomi.push.bx.a
        public SQLiteDatabase a() {
            return this.f197a.getReadableDatabase();
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class e extends a {
        private ContentValues a;

        public e(String str, ContentValues contentValues) {
            super(str);
            this.a = contentValues;
        }

        @Override // com.xiaomi.push.bx.a
        public void a(Context context, SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.insert(this.b, null, this.a);
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class d extends a {
        private String a;

        /* renamed from: a  reason: collision with other field name */
        protected String[] f206a;

        public d(String str, String str2, String[] strArr) {
            super(str);
            this.a = str2;
            this.f206a = strArr;
        }

        @Override // com.xiaomi.push.bx.a
        public void a(Context context, SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.delete(this.b, this.a, this.f206a);
        }
    }
}