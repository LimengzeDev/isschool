package org.mockito.cglib.beans;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.mockito.asm.ClassVisitor;
import org.mockito.asm.signature.SignatureVisitor;
import org.mockito.cglib.core.AbstractClassGenerator;
import org.mockito.cglib.core.KeyFactory;
import org.mockito.cglib.core.ReflectUtils;

public abstract class BeanMap implements Map {
    public static final int REQUIRE_GETTER = 1;
    public static final int REQUIRE_SETTER = 2;
    protected Object bean;

    public abstract Object get(Object obj, Object obj2);

    public abstract Class getPropertyType(String str);

    public abstract BeanMap newInstance(Object obj);

    public abstract Object put(Object obj, Object obj2, Object obj3);

    public static BeanMap create(Object obj) {
        Generator generator = new Generator();
        generator.setBean(obj);
        return generator.create();
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class Generator extends AbstractClassGenerator {
        private Object bean;
        private Class beanClass;
        private int require;
        private static final AbstractClassGenerator.Source SOURCE = new AbstractClassGenerator.Source(BeanMap.class.getName());
        private static final BeanMapKey KEY_FACTORY = (BeanMapKey) KeyFactory.create(BeanMapKey.class, KeyFactory.CLASS_BY_NAME);

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
        public interface BeanMapKey {
            Object newInstance(Class cls, int i);
        }

        public Generator() {
            super(SOURCE);
        }

        public void setBean(Object obj) {
            this.bean = obj;
            if (obj != null) {
                this.beanClass = obj.getClass();
            }
        }

        public void setBeanClass(Class cls) {
            this.beanClass = cls;
        }

        public void setRequire(int i) {
            this.require = i;
        }

        @Override // org.mockito.cglib.core.AbstractClassGenerator
        protected ClassLoader getDefaultClassLoader() {
            return this.beanClass.getClassLoader();
        }

        public BeanMap create() {
            Class cls = this.beanClass;
            if (cls == null) {
                throw new IllegalArgumentException("Class of bean unknown");
            }
            setNamePrefix(cls.getName());
            return (BeanMap) super.create(KEY_FACTORY.newInstance(this.beanClass, this.require));
        }

        @Override // org.mockito.cglib.core.ClassGenerator
        public void generateClass(ClassVisitor classVisitor) throws Exception {
            new BeanMapEmitter(classVisitor, getClassName(), this.beanClass, this.require);
        }

        @Override // org.mockito.cglib.core.AbstractClassGenerator
        protected Object firstInstance(Class cls) {
            return ((BeanMap) ReflectUtils.newInstance(cls)).newInstance(this.bean);
        }

        @Override // org.mockito.cglib.core.AbstractClassGenerator
        protected Object nextInstance(Object obj) {
            return ((BeanMap) obj).newInstance(this.bean);
        }
    }

    protected BeanMap() {
    }

    protected BeanMap(Object obj) {
        setBean(obj);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return get(this.bean, obj);
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        return put(this.bean, obj, obj2);
    }

    public void setBean(Object obj) {
        this.bean = obj;
    }

    public Object getBean() {
        return this.bean;
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return keySet().contains(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000e  */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean containsValue(Object obj) {
        for (Object obj2 : keySet()) {
            Object obj3 = get(obj2);
            if ((obj == null && obj3 == null) || obj.equals(obj3)) {
                return true;
            }
            while (r0.hasNext()) {
            }
        }
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return keySet().size();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        for (Object obj : map.keySet()) {
            put(obj, map.get(obj));
        }
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (size() != map.size()) {
            return false;
        }
        for (Object obj2 : keySet()) {
            if (!map.containsKey(obj2)) {
                return false;
            }
            Object obj3 = get(obj2);
            Object obj4 = map.get(obj2);
            if (obj3 == null) {
                if (obj4 != null) {
                    return false;
                }
            } else if (!obj3.equals(obj4)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Map
    public int hashCode() {
        Iterator it = keySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            Object obj = get(next);
            i += (next == null ? 0 : next.hashCode()) ^ (obj == null ? 0 : obj.hashCode());
        }
        return i;
    }

    @Override // java.util.Map
    public Set entrySet() {
        HashMap hashMap = new HashMap();
        for (Object obj : keySet()) {
            hashMap.put(obj, get(obj));
        }
        return Collections.unmodifiableMap(hashMap).entrySet();
    }

    @Override // java.util.Map
    public Collection values() {
        Set<Object> keySet = keySet();
        ArrayList arrayList = new ArrayList(keySet.size());
        for (Object obj : keySet) {
            arrayList.add(get(obj));
        }
        return Collections.unmodifiableCollection(arrayList);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append('{');
        Iterator it = keySet().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            stringBuffer.append(next);
            stringBuffer.append(SignatureVisitor.INSTANCEOF);
            stringBuffer.append(get(next));
            if (it.hasNext()) {
                stringBuffer.append(", ");
            }
        }
        stringBuffer.append('}');
        return stringBuffer.toString();
    }
}