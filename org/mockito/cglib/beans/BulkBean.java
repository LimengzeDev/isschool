package org.mockito.cglib.beans;

import org.mockito.asm.ClassVisitor;
import org.mockito.cglib.core.AbstractClassGenerator;
import org.mockito.cglib.core.KeyFactory;
import org.mockito.cglib.core.ReflectUtils;

public abstract class BulkBean {
    private static final BulkBeanKey KEY_FACTORY = (BulkBeanKey) KeyFactory.create(BulkBeanKey.class);
    protected String[] getters;
    protected String[] setters;
    protected Class target;
    protected Class[] types;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface BulkBeanKey {
        Object newInstance(String str, String[] strArr, String[] strArr2, String[] strArr3);
    }

    public abstract void getPropertyValues(Object obj, Object[] objArr);

    public abstract void setPropertyValues(Object obj, Object[] objArr);

    protected BulkBean() {
    }

    public Object[] getPropertyValues(Object obj) {
        Object[] objArr = new Object[this.getters.length];
        getPropertyValues(obj, objArr);
        return objArr;
    }

    public Class[] getPropertyTypes() {
        return (Class[]) this.types.clone();
    }

    public String[] getGetters() {
        return (String[]) this.getters.clone();
    }

    public String[] getSetters() {
        return (String[]) this.setters.clone();
    }

    public static BulkBean create(Class cls, String[] strArr, String[] strArr2, Class[] clsArr) {
        Generator generator = new Generator();
        generator.setTarget(cls);
        generator.setGetters(strArr);
        generator.setSetters(strArr2);
        generator.setTypes(clsArr);
        return generator.create();
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class Generator extends AbstractClassGenerator {
        private static final AbstractClassGenerator.Source SOURCE = new AbstractClassGenerator.Source(BulkBean.class.getName());
        private String[] getters;
        private String[] setters;
        private Class target;
        private Class[] types;

        @Override // org.mockito.cglib.core.AbstractClassGenerator
        protected Object nextInstance(Object obj) {
            return obj;
        }

        public Generator() {
            super(SOURCE);
        }

        public void setTarget(Class cls) {
            this.target = cls;
        }

        public void setGetters(String[] strArr) {
            this.getters = strArr;
        }

        public void setSetters(String[] strArr) {
            this.setters = strArr;
        }

        public void setTypes(Class[] clsArr) {
            this.types = clsArr;
        }

        @Override // org.mockito.cglib.core.AbstractClassGenerator
        protected ClassLoader getDefaultClassLoader() {
            return this.target.getClassLoader();
        }

        public BulkBean create() {
            setNamePrefix(this.target.getName());
            return (BulkBean) super.create(BulkBean.KEY_FACTORY.newInstance(this.target.getName(), this.getters, this.setters, ReflectUtils.getNames(this.types)));
        }

        @Override // org.mockito.cglib.core.ClassGenerator
        public void generateClass(ClassVisitor classVisitor) throws Exception {
            new BulkBeanEmitter(classVisitor, getClassName(), this.target, this.getters, this.setters, this.types);
        }

        @Override // org.mockito.cglib.core.AbstractClassGenerator
        protected Object firstInstance(Class cls) {
            BulkBean bulkBean = (BulkBean) ReflectUtils.newInstance(cls);
            bulkBean.target = this.target;
            int length = this.getters.length;
            bulkBean.getters = new String[length];
            System.arraycopy(this.getters, 0, bulkBean.getters, 0, length);
            bulkBean.setters = new String[length];
            System.arraycopy(this.setters, 0, bulkBean.setters, 0, length);
            bulkBean.types = new Class[this.types.length];
            System.arraycopy(this.types, 0, bulkBean.types, 0, this.types.length);
            return bulkBean;
        }
    }
}