package com.sun.jna;

import com.sun.jna.Callback;
import com.sun.jna.Library;
import com.sun.jna.Structure;
import com.xckj.base.Constant.ISKeyConstant;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.WeakHashMap;

public final class Native implements Version {
    public static final int BOOL_SIZE;
    static final int CB_HAS_INITIALIZER = 1;
    static final int CB_OPTION_DIRECT = 1;
    static final int CB_OPTION_IN_DLL = 2;
    private static final int CVT_ARRAY_BOOLEAN = 13;
    private static final int CVT_ARRAY_BYTE = 6;
    private static final int CVT_ARRAY_CHAR = 8;
    private static final int CVT_ARRAY_DOUBLE = 12;
    private static final int CVT_ARRAY_FLOAT = 11;
    private static final int CVT_ARRAY_INT = 9;
    private static final int CVT_ARRAY_LONG = 10;
    private static final int CVT_ARRAY_SHORT = 7;
    private static final int CVT_BOOLEAN = 14;
    private static final int CVT_BUFFER = 5;
    private static final int CVT_CALLBACK = 15;
    private static final int CVT_DEFAULT = 0;
    private static final int CVT_FLOAT = 16;
    private static final int CVT_INTEGER_TYPE = 21;
    private static final int CVT_NATIVE_MAPPED = 17;
    private static final int CVT_NATIVE_MAPPED_STRING = 18;
    private static final int CVT_NATIVE_MAPPED_WSTRING = 19;
    private static final int CVT_POINTER = 1;
    private static final int CVT_POINTER_TYPE = 22;
    private static final int CVT_STRING = 2;
    private static final int CVT_STRUCTURE = 3;
    private static final int CVT_STRUCTURE_BYVAL = 4;
    private static final int CVT_TYPE_MAPPER = 23;
    private static final int CVT_TYPE_MAPPER_STRING = 24;
    private static final int CVT_TYPE_MAPPER_WSTRING = 25;
    private static final int CVT_UNSUPPORTED = -1;
    private static final int CVT_WSTRING = 20;
    public static final String DEFAULT_ENCODING = "utf8";
    private static final Callback.UncaughtExceptionHandler DEFAULT_HANDLER;
    static final String JNA_TMPLIB_PREFIX = "jna";
    public static final int LONG_SIZE;
    static final int MAX_ALIGNMENT;
    static final int MAX_PADDING;
    public static final int POINTER_SIZE;
    public static final int SIZE_T_SIZE;
    private static final int TYPE_BOOL = 4;
    private static final int TYPE_LONG = 1;
    private static final int TYPE_SIZE_T = 3;
    private static final int TYPE_VOIDP = 0;
    private static final int TYPE_WCHAR_T = 2;
    public static final int WCHAR_SIZE;
    private static final String _OPTION_ENCLOSING_LIBRARY = "enclosing-library";
    private static Callback.UncaughtExceptionHandler callbackExceptionHandler;
    private static final Object finalizer;
    private static final ThreadLocal<Memory> nativeThreadTerminationFlag;
    private static final Map<Thread, Pointer> nativeThreads;
    private static Map<Class<?>, long[]> registeredClasses;
    private static Map<Class<?>, NativeLibrary> registeredLibraries;
    public static boolean DEBUG_LOAD = Boolean.getBoolean("jna.debug_load");
    public static boolean DEBUG_JNA_LOAD = Boolean.getBoolean("jna.debug_load.jna");
    static String jnidispatchPath = null;
    private static final Map<Class<?>, Map<String, Object>> typeOptions = new WeakHashMap();
    private static final Map<Class<?>, Reference<?>> libraries = new WeakHashMap();

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface ffi_callback {
        void invoke(long j, long j2, long j3);
    }

    private static native long _getDirectBufferPointer(Buffer buffer);

    private static native long _getPointer(long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void close(long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native synchronized long createNativeCallback(Callback callback, Method method, Class<?>[] clsArr, Class<?> cls, int i, int i2, String str);

    public static native void ffi_call(long j, long j2, long j3, long j4);

    public static native void ffi_free_closure(long j);

    public static native long ffi_prep_cif(int i, int i2, long j, long j2);

    public static native long ffi_prep_closure(long j, ffi_callback ffi_callbackVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native long findSymbol(long j, String str);

    public static native void free(long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native synchronized void freeNativeCallback(long j);

    private static native String getAPIChecksum();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native byte getByte(long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native char getChar(long j);

    public static native ByteBuffer getDirectByteBuffer(long j, long j2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native double getDouble(long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native float getFloat(long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native int getInt(long j);

    public static native int getLastError();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native long getLong(long j);

    private static native String getNativeVersion();

    @Deprecated
    public static boolean getPreserveLastError() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native short getShort(long j);

    static native byte[] getStringBytes(long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native String getWideString(long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native long indexOf(long j, byte b);

    private static native void initIDs();

    static native int initialize_ffi_type(long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native double invokeDouble(long j, int i, Object[] objArr);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native float invokeFloat(long j, int i, Object[] objArr);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native int invokeInt(long j, int i, Object[] objArr);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native long invokeLong(long j, int i, Object[] objArr);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native Object invokeObject(long j, int i, Object[] objArr);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native long invokePointer(long j, int i, Object[] objArr);

    private static native void invokeStructure(long j, int i, Object[] objArr, long j2, long j3);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void invokeVoid(long j, int i, Object[] objArr);

    public static native synchronized boolean isProtected();

    public static native long malloc(long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native long open(String str, int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void read(long j, byte[] bArr, int i, int i2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void read(long j, char[] cArr, int i, int i2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void read(long j, double[] dArr, int i, int i2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void read(long j, float[] fArr, int i, int i2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void read(long j, int[] iArr, int i, int i2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void read(long j, long[] jArr, int i, int i2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void read(long j, short[] sArr, int i, int i2);

    private static native long registerMethod(Class<?> cls, String str, String str2, int[] iArr, long[] jArr, long[] jArr2, int i, long j, long j2, Method method, long j3, int i2, boolean z, ToNativeConverter[] toNativeConverterArr, FromNativeConverter fromNativeConverter, String str3);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void setByte(long j, byte b);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void setChar(long j, char c);

    private static native void setDetachState(boolean z, long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void setDouble(long j, double d);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void setFloat(long j, float f);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void setInt(long j, int i);

    public static native void setLastError(int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void setLong(long j, long j2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void setMemory(long j, long j2, byte b);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void setPointer(long j, long j2);

    @Deprecated
    public static void setPreserveLastError(boolean z) {
    }

    public static native synchronized void setProtected(boolean z);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void setShort(long j, short s);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void setWideString(long j, String str);

    private static native int sizeof(int i);

    private static native void unregister(Class<?> cls, long[] jArr);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void write(long j, byte[] bArr, int i, int i2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void write(long j, char[] cArr, int i, int i2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void write(long j, double[] dArr, int i, int i2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void write(long j, float[] fArr, int i, int i2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void write(long j, int[] iArr, int i, int i2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void write(long j, long[] jArr, int i, int i2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void write(long j, short[] sArr, int i, int i2);

    static {
        String property;
        Callback.UncaughtExceptionHandler uncaughtExceptionHandler = new Callback.UncaughtExceptionHandler() { // from class: com.sun.jna.Native.1
            @Override // com.sun.jna.Callback.UncaughtExceptionHandler
            public void uncaughtException(Callback callback, Throwable th) {
                PrintStream printStream = System.err;
                printStream.println("JNA: Callback " + callback + " threw the following exception:");
                th.printStackTrace();
            }
        };
        DEFAULT_HANDLER = uncaughtExceptionHandler;
        callbackExceptionHandler = uncaughtExceptionHandler;
        loadNativeDispatchLibrary();
        POINTER_SIZE = sizeof(0);
        LONG_SIZE = sizeof(1);
        WCHAR_SIZE = sizeof(2);
        SIZE_T_SIZE = sizeof(3);
        BOOL_SIZE = sizeof(4);
        initIDs();
        if (Boolean.getBoolean("jna.protected")) {
            setProtected(true);
        }
        if (parseVersion(getNativeVersion()) != parseVersion(Version.VERSION_NATIVE)) {
            String property2 = System.getProperty("line.separator");
            StringBuilder sb = new StringBuilder(String.valueOf(property2));
            sb.append(property2);
            sb.append("There is an incompatible JNA native library installed on this system");
            sb.append(property2);
            if (jnidispatchPath != null) {
                property = "(at " + jnidispatchPath + ")";
            } else {
                property = System.getProperty("java.library.path");
            }
            sb.append(property);
            sb.append(".");
            sb.append(property2);
            sb.append("To resolve this issue you may do one of the following:");
            sb.append(property2);
            sb.append(" - remove or uninstall the offending library");
            sb.append(property2);
            sb.append(" - set the system property jna.nosys=true");
            sb.append(property2);
            sb.append(" - set jna.boot.library.path to include the path to the version of the ");
            sb.append(property2);
            sb.append("   jnidispatch library included with the JNA jar file you are using");
            sb.append(property2);
            throw new Error(sb.toString());
        }
        int i = 8;
        int i2 = (Platform.isSPARC() || Platform.isWindows() || (Platform.isLinux() && (Platform.isARM() || Platform.isPPC())) || Platform.isAIX() || Platform.isAndroid()) ? 8 : 8;
        MAX_ALIGNMENT = i2;
        if (!Platform.isMac() || !Platform.isPPC()) {
            i = i2;
        }
        MAX_PADDING = i;
        System.setProperty("jna.loaded", "true");
        finalizer = new Object() { // from class: com.sun.jna.Native.2
            protected void finalize() {
                Native.dispose();
            }
        };
        registeredClasses = new WeakHashMap();
        registeredLibraries = new WeakHashMap();
        nativeThreadTerminationFlag = new ThreadLocal<Memory>() { // from class: com.sun.jna.Native.3
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.lang.ThreadLocal
            public Memory initialValue() {
                Memory memory = new Memory(4L);
                memory.clear();
                return memory;
            }
        };
        nativeThreads = Collections.synchronizedMap(new WeakHashMap());
    }

    public static float parseVersion(String str) {
        return Float.parseFloat(str.substring(0, str.lastIndexOf(".")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void dispose() {
        CallbackReference.disposeAll();
        Memory.disposeAll();
        NativeLibrary.disposeAll();
        unregisterAll();
        jnidispatchPath = null;
        System.setProperty("jna.loaded", "false");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean deleteLibrary(File file) {
        if (file.delete()) {
            return true;
        }
        markTemporaryFile(file);
        return false;
    }

    private Native() {
    }

    public static Pointer getDirectBufferPointer(Buffer buffer) {
        long _getDirectBufferPointer = _getDirectBufferPointer(buffer);
        if (_getDirectBufferPointer == 0) {
            return null;
        }
        return new Pointer(_getDirectBufferPointer);
    }

    public static String toString(byte[] bArr) {
        return toString(bArr, getDefaultStringEncoding());
    }

    public static String toString(byte[] bArr, String str) {
        int length = bArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            } else if (bArr[i] == 0) {
                length = i;
                break;
            } else {
                i++;
            }
        }
        if (length == 0) {
            return "";
        }
        if (str != null) {
            try {
                return new String(bArr, 0, length, str);
            } catch (UnsupportedEncodingException unused) {
                PrintStream printStream = System.err;
                printStream.println("JNA Warning: Encoding '" + str + "' is unsupported");
            }
        }
        PrintStream printStream2 = System.err;
        printStream2.println("JNA Warning: Decoding with fallback " + System.getProperty("file.encoding"));
        return new String(bArr, 0, length);
    }

    public static String toString(char[] cArr) {
        int length = cArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            } else if (cArr[i] == 0) {
                length = i;
                break;
            } else {
                i++;
            }
        }
        return length == 0 ? "" : new String(cArr, 0, length);
    }

    public static List<String> toStringList(char[] cArr) {
        return toStringList(cArr, 0, cArr.length);
    }

    public static List<String> toStringList(char[] cArr, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        int i3 = i2 + i;
        int i4 = i;
        while (i < i3) {
            if (cArr[i] == 0) {
                if (i4 == i) {
                    return arrayList;
                }
                arrayList.add(new String(cArr, i4, i - i4));
                i4 = i + 1;
            }
            i++;
        }
        if (i4 < i3) {
            arrayList.add(new String(cArr, i4, i3 - i4));
        }
        return arrayList;
    }

    public static <T> T loadLibrary(Class<T> cls) {
        return (T) loadLibrary((String) null, cls);
    }

    public static <T> T loadLibrary(Class<T> cls, Map<String, ?> map) {
        return (T) loadLibrary(null, cls, map);
    }

    public static <T> T loadLibrary(String str, Class<T> cls) {
        return (T) loadLibrary(str, cls, Collections.emptyMap());
    }

    public static <T> T loadLibrary(String str, Class<T> cls, Map<String, ?> map) {
        if (!Library.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Interface (" + cls.getSimpleName() + ") of library=" + str + " does not extend Library");
        }
        Object newProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new Library.Handler(str, cls, map));
        cacheOptions(cls, map, newProxyInstance);
        return cls.cast(newProxyInstance);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0026, code lost:
        com.sun.jna.Native.libraries.put(r5, new java.lang.ref.WeakReference(r3.get(null)));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void loadLibraryInstance(Class<?> cls) {
        Map<Class<?>, Reference<?>> map = libraries;
        synchronized (map) {
            if (cls != null) {
                if (!map.containsKey(cls)) {
                    try {
                        Field[] fields = cls.getFields();
                        int i = 0;
                        while (true) {
                            if (i < fields.length) {
                                Field field = fields[i];
                                if (field.getType() == cls && Modifier.isStatic(field.getModifiers())) {
                                    break;
                                }
                                i++;
                            } else {
                                break;
                            }
                        }
                    } catch (Exception e) {
                        throw new IllegalArgumentException("Could not access instance of " + cls + " (" + e + ")");
                    }
                }
            }
        }
    }

    static Class<?> findEnclosingLibraryClass(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        synchronized (libraries) {
            Map<Class<?>, Map<String, Object>> map = typeOptions;
            if (map.containsKey(cls)) {
                Class<?> cls2 = (Class) map.get(cls).get(_OPTION_ENCLOSING_LIBRARY);
                return cls2 != null ? cls2 : cls;
            } else if (Library.class.isAssignableFrom(cls)) {
                return cls;
            } else {
                if (Callback.class.isAssignableFrom(cls)) {
                    cls = CallbackReference.findCallbackClass(cls);
                }
                Class<?> findEnclosingLibraryClass = findEnclosingLibraryClass(cls.getDeclaringClass());
                return findEnclosingLibraryClass != null ? findEnclosingLibraryClass : findEnclosingLibraryClass(cls.getSuperclass());
            }
        }
    }

    public static Map<String, Object> getLibraryOptions(Class<?> cls) {
        Map emptyMap;
        Map<Class<?>, Reference<?>> map = libraries;
        synchronized (map) {
            Map<Class<?>, Map<String, Object>> map2 = typeOptions;
            Map<String, Object> map3 = map2.get(cls);
            if (map3 != null) {
                return map3;
            }
            Class<?> findEnclosingLibraryClass = findEnclosingLibraryClass(cls);
            if (findEnclosingLibraryClass != null) {
                loadLibraryInstance(findEnclosingLibraryClass);
            } else {
                findEnclosingLibraryClass = cls;
            }
            synchronized (map) {
                Map<String, Object> map4 = map2.get(findEnclosingLibraryClass);
                if (map4 != null) {
                    map2.put(cls, map4);
                    return map4;
                }
                try {
                    try {
                        Field field = findEnclosingLibraryClass.getField("OPTIONS");
                        field.setAccessible(true);
                        emptyMap = (Map) field.get(null);
                    } catch (NoSuchFieldException unused) {
                        emptyMap = Collections.emptyMap();
                    }
                    if (emptyMap == null) {
                        throw new IllegalStateException("Null options field");
                    }
                    HashMap hashMap = new HashMap(emptyMap);
                    if (!hashMap.containsKey(Library.OPTION_TYPE_MAPPER)) {
                        hashMap.put(Library.OPTION_TYPE_MAPPER, lookupField(findEnclosingLibraryClass, "TYPE_MAPPER", TypeMapper.class));
                    }
                    if (!hashMap.containsKey(Library.OPTION_STRUCTURE_ALIGNMENT)) {
                        hashMap.put(Library.OPTION_STRUCTURE_ALIGNMENT, lookupField(findEnclosingLibraryClass, "STRUCTURE_ALIGNMENT", Integer.class));
                    }
                    if (!hashMap.containsKey(Library.OPTION_STRING_ENCODING)) {
                        hashMap.put(Library.OPTION_STRING_ENCODING, lookupField(findEnclosingLibraryClass, "STRING_ENCODING", String.class));
                    }
                    Map<String, Object> cacheOptions = cacheOptions(findEnclosingLibraryClass, hashMap, null);
                    if (cls != findEnclosingLibraryClass) {
                        typeOptions.put(cls, cacheOptions);
                    }
                    return cacheOptions;
                } catch (Exception e) {
                    throw new IllegalArgumentException("OPTIONS must be a public field of type java.util.Map (" + e + "): " + findEnclosingLibraryClass);
                }
            }
        }
    }

    private static Object lookupField(Class<?> cls, String str, Class<?> cls2) {
        try {
            Field field = cls.getField(str);
            field.setAccessible(true);
            return field.get(null);
        } catch (NoSuchFieldException unused) {
            return null;
        } catch (Exception e) {
            throw new IllegalArgumentException(String.valueOf(str) + " must be a public field of type " + cls2.getName() + " (" + e + "): " + cls);
        }
    }

    public static TypeMapper getTypeMapper(Class<?> cls) {
        return (TypeMapper) getLibraryOptions(cls).get(Library.OPTION_TYPE_MAPPER);
    }

    public static String getStringEncoding(Class<?> cls) {
        String str = (String) getLibraryOptions(cls).get(Library.OPTION_STRING_ENCODING);
        return str != null ? str : getDefaultStringEncoding();
    }

    public static String getDefaultStringEncoding() {
        return System.getProperty("jna.encoding", DEFAULT_ENCODING);
    }

    public static int getStructureAlignment(Class<?> cls) {
        Integer num = (Integer) getLibraryOptions(cls).get(Library.OPTION_STRUCTURE_ALIGNMENT);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    static byte[] getBytes(String str) {
        return getBytes(str, getDefaultStringEncoding());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] getBytes(String str, String str2) {
        if (str2 != null) {
            try {
                return str.getBytes(str2);
            } catch (UnsupportedEncodingException unused) {
                PrintStream printStream = System.err;
                printStream.println("JNA Warning: Encoding '" + str2 + "' is unsupported");
            }
        }
        PrintStream printStream2 = System.err;
        printStream2.println("JNA Warning: Encoding with fallback " + System.getProperty("file.encoding"));
        return str.getBytes();
    }

    public static byte[] toByteArray(String str) {
        return toByteArray(str, getDefaultStringEncoding());
    }

    public static byte[] toByteArray(String str, String str2) {
        byte[] bytes = getBytes(str, str2);
        byte[] bArr = new byte[bytes.length + 1];
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        return bArr;
    }

    public static char[] toCharArray(String str) {
        char[] charArray = str.toCharArray();
        char[] cArr = new char[charArray.length + 1];
        System.arraycopy(charArray, 0, cArr, 0, charArray.length);
        return cArr;
    }

    private static void loadNativeDispatchLibrary() {
        if (!Boolean.getBoolean("jna.nounpack")) {
            try {
                removeTemporaryFiles();
            } catch (IOException e) {
                System.err.println("JNA Warning: IOException removing temporary files: " + e.getMessage());
            }
        }
        String property = System.getProperty("jna.boot.library.name", "jnidispatch");
        String property2 = System.getProperty("jna.boot.library.path");
        if (property2 != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(property2, File.pathSeparator);
            while (stringTokenizer.hasMoreTokens()) {
                File file = new File(new File(stringTokenizer.nextToken()), System.mapLibraryName(property).replace(".dylib", ".jnilib"));
                String absolutePath = file.getAbsolutePath();
                if (DEBUG_JNA_LOAD) {
                    System.out.println("Looking in " + absolutePath);
                }
                if (file.exists()) {
                    try {
                        if (DEBUG_JNA_LOAD) {
                            System.out.println("Trying " + absolutePath);
                        }
                        System.setProperty("jnidispatch.path", absolutePath);
                        System.load(absolutePath);
                        jnidispatchPath = absolutePath;
                        if (DEBUG_JNA_LOAD) {
                            System.out.println("Found jnidispatch at " + absolutePath);
                            return;
                        }
                        return;
                    } catch (UnsatisfiedLinkError unused) {
                    }
                }
                if (Platform.isMac()) {
                    String str = "dylib";
                    String str2 = "jnilib";
                    if (!absolutePath.endsWith("dylib")) {
                        str2 = "dylib";
                        str = "jnilib";
                    }
                    String str3 = String.valueOf(absolutePath.substring(0, absolutePath.lastIndexOf(str))) + str2;
                    if (DEBUG_JNA_LOAD) {
                        System.out.println("Looking in " + str3);
                    }
                    if (new File(str3).exists()) {
                        try {
                            if (DEBUG_JNA_LOAD) {
                                System.out.println("Trying " + str3);
                            }
                            System.setProperty("jnidispatch.path", str3);
                            System.load(str3);
                            jnidispatchPath = str3;
                            if (DEBUG_JNA_LOAD) {
                                System.out.println("Found jnidispatch at " + str3);
                                return;
                            }
                            return;
                        } catch (UnsatisfiedLinkError e2) {
                            System.err.println("File found at " + str3 + " but not loadable: " + e2.getMessage());
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        if (!Boolean.getBoolean("jna.nosys")) {
            try {
                if (DEBUG_JNA_LOAD) {
                    System.out.println("Trying (via loadLibrary) " + property);
                }
                System.loadLibrary(property);
                if (DEBUG_JNA_LOAD) {
                    System.out.println("Found jnidispatch on system path");
                    return;
                }
                return;
            } catch (UnsatisfiedLinkError unused2) {
            }
        }
        if (!Boolean.getBoolean("jna.noclasspath")) {
            loadNativeDispatchLibraryFromClasspath();
            return;
        }
        throw new UnsatisfiedLinkError("Unable to locate JNA native support library");
    }

    private static void loadNativeDispatchLibraryFromClasspath() {
        try {
            File extractFromResourcePath = extractFromResourcePath("/com/sun/jna/" + Platform.RESOURCE_PREFIX + "/" + System.mapLibraryName("jnidispatch").replace(".dylib", ".jnilib"), Native.class.getClassLoader());
            if (extractFromResourcePath == null && extractFromResourcePath == null) {
                throw new UnsatisfiedLinkError("Could not find JNA native support");
            }
            if (DEBUG_JNA_LOAD) {
                PrintStream printStream = System.out;
                printStream.println("Trying " + extractFromResourcePath.getAbsolutePath());
            }
            System.setProperty("jnidispatch.path", extractFromResourcePath.getAbsolutePath());
            System.load(extractFromResourcePath.getAbsolutePath());
            jnidispatchPath = extractFromResourcePath.getAbsolutePath();
            if (DEBUG_JNA_LOAD) {
                PrintStream printStream2 = System.out;
                printStream2.println("Found jnidispatch at " + jnidispatchPath);
            }
            if (!isUnpacked(extractFromResourcePath) || Boolean.getBoolean("jnidispatch.preserve")) {
                return;
            }
            deleteLibrary(extractFromResourcePath);
        } catch (IOException e) {
            throw new UnsatisfiedLinkError(e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isUnpacked(File file) {
        return file.getName().startsWith(JNA_TMPLIB_PREFIX);
    }

    public static File extractFromResourcePath(String str) throws IOException {
        return extractFromResourcePath(str, null);
    }

    public static File extractFromResourcePath(String str, ClassLoader classLoader) throws IOException {
        String str2;
        File file;
        File createTempFile;
        FileOutputStream fileOutputStream;
        boolean z = DEBUG_LOAD || (DEBUG_JNA_LOAD && str.indexOf("jnidispatch") != -1);
        if (classLoader == null && (classLoader = Thread.currentThread().getContextClassLoader()) == null) {
            classLoader = Native.class.getClassLoader();
        }
        if (z) {
            System.out.println("Looking in classpath from " + classLoader + " for " + str);
        }
        String mapSharedLibraryName = str.startsWith("/") ? str : NativeLibrary.mapSharedLibraryName(str);
        if (str.startsWith("/")) {
            str2 = str;
        } else {
            str2 = String.valueOf(Platform.RESOURCE_PREFIX) + "/" + mapSharedLibraryName;
        }
        if (str2.startsWith("/")) {
            str2 = str2.substring(1);
        }
        URL resource = classLoader.getResource(str2);
        if (resource == null && str2.startsWith(Platform.RESOURCE_PREFIX)) {
            resource = classLoader.getResource(mapSharedLibraryName);
        }
        if (resource == null) {
            String property = System.getProperty("java.class.path");
            if (classLoader instanceof URLClassLoader) {
                property = Arrays.asList(((URLClassLoader) classLoader).getURLs()).toString();
            }
            throw new IOException("Native library (" + str2 + ") not found in resource path (" + property + ")");
        }
        if (z) {
            System.out.println("Found library resource at " + resource);
        }
        FileOutputStream fileOutputStream2 = null;
        if (resource.getProtocol().toLowerCase().equals(ISKeyConstant.IMG_UPLOAD_KEY_FILE)) {
            try {
                file = new File(new URI(resource.toString()));
            } catch (URISyntaxException unused) {
                file = new File(resource.getPath());
            }
            File file2 = file;
            if (z) {
                System.out.println("Looking in " + file2.getAbsolutePath());
            }
            if (file2.exists()) {
                return file2;
            }
            throw new IOException("File URL " + resource + " could not be properly decoded");
        } else if (Boolean.getBoolean("jna.nounpack")) {
            return null;
        } else {
            InputStream resourceAsStream = classLoader.getResourceAsStream(str2);
            if (resourceAsStream == null) {
                throw new IOException("Can't obtain InputStream for " + str2);
            }
            try {
                try {
                    createTempFile = File.createTempFile(JNA_TMPLIB_PREFIX, Platform.isWindows() ? ".dll" : null, getTempDir());
                    if (!Boolean.getBoolean("jnidispatch.preserve")) {
                        createTempFile.deleteOnExit();
                    }
                    fileOutputStream = new FileOutputStream(createTempFile);
                } catch (IOException e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = resourceAsStream.read(bArr, 0, 1024);
                    if (read <= 0) {
                        try {
                            break;
                        } catch (IOException unused2) {
                        }
                    } else {
                        fileOutputStream.write(bArr, 0, read);
                    }
                }
                resourceAsStream.close();
                try {
                    fileOutputStream.close();
                } catch (IOException unused3) {
                }
                return createTempFile;
            } catch (IOException e2) {
                e = e2;
                fileOutputStream2 = fileOutputStream;
                throw new IOException("Failed to create temporary file for " + str + " library: " + e.getMessage());
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                try {
                    resourceAsStream.close();
                } catch (IOException unused4) {
                }
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException unused5) {
                    }
                }
                throw th;
            }
        }
    }

    public static Library synchronizedLibrary(final Library library) {
        Class<?> cls = library.getClass();
        if (!Proxy.isProxyClass(cls)) {
            throw new IllegalArgumentException("Library must be a proxy class");
        }
        InvocationHandler invocationHandler = Proxy.getInvocationHandler(library);
        if (!(invocationHandler instanceof Library.Handler)) {
            throw new IllegalArgumentException("Unrecognized proxy handler: " + invocationHandler);
        }
        final Library.Handler handler = (Library.Handler) invocationHandler;
        return (Library) Proxy.newProxyInstance(cls.getClassLoader(), cls.getInterfaces(), new InvocationHandler() { // from class: com.sun.jna.Native.4
            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                Object invoke;
                synchronized (Library.Handler.this.getNativeLibrary()) {
                    invoke = Library.Handler.this.invoke(library, method, objArr);
                }
                return invoke;
            }
        });
    }

    public static String getWebStartLibraryPath(String str) {
        if (System.getProperty("javawebstart.version") == null) {
            return null;
        }
        try {
            String str2 = (String) ((Method) AccessController.doPrivileged(new PrivilegedAction<Method>() { // from class: com.sun.jna.Native.5
                @Override // java.security.PrivilegedAction
                public Method run() {
                    try {
                        Method declaredMethod = ClassLoader.class.getDeclaredMethod("findLibrary", String.class);
                        declaredMethod.setAccessible(true);
                        return declaredMethod;
                    } catch (Exception unused) {
                        return null;
                    }
                }
            })).invoke(Native.class.getClassLoader(), str);
            if (str2 != null) {
                return new File(str2).getParent();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    static void markTemporaryFile(File file) {
        try {
            File parentFile = file.getParentFile();
            new File(parentFile, String.valueOf(file.getName()) + ".x").createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    static File getTempDir() throws IOException {
        File file;
        String property = System.getProperty("jna.tmpdir");
        if (property != null) {
            file = new File(property);
            file.mkdirs();
        } else {
            file = new File(System.getProperty("java.io.tmpdir"));
            File file2 = new File(file, "jna-" + System.getProperty("user.name").hashCode());
            file2.mkdirs();
            if (file2.exists() && file2.canWrite()) {
                file = file2;
            }
        }
        if (!file.exists()) {
            throw new IOException("JNA temporary directory '" + file + "' does not exist");
        }
        if (!file.canWrite()) {
            PrintStream printStream = System.out;
            printStream.println("JNA temporary directory '" + file + "' is not writable");
        }
        return file;
    }

    static void removeTemporaryFiles() throws IOException {
        File[] listFiles = getTempDir().listFiles(new FilenameFilter() { // from class: com.sun.jna.Native.6
            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                return str.endsWith(".x") && str.startsWith(Native.JNA_TMPLIB_PREFIX);
            }
        });
        for (int i = 0; listFiles != null && i < listFiles.length; i++) {
            File file = listFiles[i];
            String name = file.getName();
            File file2 = new File(file.getParentFile(), name.substring(0, name.length() - 2));
            if (!file2.exists() || file2.delete()) {
                file.delete();
            }
        }
    }

    public static int getNativeSize(Class<?> cls, Object obj) {
        if (cls.isArray()) {
            int length = Array.getLength(obj);
            if (length > 0) {
                return length * getNativeSize(cls.getComponentType(), Array.get(obj, 0));
            }
            throw new IllegalArgumentException("Arrays of length zero not allowed: " + cls);
        } else if (Structure.class.isAssignableFrom(cls) && !Structure.ByReference.class.isAssignableFrom(cls)) {
            return Structure.size(cls, (Structure) obj);
        } else {
            try {
                return getNativeSize(cls);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("The type \"" + cls.getName() + "\" is not supported: " + e.getMessage());
            }
        }
    }

    public static int getNativeSize(Class<?> cls) {
        if (NativeMapped.class.isAssignableFrom(cls)) {
            cls = NativeMappedConverter.getInstance(cls).nativeType();
        }
        if (cls == Boolean.TYPE || cls == Boolean.class) {
            return 4;
        }
        if (cls == Byte.TYPE || cls == Byte.class) {
            return 1;
        }
        if (cls == Short.TYPE || cls == Short.class) {
            return 2;
        }
        if (cls == Character.TYPE || cls == Character.class) {
            return WCHAR_SIZE;
        }
        if (cls == Integer.TYPE || cls == Integer.class) {
            return 4;
        }
        if (cls == Long.TYPE || cls == Long.class) {
            return 8;
        }
        if (cls == Float.TYPE || cls == Float.class) {
            return 4;
        }
        if (cls == Double.TYPE || cls == Double.class) {
            return 8;
        }
        if (Structure.class.isAssignableFrom(cls)) {
            if (Structure.ByValue.class.isAssignableFrom(cls)) {
                return Structure.size(cls);
            }
            return POINTER_SIZE;
        } else if (Pointer.class.isAssignableFrom(cls) || ((Platform.HAS_BUFFERS && Buffers.isBuffer(cls)) || Callback.class.isAssignableFrom(cls) || String.class == cls || WString.class == cls)) {
            return POINTER_SIZE;
        } else {
            throw new IllegalArgumentException("Native size for type \"" + cls.getName() + "\" is unknown");
        }
    }

    public static boolean isSupportedNativeType(Class<?> cls) {
        if (Structure.class.isAssignableFrom(cls)) {
            return true;
        }
        return getNativeSize(cls) != 0;
    }

    public static void setCallbackExceptionHandler(Callback.UncaughtExceptionHandler uncaughtExceptionHandler) {
        if (uncaughtExceptionHandler == null) {
            uncaughtExceptionHandler = DEFAULT_HANDLER;
        }
        callbackExceptionHandler = uncaughtExceptionHandler;
    }

    public static Callback.UncaughtExceptionHandler getCallbackExceptionHandler() {
        return callbackExceptionHandler;
    }

    public static void register(String str) {
        register(findDirectMappedClass(getCallingClass()), str);
    }

    public static void register(NativeLibrary nativeLibrary) {
        register(findDirectMappedClass(getCallingClass()), nativeLibrary);
    }

    static Class<?> findDirectMappedClass(Class<?> cls) {
        for (Method method : cls.getDeclaredMethods()) {
            if ((method.getModifiers() & 256) != 0) {
                return cls;
            }
        }
        int lastIndexOf = cls.getName().lastIndexOf("$");
        if (lastIndexOf != -1) {
            try {
                return findDirectMappedClass(Class.forName(cls.getName().substring(0, lastIndexOf), true, cls.getClassLoader()));
            } catch (ClassNotFoundException unused) {
            }
        }
        throw new IllegalArgumentException("Can't determine class with native methods from the current context (" + cls + ")");
    }

    static Class<?> getCallingClass() {
        Class<?>[] classContext = new SecurityManager() { // from class: com.sun.jna.Native.7
            @Override // java.lang.SecurityManager
            public Class<?>[] getClassContext() {
                return super.getClassContext();
            }
        }.getClassContext();
        if (classContext == null) {
            throw new IllegalStateException("The SecurityManager implementation on this platform is broken; you must explicitly provide the class to register");
        }
        if (classContext.length < 4) {
            throw new IllegalStateException("This method must be called from the static initializer of a class");
        }
        return classContext[3];
    }

    public static void setCallbackThreadInitializer(Callback callback, CallbackThreadInitializer callbackThreadInitializer) {
        CallbackReference.setCallbackThreadInitializer(callback, callbackThreadInitializer);
    }

    private static void unregisterAll() {
        synchronized (registeredClasses) {
            for (Map.Entry<Class<?>, long[]> entry : registeredClasses.entrySet()) {
                unregister(entry.getKey(), entry.getValue());
            }
            registeredClasses.clear();
        }
    }

    public static void unregister() {
        unregister(findDirectMappedClass(getCallingClass()));
    }

    public static void unregister(Class<?> cls) {
        synchronized (registeredClasses) {
            long[] jArr = registeredClasses.get(cls);
            if (jArr != null) {
                unregister(cls, jArr);
                registeredClasses.remove(cls);
                registeredLibraries.remove(cls);
            }
        }
    }

    public static boolean registered(Class<?> cls) {
        boolean containsKey;
        synchronized (registeredClasses) {
            containsKey = registeredClasses.containsKey(cls);
        }
        return containsKey;
    }

    static String getSignature(Class<?> cls) {
        if (cls.isArray()) {
            return "[" + getSignature(cls.getComponentType());
        }
        if (cls.isPrimitive()) {
            if (cls == Void.TYPE) {
                return "V";
            }
            if (cls == Boolean.TYPE) {
                return "Z";
            }
            if (cls == Byte.TYPE) {
                return "B";
            }
            if (cls == Short.TYPE) {
                return "S";
            }
            if (cls == Character.TYPE) {
                return "C";
            }
            if (cls == Integer.TYPE) {
                return "I";
            }
            if (cls == Long.TYPE) {
                return "J";
            }
            if (cls == Float.TYPE) {
                return "F";
            }
            if (cls == Double.TYPE) {
                return "D";
            }
        }
        return "L" + replace(".", "/", cls.getName()) + ";";
    }

    static String replace(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            int indexOf = str3.indexOf(str);
            if (indexOf == -1) {
                sb.append(str3);
                return sb.toString();
            }
            sb.append(str3.substring(0, indexOf));
            sb.append(str2);
            str3 = str3.substring(indexOf + str.length());
        }
    }

    private static int getConversion(Class<?> cls, TypeMapper typeMapper) {
        if (cls == Boolean.class) {
            cls = Boolean.TYPE;
        } else if (cls == Byte.class) {
            cls = Byte.TYPE;
        } else if (cls == Short.class) {
            cls = Short.TYPE;
        } else if (cls == Character.class) {
            cls = Character.TYPE;
        } else if (cls == Integer.class) {
            cls = Integer.TYPE;
        } else if (cls == Long.class) {
            cls = Long.TYPE;
        } else if (cls == Float.class) {
            cls = Float.TYPE;
        } else if (cls == Double.class) {
            cls = Double.TYPE;
        } else if (cls == Void.class) {
            cls = Void.TYPE;
        }
        if (typeMapper != null) {
            FromNativeConverter fromNativeConverter = typeMapper.getFromNativeConverter(cls);
            ToNativeConverter toNativeConverter = typeMapper.getToNativeConverter(cls);
            if (fromNativeConverter != null) {
                Class<?> nativeType = fromNativeConverter.nativeType();
                if (nativeType == String.class) {
                    return 24;
                }
                return nativeType == WString.class ? 25 : 23;
            } else if (toNativeConverter != null) {
                Class<?> nativeType2 = toNativeConverter.nativeType();
                if (nativeType2 == String.class) {
                    return 24;
                }
                return nativeType2 == WString.class ? 25 : 23;
            }
        }
        if (Pointer.class.isAssignableFrom(cls)) {
            return 1;
        }
        if (String.class == cls) {
            return 2;
        }
        if (WString.class.isAssignableFrom(cls)) {
            return 20;
        }
        if (Platform.HAS_BUFFERS && Buffers.isBuffer(cls)) {
            return 5;
        }
        if (Structure.class.isAssignableFrom(cls)) {
            return Structure.ByValue.class.isAssignableFrom(cls) ? 4 : 3;
        }
        if (cls.isArray()) {
            char charAt = cls.getName().charAt(1);
            if (charAt != 'F') {
                if (charAt != 'S') {
                    if (charAt != 'Z') {
                        if (charAt != 'I') {
                            if (charAt != 'J') {
                                switch (charAt) {
                                    case 'B':
                                        return 6;
                                    case 'C':
                                        return 8;
                                    case 'D':
                                        return 12;
                                }
                            }
                            return 10;
                        }
                        return 9;
                    }
                    return 13;
                }
                return 7;
            }
            return 11;
        }
        if (cls.isPrimitive()) {
            return cls == Boolean.TYPE ? 14 : 0;
        } else if (Callback.class.isAssignableFrom(cls)) {
            return 15;
        } else {
            if (IntegerType.class.isAssignableFrom(cls)) {
                return 21;
            }
            if (PointerType.class.isAssignableFrom(cls)) {
                return 22;
            }
            if (NativeMapped.class.isAssignableFrom(cls)) {
                Class<?> nativeType3 = NativeMappedConverter.getInstance(cls).nativeType();
                if (nativeType3 == String.class) {
                    return 18;
                }
                return nativeType3 == WString.class ? 19 : 17;
            }
            return -1;
        }
    }

    public static void register(Class<?> cls, String str) {
        register(cls, NativeLibrary.getInstance(str, Collections.singletonMap(Library.OPTION_CLASSLOADER, cls.getClassLoader())));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:15|(4:(15:(13:18|23|(3:26|(4:28|(1:60)(2:36|(1:59))|(4:43|(1:45)|55|56)(2:57|58)|49)(3:61|62|63)|24)|65|66|(2:67|(2:87|88)(2:69|(2:72|73)(1:71)))|74|75|76|77|78|79|80)(1:96)|95|22|23|(1:24)|65|66|(3:67|(0)(0)|71)|74|75|76|77|78|79|80)(1:97)|78|79|80)|21|22|23|(1:24)|65|66|(3:67|(0)(0)|71)|74|75|76|77) */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0181, code lost:
        r0 = r8;
        r30 = r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x011d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void register(Class<?> cls, NativeLibrary nativeLibrary) {
        int i;
        long j;
        FromNativeConverter fromNativeConverter;
        long j2;
        long j3;
        int i2;
        Class<?>[] exceptionTypes;
        int i3;
        boolean z;
        String str;
        Method method;
        long j4;
        ArrayList arrayList;
        Class<?> cls2 = cls;
        NativeLibrary nativeLibrary2 = nativeLibrary;
        Method[] declaredMethods = cls.getDeclaredMethods();
        ArrayList arrayList2 = new ArrayList();
        Map<String, ?> options = nativeLibrary.getOptions();
        TypeMapper typeMapper = (TypeMapper) options.get(Library.OPTION_TYPE_MAPPER);
        Object obj = null;
        cacheOptions(cls2, options, null);
        int length = declaredMethods.length;
        int i4 = 0;
        while (i4 < length) {
            Object obj2 = obj;
            ArrayList arrayList3 = arrayList2;
            TypeMapper typeMapper2 = typeMapper;
            Method method2 = declaredMethods[i4];
            if ((method2.getModifiers() & 256) != 0) {
                arrayList = arrayList3;
                arrayList.add(method2);
            } else {
                arrayList = arrayList3;
            }
            i4++;
            nativeLibrary2 = nativeLibrary;
            arrayList2 = arrayList;
            typeMapper = typeMapper2;
            obj = obj2;
        }
        int size = arrayList2.size();
        long[] jArr = new long[size];
        int i5 = 0;
        while (i5 < size) {
            Method method3 = (Method) arrayList2.get(i5);
            Class<?> returnType = method3.getReturnType();
            Class<?>[] parameterTypes = method3.getParameterTypes();
            long[] jArr2 = new long[parameterTypes.length];
            long[] jArr3 = new long[parameterTypes.length];
            int[] iArr = new int[parameterTypes.length];
            ToNativeConverter[] toNativeConverterArr = new ToNativeConverter[parameterTypes.length];
            int conversion = getConversion(returnType, typeMapper);
            if (conversion == -1) {
                throw new IllegalArgumentException(returnType + " is not a supported return type (in method " + method3.getName() + " in " + cls2 + ")");
            }
            try {
                if (conversion == 3) {
                    i = i5;
                    j = Structure.FFIType.get(Pointer.class).peer;
                } else {
                    if (conversion != 4) {
                        switch (conversion) {
                            default:
                                switch (conversion) {
                                    case 21:
                                    case 22:
                                        break;
                                    case 23:
                                    case 24:
                                    case 25:
                                        i = i5;
                                        FromNativeConverter fromNativeConverter2 = typeMapper.getFromNativeConverter(returnType);
                                        fromNativeConverter = fromNativeConverter2;
                                        j3 = Structure.FFIType.get(returnType.isPrimitive() ? returnType : Pointer.class).peer;
                                        j2 = Structure.FFIType.get(fromNativeConverter2.nativeType()).peer;
                                        break;
                                    default:
                                        i = i5;
                                        j = Structure.FFIType.get(returnType).peer;
                                        break;
                                }
                            case 17:
                            case 18:
                            case 19:
                                i = i5;
                                j3 = Structure.FFIType.get(Pointer.class).peer;
                                j4 = Structure.FFIType.get(NativeMappedConverter.getInstance(returnType).nativeType()).peer;
                                break;
                        }
                        String str2 = "(";
                        i2 = 0;
                        while (i2 < parameterTypes.length) {
                            Method method4 = method3;
                            int i6 = size;
                            long[] jArr4 = jArr;
                            ArrayList arrayList4 = arrayList2;
                            TypeMapper typeMapper3 = typeMapper;
                            Class<?> cls3 = parameterTypes[i2];
                            str2 = String.valueOf(str2) + getSignature(cls3);
                            int conversion2 = getConversion(cls3, typeMapper3);
                            iArr[i2] = conversion2;
                            if (conversion2 == -1) {
                                throw new IllegalArgumentException(cls3 + " is not a supported argument type (in method " + method4.getName() + " in " + cls2 + ")");
                            }
                            if (conversion2 == 17 || conversion2 == 18 || conversion2 == 19 || conversion2 == 21) {
                                cls3 = NativeMappedConverter.getInstance(cls3).nativeType();
                            } else if (conversion2 == 23 || conversion2 == 24 || conversion2 == 25) {
                                toNativeConverterArr[i2] = typeMapper3.getToNativeConverter(cls3);
                            }
                            if (conversion2 != 0) {
                                if (conversion2 != 4) {
                                    switch (conversion2) {
                                        default:
                                            switch (conversion2) {
                                                case 21:
                                                case 22:
                                                    break;
                                                case 23:
                                                case 24:
                                                case 25:
                                                    if (!cls3.isPrimitive()) {
                                                        cls3 = Pointer.class;
                                                    }
                                                    jArr3[i2] = Structure.FFIType.get(cls3).peer;
                                                    jArr2[i2] = Structure.FFIType.get(toNativeConverterArr[i2].nativeType()).peer;
                                                    break;
                                                default:
                                                    long j5 = Structure.FFIType.get(Pointer.class).peer;
                                                    jArr2[i2] = j5;
                                                    jArr3[i2] = j5;
                                                    break;
                                            }
                                        case 17:
                                        case 18:
                                        case 19:
                                            jArr2[i2] = Structure.FFIType.get(cls3).peer;
                                            jArr3[i2] = Structure.FFIType.get(Pointer.class).peer;
                                            break;
                                    }
                                }
                                jArr2[i2] = Structure.FFIType.get(cls3).peer;
                                jArr3[i2] = Structure.FFIType.get(Pointer.class).peer;
                            } else {
                                long j6 = Structure.FFIType.get(cls3).peer;
                                jArr2[i2] = j6;
                                jArr3[i2] = j6;
                            }
                            i2++;
                            nativeLibrary2 = nativeLibrary;
                            typeMapper = typeMapper3;
                            method3 = method4;
                            size = i6;
                            jArr = jArr4;
                            arrayList2 = arrayList4;
                        }
                        StringBuilder sb = new StringBuilder(String.valueOf(String.valueOf(str2) + ")"));
                        sb.append(getSignature(returnType));
                        String sb2 = sb.toString();
                        exceptionTypes = method3.getExceptionTypes();
                        i3 = 0;
                        while (true) {
                            if (i3 >= exceptionTypes.length) {
                                z = false;
                            } else if (LastErrorException.class.isAssignableFrom(exceptionTypes[i3])) {
                                z = true;
                            } else {
                                i3++;
                                nativeLibrary2 = nativeLibrary;
                            }
                        }
                        Function function = nativeLibrary2.getFunction(method3.getName(), method3);
                        ArrayList arrayList5 = arrayList2;
                        TypeMapper typeMapper4 = typeMapper;
                        method = method3;
                        int i7 = size;
                        long[] jArr5 = jArr;
                        str = sb2;
                        jArr5[i] = registerMethod(cls, method3.getName(), sb2, iArr, jArr3, jArr2, conversion, j3, j2, method, function.peer, function.getCallingConvention(), z, toNativeConverterArr, fromNativeConverter, function.encoding);
                        i5 = i + 1;
                        cls2 = cls;
                        nativeLibrary2 = nativeLibrary;
                        size = i7;
                        jArr = jArr5;
                        arrayList2 = arrayList5;
                        typeMapper = typeMapper4;
                    } else {
                        i = i5;
                        j3 = Structure.FFIType.get(Pointer.class).peer;
                        j4 = Structure.FFIType.get(returnType).peer;
                    }
                    j2 = j4;
                    fromNativeConverter = null;
                    String str22 = "(";
                    i2 = 0;
                    while (i2 < parameterTypes.length) {
                    }
                    StringBuilder sb3 = new StringBuilder(String.valueOf(String.valueOf(str22) + ")"));
                    sb3.append(getSignature(returnType));
                    String sb22 = sb3.toString();
                    exceptionTypes = method3.getExceptionTypes();
                    i3 = 0;
                    while (true) {
                        if (i3 >= exceptionTypes.length) {
                        }
                        i3++;
                        nativeLibrary2 = nativeLibrary;
                    }
                    Function function2 = nativeLibrary2.getFunction(method3.getName(), method3);
                    ArrayList arrayList52 = arrayList2;
                    TypeMapper typeMapper42 = typeMapper;
                    method = method3;
                    int i72 = size;
                    long[] jArr52 = jArr;
                    str = sb22;
                    jArr52[i] = registerMethod(cls, method3.getName(), sb22, iArr, jArr3, jArr2, conversion, j3, j2, method, function2.peer, function2.getCallingConvention(), z, toNativeConverterArr, fromNativeConverter, function2.encoding);
                    i5 = i + 1;
                    cls2 = cls;
                    nativeLibrary2 = nativeLibrary;
                    size = i72;
                    jArr = jArr52;
                    arrayList2 = arrayList52;
                    typeMapper = typeMapper42;
                }
                jArr52[i] = registerMethod(cls, method3.getName(), sb22, iArr, jArr3, jArr2, conversion, j3, j2, method, function2.peer, function2.getCallingConvention(), z, toNativeConverterArr, fromNativeConverter, function2.encoding);
                i5 = i + 1;
                cls2 = cls;
                nativeLibrary2 = nativeLibrary;
                size = i72;
                jArr = jArr52;
                arrayList2 = arrayList52;
                typeMapper = typeMapper42;
            } catch (NoSuchMethodError unused) {
                throw new UnsatisfiedLinkError("No method " + method.getName() + " with signature " + str + " in " + cls);
            }
            j3 = j;
            j2 = j3;
            fromNativeConverter = null;
            String str222 = "(";
            i2 = 0;
            while (i2 < parameterTypes.length) {
            }
            StringBuilder sb32 = new StringBuilder(String.valueOf(String.valueOf(str222) + ")"));
            sb32.append(getSignature(returnType));
            String sb222 = sb32.toString();
            exceptionTypes = method3.getExceptionTypes();
            i3 = 0;
            while (true) {
                if (i3 >= exceptionTypes.length) {
                }
                i3++;
                nativeLibrary2 = nativeLibrary;
            }
            Function function22 = nativeLibrary2.getFunction(method3.getName(), method3);
            ArrayList arrayList522 = arrayList2;
            TypeMapper typeMapper422 = typeMapper;
            method = method3;
            int i722 = size;
            long[] jArr522 = jArr;
            str = sb222;
        }
        synchronized (registeredClasses) {
            registeredClasses.put(cls2, jArr);
            registeredLibraries.put(cls2, nativeLibrary2);
        }
    }

    private static Map<String, Object> cacheOptions(Class<?> cls, Map<String, ?> map, Object obj) {
        HashMap hashMap = new HashMap(map);
        hashMap.put(_OPTION_ENCLOSING_LIBRARY, cls);
        Map<Class<?>, Reference<?>> map2 = libraries;
        synchronized (map2) {
            typeOptions.put(cls, hashMap);
            if (obj != null) {
                map2.put(cls, new WeakReference(obj));
            }
            if (!cls.isInterface() && Library.class.isAssignableFrom(cls)) {
                Class<?>[] interfaces = cls.getInterfaces();
                int length = interfaces.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    Class<?> cls2 = interfaces[i];
                    if (Library.class.isAssignableFrom(cls2)) {
                        cacheOptions(cls2, hashMap, obj);
                        break;
                    }
                    i++;
                }
            }
        }
        return hashMap;
    }

    private static NativeMapped fromNative(Class<?> cls, Object obj) {
        return (NativeMapped) NativeMappedConverter.getInstance(cls).fromNative(obj, new FromNativeContext(cls));
    }

    private static NativeMapped fromNative(Method method, Object obj) {
        Class<?> returnType = method.getReturnType();
        return (NativeMapped) NativeMappedConverter.getInstance(returnType).fromNative(obj, new MethodResultContext(returnType, null, null, method));
    }

    private static Class<?> nativeType(Class<?> cls) {
        return NativeMappedConverter.getInstance(cls).nativeType();
    }

    private static Object toNative(ToNativeConverter toNativeConverter, Object obj) {
        return toNativeConverter.toNative(obj, new ToNativeContext());
    }

    private static Object fromNative(FromNativeConverter fromNativeConverter, Object obj, Method method) {
        return fromNativeConverter.fromNative(obj, new MethodResultContext(method.getReturnType(), null, null, method));
    }

    public static void main(String[] strArr) {
        Package r3 = Native.class.getPackage();
        String specificationTitle = r3 != null ? r3.getSpecificationTitle() : "Java Native Access (JNA)";
        String str = specificationTitle != null ? specificationTitle : "Java Native Access (JNA)";
        String str2 = Version.VERSION;
        String specificationVersion = r3 != null ? r3.getSpecificationVersion() : Version.VERSION;
        if (specificationVersion != null) {
            str2 = specificationVersion;
        }
        System.out.println(String.valueOf(str) + " API Version " + str2);
        String implementationVersion = r3 != null ? r3.getImplementationVersion() : "4.2.0 (package information missing)";
        String str3 = implementationVersion != null ? implementationVersion : "4.2.0 (package information missing)";
        PrintStream printStream = System.out;
        printStream.println("Version: " + str3);
        PrintStream printStream2 = System.out;
        printStream2.println(" Native: " + getNativeVersion() + " (" + getAPIChecksum() + ")");
        PrintStream printStream3 = System.out;
        StringBuilder sb = new StringBuilder(" Prefix: ");
        sb.append(Platform.RESOURCE_PREFIX);
        printStream3.println(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Structure invokeStructure(long j, int i, Object[] objArr, Structure structure) {
        invokeStructure(j, i, objArr, structure.getPointer().peer, structure.getTypeInfo().peer);
        return structure;
    }

    static long open(String str) {
        return open(str, -1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Pointer getPointer(long j) {
        long _getPointer = _getPointer(j);
        if (_getPointer == 0) {
            return null;
        }
        return new Pointer(_getPointer);
    }

    static String getString(long j) {
        return getString(j, getDefaultStringEncoding());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getString(long j, String str) {
        byte[] stringBytes = getStringBytes(j);
        if (str != null) {
            try {
                return new String(stringBytes, str);
            } catch (UnsupportedEncodingException unused) {
            }
        }
        return new String(stringBytes);
    }

    public static void detach(boolean z) {
        Thread currentThread = Thread.currentThread();
        if (z) {
            nativeThreads.remove(currentThread);
            nativeThreadTerminationFlag.get();
            setDetachState(true, 0L);
            return;
        }
        Map<Thread, Pointer> map = nativeThreads;
        if (map.containsKey(currentThread)) {
            return;
        }
        Memory memory = nativeThreadTerminationFlag.get();
        map.put(currentThread, memory);
        setDetachState(false, memory.peer);
    }

    static Pointer getTerminationFlag(Thread thread) {
        return nativeThreads.get(thread);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class Buffers {
        private Buffers() {
        }

        static boolean isBuffer(Class<?> cls) {
            return Buffer.class.isAssignableFrom(cls);
        }
    }
}