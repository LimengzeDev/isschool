package org.mockito.cglib.core;

import com.neutral.netsdk.NET_DVR_LOG_TYPE;
import java.lang.reflect.Method;
import org.mockito.asm.ClassVisitor;
import org.mockito.asm.Label;
import org.mockito.asm.Type;
import org.mockito.cglib.core.AbstractClassGenerator;

public abstract class KeyFactory {
    private static final Signature GET_NAME = TypeUtils.parseSignature("String getName()");
    private static final Signature GET_CLASS = TypeUtils.parseSignature("Class getClass()");
    private static final Signature HASH_CODE = TypeUtils.parseSignature("int hashCode()");
    private static final Signature EQUALS = TypeUtils.parseSignature("boolean equals(Object)");
    private static final Signature TO_STRING = TypeUtils.parseSignature("String toString()");
    private static final Signature APPEND_STRING = TypeUtils.parseSignature("StringBuffer append(String)");
    private static final Type KEY_FACTORY = TypeUtils.parseType("org.mockito.cglib.core.KeyFactory");
    private static final int[] PRIMES = {11, 73, 179, 331, NET_DVR_LOG_TYPE.MINOR_CUT_VIDEO_SOURCE, NET_DVR_LOG_TYPE.MINOR_REMOTE_CFG_WORK_HOT_SERVER, 1213, 1823, 2609, 3691, 5189, 7247, 10037, 13931, 19289, 26627, 36683, 50441, 69403, 95401, 131129, 180179, 247501, 340057, 467063, 641371, 880603, 1209107, 1660097, 2279161, 3129011, 4295723, 5897291, 8095873, 11114263, 15257791, 20946017, 28754629, 39474179, 54189869, 74391461, 102123817, 140194277, 192456917, 264202273, 362693231, 497900099, 683510293, 938313161, 1288102441, 1768288259};
    public static final Customizer CLASS_BY_NAME = new Customizer() { // from class: org.mockito.cglib.core.KeyFactory.1
        @Override // org.mockito.cglib.core.Customizer
        public void customize(CodeEmitter codeEmitter, Type type) {
            if (type.equals(Constants.TYPE_CLASS)) {
                codeEmitter.invoke_virtual(Constants.TYPE_CLASS, KeyFactory.GET_NAME);
            }
        }
    };
    public static final Customizer OBJECT_BY_CLASS = new Customizer() { // from class: org.mockito.cglib.core.KeyFactory.2
        @Override // org.mockito.cglib.core.Customizer
        public void customize(CodeEmitter codeEmitter, Type type) {
            codeEmitter.invoke_virtual(Constants.TYPE_OBJECT, KeyFactory.GET_CLASS);
        }
    };

    protected KeyFactory() {
    }

    public static KeyFactory create(Class cls) {
        return create(cls, null);
    }

    public static KeyFactory create(Class cls, Customizer customizer) {
        return create(cls.getClassLoader(), cls, customizer);
    }

    public static KeyFactory create(ClassLoader classLoader, Class cls, Customizer customizer) {
        Generator generator = new Generator();
        generator.setInterface(cls);
        generator.setCustomizer(customizer);
        generator.setClassLoader(classLoader);
        return generator.create();
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class Generator extends AbstractClassGenerator {
        private static final AbstractClassGenerator.Source SOURCE = new AbstractClassGenerator.Source(KeyFactory.class.getName());
        private int constant;
        private Customizer customizer;
        private Class keyInterface;
        private int multiplier;

        @Override // org.mockito.cglib.core.AbstractClassGenerator
        protected Object nextInstance(Object obj) {
            return obj;
        }

        public Generator() {
            super(SOURCE);
        }

        @Override // org.mockito.cglib.core.AbstractClassGenerator
        protected ClassLoader getDefaultClassLoader() {
            return this.keyInterface.getClassLoader();
        }

        public void setCustomizer(Customizer customizer) {
            this.customizer = customizer;
        }

        public void setInterface(Class cls) {
            this.keyInterface = cls;
        }

        public KeyFactory create() {
            setNamePrefix(this.keyInterface.getName());
            return (KeyFactory) super.create(this.keyInterface.getName());
        }

        public void setHashConstant(int i) {
            this.constant = i;
        }

        public void setHashMultiplier(int i) {
            this.multiplier = i;
        }

        @Override // org.mockito.cglib.core.AbstractClassGenerator
        protected Object firstInstance(Class cls) {
            return ReflectUtils.newInstance(cls);
        }

        @Override // org.mockito.cglib.core.ClassGenerator
        public void generateClass(ClassVisitor classVisitor) {
            ClassEmitter classEmitter = new ClassEmitter(classVisitor);
            Method findNewInstance = ReflectUtils.findNewInstance(this.keyInterface);
            if (!findNewInstance.getReturnType().equals(Object.class)) {
                throw new IllegalArgumentException("newInstance method must return Object");
            }
            Type[] types = TypeUtils.getTypes(findNewInstance.getParameterTypes());
            classEmitter.begin_class(46, 1, getClassName(), KeyFactory.KEY_FACTORY, new Type[]{Type.getType(this.keyInterface)}, Constants.SOURCE_FILE);
            EmitUtils.null_constructor(classEmitter);
            EmitUtils.factory_method(classEmitter, ReflectUtils.getSignature(findNewInstance));
            CodeEmitter begin_method = classEmitter.begin_method(1, TypeUtils.parseConstructor(types), null);
            begin_method.load_this();
            begin_method.super_invoke_constructor();
            begin_method.load_this();
            int i = 0;
            for (int i2 = 0; i2 < types.length; i2++) {
                i += types[i2].hashCode();
                classEmitter.declare_field(18, getFieldName(i2), types[i2], null);
                begin_method.dup();
                begin_method.load_arg(i2);
                begin_method.putfield(getFieldName(i2));
            }
            begin_method.return_value();
            begin_method.end_method();
            CodeEmitter begin_method2 = classEmitter.begin_method(1, KeyFactory.HASH_CODE, null);
            int i3 = this.constant;
            if (i3 == 0) {
                i3 = KeyFactory.PRIMES[Math.abs(i) % KeyFactory.PRIMES.length];
            }
            int i4 = this.multiplier;
            if (i4 == 0) {
                i4 = KeyFactory.PRIMES[Math.abs(i * 13) % KeyFactory.PRIMES.length];
            }
            begin_method2.push(i3);
            for (int i5 = 0; i5 < types.length; i5++) {
                begin_method2.load_this();
                begin_method2.getfield(getFieldName(i5));
                EmitUtils.hash_code(begin_method2, types[i5], i4, this.customizer);
            }
            begin_method2.return_value();
            begin_method2.end_method();
            CodeEmitter begin_method3 = classEmitter.begin_method(1, KeyFactory.EQUALS, null);
            Label make_label = begin_method3.make_label();
            begin_method3.load_arg(0);
            begin_method3.instance_of_this();
            begin_method3.if_jump(153, make_label);
            for (int i6 = 0; i6 < types.length; i6++) {
                begin_method3.load_this();
                begin_method3.getfield(getFieldName(i6));
                begin_method3.load_arg(0);
                begin_method3.checkcast_this();
                begin_method3.getfield(getFieldName(i6));
                EmitUtils.not_equals(begin_method3, types[i6], make_label, this.customizer);
            }
            begin_method3.push(1);
            begin_method3.return_value();
            begin_method3.mark(make_label);
            begin_method3.push(0);
            begin_method3.return_value();
            begin_method3.end_method();
            CodeEmitter begin_method4 = classEmitter.begin_method(1, KeyFactory.TO_STRING, null);
            begin_method4.new_instance(Constants.TYPE_STRING_BUFFER);
            begin_method4.dup();
            begin_method4.invoke_constructor(Constants.TYPE_STRING_BUFFER);
            for (int i7 = 0; i7 < types.length; i7++) {
                if (i7 > 0) {
                    begin_method4.push(", ");
                    begin_method4.invoke_virtual(Constants.TYPE_STRING_BUFFER, KeyFactory.APPEND_STRING);
                }
                begin_method4.load_this();
                begin_method4.getfield(getFieldName(i7));
                EmitUtils.append_string(begin_method4, types[i7], EmitUtils.DEFAULT_DELIMITERS, this.customizer);
            }
            begin_method4.invoke_virtual(Constants.TYPE_STRING_BUFFER, KeyFactory.TO_STRING);
            begin_method4.return_value();
            begin_method4.end_method();
            classEmitter.end_class();
        }

        private String getFieldName(int i) {
            return "FIELD_" + i;
        }
    }
}