package org.mockito.cglib.proxy;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.mockito.asm.ClassVisitor;
import org.mockito.asm.Label;
import org.mockito.asm.Type;
import org.mockito.cglib.core.AbstractClassGenerator;
import org.mockito.cglib.core.ClassEmitter;
import org.mockito.cglib.core.CodeEmitter;
import org.mockito.cglib.core.CodeGenerationException;
import org.mockito.cglib.core.CollectionUtils;
import org.mockito.cglib.core.Constants;
import org.mockito.cglib.core.DuplicatesPredicate;
import org.mockito.cglib.core.EmitUtils;
import org.mockito.cglib.core.KeyFactory;
import org.mockito.cglib.core.Local;
import org.mockito.cglib.core.MethodInfo;
import org.mockito.cglib.core.MethodInfoTransformer;
import org.mockito.cglib.core.MethodWrapper;
import org.mockito.cglib.core.ObjectSwitchCallback;
import org.mockito.cglib.core.ProcessSwitchCallback;
import org.mockito.cglib.core.ReflectUtils;
import org.mockito.cglib.core.RejectModifierPredicate;
import org.mockito.cglib.core.Signature;
import org.mockito.cglib.core.Transformer;
import org.mockito.cglib.core.TypeUtils;
import org.mockito.cglib.core.VisibilityPredicate;
import org.mockito.cglib.proxy.CallbackGenerator;

public class Enhancer extends AbstractClassGenerator {
    private static final Signature BIND_CALLBACKS;
    private static final String BOUND_FIELD = "CGLIB$BOUND";
    private static final Type CALLBACK;
    private static final Type CALLBACK_ARRAY;
    private static final String CONSTRUCTED_FIELD = "CGLIB$CONSTRUCTED";
    private static final Signature CSTRUCT_NULL;
    private static final Signature GET_CALLBACK;
    private static final Signature GET_CALLBACKS;
    private static final Signature MULTIARG_NEW_INSTANCE;
    private static final Signature NEW_INSTANCE;
    private static final Signature SET_CALLBACK;
    private static final Signature SET_CALLBACKS;
    private static final Signature SET_STATIC_CALLBACKS;
    private static final String SET_STATIC_CALLBACKS_NAME = "CGLIB$SET_STATIC_CALLBACKS";
    private static final Signature SET_THREAD_CALLBACKS;
    private static final String SET_THREAD_CALLBACKS_NAME = "CGLIB$SET_THREAD_CALLBACKS";
    private static final Signature SINGLE_NEW_INSTANCE;
    private static final String STATIC_CALLBACKS_FIELD = "CGLIB$STATIC_CALLBACKS";
    private static final String THREAD_CALLBACKS_FIELD = "CGLIB$THREAD_CALLBACKS";
    private static final Signature THREAD_LOCAL_GET;
    private static final Signature THREAD_LOCAL_SET;
    private Class[] argumentTypes;
    private Object[] arguments;
    private Type[] callbackTypes;
    private Callback[] callbacks;
    private boolean classOnly;
    private CallbackFilter filter;
    private boolean interceptDuringConstruction;
    private Class[] interfaces;
    private Long serialVersionUID;
    private Class superclass;
    private boolean useFactory;
    private static final CallbackFilter ALL_ZERO = new CallbackFilter() { // from class: org.mockito.cglib.proxy.Enhancer.1
        @Override // org.mockito.cglib.proxy.CallbackFilter
        public int accept(Method method) {
            return 0;
        }
    };
    private static final AbstractClassGenerator.Source SOURCE = new AbstractClassGenerator.Source(Enhancer.class.getName());
    private static final EnhancerKey KEY_FACTORY = (EnhancerKey) KeyFactory.create(EnhancerKey.class);
    private static final Type FACTORY = TypeUtils.parseType("org.mockito.cglib.proxy.Factory");
    private static final Type ILLEGAL_STATE_EXCEPTION = TypeUtils.parseType("IllegalStateException");
    private static final Type ILLEGAL_ARGUMENT_EXCEPTION = TypeUtils.parseType("IllegalArgumentException");
    private static final Type THREAD_LOCAL = TypeUtils.parseType("ThreadLocal");

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface EnhancerKey {
        Object newInstance(String str, String[] strArr, CallbackFilter callbackFilter, Type[] typeArr, boolean z, boolean z2, Long l);
    }

    static {
        Type parseType = TypeUtils.parseType("org.mockito.cglib.proxy.Callback");
        CALLBACK = parseType;
        Type type = Type.getType(Callback[].class);
        CALLBACK_ARRAY = type;
        CSTRUCT_NULL = TypeUtils.parseConstructor("");
        SET_THREAD_CALLBACKS = new Signature(SET_THREAD_CALLBACKS_NAME, Type.VOID_TYPE, new Type[]{type});
        SET_STATIC_CALLBACKS = new Signature(SET_STATIC_CALLBACKS_NAME, Type.VOID_TYPE, new Type[]{type});
        NEW_INSTANCE = new Signature("newInstance", Constants.TYPE_OBJECT, new Type[]{type});
        MULTIARG_NEW_INSTANCE = new Signature("newInstance", Constants.TYPE_OBJECT, new Type[]{Constants.TYPE_CLASS_ARRAY, Constants.TYPE_OBJECT_ARRAY, type});
        SINGLE_NEW_INSTANCE = new Signature("newInstance", Constants.TYPE_OBJECT, new Type[]{parseType});
        SET_CALLBACK = new Signature("setCallback", Type.VOID_TYPE, new Type[]{Type.INT_TYPE, parseType});
        GET_CALLBACK = new Signature("getCallback", parseType, new Type[]{Type.INT_TYPE});
        SET_CALLBACKS = new Signature("setCallbacks", Type.VOID_TYPE, new Type[]{type});
        GET_CALLBACKS = new Signature("getCallbacks", type, new Type[0]);
        THREAD_LOCAL_GET = TypeUtils.parseSignature("Object get()");
        THREAD_LOCAL_SET = TypeUtils.parseSignature("void set(Object)");
        BIND_CALLBACKS = TypeUtils.parseSignature("void CGLIB$BIND_CALLBACKS(Object)");
    }

    public Enhancer() {
        super(SOURCE);
        this.useFactory = true;
        this.interceptDuringConstruction = true;
    }

    public void setSuperclass(Class cls) {
        if (cls != null && cls.isInterface()) {
            setInterfaces(new Class[]{cls});
        } else if (cls != null && cls.equals(Object.class)) {
            this.superclass = null;
        } else {
            this.superclass = cls;
        }
    }

    public void setInterfaces(Class[] clsArr) {
        this.interfaces = clsArr;
    }

    public void setCallbackFilter(CallbackFilter callbackFilter) {
        this.filter = callbackFilter;
    }

    public void setCallback(Callback callback) {
        setCallbacks(new Callback[]{callback});
    }

    public void setCallbacks(Callback[] callbackArr) {
        if (callbackArr != null && callbackArr.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty");
        }
        this.callbacks = callbackArr;
    }

    public void setUseFactory(boolean z) {
        this.useFactory = z;
    }

    public void setInterceptDuringConstruction(boolean z) {
        this.interceptDuringConstruction = z;
    }

    public void setCallbackType(Class cls) {
        setCallbackTypes(new Class[]{cls});
    }

    public void setCallbackTypes(Class[] clsArr) {
        if (clsArr != null && clsArr.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty");
        }
        this.callbackTypes = CallbackInfo.determineTypes(clsArr);
    }

    public Object create() {
        this.classOnly = false;
        this.argumentTypes = null;
        return createHelper();
    }

    public Object create(Class[] clsArr, Object[] objArr) {
        this.classOnly = false;
        if (clsArr == null || objArr == null || clsArr.length != objArr.length) {
            throw new IllegalArgumentException("Arguments must be non-null and of equal length");
        }
        this.argumentTypes = clsArr;
        this.arguments = objArr;
        return createHelper();
    }

    public Class createClass() {
        this.classOnly = true;
        return (Class) createHelper();
    }

    public void setSerialVersionUID(Long l) {
        this.serialVersionUID = l;
    }

    private void validate() {
        Type[] typeArr;
        boolean z = this.classOnly;
        Callback[] callbackArr = this.callbacks;
        int i = 0;
        if ((callbackArr == null) ^ z) {
            if (z) {
                throw new IllegalStateException("createClass does not accept callbacks");
            }
            throw new IllegalStateException("Callbacks are required");
        } else if (z && this.callbackTypes == null) {
            throw new IllegalStateException("Callback types are required");
        } else {
            if (callbackArr == null || (typeArr = this.callbackTypes) == null) {
                if (callbackArr != null) {
                    this.callbackTypes = CallbackInfo.determineTypes(callbackArr);
                }
            } else if (callbackArr.length != typeArr.length) {
                throw new IllegalStateException("Lengths of callback and callback types array must be the same");
            } else {
                Type[] determineTypes = CallbackInfo.determineTypes(callbackArr);
                for (int i2 = 0; i2 < determineTypes.length; i2++) {
                    if (!determineTypes[i2].equals(this.callbackTypes[i2])) {
                        throw new IllegalStateException("Callback " + determineTypes[i2] + " is not assignable to " + this.callbackTypes[i2]);
                    }
                }
            }
            if (this.filter == null) {
                if (this.callbackTypes.length > 1) {
                    throw new IllegalStateException("Multiple callback types possible but no filter specified");
                }
                this.filter = ALL_ZERO;
            }
            if (this.interfaces == null) {
                return;
            }
            while (true) {
                Class[] clsArr = this.interfaces;
                if (i >= clsArr.length) {
                    return;
                }
                if (clsArr[i] == null) {
                    throw new IllegalStateException("Interfaces cannot be null");
                }
                if (!clsArr[i].isInterface()) {
                    throw new IllegalStateException(this.interfaces[i] + " is not an interface");
                }
                i++;
            }
        }
    }

    private Object createHelper() {
        validate();
        Class cls = this.superclass;
        if (cls != null) {
            setNamePrefix(cls.getName());
        } else {
            Class[] clsArr = this.interfaces;
            if (clsArr != null) {
                setNamePrefix(clsArr[ReflectUtils.findPackageProtected(clsArr)].getName());
            }
        }
        EnhancerKey enhancerKey = KEY_FACTORY;
        Class cls2 = this.superclass;
        return super.create(enhancerKey.newInstance(cls2 != null ? cls2.getName() : null, ReflectUtils.getNames(this.interfaces), this.filter, this.callbackTypes, this.useFactory, this.interceptDuringConstruction, this.serialVersionUID));
    }

    @Override // org.mockito.cglib.core.AbstractClassGenerator
    protected ClassLoader getDefaultClassLoader() {
        Class cls = this.superclass;
        if (cls != null) {
            return cls.getClassLoader();
        }
        Class[] clsArr = this.interfaces;
        if (clsArr != null) {
            return clsArr[0].getClassLoader();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Signature rename(Signature signature, int i) {
        return new Signature("CGLIB$" + signature.getName() + "$" + i, signature.getDescriptor());
    }

    public static void getMethods(Class cls, Class[] clsArr, List list) {
        getMethods(cls, clsArr, list, null, null);
    }

    private static void getMethods(Class cls, Class[] clsArr, List list, List list2, Set set) {
        ReflectUtils.addAllMethods(cls, list);
        List list3 = list2 != null ? list2 : list;
        if (clsArr != null) {
            for (int i = 0; i < clsArr.length; i++) {
                if (clsArr[i] != Factory.class) {
                    ReflectUtils.addAllMethods(clsArr[i], list3);
                }
            }
        }
        if (list2 != null) {
            if (set != null) {
                set.addAll(MethodWrapper.createSet(list2));
            }
            list.addAll(list2);
        }
        CollectionUtils.filter(list, new RejectModifierPredicate(8));
        CollectionUtils.filter(list, new VisibilityPredicate(cls, true));
        CollectionUtils.filter(list, new DuplicatesPredicate());
        CollectionUtils.filter(list, new RejectModifierPredicate(16));
    }

    @Override // org.mockito.cglib.core.ClassGenerator
    public void generateClass(ClassVisitor classVisitor) throws Exception {
        Class<Object> cls = this.superclass;
        if (cls == null) {
            cls = Object.class;
        }
        if (TypeUtils.isFinal(cls.getModifiers())) {
            throw new IllegalArgumentException("Cannot subclass final class " + cls);
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(cls.getDeclaredConstructors()));
        filterConstructors(cls, arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        final HashSet hashSet = new HashSet();
        getMethods(cls, this.interfaces, arrayList2, arrayList3, hashSet);
        List transform = CollectionUtils.transform(arrayList2, new Transformer() { // from class: org.mockito.cglib.proxy.Enhancer.2
            @Override // org.mockito.cglib.core.Transformer
            public Object transform(Object obj) {
                Method method = (Method) obj;
                int modifiers = (method.getModifiers() & (-1025) & (-257) & (-33)) | 16;
                if (hashSet.contains(MethodWrapper.create(method))) {
                    modifiers = (modifiers & (-5)) | 1;
                }
                return ReflectUtils.getMethodInfo(method, modifiers);
            }
        });
        ClassEmitter classEmitter = new ClassEmitter(classVisitor);
        classEmitter.begin_class(46, 1, getClassName(), Type.getType(cls), this.useFactory ? TypeUtils.add(TypeUtils.getTypes(this.interfaces), FACTORY) : TypeUtils.getTypes(this.interfaces), Constants.SOURCE_FILE);
        List transform2 = CollectionUtils.transform(arrayList, MethodInfoTransformer.getInstance());
        classEmitter.declare_field(2, BOUND_FIELD, Type.BOOLEAN_TYPE, null);
        if (!this.interceptDuringConstruction) {
            classEmitter.declare_field(2, CONSTRUCTED_FIELD, Type.BOOLEAN_TYPE, null);
        }
        classEmitter.declare_field(26, THREAD_CALLBACKS_FIELD, THREAD_LOCAL, null);
        classEmitter.declare_field(26, STATIC_CALLBACKS_FIELD, CALLBACK_ARRAY, null);
        if (this.serialVersionUID != null) {
            classEmitter.declare_field(26, Constants.SUID_FIELD_NAME, Type.LONG_TYPE, this.serialVersionUID);
        }
        for (int i = 0; i < this.callbackTypes.length; i++) {
            classEmitter.declare_field(2, getCallbackField(i), this.callbackTypes[i], null);
        }
        emitMethods(classEmitter, transform, arrayList2);
        emitConstructors(classEmitter, transform2);
        emitSetThreadCallbacks(classEmitter);
        emitSetStaticCallbacks(classEmitter);
        emitBindCallbacks(classEmitter);
        if (this.useFactory) {
            int[] callbackKeys = getCallbackKeys();
            emitNewInstanceCallbacks(classEmitter);
            emitNewInstanceCallback(classEmitter);
            emitNewInstanceMultiarg(classEmitter, transform2);
            emitGetCallback(classEmitter, callbackKeys);
            emitSetCallback(classEmitter, callbackKeys);
            emitGetCallbacks(classEmitter);
            emitSetCallbacks(classEmitter);
        }
        classEmitter.end_class();
    }

    protected void filterConstructors(Class cls, List list) {
        CollectionUtils.filter(list, new VisibilityPredicate(cls, true));
        if (list.size() != 0) {
            return;
        }
        throw new IllegalArgumentException("No visible constructors in " + cls);
    }

    @Override // org.mockito.cglib.core.AbstractClassGenerator
    protected Object firstInstance(Class cls) throws Exception {
        return this.classOnly ? cls : createUsingReflection(cls);
    }

    @Override // org.mockito.cglib.core.AbstractClassGenerator
    protected Object nextInstance(Object obj) {
        Class<?> cls = obj instanceof Class ? (Class) obj : obj.getClass();
        if (this.classOnly) {
            return cls;
        }
        if (obj instanceof Factory) {
            Class[] clsArr = this.argumentTypes;
            if (clsArr != null) {
                return ((Factory) obj).newInstance(clsArr, this.arguments, this.callbacks);
            }
            return ((Factory) obj).newInstance(this.callbacks);
        }
        return createUsingReflection(cls);
    }

    public static void registerCallbacks(Class cls, Callback[] callbackArr) {
        setThreadCallbacks(cls, callbackArr);
    }

    public static void registerStaticCallbacks(Class cls, Callback[] callbackArr) {
        setCallbacksHelper(cls, callbackArr, SET_STATIC_CALLBACKS_NAME);
    }

    public static boolean isEnhanced(Class cls) {
        try {
            getCallbacksSetter(cls, SET_THREAD_CALLBACKS_NAME);
            return true;
        } catch (NoSuchMethodException unused) {
            return false;
        }
    }

    private static void setThreadCallbacks(Class cls, Callback[] callbackArr) {
        setCallbacksHelper(cls, callbackArr, SET_THREAD_CALLBACKS_NAME);
    }

    private static void setCallbacksHelper(Class cls, Callback[] callbackArr, String str) {
        try {
            getCallbacksSetter(cls, str).invoke(null, callbackArr);
        } catch (IllegalAccessException e) {
            throw new CodeGenerationException(e);
        } catch (NoSuchMethodException unused) {
            throw new IllegalArgumentException(cls + " is not an enhanced class");
        } catch (InvocationTargetException e2) {
            throw new CodeGenerationException(e2);
        }
    }

    private static Method getCallbacksSetter(Class cls, String str) throws NoSuchMethodException {
        return cls.getDeclaredMethod(str, Callback[].class);
    }

    private Object createUsingReflection(Class cls) {
        setThreadCallbacks(cls, this.callbacks);
        try {
            Class[] clsArr = this.argumentTypes;
            if (clsArr != null) {
                return ReflectUtils.newInstance(cls, clsArr, this.arguments);
            }
            return ReflectUtils.newInstance(cls);
        } finally {
            setThreadCallbacks(cls, null);
        }
    }

    public static Object create(Class cls, Callback callback) {
        Enhancer enhancer = new Enhancer();
        enhancer.setSuperclass(cls);
        enhancer.setCallback(callback);
        return enhancer.create();
    }

    public static Object create(Class cls, Class[] clsArr, Callback callback) {
        Enhancer enhancer = new Enhancer();
        enhancer.setSuperclass(cls);
        enhancer.setInterfaces(clsArr);
        enhancer.setCallback(callback);
        return enhancer.create();
    }

    public static Object create(Class cls, Class[] clsArr, CallbackFilter callbackFilter, Callback[] callbackArr) {
        Enhancer enhancer = new Enhancer();
        enhancer.setSuperclass(cls);
        enhancer.setInterfaces(clsArr);
        enhancer.setCallbackFilter(callbackFilter);
        enhancer.setCallbacks(callbackArr);
        return enhancer.create();
    }

    private void emitConstructors(ClassEmitter classEmitter, List list) {
        Iterator it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            MethodInfo methodInfo = (MethodInfo) it.next();
            CodeEmitter begin_method = EmitUtils.begin_method(classEmitter, methodInfo, 1);
            begin_method.load_this();
            begin_method.dup();
            begin_method.load_args();
            Signature signature = methodInfo.getSignature();
            z = z || signature.getDescriptor().equals("()V");
            begin_method.super_invoke_constructor(signature);
            begin_method.invoke_static_this(BIND_CALLBACKS);
            if (!this.interceptDuringConstruction) {
                begin_method.load_this();
                begin_method.push(1);
                begin_method.putfield(CONSTRUCTED_FIELD);
            }
            begin_method.return_value();
            begin_method.end_method();
        }
        if (!this.classOnly && !z && this.arguments == null) {
            throw new IllegalArgumentException("Superclass has no null constructors but no arguments were given");
        }
    }

    private int[] getCallbackKeys() {
        int[] iArr = new int[this.callbackTypes.length];
        for (int i = 0; i < this.callbackTypes.length; i++) {
            iArr[i] = i;
        }
        return iArr;
    }

    private void emitGetCallback(ClassEmitter classEmitter, int[] iArr) {
        final CodeEmitter begin_method = classEmitter.begin_method(1, GET_CALLBACK, null);
        begin_method.load_this();
        begin_method.invoke_static_this(BIND_CALLBACKS);
        begin_method.load_this();
        begin_method.load_arg(0);
        begin_method.process_switch(iArr, new ProcessSwitchCallback() { // from class: org.mockito.cglib.proxy.Enhancer.3
            @Override // org.mockito.cglib.core.ProcessSwitchCallback
            public void processCase(int i, Label label) {
                begin_method.getfield(Enhancer.getCallbackField(i));
                begin_method.goTo(label);
            }

            @Override // org.mockito.cglib.core.ProcessSwitchCallback
            public void processDefault() {
                begin_method.pop();
                begin_method.aconst_null();
            }
        });
        begin_method.return_value();
        begin_method.end_method();
    }

    private void emitSetCallback(ClassEmitter classEmitter, int[] iArr) {
        final CodeEmitter begin_method = classEmitter.begin_method(1, SET_CALLBACK, null);
        begin_method.load_arg(0);
        begin_method.process_switch(iArr, new ProcessSwitchCallback() { // from class: org.mockito.cglib.proxy.Enhancer.4
            @Override // org.mockito.cglib.core.ProcessSwitchCallback
            public void processDefault() {
            }

            @Override // org.mockito.cglib.core.ProcessSwitchCallback
            public void processCase(int i, Label label) {
                begin_method.load_this();
                begin_method.load_arg(1);
                begin_method.checkcast(Enhancer.this.callbackTypes[i]);
                begin_method.putfield(Enhancer.getCallbackField(i));
                begin_method.goTo(label);
            }
        });
        begin_method.return_value();
        begin_method.end_method();
    }

    private void emitSetCallbacks(ClassEmitter classEmitter) {
        CodeEmitter begin_method = classEmitter.begin_method(1, SET_CALLBACKS, null);
        begin_method.load_this();
        begin_method.load_arg(0);
        for (int i = 0; i < this.callbackTypes.length; i++) {
            begin_method.dup2();
            begin_method.aaload(i);
            begin_method.checkcast(this.callbackTypes[i]);
            begin_method.putfield(getCallbackField(i));
        }
        begin_method.return_value();
        begin_method.end_method();
    }

    private void emitGetCallbacks(ClassEmitter classEmitter) {
        CodeEmitter begin_method = classEmitter.begin_method(1, GET_CALLBACKS, null);
        begin_method.load_this();
        begin_method.invoke_static_this(BIND_CALLBACKS);
        begin_method.load_this();
        begin_method.push(this.callbackTypes.length);
        begin_method.newarray(CALLBACK);
        for (int i = 0; i < this.callbackTypes.length; i++) {
            begin_method.dup();
            begin_method.push(i);
            begin_method.load_this();
            begin_method.getfield(getCallbackField(i));
            begin_method.aastore();
        }
        begin_method.return_value();
        begin_method.end_method();
    }

    private void emitNewInstanceCallbacks(ClassEmitter classEmitter) {
        CodeEmitter begin_method = classEmitter.begin_method(1, NEW_INSTANCE, null);
        begin_method.load_arg(0);
        begin_method.invoke_static_this(SET_THREAD_CALLBACKS);
        emitCommonNewInstance(begin_method);
    }

    private void emitCommonNewInstance(CodeEmitter codeEmitter) {
        codeEmitter.new_instance_this();
        codeEmitter.dup();
        codeEmitter.invoke_constructor_this();
        codeEmitter.aconst_null();
        codeEmitter.invoke_static_this(SET_THREAD_CALLBACKS);
        codeEmitter.return_value();
        codeEmitter.end_method();
    }

    private void emitNewInstanceCallback(ClassEmitter classEmitter) {
        CodeEmitter begin_method = classEmitter.begin_method(1, SINGLE_NEW_INSTANCE, null);
        int length = this.callbackTypes.length;
        if (length != 0) {
            if (length == 1) {
                begin_method.push(1);
                begin_method.newarray(CALLBACK);
                begin_method.dup();
                begin_method.push(0);
                begin_method.load_arg(0);
                begin_method.aastore();
                begin_method.invoke_static_this(SET_THREAD_CALLBACKS);
            } else {
                begin_method.throw_exception(ILLEGAL_STATE_EXCEPTION, "More than one callback object required");
            }
        }
        emitCommonNewInstance(begin_method);
    }

    private void emitNewInstanceMultiarg(ClassEmitter classEmitter, List list) {
        final CodeEmitter begin_method = classEmitter.begin_method(1, MULTIARG_NEW_INSTANCE, null);
        begin_method.load_arg(2);
        Signature signature = SET_THREAD_CALLBACKS;
        begin_method.invoke_static_this(signature);
        begin_method.new_instance_this();
        begin_method.dup();
        begin_method.load_arg(0);
        EmitUtils.constructor_switch(begin_method, list, new ObjectSwitchCallback() { // from class: org.mockito.cglib.proxy.Enhancer.5
            @Override // org.mockito.cglib.core.ObjectSwitchCallback
            public void processCase(Object obj, Label label) {
                MethodInfo methodInfo = (MethodInfo) obj;
                Type[] argumentTypes = methodInfo.getSignature().getArgumentTypes();
                for (int i = 0; i < argumentTypes.length; i++) {
                    begin_method.load_arg(1);
                    begin_method.push(i);
                    begin_method.aaload();
                    begin_method.unbox(argumentTypes[i]);
                }
                begin_method.invoke_constructor_this(methodInfo.getSignature());
                begin_method.goTo(label);
            }

            @Override // org.mockito.cglib.core.ObjectSwitchCallback
            public void processDefault() {
                begin_method.throw_exception(Enhancer.ILLEGAL_ARGUMENT_EXCEPTION, "Constructor not found");
            }
        });
        begin_method.aconst_null();
        begin_method.invoke_static_this(signature);
        begin_method.return_value();
        begin_method.end_method();
    }

    private void emitMethods(ClassEmitter classEmitter, List list, List list2) {
        CallbackGenerator[] generators = CallbackInfo.getGenerators(this.callbackTypes);
        HashMap hashMap = new HashMap();
        final HashMap hashMap2 = new HashMap();
        final HashMap hashMap3 = new HashMap();
        final Map indexMap = CollectionUtils.getIndexMap(list);
        Iterator it = list.iterator();
        Iterator it2 = list2 != null ? list2.iterator() : null;
        while (it.hasNext()) {
            MethodInfo methodInfo = (MethodInfo) it.next();
            Method method = it2 != null ? (Method) it2.next() : null;
            int accept = this.filter.accept(method);
            if (accept >= this.callbackTypes.length) {
                throw new IllegalArgumentException("Callback filter returned an index that is too large: " + accept);
            }
            hashMap3.put(methodInfo, new Integer(method != null ? method.getModifiers() : methodInfo.getModifiers()));
            hashMap2.put(methodInfo, new Integer(accept));
            List list3 = (List) hashMap.get(generators[accept]);
            if (list3 == null) {
                CallbackGenerator callbackGenerator = generators[accept];
                ArrayList arrayList = new ArrayList(list.size());
                hashMap.put(callbackGenerator, arrayList);
                list3 = arrayList;
            }
            list3.add(methodInfo);
        }
        HashSet hashSet = new HashSet();
        CodeEmitter staticHook = classEmitter.getStaticHook();
        Type type = THREAD_LOCAL;
        staticHook.new_instance(type);
        staticHook.dup();
        staticHook.invoke_constructor(type, CSTRUCT_NULL);
        staticHook.putfield(THREAD_CALLBACKS_FIELD);
        CallbackGenerator.Context context = new CallbackGenerator.Context() { // from class: org.mockito.cglib.proxy.Enhancer.6
            @Override // org.mockito.cglib.proxy.CallbackGenerator.Context
            public ClassLoader getClassLoader() {
                return Enhancer.this.getClassLoader();
            }

            @Override // org.mockito.cglib.proxy.CallbackGenerator.Context
            public int getOriginalModifiers(MethodInfo methodInfo2) {
                return ((Integer) hashMap3.get(methodInfo2)).intValue();
            }

            @Override // org.mockito.cglib.proxy.CallbackGenerator.Context
            public int getIndex(MethodInfo methodInfo2) {
                return ((Integer) hashMap2.get(methodInfo2)).intValue();
            }

            @Override // org.mockito.cglib.proxy.CallbackGenerator.Context
            public void emitCallback(CodeEmitter codeEmitter, int i) {
                Enhancer.this.emitCurrentCallback(codeEmitter, i);
            }

            @Override // org.mockito.cglib.proxy.CallbackGenerator.Context
            public Signature getImplSignature(MethodInfo methodInfo2) {
                return Enhancer.this.rename(methodInfo2.getSignature(), ((Integer) indexMap.get(methodInfo2)).intValue());
            }

            @Override // org.mockito.cglib.proxy.CallbackGenerator.Context
            public CodeEmitter beginMethod(ClassEmitter classEmitter2, MethodInfo methodInfo2) {
                CodeEmitter begin_method = EmitUtils.begin_method(classEmitter2, methodInfo2);
                if (!Enhancer.this.interceptDuringConstruction && !TypeUtils.isAbstract(methodInfo2.getModifiers())) {
                    Label make_label = begin_method.make_label();
                    begin_method.load_this();
                    begin_method.getfield(Enhancer.CONSTRUCTED_FIELD);
                    begin_method.if_jump(154, make_label);
                    begin_method.load_this();
                    begin_method.load_args();
                    begin_method.super_invoke();
                    begin_method.return_value();
                    begin_method.mark(make_label);
                }
                return begin_method;
            }
        };
        for (int i = 0; i < this.callbackTypes.length; i++) {
            CallbackGenerator callbackGenerator2 = generators[i];
            if (!hashSet.contains(callbackGenerator2)) {
                hashSet.add(callbackGenerator2);
                List list4 = (List) hashMap.get(callbackGenerator2);
                if (list4 != null) {
                    try {
                        callbackGenerator2.generate(classEmitter, context, list4);
                        callbackGenerator2.generateStatic(staticHook, context, list4);
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception e2) {
                        throw new CodeGenerationException(e2);
                    }
                } else {
                    continue;
                }
            }
        }
        staticHook.return_value();
        staticHook.end_method();
    }

    private void emitSetThreadCallbacks(ClassEmitter classEmitter) {
        CodeEmitter begin_method = classEmitter.begin_method(9, SET_THREAD_CALLBACKS, null);
        begin_method.getfield(THREAD_CALLBACKS_FIELD);
        begin_method.load_arg(0);
        begin_method.invoke_virtual(THREAD_LOCAL, THREAD_LOCAL_SET);
        begin_method.return_value();
        begin_method.end_method();
    }

    private void emitSetStaticCallbacks(ClassEmitter classEmitter) {
        CodeEmitter begin_method = classEmitter.begin_method(9, SET_STATIC_CALLBACKS, null);
        begin_method.load_arg(0);
        begin_method.putfield(STATIC_CALLBACKS_FIELD);
        begin_method.return_value();
        begin_method.end_method();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void emitCurrentCallback(CodeEmitter codeEmitter, int i) {
        codeEmitter.load_this();
        codeEmitter.getfield(getCallbackField(i));
        codeEmitter.dup();
        Label make_label = codeEmitter.make_label();
        codeEmitter.ifnonnull(make_label);
        codeEmitter.pop();
        codeEmitter.load_this();
        codeEmitter.invoke_static_this(BIND_CALLBACKS);
        codeEmitter.load_this();
        codeEmitter.getfield(getCallbackField(i));
        codeEmitter.mark(make_label);
    }

    private void emitBindCallbacks(ClassEmitter classEmitter) {
        CodeEmitter begin_method = classEmitter.begin_method(26, BIND_CALLBACKS, null);
        Local make_local = begin_method.make_local();
        begin_method.load_arg(0);
        begin_method.checkcast_this();
        begin_method.store_local(make_local);
        Label make_label = begin_method.make_label();
        begin_method.load_local(make_local);
        begin_method.getfield(BOUND_FIELD);
        begin_method.if_jump(154, make_label);
        begin_method.load_local(make_local);
        begin_method.push(1);
        begin_method.putfield(BOUND_FIELD);
        begin_method.getfield(THREAD_CALLBACKS_FIELD);
        begin_method.invoke_virtual(THREAD_LOCAL, THREAD_LOCAL_GET);
        begin_method.dup();
        Label make_label2 = begin_method.make_label();
        begin_method.ifnonnull(make_label2);
        begin_method.pop();
        begin_method.getfield(STATIC_CALLBACKS_FIELD);
        begin_method.dup();
        begin_method.ifnonnull(make_label2);
        begin_method.pop();
        begin_method.goTo(make_label);
        begin_method.mark(make_label2);
        begin_method.checkcast(CALLBACK_ARRAY);
        begin_method.load_local(make_local);
        begin_method.swap();
        for (int length = this.callbackTypes.length - 1; length >= 0; length--) {
            if (length != 0) {
                begin_method.dup2();
            }
            begin_method.aaload(length);
            begin_method.checkcast(this.callbackTypes[length]);
            begin_method.putfield(getCallbackField(length));
        }
        begin_method.mark(make_label);
        begin_method.return_value();
        begin_method.end_method();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getCallbackField(int i) {
        return "CGLIB$CALLBACK_" + i;
    }
}