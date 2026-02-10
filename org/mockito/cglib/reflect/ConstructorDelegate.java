package org.mockito.cglib.reflect;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.mockito.asm.ClassVisitor;
import org.mockito.asm.Type;
import org.mockito.cglib.core.AbstractClassGenerator;
import org.mockito.cglib.core.ClassEmitter;
import org.mockito.cglib.core.CodeEmitter;
import org.mockito.cglib.core.Constants;
import org.mockito.cglib.core.EmitUtils;
import org.mockito.cglib.core.KeyFactory;
import org.mockito.cglib.core.ReflectUtils;
import org.mockito.cglib.core.TypeUtils;

public abstract class ConstructorDelegate {
    private static final ConstructorKey KEY_FACTORY = (ConstructorKey) KeyFactory.create(ConstructorKey.class, KeyFactory.CLASS_BY_NAME);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface ConstructorKey {
        Object newInstance(String str, String str2);
    }

    protected ConstructorDelegate() {
    }

    public static ConstructorDelegate create(Class cls, Class cls2) {
        Generator generator = new Generator();
        generator.setTargetClass(cls);
        generator.setInterface(cls2);
        return generator.create();
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class Generator extends AbstractClassGenerator {
        private Class iface;
        private Class targetClass;
        private static final AbstractClassGenerator.Source SOURCE = new AbstractClassGenerator.Source(ConstructorDelegate.class.getName());
        private static final Type CONSTRUCTOR_DELEGATE = TypeUtils.parseType("org.mockito.cglib.reflect.ConstructorDelegate");

        @Override // org.mockito.cglib.core.AbstractClassGenerator
        protected Object nextInstance(Object obj) {
            return obj;
        }

        public Generator() {
            super(SOURCE);
        }

        public void setInterface(Class cls) {
            this.iface = cls;
        }

        public void setTargetClass(Class cls) {
            this.targetClass = cls;
        }

        public ConstructorDelegate create() {
            setNamePrefix(this.targetClass.getName());
            return (ConstructorDelegate) super.create(ConstructorDelegate.KEY_FACTORY.newInstance(this.iface.getName(), this.targetClass.getName()));
        }

        @Override // org.mockito.cglib.core.AbstractClassGenerator
        protected ClassLoader getDefaultClassLoader() {
            return this.targetClass.getClassLoader();
        }

        @Override // org.mockito.cglib.core.ClassGenerator
        public void generateClass(ClassVisitor classVisitor) {
            setNamePrefix(this.targetClass.getName());
            Method findNewInstance = ReflectUtils.findNewInstance(this.iface);
            if (!findNewInstance.getReturnType().isAssignableFrom(this.targetClass)) {
                throw new IllegalArgumentException("incompatible return type");
            }
            try {
                Constructor declaredConstructor = this.targetClass.getDeclaredConstructor(findNewInstance.getParameterTypes());
                ClassEmitter classEmitter = new ClassEmitter(classVisitor);
                classEmitter.begin_class(46, 1, getClassName(), CONSTRUCTOR_DELEGATE, new Type[]{Type.getType(this.iface)}, Constants.SOURCE_FILE);
                Type type = Type.getType(declaredConstructor.getDeclaringClass());
                EmitUtils.null_constructor(classEmitter);
                CodeEmitter begin_method = classEmitter.begin_method(1, ReflectUtils.getSignature(findNewInstance), ReflectUtils.getExceptionTypes(findNewInstance));
                begin_method.new_instance(type);
                begin_method.dup();
                begin_method.load_args();
                begin_method.invoke_constructor(type, ReflectUtils.getSignature(declaredConstructor));
                begin_method.return_value();
                begin_method.end_method();
                classEmitter.end_class();
            } catch (NoSuchMethodException unused) {
                throw new IllegalArgumentException("interface does not match any known constructor");
            }
        }

        @Override // org.mockito.cglib.core.AbstractClassGenerator
        protected Object firstInstance(Class cls) {
            return ReflectUtils.newInstance(cls);
        }
    }
}