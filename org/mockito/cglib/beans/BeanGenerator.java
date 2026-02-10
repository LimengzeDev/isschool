package org.mockito.cglib.beans;

import java.beans.PropertyDescriptor;
import java.util.HashMap;
import java.util.Map;
import org.mockito.asm.ClassVisitor;
import org.mockito.asm.Type;
import org.mockito.cglib.core.AbstractClassGenerator;
import org.mockito.cglib.core.ClassEmitter;
import org.mockito.cglib.core.Constants;
import org.mockito.cglib.core.EmitUtils;
import org.mockito.cglib.core.KeyFactory;
import org.mockito.cglib.core.ReflectUtils;

public class BeanGenerator extends AbstractClassGenerator {
    private boolean classOnly;
    private Map props;
    private Class superclass;
    private static final AbstractClassGenerator.Source SOURCE = new AbstractClassGenerator.Source(BeanGenerator.class.getName());
    private static final BeanGeneratorKey KEY_FACTORY = (BeanGeneratorKey) KeyFactory.create(BeanGeneratorKey.class);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface BeanGeneratorKey {
        Object newInstance(String str, Map map);
    }

    public BeanGenerator() {
        super(SOURCE);
        this.props = new HashMap();
    }

    public void setSuperclass(Class cls) {
        if (cls != null && cls.equals(Object.class)) {
            cls = null;
        }
        this.superclass = cls;
    }

    public void addProperty(String str, Class cls) {
        if (this.props.containsKey(str)) {
            throw new IllegalArgumentException("Duplicate property name \"" + str + "\"");
        }
        this.props.put(str, Type.getType(cls));
    }

    @Override // org.mockito.cglib.core.AbstractClassGenerator
    protected ClassLoader getDefaultClassLoader() {
        Class cls = this.superclass;
        if (cls != null) {
            return cls.getClassLoader();
        }
        return null;
    }

    public Object create() {
        this.classOnly = false;
        return createHelper();
    }

    public Object createClass() {
        this.classOnly = true;
        return createHelper();
    }

    private Object createHelper() {
        Class cls = this.superclass;
        if (cls != null) {
            setNamePrefix(cls.getName());
        }
        Class cls2 = this.superclass;
        return super.create(KEY_FACTORY.newInstance(cls2 != null ? cls2.getName() : "java.lang.Object", this.props));
    }

    @Override // org.mockito.cglib.core.ClassGenerator
    public void generateClass(ClassVisitor classVisitor) throws Exception {
        int size = this.props.size();
        String[] strArr = (String[]) this.props.keySet().toArray(new String[size]);
        Type[] typeArr = new Type[size];
        for (int i = 0; i < size; i++) {
            typeArr[i] = (Type) this.props.get(strArr[i]);
        }
        ClassEmitter classEmitter = new ClassEmitter(classVisitor);
        String className = getClassName();
        Class cls = this.superclass;
        classEmitter.begin_class(46, 1, className, cls != null ? Type.getType(cls) : Constants.TYPE_OBJECT, null, null);
        EmitUtils.null_constructor(classEmitter);
        EmitUtils.add_properties(classEmitter, strArr, typeArr);
        classEmitter.end_class();
    }

    @Override // org.mockito.cglib.core.AbstractClassGenerator
    protected Object firstInstance(Class cls) {
        return this.classOnly ? cls : ReflectUtils.newInstance(cls);
    }

    @Override // org.mockito.cglib.core.AbstractClassGenerator
    protected Object nextInstance(Object obj) {
        Class<?> cls = obj instanceof Class ? (Class) obj : obj.getClass();
        return this.classOnly ? cls : ReflectUtils.newInstance(cls);
    }

    public static void addProperties(BeanGenerator beanGenerator, Map map) {
        for (String str : map.keySet()) {
            beanGenerator.addProperty(str, (Class) map.get(str));
        }
    }

    public static void addProperties(BeanGenerator beanGenerator, Class cls) {
        addProperties(beanGenerator, ReflectUtils.getBeanProperties(cls));
    }

    public static void addProperties(BeanGenerator beanGenerator, PropertyDescriptor[] propertyDescriptorArr) {
        for (int i = 0; i < propertyDescriptorArr.length; i++) {
            beanGenerator.addProperty(propertyDescriptorArr[i].getName(), propertyDescriptorArr[i].getPropertyType());
        }
    }
}