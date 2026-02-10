package cn.jiguang.bv;

import android.content.Context;
import android.text.TextUtils;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;

public class e {
    private static final Comparator<d> a = new Comparator<d>() { // from class: cn.jiguang.bv.e.1
        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(d dVar, d dVar2) {
            if (dVar.equals(dVar2)) {
                return 0;
            }
            if (dVar.b > dVar2.b) {
                return -1;
            }
            if (dVar.b < dVar2.b) {
                return 1;
            }
            if (dVar.e > dVar2.e) {
                return -1;
            }
            if (dVar.e < dVar2.e) {
                return 1;
            }
            if (dVar.d != 0 && dVar2.d != 0) {
                if (dVar.d < dVar2.d) {
                    return -1;
                }
                if (dVar.d > dVar2.d) {
                    return 1;
                }
            }
            if (dVar.c != 0 && dVar2.c != 0) {
                if (dVar.c > dVar2.c + 180000) {
                    return -1;
                }
                if (dVar.c < dVar2.c - 180000) {
                    return 1;
                }
            }
            return 0;
        }
    };

    public static LinkedHashSet<g> a(Context context, LinkedHashSet<g> linkedHashSet, long j) {
        if ((linkedHashSet != null ? linkedHashSet.size() : 0) == 0) {
            return new LinkedHashSet<>();
        }
        LinkedList linkedList = new LinkedList();
        Iterator<g> it = linkedHashSet.iterator();
        boolean z = true;
        while (it.hasNext()) {
            g next = it.next();
            if (next.a()) {
                cn.jiguang.g.a<String> f = cn.jiguang.g.a.f(next.toString());
                cn.jiguang.g.a<String> g = cn.jiguang.g.a.g(next.toString());
                String str = (String) cn.jiguang.g.b.a(context, g);
                if (TextUtils.isEmpty(str)) {
                    str = (String) cn.jiguang.g.b.a(context, f);
                }
                d a2 = d.a(str);
                if (a2 == null) {
                    a2 = new d(next);
                }
                if (z) {
                    a2.e = 1;
                    z = false;
                }
                if (j > 0) {
                    a2.c = j;
                    cn.jiguang.g.b.a(context, g.a((cn.jiguang.g.a<String>) a2.a()));
                }
                linkedList.add(a2);
            }
        }
        return a(context, a(linkedList, a));
    }

    public static LinkedHashSet<g> a(Context context, LinkedList<LinkedList<d>> linkedList) {
        boolean e = cn.jiguang.cn.a.e(context);
        LinkedHashSet<g> linkedHashSet = new LinkedHashSet<>();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<LinkedList<d>> it = linkedList.iterator();
        while (it.hasNext()) {
            Iterator<d> it2 = it.next().iterator();
            while (it2.hasNext()) {
                g gVar = it2.next().a;
                if (gVar.a.contains(":")) {
                    arrayList.add(gVar);
                } else {
                    arrayList2.add(gVar);
                }
            }
        }
        linkedHashSet.clear();
        if (e) {
            linkedHashSet.addAll(arrayList);
            linkedHashSet.addAll(arrayList2);
        } else {
            linkedHashSet.addAll(arrayList2);
            linkedHashSet.addAll(arrayList);
        }
        return linkedHashSet;
    }

    private static <T> LinkedList<LinkedList<T>> a(Collection<T> collection, Comparator<T> comparator) {
        boolean z;
        int size = collection != null ? collection.size() : 0;
        if (size == 0) {
            return new LinkedList<>();
        }
        LinkedList<LinkedList<T>> linkedList = new LinkedList<>();
        if (size == 1) {
            linkedList.add(new LinkedList<>(collection));
            return linkedList;
        }
        SecureRandom secureRandom = new SecureRandom();
        for (T t : collection) {
            for (int i = 0; i < linkedList.size(); i++) {
                LinkedList<T> linkedList2 = linkedList.get(i);
                int compare = comparator.compare(t, linkedList2.getFirst());
                if (compare == 0) {
                    linkedList2.add(secureRandom.nextInt(linkedList2.size() + 1), t);
                } else if (compare < 0) {
                    LinkedList<T> linkedList3 = new LinkedList<>();
                    linkedList3.add(t);
                    linkedList.add(i, linkedList3);
                }
                z = true;
            }
            z = false;
            if (!z) {
                LinkedList<T> linkedList4 = new LinkedList<>();
                linkedList4.add(t);
                linkedList.add(linkedList4);
            }
        }
        return linkedList;
    }

    public static void a(Context context, g gVar, int i, long j) {
        if (gVar != null) {
            cn.jiguang.g.a<String> f = cn.jiguang.g.a.f(gVar.toString());
            cn.jiguang.g.a<String> g = cn.jiguang.g.a.g(gVar.toString());
            String str = (String) cn.jiguang.g.b.a(context, g);
            if (TextUtils.isEmpty(str)) {
                str = (String) cn.jiguang.g.b.a(context, f);
            }
            d a2 = d.a(str);
            if (a2 == null) {
                a2 = new d(gVar);
            }
            a2.d = j;
            a2.b = i;
            cn.jiguang.g.b.a(context, g.a((cn.jiguang.g.a<String>) a2.a()));
        }
    }
}