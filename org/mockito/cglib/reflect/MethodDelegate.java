package org.mockito.cglib.reflect;

import com.xckj.base.Constant.ISKeyConstant;
import java.lang.reflect.Method;
import org.mockito.asm.ClassVisitor;
import org.mockito.asm.Type;
import org.mockito.cglib.core.AbstractClassGenerator;
import org.mockito.cglib.core.ClassEmitter;
import org.mockito.cglib.core.CodeEmitter;
import org.mockito.cglib.core.Constants;
import org.mockito.cglib.core.EmitUtils;
import org.mockito.cglib.core.KeyFactory;
import org.mockito.cglib.core.MethodInfo;
import org.mockito.cglib.core.ReflectUtils;
import org.mockito.cglib.core.Signature;
import org.mockito.cglib.core.TypeUtils;

public abstract class MethodDelegate {
    private static final MethodDelegateKey KEY_FACTORY = (MethodDelegateKey) KeyFactory.create(MethodDelegateKey.class, KeyFactory.CLASS_BY_NAME);
    protected String eqMethod;
    protected Object target;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface MethodDelegateKey {
        Object newInstance(Class cls, String str, Class cls2);
    }

    public abstract MethodDelegate newInstance(Object obj);

    public static MethodDelegate createStatic(Class cls, String str, Class cls2) {
        Generator generator = new Generator();
        generator.setTargetClass(cls);
        generator.setMethodName(str);
        generator.setInterface(cls2);
        return generator.create();
    }

    public static MethodDelegate create(Object obj, String str, Class cls) {
        Generator generator = new Generator();
        generator.setTarget(obj);
        generator.setMethodName(str);
        generator.setInterface(cls);
        return generator.create();
    }

    public boolean equals(Object obj) {
        MethodDelegate methodDelegate = (MethodDelegate) obj;
        return this.target == methodDelegate.target && this.eqMethod.equals(methodDelegate.eqMethod);
    }

    public int hashCode() {
        return this.target.hashCode() ^ this.eqMethod.hashCode();
    }

    public Object getTarget() {
        return this.target;
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class Generator extends AbstractClassGenerator {
        private static final Type METHOD_DELEGATE;
        private static final Signature NEW_INSTANCE;
        private static final AbstractClassGenerator.Source SOURCE = new AbstractClassGenerator.Source(MethodDelegate.class.getName());
        private Class iface;
        private String methodName;
        private Object target;
        private Class targetClass;

        static {
            Type parseType = TypeUtils.parseType("org.mockito.cglib.reflect.MethodDelegate");
            METHOD_DELEGATE = parseType;
            NEW_INSTANCE = new Signature("newInstance", parseType, new Type[]{Constants.TYPE_OBJECT});
        }

        public Generator() {
            super(SOURCE);
        }

        public void setTarget(Object obj) {
            this.target = obj;
            this.targetClass = obj.getClass();
        }

        public void setTargetClass(Class cls) {
            this.targetClass = cls;
        }

        public void setMethodName(String str) {
            this.methodName = str;
        }

        public void setInterface(Class cls) {
            this.iface = cls;
        }

        @Override // org.mockito.cglib.core.AbstractClassGenerator
        protected ClassLoader getDefaultClassLoader() {
            return this.targetClass.getClassLoader();
        }

        public MethodDelegate create() {
            setNamePrefix(this.targetClass.getName());
            return (MethodDelegate) super.create(MethodDelegate.KEY_FACTORY.newInstance(this.targetClass, this.methodName, this.iface));
        }

        @Override // org.mockito.cglib.core.AbstractClassGenerator
        protected Object firstInstance(Class cls) {
            return ((MethodDelegate) ReflectUtils.newInstance(cls)).newInstance(this.target);
        }

        @Override // org.mockito.cglib.core.AbstractClassGenerator
        protected Object nextInstance(Object obj) {
            return ((MethodDelegate) obj).newInstance(this.target);
        }

        @Override // org.mockito.cglib.core.ClassGenerator
        public void generateClass(ClassVisitor classVisitor) throws NoSuchMethodException {
            Method findInterfaceMethod = ReflectUtils.findInterfaceMethod(this.iface);
            Method method = this.targetClass.getMethod(this.methodName, findInterfaceMethod.getParameterTypes());
            if (!findInterfaceMethod.getReturnType().isAssignableFrom(method.getReturnType())) {
                throw new IllegalArgumentException("incompatible return types");
            }
            MethodInfo methodInfo = ReflectUtils.getMethodInfo(method);
            boolean isStatic = TypeUtils.isStatic(methodInfo.getModifiers());
            if ((this.target == null) ^ isStatic) {
                StringBuilder sb = new StringBuilder();
                sb.append("Static method ");
                sb.append(isStatic ? "not " : "");
                sb.append("expected");
                throw new IllegalArgumentException(sb.toString());
            }
            ClassEmitter classEmitter = new ClassEmitter(classVisitor);
            classEmitter.begin_class(46, 1, getClassName(), METHOD_DELEGATE, new Type[]{Type.getType(this.iface)}, Constants.SOURCE_FILE);
            classEmitter.declare_field(26, "eqMethod", Constants.TYPE_STRING, null);
            EmitUtils.null_constructor(classEmitter);
            CodeEmitter begin_method = EmitUtils.begin_method(classEmitter, ReflectUtils.getMethodInfo(this.iface.getDeclaredMethods()[0]), 1);
            begin_method.load_this();
            begin_method.super_getfield(ISKeyConstant.KAOQIN_KEY_INTENT_GET_GROUP_TARGET, Constants.TYPE_OBJECT);
            begin_method.checkcast(methodInfo.getClassInfo().getType());
            begin_method.load_args();
            begin_method.invoke(methodInfo);
            begin_method.return_value();
            begin_method.end_method();
            CodeEmitter begin_method2 = classEmitter.begin_method(1, NEW_INSTANCE, null);
            begin_method2.new_instance_this();
            begin_method2.dup();
            begin_method2.dup2();
            begin_method2.invoke_constructor_this();
            begin_method2.getfield("eqMethod");
            begin_method2.super_putfield("eqMethod", Constants.TYPE_STRING);
            begin_method2.load_arg(0);
            begin_method2.super_putfield(ISKeyConstant.KAOQIN_KEY_INTENT_GET_GROUP_TARGET, Constants.TYPE_OBJECT);
            begin_method2.return_value();
            begin_method2.end_method();
            CodeEmitter begin_static = classEmitter.begin_static();
            begin_static.push(methodInfo.getSignature().toString());
            begin_static.putfield("eqMethod");
            begin_static.return_value();
            begin_static.end_method();
            classEmitter.end_class();
        }
    }
}