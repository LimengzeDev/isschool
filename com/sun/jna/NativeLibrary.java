package com.sun.jna;

import java.io.BufferedReader;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.StringTokenizer;

public class NativeLibrary {
    private static final int DEFAULT_OPEN_OPTIONS = -1;
    private static final List<String> librarySearchPath;
    final int callFlags;
    private String encoding;
    private final Map<String, Function> functions;
    private long handle;
    private final String libraryName;
    private final String libraryPath;
    final Map<String, ?> options;
    private static final Map<String, Reference<NativeLibrary>> libraries = new HashMap();
    private static final Map<String, List<String>> searchPaths = Collections.synchronizedMap(new HashMap());

    static {
        ArrayList arrayList = new ArrayList();
        librarySearchPath = arrayList;
        if (Native.POINTER_SIZE == 0) {
            throw new Error("Native library not initialized");
        }
        String webStartLibraryPath = Native.getWebStartLibraryPath("jnidispatch");
        if (webStartLibraryPath != null) {
            arrayList.add(webStartLibraryPath);
        }
        if (System.getProperty("jna.platform.library.path") == null && !Platform.isWindows()) {
            String str = (Platform.isLinux() || Platform.isSolaris() || Platform.isFreeBSD() || Platform.iskFreeBSD()) ? (Platform.isSolaris() ? "/" : "") + (Pointer.SIZE * 8) : "";
            String[] strArr = {"/usr/lib" + str, "/lib" + str, "/usr/lib", "/lib"};
            if (Platform.isLinux() || Platform.iskFreeBSD() || Platform.isGNU()) {
                String multiArchPath = getMultiArchPath();
                strArr = new String[]{"/usr/lib/" + multiArchPath, "/lib/" + multiArchPath, "/usr/lib" + str, "/lib" + str, "/usr/lib", "/lib"};
            }
            if (Platform.isLinux()) {
                ArrayList<String> linuxLdPaths = getLinuxLdPaths();
                for (int length = strArr.length - 1; length >= 0; length--) {
                    int indexOf = linuxLdPaths.indexOf(strArr[length]);
                    if (indexOf != -1) {
                        linuxLdPaths.remove(indexOf);
                    }
                    linuxLdPaths.add(0, strArr[length]);
                }
                strArr = (String[]) linuxLdPaths.toArray(new String[linuxLdPaths.size()]);
            }
            String str2 = "";
            String str3 = str2;
            for (int i = 0; i < strArr.length; i++) {
                File file = new File(strArr[i]);
                if (file.exists() && file.isDirectory()) {
                    str2 = String.valueOf(str2) + str3 + strArr[i];
                    str3 = File.pathSeparator;
                }
            }
            if (!"".equals(str2)) {
                System.setProperty("jna.platform.library.path", str2);
            }
        }
        librarySearchPath.addAll(initPaths("jna.platform.library.path"));
    }

    private static String functionKey(String str, int i, String str2) {
        return String.valueOf(str) + "|" + i + "|" + str2;
    }

    private NativeLibrary(String str, String str2, long j, Map<String, ?> map) {
        HashMap hashMap = new HashMap();
        this.functions = hashMap;
        String libraryName = getLibraryName(str);
        this.libraryName = libraryName;
        this.libraryPath = str2;
        this.handle = j;
        Object obj = map.get(Library.OPTION_CALLING_CONVENTION);
        int intValue = obj instanceof Number ? ((Number) obj).intValue() : 0;
        this.callFlags = intValue;
        this.options = map;
        String str3 = (String) map.get(Library.OPTION_STRING_ENCODING);
        this.encoding = str3;
        if (str3 == null) {
            this.encoding = Native.getDefaultStringEncoding();
        }
        if (Platform.isWindows() && "kernel32".equals(libraryName.toLowerCase())) {
            synchronized (hashMap) {
                hashMap.put(functionKey("GetLastError", intValue, this.encoding), new Function(this, "GetLastError", 63, this.encoding) { // from class: com.sun.jna.NativeLibrary.1
                    @Override // com.sun.jna.Function
                    Object invoke(Object[] objArr, Class<?> cls, boolean z) {
                        return Integer.valueOf(Native.getLastError());
                    }
                });
            }
        }
    }

    private static int openFlags(Map<String, ?> map) {
        Object obj = map.get(Library.OPTION_OPEN_FLAGS);
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        return -1;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:86:0x01c4 -> B:130:0x01f2). Please submit an issue!!! */
    private static NativeLibrary loadLibrary(String str, Map<String, ?> map) {
        long j;
        if (Native.DEBUG_LOAD) {
            System.out.println("Looking for library '" + str + "'");
        }
        boolean isAbsolute = new File(str).isAbsolute();
        ArrayList arrayList = new ArrayList();
        int openFlags = openFlags(map);
        String webStartLibraryPath = Native.getWebStartLibraryPath(str);
        if (webStartLibraryPath != null) {
            if (Native.DEBUG_LOAD) {
                System.out.println("Adding web start path " + webStartLibraryPath);
            }
            arrayList.add(webStartLibraryPath);
        }
        List<String> list = searchPaths.get(str);
        if (list != null) {
            synchronized (list) {
                arrayList.addAll(0, list);
            }
        }
        if (Native.DEBUG_LOAD) {
            System.out.println("Adding paths from jna.library.path: " + System.getProperty("jna.library.path"));
        }
        arrayList.addAll(initPaths("jna.library.path"));
        String findLibraryPath = findLibraryPath(str, arrayList);
        try {
            if (Native.DEBUG_LOAD) {
                System.out.println("Trying " + findLibraryPath);
            }
            j = Native.open(findLibraryPath, openFlags);
        } catch (UnsatisfiedLinkError unused) {
            if (Native.DEBUG_LOAD) {
                System.out.println("Adding system paths: " + librarySearchPath);
            }
            arrayList.addAll(librarySearchPath);
            j = 0;
        }
        if (j == 0) {
            try {
                findLibraryPath = findLibraryPath(str, arrayList);
                if (Native.DEBUG_LOAD) {
                    System.out.println("Trying " + findLibraryPath);
                }
                j = Native.open(findLibraryPath, openFlags);
                if (j == 0) {
                    throw new UnsatisfiedLinkError("Failed to load library '" + str + "'");
                }
            } catch (UnsatisfiedLinkError e) {
                e = e;
                try {
                    if (Platform.isAndroid()) {
                        if (Native.DEBUG_LOAD) {
                            System.out.println("Preload (via System.loadLibrary) " + str);
                        }
                        System.loadLibrary(str);
                        j = Native.open(findLibraryPath, openFlags);
                    } else {
                        try {
                        } catch (UnsatisfiedLinkError e2) {
                            e = e2;
                        }
                        if (Platform.isLinux() || Platform.isFreeBSD()) {
                            if (Native.DEBUG_LOAD) {
                                System.out.println("Looking for version variants");
                            }
                            findLibraryPath = matchLibrary(str, arrayList);
                            if (findLibraryPath != null) {
                                if (Native.DEBUG_LOAD) {
                                    System.out.println("Trying " + findLibraryPath);
                                }
                                j = Native.open(findLibraryPath, openFlags);
                            }
                        } else if (Platform.isMac() && !str.endsWith(".dylib")) {
                            if (Native.DEBUG_LOAD) {
                                System.out.println("Looking for matching frameworks");
                            }
                            findLibraryPath = matchFramework(str);
                            if (findLibraryPath != null) {
                                if (Native.DEBUG_LOAD) {
                                    System.out.println("Trying " + findLibraryPath);
                                }
                                j = Native.open(findLibraryPath, openFlags);
                            }
                        } else if (Platform.isWindows() && !isAbsolute) {
                            if (Native.DEBUG_LOAD) {
                                System.out.println("Looking for lib- prefix");
                            }
                            findLibraryPath = findLibraryPath("lib" + str, arrayList);
                            if (findLibraryPath != null) {
                                if (Native.DEBUG_LOAD) {
                                    System.out.println("Trying " + findLibraryPath);
                                }
                                j = Native.open(findLibraryPath, openFlags);
                            }
                        }
                    }
                } catch (UnsatisfiedLinkError e3) {
                    e = e3;
                }
                if (j == 0) {
                    try {
                        File extractFromResourcePath = Native.extractFromResourcePath(str, (ClassLoader) map.get(Library.OPTION_CLASSLOADER));
                        j = Native.open(extractFromResourcePath.getAbsolutePath(), openFlags);
                        findLibraryPath = extractFromResourcePath.getAbsolutePath();
                        if (Native.isUnpacked(extractFromResourcePath)) {
                            Native.deleteLibrary(extractFromResourcePath);
                        }
                    } catch (IOException e4) {
                        e = new UnsatisfiedLinkError(e4.getMessage());
                    }
                }
                if (j == 0) {
                    throw new UnsatisfiedLinkError("Unable to load library '" + str + "': " + e.getMessage());
                }
            }
        }
        String str2 = findLibraryPath;
        long j2 = j;
        if (Native.DEBUG_LOAD) {
            System.out.println("Found library '" + str + "' at " + str2);
        }
        return new NativeLibrary(str, str2, j2, map);
    }

    static String matchFramework(String str) {
        File file = new File(str);
        if (file.isAbsolute()) {
            if (str.indexOf(".framework") != -1 && file.exists()) {
                return file.getAbsolutePath();
            }
            File file2 = new File(new File(file.getParentFile(), String.valueOf(file.getName()) + ".framework"), file.getName());
            if (file2.exists()) {
                return file2.getAbsolutePath();
            }
            return null;
        }
        String[] strArr = {System.getProperty("user.home"), "", "/System"};
        if (str.indexOf(".framework") == -1) {
            str = String.valueOf(str) + ".framework/" + str;
        }
        for (int i = 0; i < 3; i++) {
            String str2 = String.valueOf(strArr[i]) + "/Library/Frameworks/" + str;
            if (new File(str2).exists()) {
                return str2;
            }
        }
        return null;
    }

    private String getLibraryName(String str) {
        String mapSharedLibraryName = mapSharedLibraryName("---");
        int indexOf = mapSharedLibraryName.indexOf("---");
        if (indexOf > 0 && str.startsWith(mapSharedLibraryName.substring(0, indexOf))) {
            str = str.substring(indexOf);
        }
        int indexOf2 = str.indexOf(mapSharedLibraryName.substring(indexOf + 3));
        return indexOf2 != -1 ? str.substring(0, indexOf2) : str;
    }

    public static final NativeLibrary getInstance(String str) {
        return getInstance(str, Collections.emptyMap());
    }

    public static final NativeLibrary getInstance(String str, ClassLoader classLoader) {
        return getInstance(str, Collections.singletonMap(Library.OPTION_CLASSLOADER, classLoader));
    }

    public static final NativeLibrary getInstance(String str, Map<String, ?> map) {
        NativeLibrary nativeLibrary;
        NativeLibrary loadLibrary;
        File file;
        HashMap hashMap = new HashMap(map);
        if (hashMap.get(Library.OPTION_CALLING_CONVENTION) == null) {
            hashMap.put(Library.OPTION_CALLING_CONVENTION, 0);
        }
        if ((Platform.isLinux() || Platform.isFreeBSD() || Platform.isAIX()) && Platform.C_LIBRARY_NAME.equals(str)) {
            str = null;
        }
        Map<String, Reference<NativeLibrary>> map2 = libraries;
        synchronized (map2) {
            Reference<NativeLibrary> reference = map2.get(String.valueOf(str) + hashMap);
            nativeLibrary = reference != null ? reference.get() : null;
            if (nativeLibrary == null) {
                if (str == null) {
                    loadLibrary = new NativeLibrary("<process>", null, Native.open(null, openFlags(hashMap)), hashMap);
                } else {
                    loadLibrary = loadLibrary(str, hashMap);
                }
                nativeLibrary = loadLibrary;
                WeakReference weakReference = new WeakReference(nativeLibrary);
                map2.put(String.valueOf(nativeLibrary.getName()) + hashMap, weakReference);
                if (nativeLibrary.getFile() != null) {
                    map2.put(String.valueOf(file.getAbsolutePath()) + hashMap, weakReference);
                    map2.put(String.valueOf(file.getName()) + hashMap, weakReference);
                }
            }
        }
        return nativeLibrary;
    }

    public static final synchronized NativeLibrary getProcess() {
        NativeLibrary nativeLibrary;
        synchronized (NativeLibrary.class) {
            nativeLibrary = getInstance(null);
        }
        return nativeLibrary;
    }

    public static final synchronized NativeLibrary getProcess(Map<String, ?> map) {
        NativeLibrary nativeLibrary;
        synchronized (NativeLibrary.class) {
            nativeLibrary = getInstance((String) null, map);
        }
        return nativeLibrary;
    }

    public static final void addSearchPath(String str, String str2) {
        Map<String, List<String>> map = searchPaths;
        synchronized (map) {
            List<String> list = map.get(str);
            if (list == null) {
                list = Collections.synchronizedList(new ArrayList());
                map.put(str, list);
            }
            list.add(str2);
        }
    }

    public Function getFunction(String str) {
        return getFunction(str, this.callFlags);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Function getFunction(String str, Method method) {
        FunctionMapper functionMapper = (FunctionMapper) this.options.get(Library.OPTION_FUNCTION_MAPPER);
        if (functionMapper != null) {
            str = functionMapper.getFunctionName(this, method);
        }
        String property = System.getProperty("jna.profiler.prefix", "$$YJP$$");
        if (str.startsWith(property)) {
            str = str.substring(property.length());
        }
        int i = this.callFlags;
        for (Class<?> cls : method.getExceptionTypes()) {
            if (LastErrorException.class.isAssignableFrom(cls)) {
                i |= 64;
            }
        }
        return getFunction(str, i);
    }

    public Function getFunction(String str, int i) {
        return getFunction(str, i, this.encoding);
    }

    public Function getFunction(String str, int i, String str2) {
        Function function;
        Objects.requireNonNull(str, "Function name may not be null");
        synchronized (this.functions) {
            String functionKey = functionKey(str, i, str2);
            function = this.functions.get(functionKey);
            if (function == null) {
                function = new Function(this, str, i, str2);
                this.functions.put(functionKey, function);
            }
        }
        return function;
    }

    public Map<String, ?> getOptions() {
        return this.options;
    }

    public Pointer getGlobalVariableAddress(String str) {
        try {
            return new Pointer(getSymbolAddress(str));
        } catch (UnsatisfiedLinkError e) {
            throw new UnsatisfiedLinkError("Error looking up '" + str + "': " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getSymbolAddress(String str) {
        long j = this.handle;
        if (j == 0) {
            throw new UnsatisfiedLinkError("Library has been unloaded");
        }
        return Native.findSymbol(j, str);
    }

    public String toString() {
        return "Native Library <" + this.libraryPath + "@" + this.handle + ">";
    }

    public String getName() {
        return this.libraryName;
    }

    public File getFile() {
        if (this.libraryPath == null) {
            return null;
        }
        return new File(this.libraryPath);
    }

    protected void finalize() {
        dispose();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void disposeAll() {
        LinkedHashSet<Reference> linkedHashSet;
        Map<String, Reference<NativeLibrary>> map = libraries;
        synchronized (map) {
            linkedHashSet = new LinkedHashSet(map.values());
        }
        for (Reference reference : linkedHashSet) {
            NativeLibrary nativeLibrary = (NativeLibrary) reference.get();
            if (nativeLibrary != null) {
                nativeLibrary.dispose();
            }
        }
    }

    public void dispose() {
        HashSet<String> hashSet = new HashSet();
        Map<String, Reference<NativeLibrary>> map = libraries;
        synchronized (map) {
            for (Map.Entry<String, Reference<NativeLibrary>> entry : map.entrySet()) {
                if (entry.getValue().get() == this) {
                    hashSet.add(entry.getKey());
                }
            }
            for (String str : hashSet) {
                libraries.remove(str);
            }
        }
        synchronized (this) {
            long j = this.handle;
            if (j != 0) {
                Native.close(j);
                this.handle = 0L;
            }
        }
    }

    private static List<String> initPaths(String str) {
        String property = System.getProperty(str, "");
        if ("".equals(property)) {
            return Collections.emptyList();
        }
        StringTokenizer stringTokenizer = new StringTokenizer(property, File.pathSeparator);
        ArrayList arrayList = new ArrayList();
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken = stringTokenizer.nextToken();
            if (!"".equals(nextToken)) {
                arrayList.add(nextToken);
            }
        }
        return arrayList;
    }

    private static String findLibraryPath(String str, List<String> list) {
        if (new File(str).isAbsolute()) {
            return str;
        }
        String mapSharedLibraryName = mapSharedLibraryName(str);
        for (String str2 : list) {
            File file = new File(str2, mapSharedLibraryName);
            if (file.exists()) {
                return file.getAbsolutePath();
            }
            if (Platform.isMac() && mapSharedLibraryName.endsWith(".dylib")) {
                File file2 = new File(str2, String.valueOf(mapSharedLibraryName.substring(0, mapSharedLibraryName.lastIndexOf(".dylib"))) + ".jnilib");
                if (file2.exists()) {
                    return file2.getAbsolutePath();
                }
            }
        }
        return mapSharedLibraryName;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String mapSharedLibraryName(String str) {
        if (Platform.isMac()) {
            if (str.startsWith("lib") && (str.endsWith(".dylib") || str.endsWith(".jnilib"))) {
                return str;
            }
            String mapLibraryName = System.mapLibraryName(str);
            if (mapLibraryName.endsWith(".jnilib")) {
                return String.valueOf(mapLibraryName.substring(0, mapLibraryName.lastIndexOf(".jnilib"))) + ".dylib";
            }
            return mapLibraryName;
        }
        if (Platform.isLinux() || Platform.isFreeBSD()) {
            if (isVersionedName(str) || str.endsWith(".so")) {
                return str;
            }
        } else if (Platform.isAIX()) {
            if (str.startsWith("lib")) {
                return str;
            }
        } else if (Platform.isWindows() && (str.endsWith(".drv") || str.endsWith(".dll"))) {
            return str;
        }
        return System.mapLibraryName(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isVersionedName(String str) {
        int lastIndexOf;
        int i;
        if (!str.startsWith("lib") || (lastIndexOf = str.lastIndexOf(".so.")) == -1 || (i = lastIndexOf + 4) >= str.length()) {
            return false;
        }
        for (i = lastIndexOf + 4; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (!Character.isDigit(charAt) && charAt != '.') {
                return false;
            }
        }
        return true;
    }

    static String matchLibrary(final String str, List<String> list) {
        File file = new File(str);
        if (file.isAbsolute()) {
            list = Arrays.asList(file.getParent());
        }
        FilenameFilter filenameFilter = new FilenameFilter() { // from class: com.sun.jna.NativeLibrary.2
            @Override // java.io.FilenameFilter
            public boolean accept(File file2, String str2) {
                if (!str2.startsWith("lib" + str + ".so")) {
                    if (!str2.startsWith(String.valueOf(str) + ".so") || !str.startsWith("lib")) {
                        return false;
                    }
                }
                return NativeLibrary.isVersionedName(str2);
            }
        };
        LinkedList<File> linkedList = new LinkedList();
        for (String str2 : list) {
            File[] listFiles = new File(str2).listFiles(filenameFilter);
            if (listFiles != null && listFiles.length > 0) {
                linkedList.addAll(Arrays.asList(listFiles));
            }
        }
        double d = -1.0d;
        String str3 = null;
        for (File file2 : linkedList) {
            String absolutePath = file2.getAbsolutePath();
            double parseVersion = parseVersion(absolutePath.substring(absolutePath.lastIndexOf(".so.") + 4));
            if (parseVersion > d) {
                str3 = absolutePath;
                d = parseVersion;
            }
        }
        return str3;
    }

    static double parseVersion(String str) {
        String str2;
        int indexOf = str.indexOf(".");
        double d = 1.0d;
        double d2 = 0.0d;
        while (str != null) {
            if (indexOf != -1) {
                String substring = str.substring(0, indexOf);
                String substring2 = str.substring(indexOf + 1);
                indexOf = substring2.indexOf(".");
                str2 = substring2;
                str = substring;
            } else {
                str2 = null;
            }
            try {
                d2 += Integer.parseInt(str) / d;
                d *= 100.0d;
                str = str2;
            } catch (NumberFormatException unused) {
                return 0.0d;
            }
        }
        return d2;
    }

    private static String getMultiArchPath() {
        String str;
        String str2 = Platform.ARCH;
        if (Platform.iskFreeBSD()) {
            str = "-kfreebsd";
        } else {
            str = Platform.isGNU() ? "" : "-linux";
        }
        String str3 = "-gnu";
        if (Platform.isIntel()) {
            str2 = Platform.is64Bit() ? "x86_64" : "i386";
        } else if (Platform.isPPC()) {
            str2 = Platform.is64Bit() ? "powerpc64" : "powerpc";
        } else if (Platform.isARM()) {
            str2 = "arm";
            str3 = "-gnueabi";
        }
        return String.valueOf(str2) + str + str3;
    }

    private static ArrayList<String> getLinuxLdPaths() {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("/sbin/ldconfig -p").getInputStream()));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                int indexOf = readLine.indexOf(" => ");
                int lastIndexOf = readLine.lastIndexOf(47);
                if (indexOf != -1 && lastIndexOf != -1 && indexOf < lastIndexOf) {
                    String substring = readLine.substring(indexOf + 4, lastIndexOf);
                    if (!arrayList.contains(substring)) {
                        arrayList.add(substring);
                    }
                }
            }
            bufferedReader.close();
        } catch (Exception unused) {
        }
        return arrayList;
    }
}