package org.mockito.cglib.core;

import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.ProtectionDomain;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.mockito.asm.Attribute;
import org.mockito.asm.Type;

public class ReflectUtils {
    private static final String[] CGLIB_PACKAGES;
    private static Method DEFINE_CLASS;
    private static final ProtectionDomain PROTECTION_DOMAIN;
    private static final ClassLoader defaultLoader;
    private static final Map primitives;
    private static final Map transforms;

    private ReflectUtils() {
    }

    static {
        HashMap hashMap = new HashMap(8);
        primitives = hashMap;
        HashMap hashMap2 = new HashMap(8);
        transforms = hashMap2;
        defaultLoader = ReflectUtils.class.getClassLoader();
        PROTECTION_DOMAIN = (ProtectionDomain) AccessController.doPrivileged(new PrivilegedAction() { // from class: org.mockito.cglib.core.ReflectUtils.1
            @Override // java.security.PrivilegedAction
            public Object run() {
                return ReflectUtils.class.getProtectionDomain();
            }
        });
        AccessController.doPrivileged(new PrivilegedAction() { // from class: org.mockito.cglib.core.ReflectUtils.2
            @Override // java.security.PrivilegedAction
            public Object run() {
                try {
                    Method unused = ReflectUtils.DEFINE_CLASS = Class.forName("java.lang.ClassLoader").getDeclaredMethod("defineClass", String.class, byte[].class, Integer.TYPE, Integer.TYPE, ProtectionDomain.class);
                    ReflectUtils.DEFINE_CLASS.setAccessible(true);
                    return null;
                } catch (ClassNotFoundException e) {
                    throw new CodeGenerationException(e);
                } catch (NoSuchMethodException e2) {
                    throw new CodeGenerationException(e2);
                }
            }
        });
        CGLIB_PACKAGES = new String[]{"java.lang"};
        hashMap.put("byte", Byte.TYPE);
        hashMap.put("char", Character.TYPE);
        hashMap.put("double", Double.TYPE);
        hashMap.put("float", Float.TYPE);
        hashMap.put("int", Integer.TYPE);
        hashMap.put("long", Long.TYPE);
        hashMap.put("short", Short.TYPE);
        hashMap.put("boolean", Boolean.TYPE);
        hashMap2.put("byte", "B");
        hashMap2.put("char", "C");
        hashMap2.put("double", "D");
        hashMap2.put("float", "F");
        hashMap2.put("int", "I");
        hashMap2.put("long", "J");
        hashMap2.put("short", "S");
        hashMap2.put("boolean", "Z");
    }

    public static Type[] getExceptionTypes(Member member) {
        if (member instanceof Method) {
            return TypeUtils.getTypes(((Method) member).getExceptionTypes());
        }
        if (member instanceof Constructor) {
            return TypeUtils.getTypes(((Constructor) member).getExceptionTypes());
        }
        throw new IllegalArgumentException("Cannot get exception types of a field");
    }

    public static Signature getSignature(Member member) {
        if (member instanceof Method) {
            return new Signature(member.getName(), Type.getMethodDescriptor((Method) member));
        }
        if (member instanceof Constructor) {
            return new Signature(Constants.CONSTRUCTOR_NAME, Type.getMethodDescriptor(Type.VOID_TYPE, TypeUtils.getTypes(((Constructor) member).getParameterTypes())));
        }
        throw new IllegalArgumentException("Cannot get signature of a field");
    }

    public static Constructor findConstructor(String str) {
        return findConstructor(str, defaultLoader);
    }

    public static Constructor findConstructor(String str, ClassLoader classLoader) {
        try {
            return getClass(str.substring(0, str.indexOf(40)).trim(), classLoader).getConstructor(parseTypes(str, classLoader));
        } catch (ClassNotFoundException e) {
            throw new CodeGenerationException(e);
        } catch (NoSuchMethodException e2) {
            throw new CodeGenerationException(e2);
        }
    }

    public static Method findMethod(String str) {
        return findMethod(str, defaultLoader);
    }

    public static Method findMethod(String str, ClassLoader classLoader) {
        try {
            int indexOf = str.indexOf(40);
            int lastIndexOf = str.lastIndexOf(46, indexOf);
            String trim = str.substring(0, lastIndexOf).trim();
            return getClass(trim, classLoader).getDeclaredMethod(str.substring(lastIndexOf + 1, indexOf).trim(), parseTypes(str, classLoader));
        } catch (ClassNotFoundException e) {
            throw new CodeGenerationException(e);
        } catch (NoSuchMethodException e2) {
            throw new CodeGenerationException(e2);
        }
    }

    private static Class[] parseTypes(String str, ClassLoader classLoader) throws ClassNotFoundException {
        int indexOf = str.indexOf(40);
        int indexOf2 = str.indexOf(41, indexOf);
        ArrayList arrayList = new ArrayList();
        int i = indexOf + 1;
        while (true) {
            int indexOf3 = str.indexOf(44, i);
            if (indexOf3 < 0) {
                break;
            }
            arrayList.add(str.substring(i, indexOf3).trim());
            i = indexOf3 + 1;
        }
        if (i < indexOf2) {
            arrayList.add(str.substring(i, indexOf2).trim());
        }
        int size = arrayList.size();
        Class[] clsArr = new Class[size];
        for (int i2 = 0; i2 < size; i2++) {
            clsArr[i2] = getClass((String) arrayList.get(i2), classLoader);
        }
        return clsArr;
    }

    private static Class getClass(String str, ClassLoader classLoader) throws ClassNotFoundException {
        return getClass(str, classLoader, CGLIB_PACKAGES);
    }

    private static Class getClass(String str, ClassLoader classLoader, String[] strArr) throws ClassNotFoundException {
        int i = 0;
        int i2 = 0;
        while (true) {
            i = str.indexOf("[]", i) + 1;
            if (i <= 0) {
                break;
            }
            i2++;
        }
        StringBuffer stringBuffer = new StringBuffer(str.length() - i2);
        for (int i3 = 0; i3 < i2; i3++) {
            stringBuffer.append('[');
        }
        String substring = str.substring(0, str.length() - (i2 * 2));
        String str2 = i2 > 0 ? ((Object) stringBuffer) + "L" : "";
        String str3 = i2 > 0 ? ";" : "";
        try {
            return Class.forName(str2 + substring + str3, false, classLoader);
        } catch (ClassNotFoundException unused) {
            for (int i4 = 0; i4 < strArr.length; i4++) {
                try {
                    return Class.forName(str2 + strArr[i4] + '.' + substring + str3, false, classLoader);
                } catch (ClassNotFoundException unused2) {
                }
            }
            if (i2 == 0) {
                Class cls = (Class) primitives.get(substring);
                if (cls != null) {
                    return cls;
                }
            } else {
                String str4 = (String) transforms.get(substring);
                if (str4 != null) {
                    try {
                        return Class.forName(((Object) stringBuffer) + str4, false, classLoader);
                    } catch (ClassNotFoundException unused3) {
                        throw new ClassNotFoundException(str);
                    }
                }
            }
            throw new ClassNotFoundException(str);
        }
    }

    public static Object newInstance(Class cls) {
        return newInstance(cls, Constants.EMPTY_CLASS_ARRAY, null);
    }

    public static Object newInstance(Class cls, Class[] clsArr, Object[] objArr) {
        return newInstance(getConstructor(cls, clsArr), objArr);
    }

    public static Object newInstance(Constructor constructor, Object[] objArr) {
        boolean isAccessible = constructor.isAccessible();
        try {
            try {
                try {
                    try {
                        constructor.setAccessible(true);
                        return constructor.newInstance(objArr);
                    } catch (InvocationTargetException e) {
                        throw new CodeGenerationException(e.getTargetException());
                    }
                } catch (InstantiationException e2) {
                    throw new CodeGenerationException(e2);
                }
            } catch (IllegalAccessException e3) {
                throw new CodeGenerationException(e3);
            }
        } finally {
            constructor.setAccessible(isAccessible);
        }
    }

    public static Constructor getConstructor(Class cls, Class[] clsArr) {
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(clsArr);
            declaredConstructor.setAccessible(true);
            return declaredConstructor;
        } catch (NoSuchMethodException e) {
            throw new CodeGenerationException(e);
        }
    }

    public static String[] getNames(Class[] clsArr) {
        if (clsArr == null) {
            return null;
        }
        int length = clsArr.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = clsArr[i].getName();
        }
        return strArr;
    }

    public static Class[] getClasses(Object[] objArr) {
        Class[] clsArr = new Class[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            clsArr[i] = objArr[i].getClass();
        }
        return clsArr;
    }

    public static Method findNewInstance(Class cls) {
        Method findInterfaceMethod = findInterfaceMethod(cls);
        if (findInterfaceMethod.getName().equals("newInstance")) {
            return findInterfaceMethod;
        }
        throw new IllegalArgumentException(cls + " missing newInstance method");
    }

    public static Method[] getPropertyMethods(PropertyDescriptor[] propertyDescriptorArr, boolean z, boolean z2) {
        HashSet hashSet = new HashSet();
        for (PropertyDescriptor propertyDescriptor : propertyDescriptorArr) {
            if (z) {
                hashSet.add(propertyDescriptor.getReadMethod());
            }
            if (z2) {
                hashSet.add(propertyDescriptor.getWriteMethod());
            }
        }
        hashSet.remove(null);
        return (Method[]) hashSet.toArray(new Method[hashSet.size()]);
    }

    public static PropertyDescriptor[] getBeanProperties(Class cls) {
        return getPropertiesHelper(cls, true, true);
    }

    public static PropertyDescriptor[] getBeanGetters(Class cls) {
        return getPropertiesHelper(cls, true, false);
    }

    public static PropertyDescriptor[] getBeanSetters(Class cls) {
        return getPropertiesHelper(cls, false, true);
    }

    private static PropertyDescriptor[] getPropertiesHelper(Class cls, boolean z, boolean z2) {
        try {
            PropertyDescriptor[] propertyDescriptors = Introspector.getBeanInfo(cls, Object.class).getPropertyDescriptors();
            if (z && z2) {
                return propertyDescriptors;
            }
            ArrayList arrayList = new ArrayList(propertyDescriptors.length);
            for (PropertyDescriptor propertyDescriptor : propertyDescriptors) {
                if ((z && propertyDescriptor.getReadMethod() != null) || (z2 && propertyDescriptor.getWriteMethod() != null)) {
                    arrayList.add(propertyDescriptor);
                }
            }
            return (PropertyDescriptor[]) arrayList.toArray(new PropertyDescriptor[arrayList.size()]);
        } catch (IntrospectionException e) {
            throw new CodeGenerationException(e);
        }
    }

    public static Method findDeclaredMethod(Class cls, String str, Class[] clsArr) throws NoSuchMethodException {
        while (cls != null) {
            try {
                return cls.getDeclaredMethod(str, clsArr);
            } catch (NoSuchMethodException unused) {
                cls = cls.getSuperclass();
            }
        }
        throw new NoSuchMethodException(str);
    }

    public static List addAllMethods(Class cls, List list) {
        list.addAll(Arrays.asList(cls.getDeclaredMethods()));
        Class superclass = cls.getSuperclass();
        if (superclass != null) {
            addAllMethods(superclass, list);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            addAllMethods(cls2, list);
        }
        return list;
    }

    public static List addAllInterfaces(Class cls, List list) {
        Class superclass = cls.getSuperclass();
        if (superclass != null) {
            list.addAll(Arrays.asList(cls.getInterfaces()));
            addAllInterfaces(superclass, list);
        }
        return list;
    }

    public static Method findInterfaceMethod(Class cls) {
        if (!cls.isInterface()) {
            throw new IllegalArgumentException(cls + " is not an interface");
        }
        Method[] declaredMethods = cls.getDeclaredMethods();
        if (declaredMethods.length != 1) {
            throw new IllegalArgumentException("expecting exactly 1 method in " + cls);
        }
        return declaredMethods[0];
    }

    public static Class defineClass(String str, byte[] bArr, ClassLoader classLoader) throws Exception {
        return (Class) DEFINE_CLASS.invoke(classLoader, str, bArr, new Integer(0), new Integer(bArr.length), PROTECTION_DOMAIN);
    }

    public static int findPackageProtected(Class[] clsArr) {
        for (int i = 0; i < clsArr.length; i++) {
            if (!Modifier.isPublic(clsArr[i].getModifiers())) {
                return i;
            }
        }
        return 0;
    }

    public static MethodInfo getMethodInfo(final Member member, final int i) {
        final Signature signature = getSignature(member);
        return new MethodInfo() { // from class: org.mockito.cglib.core.ReflectUtils.3
            private ClassInfo ci;

            public Attribute getAttribute() {
                return null;
            }

            @Override // org.mockito.cglib.core.MethodInfo
            public ClassInfo getClassInfo() {
                if (this.ci == null) {
                    this.ci = ReflectUtils.getClassInfo(member.getDeclaringClass());
                }
                return this.ci;
            }

            @Override // org.mockito.cglib.core.MethodInfo
            public int getModifiers() {
                return i;
            }

            @Override // org.mockito.cglib.core.MethodInfo
            public Signature getSignature() {
                return signature;
            }

            @Override // org.mockito.cglib.core.MethodInfo
            public Type[] getExceptionTypes() {
                return ReflectUtils.getExceptionTypes(member);
            }
        };
    }

    public static MethodInfo getMethodInfo(Member member) {
        return getMethodInfo(member, member.getModifiers());
    }

    public static ClassInfo getClassInfo(final Class cls) {
        final Type type = Type.getType(cls);
        final Type type2 = cls.getSuperclass() == null ? null : Type.getType(cls.getSuperclass());
        return new ClassInfo() { // from class: org.mockito.cglib.core.ReflectUtils.4
            @Override // org.mockito.cglib.core.ClassInfo
            public Type getType() {
                return Type.this;
            }

            @Override // org.mockito.cglib.core.ClassInfo
            public Type getSuperType() {
                return type2;
            }

            @Override // org.mockito.cglib.core.ClassInfo
            public Type[] getInterfaces() {
                return TypeUtils.getTypes(cls.getInterfaces());
            }

            @Override // org.mockito.cglib.core.ClassInfo
            public int getModifiers() {
                return cls.getModifiers();
            }
        };
    }

    public static Method[] findMethods(String[] strArr, Method[] methodArr) {
        HashMap hashMap = new HashMap();
        for (Method method : methodArr) {
            hashMap.put(method.getName() + Type.getMethodDescriptor(method), method);
        }
        int length = strArr.length / 2;
        Method[] methodArr2 = new Method[length];
        for (int i = 0; i < length; i++) {
            StringBuilder sb = new StringBuilder();
            int i2 = i * 2;
            sb.append(strArr[i2]);
            sb.append(strArr[i2 + 1]);
            methodArr2[i] = (Method) hashMap.get(sb.toString());
            Method method2 = methodArr2[i];
        }
        return methodArr2;
    }
}