package org.mockito.cglib.reflect;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.mockito.asm.ClassVisitor;
import org.mockito.asm.Type;
import org.mockito.cglib.core.AbstractClassGenerator;
import org.mockito.cglib.core.ClassEmitter;
import org.mockito.cglib.core.CodeEmitter;
import org.mockito.cglib.core.Constants;
import org.mockito.cglib.core.EmitUtils;
import org.mockito.cglib.core.Local;
import org.mockito.cglib.core.MethodInfo;
import org.mockito.cglib.core.ProcessArrayCallback;
import org.mockito.cglib.core.ReflectUtils;
import org.mockito.cglib.core.Signature;
import org.mockito.cglib.core.TypeUtils;

public abstract class MulticastDelegate implements Cloneable {
    protected Object[] targets = new Object[0];

    public abstract MulticastDelegate add(Object obj);

    public abstract MulticastDelegate newInstance();

    protected MulticastDelegate() {
    }

    public List getTargets() {
        return new ArrayList(Arrays.asList(this.targets));
    }

    protected MulticastDelegate addHelper(Object obj) {
        MulticastDelegate newInstance = newInstance();
        Object[] objArr = new Object[this.targets.length + 1];
        newInstance.targets = objArr;
        Object[] objArr2 = this.targets;
        System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
        newInstance.targets[this.targets.length] = obj;
        return newInstance;
    }

    public MulticastDelegate remove(Object obj) {
        Object[] objArr;
        for (int length = this.targets.length - 1; length >= 0; length--) {
            if (this.targets[length].equals(obj)) {
                MulticastDelegate newInstance = newInstance();
                Object[] objArr2 = new Object[this.targets.length - 1];
                newInstance.targets = objArr2;
                System.arraycopy(this.targets, 0, objArr2, 0, length);
                System.arraycopy(this.targets, length + 1, newInstance.targets, length, (objArr.length - length) - 1);
                return newInstance;
            }
        }
        return this;
    }

    public static MulticastDelegate create(Class cls) {
        Generator generator = new Generator();
        generator.setInterface(cls);
        return generator.create();
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class Generator extends AbstractClassGenerator {
        private static final Signature ADD_DELEGATE;
        private static final Signature ADD_HELPER;
        private static final Type MULTICAST_DELEGATE;
        private static final Signature NEW_INSTANCE;
        private static final AbstractClassGenerator.Source SOURCE = new AbstractClassGenerator.Source(MulticastDelegate.class.getName());
        private Class iface;

        static {
            Type parseType = TypeUtils.parseType("org.mockito.cglib.reflect.MulticastDelegate");
            MULTICAST_DELEGATE = parseType;
            NEW_INSTANCE = new Signature("newInstance", parseType, new Type[0]);
            ADD_DELEGATE = new Signature("add", parseType, new Type[]{Constants.TYPE_OBJECT});
            ADD_HELPER = new Signature("addHelper", parseType, new Type[]{Constants.TYPE_OBJECT});
        }

        public Generator() {
            super(SOURCE);
        }

        @Override // org.mockito.cglib.core.AbstractClassGenerator
        protected ClassLoader getDefaultClassLoader() {
            return this.iface.getClassLoader();
        }

        public void setInterface(Class cls) {
            this.iface = cls;
        }

        public MulticastDelegate create() {
            setNamePrefix(MulticastDelegate.class.getName());
            return (MulticastDelegate) super.create(this.iface.getName());
        }

        @Override // org.mockito.cglib.core.ClassGenerator
        public void generateClass(ClassVisitor classVisitor) {
            MethodInfo methodInfo = ReflectUtils.getMethodInfo(ReflectUtils.findInterfaceMethod(this.iface));
            ClassEmitter classEmitter = new ClassEmitter(classVisitor);
            classEmitter.begin_class(46, 1, getClassName(), MULTICAST_DELEGATE, new Type[]{Type.getType(this.iface)}, Constants.SOURCE_FILE);
            EmitUtils.null_constructor(classEmitter);
            emitProxy(classEmitter, methodInfo);
            CodeEmitter begin_method = classEmitter.begin_method(1, NEW_INSTANCE, null);
            begin_method.new_instance_this();
            begin_method.dup();
            begin_method.invoke_constructor_this();
            begin_method.return_value();
            begin_method.end_method();
            CodeEmitter begin_method2 = classEmitter.begin_method(1, ADD_DELEGATE, null);
            begin_method2.load_this();
            begin_method2.load_arg(0);
            begin_method2.checkcast(Type.getType(this.iface));
            begin_method2.invoke_virtual_this(ADD_HELPER);
            begin_method2.return_value();
            begin_method2.end_method();
            classEmitter.end_class();
        }

        private void emitProxy(ClassEmitter classEmitter, final MethodInfo methodInfo) {
            final CodeEmitter begin_method = EmitUtils.begin_method(classEmitter, methodInfo, 1);
            Type returnType = methodInfo.getSignature().getReturnType();
            boolean z = returnType != Type.VOID_TYPE;
            Local local = null;
            if (z) {
                local = begin_method.make_local(returnType);
                begin_method.zero_or_null(returnType);
                begin_method.store_local(local);
            }
            final Local local2 = local;
            begin_method.load_this();
            begin_method.super_getfield("targets", Constants.TYPE_OBJECT_ARRAY);
            final boolean z2 = z;
            EmitUtils.process_array(begin_method, Constants.TYPE_OBJECT_ARRAY, new ProcessArrayCallback() { // from class: org.mockito.cglib.reflect.MulticastDelegate.Generator.1
                @Override // org.mockito.cglib.core.ProcessArrayCallback
                public void processElement(Type type) {
                    begin_method.checkcast(Type.getType(Generator.this.iface));
                    begin_method.load_args();
                    begin_method.invoke(methodInfo);
                    if (z2) {
                        begin_method.store_local(local2);
                    }
                }
            });
            if (z) {
                begin_method.load_local(local2);
            }
            begin_method.return_value();
            begin_method.end_method();
        }

        @Override // org.mockito.cglib.core.AbstractClassGenerator
        protected Object firstInstance(Class cls) {
            return ((MulticastDelegate) ReflectUtils.newInstance(cls)).newInstance();
        }

        @Override // org.mockito.cglib.core.AbstractClassGenerator
        protected Object nextInstance(Object obj) {
            return ((MulticastDelegate) obj).newInstance();
        }
    }
}