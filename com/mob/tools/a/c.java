package com.mob.tools.a;

import android.content.Context;
import android.os.Build;
import com.mob.commons.ab;
import com.mob.commons.m;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.Arrays;

public class c implements com.mob.tools.a.a {
    public boolean a(Context context) {
        try {
            return a.a();
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.mob.tools.a.a
    public <T> T a(Class cls, Object obj, String str, Class[] clsArr, Object[] objArr) throws Throwable {
        return (T) a.a(cls, obj, str, objArr);
    }

    @Override // com.mob.tools.a.a
    public <T> T a(String str, Object obj, String str2, Class[] clsArr, Object[] objArr) throws Throwable {
        return (T) a.a(str, obj, str2, objArr);
    }

    @Override // com.mob.tools.a.a
    public <T> T a(String str) throws Throwable {
        return (T) a.a(str, new Object[0]);
    }

    @Override // com.mob.tools.a.a
    public <T> T a(String str, String str2, Object obj) throws Throwable {
        return (T) a.a(str, str2, obj);
    }

    @Override // com.mob.tools.a.a
    public <T> T a(String str, Class[] clsArr, Object[] objArr) throws Throwable {
        return (T) a.a(str, objArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b() {
        try {
            b.f fVar = new b.f();
            b.g gVar = new b.g();
            String str = ("" + fVar.c + fVar.d + fVar.e + "00") + "" + gVar.c;
            b.d dVar = new b.d();
            String str2 = str + "" + dVar.b + dVar.a;
            b.C0018b c0018b = new b.C0018b();
            String str3 = str2 + "" + c0018b.a + c0018b.b + c0018b.c + c0018b.d + Arrays.toString(c0018b.e) + c0018b.f + c0018b.g + c0018b.h + c0018b.i + c0018b.j + c0018b.k + c0018b.l + c0018b.m + c0018b.n + c0018b.o + c0018b.p + c0018b.q + c0018b.r + c0018b.s + c0018b.t + c0018b.u + c0018b.v + c0018b.w + c0018b.x + ((int) c0018b.y) + ((int) c0018b.z);
            b.a aVar = new b.a();
            String str4 = str3 + "" + aVar.a;
            b.C0019c c0019c = new b.C0019c();
            String str5 = str4 + "" + c0019c.a + c0019c.b + Arrays.toString(c0019c.c) + c0019c.d + c0019c.e;
            b.h hVar = new b.h();
            String str6 = str5 + "" + hVar.c + hVar.d + b.h.a + b.h.b;
            new b.i();
            b.i.c();
            b.i.d();
            b.e.b(new Object[0]);
            new b.e(new Object[]{str6});
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class a {
        private static long a = 0;
        private static long b = 0;
        private static long c = 0;
        private static long d = 0;
        private static long e = 0;
        private static long f = 0;
        private static long g = 0;
        private static long h = 0;
        private static long i = 0;
        private static long j = 0;
        private static long k = 0;
        private static long l = 0;
        private static boolean m = false;

        private static synchronized void a(int i2) {
            synchronized (a.class) {
                ab.a().a("usf", i2);
            }
        }

        private static synchronized boolean b() {
            synchronized (a.class) {
                int b2 = ab.a().b("usf", -1);
                if (b2 == 1) {
                    d.b("3xu ckFe f");
                    return false;
                } else if (b2 == -1) {
                    a(1);
                    return true;
                } else {
                    return true;
                }
            }
        }

        private static synchronized void c() {
            synchronized (a.class) {
                a(0);
            }
        }

        public static synchronized boolean a() throws Throwable {
            Field[] declaredFields;
            synchronized (a.class) {
                d.b("3xu ck");
                if (Build.VERSION.SDK_INT < 29) {
                    return false;
                }
                if (C0020c.a()) {
                    if (!b() || !d()) {
                        return false;
                    }
                    try {
                        declaredFields = b.C0019c.class.getDeclaredFields();
                        int length = declaredFields.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length) {
                                break;
                            }
                            Field field = declaredFields[i2];
                            if (field.getType() == Long.TYPE) {
                                a = C0020c.a(field);
                                break;
                            }
                            i2++;
                        }
                    } catch (Throwable unused) {
                    }
                    if (a("", a)) {
                        return false;
                    }
                    int length2 = declaredFields.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length2) {
                            break;
                        }
                        Field field2 = declaredFields[i3];
                        if (field2.getType() == b.C0018b.class) {
                            b = C0020c.a(field2);
                            break;
                        }
                        i3++;
                    }
                    if (a("", b)) {
                        return false;
                    }
                    Field[] declaredFields2 = b.f.class.getDeclaredFields();
                    int length3 = declaredFields2.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length3) {
                            break;
                        }
                        Field field3 = declaredFields2[i4];
                        if (field3.getType() == Long.TYPE) {
                            c = C0020c.a(field3);
                            break;
                        }
                        i4++;
                    }
                    if (a("", c)) {
                        return false;
                    }
                    Field[] declaredFields3 = b.g.class.getDeclaredFields();
                    int length4 = declaredFields3.length;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= length4) {
                            break;
                        }
                        Field field4 = declaredFields3[i5];
                        if (field4.getType() == b.C0018b.class) {
                            d = C0020c.a(field4);
                            break;
                        }
                        i5++;
                    }
                    if (a("", d)) {
                        return false;
                    }
                    Field[] declaredFields4 = b.C0018b.class.getDeclaredFields();
                    int length5 = declaredFields4.length;
                    int i6 = 0;
                    int i7 = 1;
                    while (true) {
                        if (i6 >= length5) {
                            break;
                        }
                        Field field5 = declaredFields4[i6];
                        if (field5.getType() == Long.TYPE) {
                            if (i7 == 1) {
                                f = C0020c.a(field5);
                            } else if (i7 == 2) {
                                e = C0020c.a(field5);
                            } else if (i7 == 3) {
                                g = C0020c.a(field5);
                                break;
                            }
                            i7++;
                        }
                        i6++;
                    }
                    if (a("", f)) {
                        return false;
                    }
                    if (a("", e)) {
                        return false;
                    }
                    if (a("", g)) {
                        return false;
                    }
                    Field[] declaredFields5 = b.d.class.getDeclaredFields();
                    int length6 = declaredFields5.length;
                    int i8 = 0;
                    while (true) {
                        if (i8 >= length6) {
                            break;
                        }
                        Field field6 = declaredFields5[i8];
                        if (field6.getType() == Member.class) {
                            h = C0020c.a(field6);
                            break;
                        }
                        i8++;
                    }
                    if (a("", h)) {
                        return false;
                    }
                    Method[] declaredMethods = b.i.class.getDeclaredMethods();
                    int length7 = declaredMethods.length;
                    long j2 = 0;
                    long j3 = 0;
                    int i9 = 0;
                    int i10 = 1;
                    while (true) {
                        if (i9 >= length7) {
                            break;
                        }
                        Method method = declaredMethods[i9];
                        if (method.getReturnType() == Void.TYPE) {
                            if (i10 == 1) {
                                method.setAccessible(true);
                                j3 = C0020c.a(MethodHandles.lookup().unreflect(method), c);
                                i10++;
                            } else if (i10 == 2) {
                                method.setAccessible(true);
                                j2 = C0020c.a(MethodHandles.lookup().unreflect(method), c);
                                break;
                            }
                        }
                        i9++;
                    }
                    long j4 = j2 - j3;
                    i = j4;
                    if (a("", j4)) {
                        return false;
                    }
                    long a2 = (j3 - C0020c.a(b.i.class, e)) - i;
                    j = a2;
                    if (a("", a2)) {
                        return false;
                    }
                    Field[] declaredFields6 = b.h.class.getDeclaredFields();
                    int length8 = declaredFields6.length;
                    MethodHandle methodHandle = null;
                    MethodHandle methodHandle2 = null;
                    int i11 = 0;
                    int i12 = 1;
                    while (true) {
                        if (i11 >= length8) {
                            break;
                        }
                        Field field7 = declaredFields6[i11];
                        if (field7.getType() == Integer.TYPE) {
                            if (i12 == 1) {
                                field7.setAccessible(true);
                                methodHandle2 = MethodHandles.lookup().unreflectGetter(field7);
                                i12++;
                            } else if (i12 == 2) {
                                field7.setAccessible(true);
                                methodHandle = MethodHandles.lookup().unreflectGetter(field7);
                                break;
                            }
                        }
                        i11++;
                    }
                    long a3 = C0020c.a(methodHandle2, c);
                    long a4 = C0020c.a(methodHandle, c) - a3;
                    k = a4;
                    if (a("", a4)) {
                        return false;
                    }
                    long a5 = a3 - C0020c.a(b.h.class, f);
                    l = a5;
                    if (a("", a5)) {
                        return false;
                    }
                    c.b();
                    c();
                }
                m = true;
                return true;
            }
        }

        public static synchronized <T> T a(String str, Object... objArr) throws Throwable {
            T t;
            synchronized (a.class) {
                t = (T) a(Class.forName(str), objArr);
            }
            return t;
        }

        public static synchronized <T> T a(Class<?> cls, Object... objArr) throws Throwable {
            T t;
            synchronized (a.class) {
                boolean b2 = b();
                if (!m || !b2) {
                    throw new Throwable("x1 " + m + "|" + b2);
                }
                Method method = null;
                Method[] declaredMethods = b.e.class.getDeclaredMethods();
                int length = declaredMethods.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    Method method2 = declaredMethods[i2];
                    if (method2.getReturnType() == Object.class) {
                        method = method2;
                        break;
                    }
                    i2++;
                }
                if (method == null) {
                    throw new Throwable("x22");
                }
                Constructor declaredConstructor = b.e.class.getDeclaredConstructor(Object[].class);
                declaredConstructor.setAccessible(true);
                long a2 = C0020c.a(cls, e);
                if (a2 != 0) {
                    int a3 = C0020c.a(a2);
                    for (int i3 = 0; i3 < a3; i3++) {
                        long j2 = i3;
                        long j3 = i;
                        Long.signum(j2);
                        long j4 = (j2 * j3) + a2 + j;
                        C0020c.a(method, a, j4);
                        if (m.a("006%gcbg c]bg'g[ge").equals(method.getName())) {
                            C0020c.a(declaredConstructor, a, j4);
                            C0020c.a(declaredConstructor, b, cls);
                            if (a(declaredConstructor.getParameterTypes(), objArr)) {
                                try {
                                    t = (T) declaredConstructor.newInstance(objArr);
                                    c();
                                } catch (Throwable unused) {
                                    continue;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                c();
                throw new NoSuchMethodException("n1");
            }
            return t;
        }

        public static synchronized <T> T a(String str, Object obj, String str2, Object... objArr) throws Throwable {
            T t;
            synchronized (a.class) {
                t = (T) a(Class.forName(str), obj, str2, objArr);
            }
            return t;
        }

        public static synchronized <T> T a(Class<?> cls, Object obj, String str, Object... objArr) throws Throwable {
            T t;
            synchronized (a.class) {
                boolean b2 = b();
                if (!m || !b2) {
                    throw new Throwable("x2 " + m + "|" + b2);
                }
                Method method = null;
                Method[] declaredMethods = b.e.class.getDeclaredMethods();
                int length = declaredMethods.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    Method method2 = declaredMethods[i2];
                    if (method2.getReturnType() == Object.class) {
                        method = method2;
                        break;
                    }
                    i2++;
                }
                if (method == null) {
                    throw new Throwable("x22");
                }
                method.setAccessible(true);
                long a2 = C0020c.a(cls, e);
                if (a2 != 0) {
                    int a3 = C0020c.a(a2);
                    for (int i3 = 0; i3 < a3; i3++) {
                        long j2 = i3;
                        long j3 = i;
                        Long.signum(j2);
                        C0020c.a(method, a, (j2 * j3) + a2 + j);
                        if (str.equals(method.getName()) && a(method.getParameterTypes(), objArr)) {
                            try {
                                t = (T) method.invoke(obj, objArr);
                                c();
                            } catch (Throwable unused) {
                                continue;
                            }
                        }
                    }
                }
                c();
                throw new NoSuchMethodException("n2");
            }
            return t;
        }

        public static synchronized <T> T a(String str, String str2, Object obj) throws Throwable {
            T t;
            synchronized (a.class) {
                t = (T) a(Class.forName(str), str2, obj);
            }
            return t;
        }

        public static synchronized <T> T a(Class<?> cls, String str, Object obj) throws Throwable {
            Field[] declaredFields;
            MethodHandle methodHandle;
            T t;
            synchronized (a.class) {
                boolean b2 = b();
                if (!m || !b2) {
                    throw new Throwable("x3 " + m + "|" + b2);
                } else if (Build.VERSION.SDK_INT < 26) {
                    throw new Throwable("x33");
                } else {
                    for (Field field : b.h.class.getDeclaredFields()) {
                        if (field.getType() == Integer.TYPE && (obj != null || (field.getModifiers() & 8) != 0)) {
                            field.setAccessible(true);
                            methodHandle = MethodHandles.lookup().unreflectGetter(field);
                            break;
                        }
                    }
                    methodHandle = null;
                    if (methodHandle == null) {
                        throw new Throwable("x34");
                    }
                    long a2 = C0020c.a(cls, obj == null ? g : f);
                    if (a2 != 0) {
                        int a3 = C0020c.a(a2);
                        for (int i2 = 0; i2 < a3; i2++) {
                            long j2 = i2;
                            long j3 = k;
                            Long.signum(j2);
                            C0020c.a(methodHandle, c, (j2 * j3) + a2 + l);
                            C0020c.a(methodHandle, d, (Object) null);
                            try {
                                MethodHandles.Lookup lookup = MethodHandles.lookup();
                                Method method = lookup.getClass().getMethod(m.a("012'bh:dKbbKdbe0djbgbhOdag"), MethodHandle.class);
                                method.setAccessible(true);
                                method.invoke(lookup, methodHandle);
                            } catch (Throwable unused) {
                            }
                            Field field2 = (Field) C0020c.b(C0020c.b(methodHandle, d), h);
                            if (field2.getName().equals(str)) {
                                field2.setAccessible(true);
                                try {
                                    t = (T) field2.get(obj);
                                    c();
                                } catch (Throwable unused2) {
                                    continue;
                                }
                            }
                        }
                    }
                    c();
                    throw new NoSuchMethodException("n3");
                }
            }
            return t;
        }

        private static boolean d() {
            try {
                int length = b.f.class.getDeclaredFields().length;
                String str = "f" + length;
                if (length != 5) {
                    d.b("3xu ckHpCz " + str);
                    return false;
                }
                int length2 = b.g.class.getDeclaredFields().length;
                String str2 = str + "|f" + length2;
                if (length2 != 1) {
                    d.b("3xu ckHpCz " + str2);
                    return false;
                }
                int length3 = b.d.class.getDeclaredFields().length;
                String str3 = str2 + "|f" + length3;
                if (length3 != 2) {
                    d.b("3xu ckHpCz " + str3);
                    return false;
                }
                int length4 = b.C0018b.class.getDeclaredFields().length;
                String str4 = str3 + "|f" + length4;
                if (length4 != 26) {
                    d.b("3xu ckHpCz " + str4);
                    return false;
                }
                int length5 = b.a.class.getDeclaredFields().length;
                String str5 = str4 + "|f" + length5;
                if (length5 != 1) {
                    d.b("3xu ckHpCz " + str5);
                    return false;
                }
                int length6 = b.C0019c.class.getDeclaredFields().length;
                String str6 = str5 + "|f" + length6;
                if (length6 != 5) {
                    d.b("3xu ckHpCz " + str6);
                    return false;
                }
                int length7 = b.h.class.getDeclaredFields().length;
                String str7 = str6 + "|f" + length7;
                if (length7 != 4) {
                    d.b("3xu ckHpCz " + str7);
                    return false;
                }
                int length8 = b.i.class.getDeclaredMethods().length;
                String str8 = str7 + "|m" + length8;
                if (length8 < 2) {
                    d.b("3xu ckHpCz " + str8);
                    return false;
                }
                int length9 = b.e.class.getDeclaredMethods().length;
                String str9 = str8 + "|m" + length9;
                if (length9 < 1) {
                    d.b("3xu ckHpCz " + str9);
                    return false;
                }
                return true;
            } catch (Throwable th) {
                d.a(th);
                return false;
            }
        }

        private static boolean a(String str, long j2) {
            if (j2 == 0) {
                try {
                    String str2 = str + j2 + "|";
                    d.b("3xu ckZr " + str2.substring(0, str2.length() - 1));
                } catch (Throwable unused) {
                }
                return true;
            }
            return false;
        }

        private static boolean a(Class<?>[] clsArr, Object[] objArr) {
            if ((clsArr != null && clsArr.length != 0) || (objArr != null && objArr.length != 0)) {
                if (clsArr.length != objArr.length) {
                    return false;
                }
                for (int i2 = 0; i2 < clsArr.length; i2++) {
                    if (clsArr[i2].isPrimitive()) {
                        if (clsArr[i2] == Integer.TYPE && !(objArr[i2] instanceof Integer)) {
                            return false;
                        }
                        if (clsArr[i2] == Byte.TYPE && !(objArr[i2] instanceof Byte)) {
                            return false;
                        }
                        if (clsArr[i2] == Character.TYPE && !(objArr[i2] instanceof Character)) {
                            return false;
                        }
                        if (clsArr[i2] == Boolean.TYPE && !(objArr[i2] instanceof Boolean)) {
                            return false;
                        }
                        if (clsArr[i2] == Double.TYPE && !(objArr[i2] instanceof Double)) {
                            return false;
                        }
                        if (clsArr[i2] == Float.TYPE && !(objArr[i2] instanceof Float)) {
                            return false;
                        }
                        if (clsArr[i2] == Long.TYPE && !(objArr[i2] instanceof Long)) {
                            return false;
                        }
                        if (clsArr[i2] == Short.TYPE && !(objArr[i2] instanceof Short)) {
                            return false;
                        }
                    } else if (objArr[i2] != null && !clsArr[i2].isInstance(objArr[i2])) {
                        return false;
                    }
                }
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.mob.tools.a.c$c  reason: collision with other inner class name */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class C0020c {
        private static Object a;
        private static Method b;

        public static boolean a() throws Throwable {
            Object invoke = a(Class.forName(m.a("015]dgbeUcBbjbdbgdgRaMbjciQcEdg3b6cdNd")), m.a("009Cch0dg'ciAc!dgJb-cdBd"), new Class[0]).invoke(null, new Object[0]);
            a = invoke;
            return invoke != null;
        }

        public static long a(Object obj, long j) throws Throwable {
            return ((Long) a(a.getClass(), m.a("007%ch[dgYdcbi,cOch"), Object.class, Long.TYPE).invoke(a, obj, Long.valueOf(j))).longValue();
        }

        public static void a(Object obj, long j, long j2) throws Throwable {
            a(a.getClass(), m.a("007h4be3g3dcbiVc<ch"), Object.class, Long.TYPE, Long.TYPE).invoke(a, obj, Long.valueOf(j), Long.valueOf(j2));
        }

        public static Object b(Object obj, long j) throws Throwable {
            return a(a.getClass(), m.a("009_ch%dg'efddfe^dag"), Object.class, Long.TYPE).invoke(a, obj, Long.valueOf(j));
        }

        public static void a(Object obj, long j, Object obj2) throws Throwable {
            a(a.getClass(), m.a("009hMbe8gLefddfe=dag"), Object.class, Long.TYPE, Object.class).invoke(a, obj, Long.valueOf(j), obj2);
        }

        public static int a(long j) throws Throwable {
            return ((Integer) a(a.getClass(), m.a("006-ch$dg]cc cg"), Long.TYPE).invoke(a, Long.valueOf(j))).intValue();
        }

        public static long a(Field field) throws Throwable {
            return ((Long) a(a.getClass(), m.a("017+biddfeXdagDeabgCde7baefcdcddgXdg"), Field.class).invoke(a, field)).longValue();
        }

        private static Method a(Class cls, String str, Class... clsArr) throws Throwable {
            try {
                if (b == null) {
                    b = Class.class.getDeclaredMethod(m.a("017UchUdgWdjEdaeb@bh5d%bafa<dgfGbiba"), String.class, Class[].class);
                }
                Method method = (Method) b.invoke(cls, str, clsArr);
                method.setAccessible(true);
                return method;
            } catch (Throwable unused) {
                Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            }
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    private static class b {

        /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
        public static class f {
            private MethodType d;
            private f e;
            private final MethodType c = null;
            protected final int a = 0;
            protected final long b = 0;
        }

        /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
        public static final class g extends f {
            private final C0018b c = null;
        }

        /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
        public static final class d {
            private final f a = null;
            private final Member b = null;
        }

        /* renamed from: com.mob.tools.a.c$b$b  reason: collision with other inner class name */
        /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
        public static final class C0018b {
            private transient ClassLoader a;
            private transient Class<?> b;
            private transient Object c;
            private transient Object d;
            private transient Object[] e;
            private transient String f;
            private transient Class<?> g;
            private transient Object h;
            private transient long i;
            private transient long j;
            private transient long k;
            private transient int l;
            private transient int m;
            private transient int n;
            private transient int o;
            private transient int p;
            private volatile transient int q;
            private transient int r;
            private transient int s;
            private transient int t;
            private transient int u;
            private transient int v;
            private transient int w;
            private transient int x;
            private transient short y;
            private transient short z;
        }

        /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
        public static class a {
            private boolean a;
        }

        /* renamed from: com.mob.tools.a.c$b$c  reason: collision with other inner class name */
        /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
        public static final class C0019c extends a {
            private C0018b a;
            private C0018b b;
            private Object[] c;
            private long d;
            private int e;
        }

        /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
        public static class h {
            private static int a;
            private static int b;
            private int c;
            private int d;
        }

        /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
        public static class i {
            /* JADX INFO: Access modifiers changed from: private */
            public static void c() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static void d() {
            }
        }

        /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
        public static class e {
            /* JADX INFO: Access modifiers changed from: private */
            public static Object b(Object... objArr) {
                throw new IllegalStateException("i1");
            }

            private e(Object... objArr) {
                throw new IllegalStateException("i2");
            }
        }
    }
}