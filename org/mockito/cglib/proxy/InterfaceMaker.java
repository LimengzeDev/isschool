package org.mockito.cglib.proxy;

import com.neutral.netsdk.NET_DVR_LOG_TYPE;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import org.mockito.asm.ClassVisitor;
import org.mockito.asm.Type;
import org.mockito.cglib.core.AbstractClassGenerator;
import org.mockito.cglib.core.ClassEmitter;
import org.mockito.cglib.core.Constants;
import org.mockito.cglib.core.ReflectUtils;
import org.mockito.cglib.core.Signature;

public class InterfaceMaker extends AbstractClassGenerator {
    private static final AbstractClassGenerator.Source SOURCE = new AbstractClassGenerator.Source(InterfaceMaker.class.getName());
    private Map signatures;

    @Override // org.mockito.cglib.core.AbstractClassGenerator
    protected Object firstInstance(Class cls) {
        return cls;
    }

    @Override // org.mockito.cglib.core.AbstractClassGenerator
    protected ClassLoader getDefaultClassLoader() {
        return null;
    }

    public InterfaceMaker() {
        super(SOURCE);
        this.signatures = new HashMap();
    }

    public void add(Signature signature, Type[] typeArr) {
        this.signatures.put(signature, typeArr);
    }

    public void add(Method method) {
        add(ReflectUtils.getSignature(method), ReflectUtils.getExceptionTypes(method));
    }

    public void add(Class cls) {
        Method[] methods;
        for (Method method : cls.getMethods()) {
            if (!method.getDeclaringClass().getName().equals("java.lang.Object")) {
                add(method);
            }
        }
    }

    public Class create() {
        setUseCache(false);
        return (Class) super.create(this);
    }

    @Override // org.mockito.cglib.core.AbstractClassGenerator
    protected Object nextInstance(Object obj) {
        throw new IllegalStateException("InterfaceMaker does not cache");
    }

    @Override // org.mockito.cglib.core.ClassGenerator
    public void generateClass(ClassVisitor classVisitor) throws Exception {
        ClassEmitter classEmitter = new ClassEmitter(classVisitor);
        classEmitter.begin_class(46, NET_DVR_LOG_TYPE.MINOR_SET_MULTI_MASTER, getClassName(), null, null, Constants.SOURCE_FILE);
        for (Signature signature : this.signatures.keySet()) {
            classEmitter.begin_method(1025, signature, (Type[]) this.signatures.get(signature)).end_method();
        }
        classEmitter.end_class();
    }
}