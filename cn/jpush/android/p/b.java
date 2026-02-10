package cn.jpush.android.p;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.ad.m;
import cn.jpush.android.d.d;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.helper.c;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

public class b {
    private static List<d> a = new LinkedList();
    private static List<d> b = new LinkedList();
    private static int c = 10;
    private Context d;
    private List<Integer> e;
    private AtomicBoolean f;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static final class a {
        private static final b a = new b();
    }

    private b() {
        this.e = new ArrayList();
        this.f = new AtomicBoolean(false);
    }

    public static b a() {
        return a.a;
    }

    private void a(d dVar, boolean z) {
        Context context;
        String str;
        long j;
        if (z) {
            context = this.d;
            str = dVar.d;
            j = 2007;
        } else if (40 == dVar.bs) {
            c.a(dVar.d, 1603L, this.d);
            return;
        } else {
            context = this.d;
            str = dVar.d;
            j = 2002;
        }
        c.a(context, str, j, 4);
    }

    private void a(List<d> list) {
        if (list.size() >= c) {
            b(list);
            while (list.size() >= c) {
                d dVar = list.get(0);
                list.remove(0);
                cn.jpush.android.ad.c.d(this.d, dVar.d);
                a(dVar, true);
            }
            c(list);
        }
    }

    private void a(List<d> list, d dVar, String str) {
        if (a(dVar, list)) {
            Logger.d("InAppCacheMgr", "the notify message cache already, messageId: " + dVar.d);
            return;
        }
        a(list);
        list.add(dVar);
        c(list);
        c(str, list);
    }

    private void a(List<d> list, String str, boolean z) {
        if (z) {
            list.clear();
        }
        b(str, list);
        c(list);
    }

    private static boolean a(int i) {
        return 40 == i;
    }

    private boolean a(d dVar, List<d> list) {
        if (list.size() <= 0) {
            return false;
        }
        if (dVar == null) {
            return true;
        }
        for (d dVar2 : list) {
            if (dVar2.d.equals(dVar.d)) {
                return true;
            }
        }
        return false;
    }

    private static List<d> b(int i) {
        return a(i) ? a : b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0073, code lost:
        cn.jpush.android.helper.Logger.d("InAppCacheMgr", "[loadObjects] reach max cache message count: " + cn.jpush.android.p.b.c + ", drop message count: " + (r2.length() - cn.jpush.android.p.b.c));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void b(String str, List<d> list) {
        FileInputStream fileInputStream;
        Throwable th;
        FileInputStream fileInputStream2 = null;
        try {
            File a2 = cn.jpush.android.ad.c.a(this.d, str);
            if (a2 != null && a2.exists()) {
                fileInputStream = new FileInputStream(a2);
                try {
                    JSONArray jSONArray = new JSONArray(new String(m.a((InputStream) fileInputStream)));
                    this.f.set(false);
                    int length = jSONArray.length() - 1;
                    while (true) {
                        if (length < 0) {
                            break;
                        }
                        d b2 = d.b(jSONArray.get(length).toString());
                        if (b2 != null) {
                            long j = b2.bO;
                            if (j <= System.currentTimeMillis()) {
                                Logger.dd("InAppCacheMgr", "loadObjects message out of date, endTime: " + j);
                                this.f.set(true);
                                a(b2, false);
                            } else {
                                list.add(b2);
                                if (list.size() == c) {
                                    break;
                                }
                            }
                        }
                        length--;
                    }
                    fileInputStream2 = fileInputStream;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        Logger.w("InAppCacheMgr", "load objects error:" + th.getMessage());
                        d(str);
                        Logger.i("InAppCacheMgr", "load object size: " + list.size());
                    } finally {
                        if (this.f.get()) {
                            a(str, list);
                        }
                        m.a((Closeable) fileInputStream);
                    }
                }
            }
            if (this.f.get()) {
                a(str, list);
            }
            m.a((Closeable) fileInputStream2);
        } catch (Throwable th3) {
            fileInputStream = null;
            th = th3;
        }
        Logger.i("InAppCacheMgr", "load object size: " + list.size());
    }

    private void b(List<d> list) {
        if (list == null || list.size() <= 1) {
            return;
        }
        Collections.sort(list, new Comparator<d>() { // from class: cn.jpush.android.p.b.1
            @Override // java.util.Comparator
            /* renamed from: a */
            public int compare(d dVar, d dVar2) {
                return dVar.bN - dVar2.bN > 0 ? 1 : -1;
            }
        });
    }

    private static String c(int i) {
        return a(i) ? "notify_inapp_data" : "inapp_data";
    }

    private void c(String str, List<d> list) {
        Logger.v("InAppCacheMgr", "Action - saveObjects");
        if (list == null || list.size() < 0) {
            Logger.w("InAppCacheMgr", "mObjectList is null or size is 0");
        } else if (list.size() == 0) {
            d(str);
        } else {
            try {
                File a2 = cn.jpush.android.ad.c.a(this.d, str);
                if (a2 == null) {
                    Logger.w("InAppCacheMgr", "file is null");
                    return;
                }
                new JSONArray();
                ArrayList arrayList = new ArrayList();
                int size = list.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    d dVar = list.get(size);
                    if (dVar != null) {
                        if (dVar.bO <= System.currentTimeMillis()) {
                            list.remove(dVar);
                            Logger.dd("InAppCacheMgr", "saveObjects message out of date, endTime: " + dVar.d);
                            a(dVar, false);
                        } else {
                            arrayList.add(0, dVar.c());
                            if (arrayList.size() == c) {
                                Logger.d("InAppCacheMgr", "[saveObjects] reach max cache message count: " + c + ", drop message count: " + (list.size() - c));
                                break;
                            }
                        }
                    }
                    size--;
                }
                cn.jpush.android.ad.c.a(a2.getAbsolutePath(), new JSONArray((Collection) arrayList).toString());
            } catch (Throwable th) {
                Logger.ww("InAppCacheMgr", "save Objects  error:" + th.getMessage());
            }
        }
    }

    private void c(List<d> list) {
        if (list == null || list.size() <= 1) {
            return;
        }
        Collections.sort(list, new Comparator<d>() { // from class: cn.jpush.android.p.b.2
            @Override // java.util.Comparator
            /* renamed from: a */
            public int compare(d dVar, d dVar2) {
                int i = dVar.bt - dVar2.bt;
                return i != 0 ? i > 0 ? -1 : 1 : dVar.bN - dVar2.bN > 0 ? -1 : 1;
            }
        });
    }

    private void d(String str) {
        File a2 = cn.jpush.android.ad.c.a(this.d, str);
        if (a2 == null) {
            Logger.w("InAppCacheMgr", "can't get files dir");
        } else if (a2.exists()) {
            a2.delete();
        }
    }

    public d a(String str) {
        Logger.d("InAppCacheMgr", "deleteMessage msgID=" + str);
        for (d dVar : a) {
            if (dVar.d.equals(str)) {
                return dVar;
            }
        }
        for (d dVar2 : b) {
            if (dVar2.d.equals(str)) {
                return dVar2;
            }
        }
        return null;
    }

    public void a(Context context) {
        this.d = context;
        a(a, "notify_inapp_data", true);
        a(b, "inapp_data", true);
    }

    public void a(d dVar) {
        if (dVar == null) {
            return;
        }
        int i = dVar.bs;
        c = dVar.ax > 0 ? dVar.ax : 10;
        a(b(i), dVar, c(i));
    }

    public void a(String str, List<d> list) {
        c(str, list);
    }

    public synchronized int b() {
        return a.size() + b.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d b(String str) {
        Iterator<d> it;
        d next;
        String str2;
        String str3;
        d dVar = null;
        try {
            it = b.iterator();
        } catch (Throwable th) {
            Logger.d("InAppCacheMgr", "get message throwable=" + th);
        }
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            if (4 == next.bt) {
                if (!this.e.contains(Integer.valueOf(next.bt))) {
                    if (!TextUtils.isEmpty(next.bR)) {
                        if (!TextUtils.isEmpty(str) && str.contains(next.bR)) {
                            str3 = "find full match target=" + str;
                            break;
                        }
                    } else {
                        str3 = " full message target is null, so can show any activity";
                        break;
                    }
                } else {
                    str2 = "Full message had show, current type message show only once in this activity";
                    Logger.d("InAppCacheMgr", str2);
                }
            } else if (3 == next.bt) {
                if (!this.e.contains(Integer.valueOf(next.bt))) {
                    if (!TextUtils.isEmpty(next.bR)) {
                        if (!TextUtils.isEmpty(str) && str.contains(next.bR)) {
                            str3 = "find interstitial match target=" + str;
                            break;
                        }
                    } else {
                        str3 = " interstitial message target is null, so can show any activity";
                        break;
                    }
                } else {
                    str2 = "Interstitial message had show, current type message show only once in this activity";
                    Logger.d("InAppCacheMgr", str2);
                }
            } else if (2 == next.bt) {
                if (TextUtils.isEmpty(next.bR)) {
                    str3 = " banner message target is null, so can show any activity";
                } else if (!TextUtils.isEmpty(str) && str.contains(next.bR)) {
                    str3 = "find banner match target=" + str;
                }
            }
            Logger.d("InAppCacheMgr", "get message throwable=" + th);
            if (dVar != null) {
                long j = dVar.bO;
                if (j <= System.currentTimeMillis()) {
                    Logger.dd("InAppCacheMgr", "getMessage  out of date, endTime: " + j);
                    a(dVar, false);
                    c(dVar.d);
                    return b(str);
                }
            }
            return dVar;
        }
        Logger.d("InAppCacheMgr", str3);
        dVar = next;
        if (dVar == null && a.size() > 0) {
            Logger.d("InAppCacheMgr", "find notify to inapp message match target=" + str);
            dVar = a.get(0);
        }
        if (dVar != null) {
        }
        return dVar;
    }

    public void b(d dVar) {
        try {
            if (this.e == null) {
                this.e = new ArrayList();
            }
            this.e.add(Integer.valueOf(dVar.bt));
        } catch (Throwable unused) {
        }
    }

    public void c() {
        this.e.clear();
    }

    public boolean c(String str) {
        List<d> list;
        String str2;
        Logger.d("InAppCacheMgr", "deleteMessage msgID=" + str);
        Iterator<d> it = a.iterator();
        while (true) {
            if (!it.hasNext()) {
                for (d dVar : b) {
                    if (dVar.d.equals(str)) {
                        b.remove(dVar);
                        Logger.d("InAppCacheMgr", "deleteMessage  mInAppList remove msgID=" + str);
                        list = b;
                        str2 = "inapp_data";
                    }
                }
                return false;
            }
            d next = it.next();
            if (next.d.equals(str)) {
                a.remove(next);
                Logger.d("InAppCacheMgr", "deleteMessage  mNotifyInAppList remove msgID=" + str);
                list = a;
                str2 = "notify_inapp_data";
                break;
            }
        }
        a(str2, list);
        return true;
    }
}