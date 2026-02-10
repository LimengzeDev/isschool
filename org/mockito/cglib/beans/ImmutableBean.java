package org.mockito.cglib.beans;

import java.beans.PropertyDescriptor;
import java.lang.reflect.Method;
import org.mockito.asm.ClassVisitor;
import org.mockito.asm.Type;
import org.mockito.cglib.core.AbstractClassGenerator;
import org.mockito.cglib.core.ClassEmitter;
import org.mockito.cglib.core.CodeEmitter;
import org.mockito.cglib.core.Constants;
import org.mockito.cglib.core.EmitUtils;
import org.mockito.cglib.core.MethodInfo;
import org.mockito.cglib.core.ReflectUtils;
import org.mockito.cglib.core.Signature;
import org.mockito.cglib.core.TypeUtils;

public class ImmutableBean {
    private static final String FIELD_NAME = "CGLIB$RWBean";
    private static final Type ILLEGAL_STATE_EXCEPTION = TypeUtils.parseType("IllegalStateException");
    private static final Signature CSTRUCT_OBJECT = TypeUtils.parseConstructor("Object");
    private static final Class[] OBJECT_CLASSES = {Object.class};

    private ImmutableBean() {
    }

    public static Object create(Object obj) {
        Generator generator = new Generator();
        generator.setBean(obj);
        return generator.create();
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class Generator extends AbstractClassGenerator {
        private static final AbstractClassGenerator.Source SOURCE = new AbstractClassGenerator.Source(ImmutableBean.class.getName());
        private Object bean;
        private Class target;

        public Generator() {
            super(SOURCE);
        }

        public void setBean(Object obj) {
            this.bean = obj;
            this.target = obj.getClass();
        }

        @Override // org.mockito.cglib.core.AbstractClassGenerator
        protected ClassLoader getDefaultClassLoader() {
            return this.target.getClassLoader();
        }

        public Object create() {
            String name = this.target.getName();
            setNamePrefix(name);
            return super.create(name);
        }

        @Override // org.mockito.cglib.core.ClassGenerator
        public void generateClass(ClassVisitor classVisitor) {
            Type type = Type.getType(this.target);
            ClassEmitter classEmitter = new ClassEmitter(classVisitor);
            classEmitter.begin_class(46, 1, getClassName(), type, null, Constants.SOURCE_FILE);
            classEmitter.declare_field(18, ImmutableBean.FIELD_NAME, type, null);
            CodeEmitter begin_method = classEmitter.begin_method(1, ImmutableBean.CSTRUCT_OBJECT, null);
            begin_method.load_this();
            begin_method.super_invoke_constructor();
            begin_method.load_this();
            begin_method.load_arg(0);
            begin_method.checkcast(type);
            begin_method.putfield(ImmutableBean.FIELD_NAME);
            begin_method.return_value();
            begin_method.end_method();
            PropertyDescriptor[] beanProperties = ReflectUtils.getBeanProperties(this.target);
            Method[] propertyMethods = ReflectUtils.getPropertyMethods(beanProperties, true, false);
            Method[] propertyMethods2 = ReflectUtils.getPropertyMethods(beanProperties, false, true);
            for (Method method : propertyMethods) {
                MethodInfo methodInfo = ReflectUtils.getMethodInfo(method);
                CodeEmitter begin_method2 = EmitUtils.begin_method(classEmitter, methodInfo, 1);
                begin_method2.load_this();
                begin_method2.getfield(ImmutableBean.FIELD_NAME);
                begin_method2.invoke(methodInfo);
                begin_method2.return_value();
                begin_method2.end_method();
            }
            for (Method method2 : propertyMethods2) {
                CodeEmitter begin_method3 = EmitUtils.begin_method(classEmitter, ReflectUtils.getMethodInfo(method2), 1);
                begin_method3.throw_exception(ImmutableBean.ILLEGAL_STATE_EXCEPTION, "Bean is immutable");
                begin_method3.end_method();
            }
            classEmitter.end_class();
        }

        @Override // org.mockito.cglib.core.AbstractClassGenerator
        protected Object firstInstance(Class cls) {
            return ReflectUtils.newInstance(cls, ImmutableBean.OBJECT_CLASSES, new Object[]{this.bean});
        }

        @Override // org.mockito.cglib.core.AbstractClassGenerator
        protected Object nextInstance(Object obj) {
            return firstInstance(obj.getClass());
        }
    }
}