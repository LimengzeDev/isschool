package org.mockito.internal.creation.jmock;

import java.util.ArrayList;
import java.util.List;

public class SearchingClassLoader extends ClassLoader {
    private final ClassLoader nextToSearch;

    public SearchingClassLoader(ClassLoader classLoader, ClassLoader classLoader2) {
        super(classLoader);
        this.nextToSearch = classLoader2;
    }

    public static ClassLoader combineLoadersOf(Class<?>... clsArr) {
        return combineLoadersOf(clsArr[0], clsArr);
    }

    private static ClassLoader combineLoadersOf(Class<?> cls, Class<?>... clsArr) {
        ArrayList arrayList = new ArrayList();
        addIfNewElement(arrayList, cls.getClassLoader());
        for (Class<?> cls2 : clsArr) {
            addIfNewElement(arrayList, cls2.getClassLoader());
        }
        addIfNewElement(arrayList, SearchingClassLoader.class.getClassLoader());
        addIfNewElement(arrayList, Thread.currentThread().getContextClassLoader());
        return combine(arrayList);
    }

    private static ClassLoader combine(List<ClassLoader> list) {
        ClassLoader classLoader = list.get(list.size() - 1);
        int size = list.size() - 2;
        while (size >= 0) {
            size--;
            classLoader = new SearchingClassLoader(list.get(size), classLoader);
        }
        return classLoader;
    }

    private static void addIfNewElement(List<ClassLoader> list, ClassLoader classLoader) {
        if (classLoader == null || list.contains(classLoader)) {
            return;
        }
        list.add(classLoader);
    }

    @Override // java.lang.ClassLoader
    protected Class<?> findClass(String str) throws ClassNotFoundException {
        ClassLoader classLoader = this.nextToSearch;
        if (classLoader != null) {
            return classLoader.loadClass(str);
        }
        return super.findClass(str);
    }
}