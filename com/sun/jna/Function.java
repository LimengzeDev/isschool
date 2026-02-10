package com.sun.jna;

import com.sun.jna.Structure;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;

public class Function extends Pointer {
    public static final int ALT_CONVENTION = 63;
    public static final int C_CONVENTION = 0;
    private static final int MASK_CC = 63;
    public static final int MAX_NARGS = 256;
    static final String OPTION_INVOKING_METHOD = "invoking-method";
    public static final int THROW_LAST_ERROR = 64;
    public static final int USE_VARARGS = 384;
    final int callFlags;
    final String encoding;
    private final String functionName;
    private NativeLibrary library;
    final Map<String, ?> options;
    static final Integer INTEGER_TRUE = -1;
    static final Integer INTEGER_FALSE = 0;
    private static final VarArgsChecker IS_VARARGS = VarArgsChecker.create();

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface PostCallRead {
        void read();
    }

    public static Function getFunction(String str, String str2) {
        return NativeLibrary.getInstance(str).getFunction(str2);
    }

    public static Function getFunction(String str, String str2, int i) {
        return NativeLibrary.getInstance(str).getFunction(str2, i, null);
    }

    public static Function getFunction(String str, String str2, int i, String str3) {
        return NativeLibrary.getInstance(str).getFunction(str2, i, str3);
    }

    public static Function getFunction(Pointer pointer) {
        return getFunction(pointer, 0);
    }

    public static Function getFunction(Pointer pointer, int i) {
        return new Function(pointer, i, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Function(NativeLibrary nativeLibrary, String str, int i, String str2) {
        checkCallingConvention(i & 63);
        Objects.requireNonNull(str, "Function name must not be null");
        this.library = nativeLibrary;
        this.functionName = str;
        this.callFlags = i;
        this.options = nativeLibrary.options;
        this.encoding = str2 == null ? Native.getDefaultStringEncoding() : str2;
        try {
            this.peer = nativeLibrary.getSymbolAddress(str);
        } catch (UnsatisfiedLinkError e) {
            throw new UnsatisfiedLinkError("Error looking up function '" + str + "': " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Function(Pointer pointer, int i, String str) {
        checkCallingConvention(i & 63);
        if (pointer == null || pointer.peer == 0) {
            throw new NullPointerException("Function address may not be null");
        }
        this.functionName = pointer.toString();
        this.callFlags = i;
        this.peer = pointer.peer;
        this.options = Collections.EMPTY_MAP;
        this.encoding = str == null ? Native.getDefaultStringEncoding() : str;
    }

    private void checkCallingConvention(int i) throws IllegalArgumentException {
        if ((i & 63) == i) {
            return;
        }
        throw new IllegalArgumentException("Unrecognized calling convention: " + i);
    }

    public String getName() {
        return this.functionName;
    }

    public int getCallingConvention() {
        return this.callFlags & 63;
    }

    public Object invoke(Class<?> cls, Object[] objArr) {
        return invoke(cls, objArr, this.options);
    }

    public Object invoke(Class<?> cls, Object[] objArr, Map<String, ?> map) {
        Method method = (Method) map.get(OPTION_INVOKING_METHOD);
        return invoke(method, method != null ? method.getParameterTypes() : null, cls, objArr, map);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Object invoke(Method method, Class<?>[] clsArr, Class<?> cls, Object[] objArr, Map<String, ?> map) {
        Object[] objArr2;
        NativeMappedConverter nativeMappedConverter;
        Class<?> cls2;
        NativeMappedConverter nativeMappedConverter2;
        FromNativeContext functionResultContext;
        Class<?> cls3;
        Class<?> cls4;
        Object[] objArr3 = new Object[0];
        if (objArr == null) {
            objArr2 = objArr3;
        } else if (objArr.length > 256) {
            throw new UnsupportedOperationException("Maximum argument count is 256");
        } else {
            int length = objArr.length;
            Object[] objArr4 = new Object[length];
            System.arraycopy(objArr, 0, objArr4, 0, length);
            objArr2 = objArr4;
        }
        TypeMapper typeMapper = (TypeMapper) map.get(Library.OPTION_TYPE_MAPPER);
        boolean equals = Boolean.TRUE.equals(map.get(Library.OPTION_ALLOW_OBJECTS));
        int fixedArgs = (objArr2.length <= 0 || method == null) ? 0 : fixedArgs(method);
        int i = 0;
        while (true) {
            nativeMappedConverter = null;
            if (i >= objArr2.length) {
                break;
            }
            if (method != null) {
                if (fixedArgs > 0 && i >= clsArr.length - 1) {
                    cls4 = clsArr[clsArr.length - 1].getComponentType();
                } else {
                    cls4 = clsArr[i];
                }
                cls3 = cls4;
            } else {
                cls3 = null;
            }
            int i2 = i;
            objArr2[i2] = convertArgument(objArr2, i, method, typeMapper, equals, cls3);
            i = i2 + 1;
            fixedArgs = fixedArgs;
        }
        if (NativeMapped.class.isAssignableFrom(cls)) {
            NativeMappedConverter nativeMappedConverter3 = NativeMappedConverter.getInstance(cls);
            cls2 = nativeMappedConverter3.nativeType();
            nativeMappedConverter2 = nativeMappedConverter3;
        } else {
            if (typeMapper != null) {
                FromNativeConverter fromNativeConverter = typeMapper.getFromNativeConverter(cls);
                nativeMappedConverter = fromNativeConverter;
                if (fromNativeConverter != null) {
                    cls2 = fromNativeConverter.nativeType();
                    nativeMappedConverter2 = fromNativeConverter;
                }
            }
            cls2 = cls;
            nativeMappedConverter2 = nativeMappedConverter;
        }
        Object invoke = invoke(objArr2, cls2, equals, fixedArgs);
        if (nativeMappedConverter2 != null) {
            if (method != null) {
                functionResultContext = new MethodResultContext(cls, this, objArr, method);
            } else {
                functionResultContext = new FunctionResultContext(cls, this, objArr);
            }
            invoke = nativeMappedConverter2.fromNative(invoke, functionResultContext);
        }
        if (objArr != null) {
            for (int i3 = 0; i3 < objArr.length; i3++) {
                Object obj = objArr[i3];
                if (obj != null) {
                    if (obj instanceof Structure) {
                        if (!(obj instanceof Structure.ByValue)) {
                            ((Structure) obj).autoRead();
                        }
                    } else if (objArr2[i3] instanceof PostCallRead) {
                        ((PostCallRead) objArr2[i3]).read();
                        if (objArr2[i3] instanceof PointerArray) {
                            PointerArray pointerArray = (PointerArray) objArr2[i3];
                            if (Structure.ByReference[].class.isAssignableFrom(obj.getClass())) {
                                Class<?> componentType = obj.getClass().getComponentType();
                                Structure[] structureArr = (Structure[]) obj;
                                for (int i4 = 0; i4 < structureArr.length; i4++) {
                                    structureArr[i4] = Structure.updateStructureByReference(componentType, structureArr[i4], pointerArray.getPointer(Pointer.SIZE * i4));
                                }
                            }
                        }
                    } else if (Structure[].class.isAssignableFrom(obj.getClass())) {
                        Structure.autoRead((Structure[]) obj);
                    }
                }
            }
        }
        return invoke;
    }

    Object invoke(Object[] objArr, Class<?> cls, boolean z) {
        return invoke(objArr, cls, z, 0);
    }

    Object invoke(Object[] objArr, Class<?> cls, boolean z, int i) {
        int i2 = ((i & 3) << 7) | this.callFlags;
        if (cls == null || cls == Void.TYPE || cls == Void.class) {
            Native.invokeVoid(this.peer, i2, objArr);
            return null;
        }
        if (cls == Boolean.TYPE || cls == Boolean.class) {
            return valueOf(Native.invokeInt(this.peer, i2, objArr) != 0);
        } else if (cls == Byte.TYPE || cls == Byte.class) {
            return Byte.valueOf((byte) Native.invokeInt(this.peer, i2, objArr));
        } else {
            if (cls == Short.TYPE || cls == Short.class) {
                return Short.valueOf((short) Native.invokeInt(this.peer, i2, objArr));
            }
            if (cls == Character.TYPE || cls == Character.class) {
                return Character.valueOf((char) Native.invokeInt(this.peer, i2, objArr));
            }
            if (cls == Integer.TYPE || cls == Integer.class) {
                return Integer.valueOf(Native.invokeInt(this.peer, i2, objArr));
            }
            if (cls == Long.TYPE || cls == Long.class) {
                return Long.valueOf(Native.invokeLong(this.peer, i2, objArr));
            }
            if (cls == Float.TYPE || cls == Float.class) {
                return Float.valueOf(Native.invokeFloat(this.peer, i2, objArr));
            }
            if (cls == Double.TYPE || cls == Double.class) {
                return Double.valueOf(Native.invokeDouble(this.peer, i2, objArr));
            }
            if (cls == String.class) {
                return invokeString(i2, objArr, false);
            }
            if (cls == WString.class) {
                String invokeString = invokeString(i2, objArr, true);
                if (invokeString != null) {
                    return new WString(invokeString);
                }
                return null;
            } else if (Pointer.class.isAssignableFrom(cls)) {
                return invokePointer(i2, objArr);
            } else {
                if (Structure.class.isAssignableFrom(cls)) {
                    if (Structure.ByValue.class.isAssignableFrom(cls)) {
                        Structure invokeStructure = Native.invokeStructure(this.peer, i2, objArr, Structure.newInstance(cls));
                        invokeStructure.autoRead();
                        return invokeStructure;
                    }
                    Pointer invokePointer = invokePointer(i2, objArr);
                    if (invokePointer != null) {
                        Structure newInstance = Structure.newInstance(cls, invokePointer);
                        newInstance.conditionalAutoRead();
                        return newInstance;
                    }
                    return invokePointer;
                } else if (Callback.class.isAssignableFrom(cls)) {
                    Pointer invokePointer2 = invokePointer(i2, objArr);
                    return invokePointer2 != null ? CallbackReference.getCallback(cls, invokePointer2) : invokePointer2;
                } else if (cls == String[].class) {
                    Pointer invokePointer3 = invokePointer(i2, objArr);
                    if (invokePointer3 != null) {
                        return invokePointer3.getStringArray(0L, this.encoding);
                    }
                    return null;
                } else if (cls == WString[].class) {
                    Pointer invokePointer4 = invokePointer(i2, objArr);
                    if (invokePointer4 != null) {
                        String[] wideStringArray = invokePointer4.getWideStringArray(0L);
                        WString[] wStringArr = new WString[wideStringArray.length];
                        for (int i3 = 0; i3 < wideStringArray.length; i3++) {
                            wStringArr[i3] = new WString(wideStringArray[i3]);
                        }
                        return wStringArr;
                    }
                    return null;
                } else if (cls == Pointer[].class) {
                    Pointer invokePointer5 = invokePointer(i2, objArr);
                    if (invokePointer5 != null) {
                        return invokePointer5.getPointerArray(0L);
                    }
                    return null;
                } else if (z) {
                    Object invokeObject = Native.invokeObject(this.peer, i2, objArr);
                    if (invokeObject == null || cls.isAssignableFrom(invokeObject.getClass())) {
                        return invokeObject;
                    }
                    throw new ClassCastException("Return type " + cls + " does not match result " + invokeObject.getClass());
                } else {
                    throw new IllegalArgumentException("Unsupported return type " + cls + " in function " + getName());
                }
            }
        }
    }

    private Pointer invokePointer(int i, Object[] objArr) {
        long invokePointer = Native.invokePointer(this.peer, i, objArr);
        if (invokePointer == 0) {
            return null;
        }
        return new Pointer(invokePointer);
    }

    private Object convertArgument(Object[] objArr, int i, Method method, TypeMapper typeMapper, boolean z, Class<?> cls) {
        ToNativeConverter toNativeConverter;
        ToNativeContext functionParameterContext;
        Object obj = objArr[i];
        if (obj != null) {
            Class<?> cls2 = obj.getClass();
            if (NativeMapped.class.isAssignableFrom(cls2)) {
                toNativeConverter = NativeMappedConverter.getInstance(cls2);
            } else {
                toNativeConverter = typeMapper != null ? typeMapper.getToNativeConverter(cls2) : null;
            }
            if (toNativeConverter != null) {
                if (method != null) {
                    functionParameterContext = new MethodParameterContext(this, objArr, i, method);
                } else {
                    functionParameterContext = new FunctionParameterContext(this, objArr, i);
                }
                obj = toNativeConverter.toNative(obj, functionParameterContext);
            }
        }
        if (obj == null || isPrimitiveArray(obj.getClass())) {
            return obj;
        }
        Class<?> cls3 = obj.getClass();
        if (obj instanceof Structure) {
            Structure structure = (Structure) obj;
            structure.autoWrite();
            if (structure instanceof Structure.ByValue) {
                Class<?> cls4 = structure.getClass();
                if (method != null) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    if (IS_VARARGS.isVarArgs(method)) {
                        if (i < parameterTypes.length - 1) {
                            cls4 = parameterTypes[i];
                        } else {
                            Class<?> componentType = parameterTypes[parameterTypes.length - 1].getComponentType();
                            if (componentType != Object.class) {
                                cls4 = componentType;
                            }
                        }
                    } else {
                        cls4 = parameterTypes[i];
                    }
                }
                if (Structure.ByValue.class.isAssignableFrom(cls4)) {
                    return structure;
                }
            }
            return structure.getPointer();
        } else if (obj instanceof Callback) {
            return CallbackReference.getFunctionPointer((Callback) obj);
        } else {
            if (obj instanceof String) {
                return new NativeString((String) obj, false).getPointer();
            }
            if (obj instanceof WString) {
                return new NativeString(obj.toString(), true).getPointer();
            }
            if (obj instanceof Boolean) {
                return Boolean.TRUE.equals(obj) ? INTEGER_TRUE : INTEGER_FALSE;
            } else if (String[].class == cls3) {
                return new StringArray((String[]) obj, this.encoding);
            } else {
                if (WString[].class == cls3) {
                    return new StringArray((WString[]) obj);
                }
                if (Pointer[].class == cls3) {
                    return new PointerArray((Pointer[]) obj);
                }
                if (NativeMapped[].class.isAssignableFrom(cls3)) {
                    return new NativeMappedArray((NativeMapped[]) obj);
                }
                if (Structure[].class.isAssignableFrom(cls3)) {
                    Structure[] structureArr = (Structure[]) obj;
                    Class<?> componentType2 = cls3.getComponentType();
                    boolean isAssignableFrom = Structure.ByReference.class.isAssignableFrom(componentType2);
                    if (cls != null && !Structure.ByReference[].class.isAssignableFrom(cls)) {
                        if (isAssignableFrom) {
                            throw new IllegalArgumentException("Function " + getName() + " declared Structure[] at parameter " + i + " but array of " + componentType2 + " was passed");
                        }
                        for (int i2 = 0; i2 < structureArr.length; i2++) {
                            if (structureArr[i2] instanceof Structure.ByReference) {
                                throw new IllegalArgumentException("Function " + getName() + " declared Structure[] at parameter " + i + " but element " + i2 + " is of Structure.ByReference type");
                            }
                        }
                    }
                    if (isAssignableFrom) {
                        Structure.autoWrite(structureArr);
                        Pointer[] pointerArr = new Pointer[structureArr.length + 1];
                        for (int i3 = 0; i3 < structureArr.length; i3++) {
                            pointerArr[i3] = structureArr[i3] != null ? structureArr[i3].getPointer() : null;
                        }
                        return new PointerArray(pointerArr);
                    } else if (structureArr.length == 0) {
                        throw new IllegalArgumentException("Structure array must have non-zero length");
                    } else {
                        if (structureArr[0] == null) {
                            Structure.newInstance(componentType2).toArray(structureArr);
                            return structureArr[0].getPointer();
                        }
                        Structure.autoWrite(structureArr);
                        return structureArr[0].getPointer();
                    }
                } else if (cls3.isArray()) {
                    throw new IllegalArgumentException("Unsupported array argument type: " + cls3.getComponentType());
                } else if (z || Native.isSupportedNativeType(obj.getClass())) {
                    return obj;
                } else {
                    throw new IllegalArgumentException("Unsupported argument type " + obj.getClass().getName() + " at parameter " + i + " of function " + getName());
                }
            }
        }
    }

    private boolean isPrimitiveArray(Class<?> cls) {
        return cls.isArray() && cls.getComponentType().isPrimitive();
    }

    public void invoke(Object[] objArr) {
        invoke(Void.class, objArr);
    }

    private String invokeString(int i, Object[] objArr, boolean z) {
        Pointer invokePointer = invokePointer(i, objArr);
        if (invokePointer != null) {
            if (z) {
                return invokePointer.getWideString(0L);
            }
            return invokePointer.getString(0L, this.encoding);
        }
        return null;
    }

    @Override // com.sun.jna.Pointer
    public String toString() {
        if (this.library != null) {
            return "native function " + this.functionName + "(" + this.library.getName() + ")@0x" + Long.toHexString(this.peer);
        }
        return "native function@0x" + Long.toHexString(this.peer);
    }

    public Object invokeObject(Object[] objArr) {
        return invoke(Object.class, objArr);
    }

    public Pointer invokePointer(Object[] objArr) {
        return (Pointer) invoke(Pointer.class, objArr);
    }

    public String invokeString(Object[] objArr, boolean z) {
        Object invoke = invoke(z ? WString.class : String.class, objArr);
        if (invoke != null) {
            return invoke.toString();
        }
        return null;
    }

    public int invokeInt(Object[] objArr) {
        return ((Integer) invoke(Integer.class, objArr)).intValue();
    }

    public long invokeLong(Object[] objArr) {
        return ((Long) invoke(Long.class, objArr)).longValue();
    }

    public float invokeFloat(Object[] objArr) {
        return ((Float) invoke(Float.class, objArr)).floatValue();
    }

    public double invokeDouble(Object[] objArr) {
        return ((Double) invoke(Double.class, objArr)).doubleValue();
    }

    public void invokeVoid(Object[] objArr) {
        invoke(Void.class, objArr);
    }

    @Override // com.sun.jna.Pointer
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == getClass()) {
            Function function = (Function) obj;
            if (function.callFlags == this.callFlags && function.options.equals(this.options) && function.peer == this.peer) {
                return true;
            }
        }
        return false;
    }

    @Override // com.sun.jna.Pointer
    public int hashCode() {
        return this.callFlags + this.options.hashCode() + super.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object[] concatenateVarArgs(Object[] objArr) {
        if (objArr == null || objArr.length <= 0) {
            return objArr;
        }
        Object obj = objArr[objArr.length - 1];
        Class<?> cls = obj != null ? obj.getClass() : null;
        if (cls == null || !cls.isArray()) {
            return objArr;
        }
        Object[] objArr2 = (Object[]) obj;
        for (int i = 0; i < objArr2.length; i++) {
            if (objArr2[i] instanceof Float) {
                objArr2[i] = Double.valueOf(((Float) objArr2[i]).floatValue());
            }
        }
        int length = objArr.length + objArr2.length;
        Object[] objArr3 = new Object[length];
        System.arraycopy(objArr, 0, objArr3, 0, objArr.length - 1);
        System.arraycopy(objArr2, 0, objArr3, objArr.length - 1, objArr2.length);
        objArr3[length - 1] = null;
        return objArr3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isVarArgs(Method method) {
        return IS_VARARGS.isVarArgs(method);
    }

    static int fixedArgs(Method method) {
        return IS_VARARGS.fixedArgs(method);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class NativeMappedArray extends Memory implements PostCallRead {
        private final NativeMapped[] original;

        public NativeMappedArray(NativeMapped[] nativeMappedArr) {
            super(Native.getNativeSize(nativeMappedArr.getClass(), nativeMappedArr));
            this.original = nativeMappedArr;
            setValue(0L, nativeMappedArr, nativeMappedArr.getClass());
        }

        @Override // com.sun.jna.Function.PostCallRead
        public void read() {
            getValue(0L, this.original.getClass(), this.original);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class PointerArray extends Memory implements PostCallRead {
        private final Pointer[] original;

        public PointerArray(Pointer[] pointerArr) {
            super(Pointer.SIZE * (pointerArr.length + 1));
            this.original = pointerArr;
            for (int i = 0; i < pointerArr.length; i++) {
                setPointer(Pointer.SIZE * i, pointerArr[i]);
            }
            setPointer(Pointer.SIZE * pointerArr.length, null);
        }

        @Override // com.sun.jna.Function.PostCallRead
        public void read() {
            Pointer[] pointerArr = this.original;
            read(0L, pointerArr, 0, pointerArr.length);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Boolean valueOf(boolean z) {
        return z ? Boolean.TRUE : Boolean.FALSE;
    }
}