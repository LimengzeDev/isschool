package com.sun.jna;

import com.xckj.base.Constant.ISKeyConstant;
import java.io.PrintStream;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.nio.Buffer;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

public abstract class Structure {
    public static final int ALIGN_DEFAULT = 0;
    public static final int ALIGN_GNUC = 2;
    public static final int ALIGN_MSVC = 3;
    public static final int ALIGN_NONE = 1;
    protected static final int CALCULATE_SIZE = -1;
    private int actualAlignType;
    private int alignType;
    private Structure[] array;
    private boolean autoRead;
    private boolean autoWrite;
    private String encoding;
    private Pointer memory;
    private final Map<String, Object> nativeStrings;
    private boolean readCalled;
    private int size;
    private int structAlignment;
    private Map<String, StructField> structFields;
    private long typeInfo;
    private TypeMapper typeMapper;
    static final Map<Class<?>, LayoutInfo> layoutInfo = new WeakHashMap();
    static final Map<Class<?>, List<String>> fieldOrder = new WeakHashMap();
    private static final ThreadLocal<Map<Pointer, Structure>> reads = new ThreadLocal<Map<Pointer, Structure>>() { // from class: com.sun.jna.Structure.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public synchronized Map<Pointer, Structure> initialValue() {
            return new HashMap();
        }
    };
    private static final ThreadLocal<Set<Structure>> busy = new ThreadLocal<Set<Structure>>() { // from class: com.sun.jna.Structure.2
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public synchronized Set<Structure> initialValue() {
            return new StructureSet();
        }
    };
    private static final Pointer PLACEHOLDER_MEMORY = new Pointer(0) { // from class: com.sun.jna.Structure.3
        @Override // com.sun.jna.Pointer
        public Pointer share(long j, long j2) {
            return this;
        }
    };

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface ByReference {
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public interface ByValue {
    }

    protected abstract List<String> getFieldOrder();

    /* JADX INFO: Access modifiers changed from: protected */
    public Structure() {
        this(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Structure(TypeMapper typeMapper) {
        this(null, 0, typeMapper);
    }

    protected Structure(int i) {
        this((Pointer) null, i);
    }

    protected Structure(int i, TypeMapper typeMapper) {
        this(null, i, typeMapper);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Structure(Pointer pointer) {
        this(pointer, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Structure(Pointer pointer, int i) {
        this(pointer, i, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Structure(Pointer pointer, int i, TypeMapper typeMapper) {
        this.size = -1;
        this.nativeStrings = new HashMap();
        this.autoRead = true;
        this.autoWrite = true;
        setAlignType(i);
        setStringEncoding(Native.getStringEncoding(getClass()));
        initializeTypeMapper(typeMapper);
        validateFields();
        if (pointer != null) {
            useMemory(pointer, 0, true);
        } else {
            allocateMemory(-1);
        }
        initializeFields();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Map<String, StructField> fields() {
        return this.structFields;
    }

    TypeMapper getTypeMapper() {
        return this.typeMapper;
    }

    private void initializeTypeMapper(TypeMapper typeMapper) {
        if (typeMapper == null) {
            typeMapper = Native.getTypeMapper(getClass());
        }
        this.typeMapper = typeMapper;
        layoutChanged();
    }

    private void layoutChanged() {
        if (this.size != -1) {
            this.size = -1;
            if (this.memory instanceof AutoAllocated) {
                this.memory = null;
            }
            ensureAllocated();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setStringEncoding(String str) {
        this.encoding = str;
    }

    protected String getStringEncoding() {
        return this.encoding;
    }

    protected void setAlignType(int i) {
        this.alignType = i;
        if (i == 0 && (i = Native.getStructureAlignment(getClass())) == 0) {
            i = Platform.isWindows() ? 3 : 2;
        }
        this.actualAlignType = i;
        layoutChanged();
    }

    protected Memory autoAllocate(int i) {
        return new AutoAllocated(i);
    }

    protected void useMemory(Pointer pointer) {
        useMemory(pointer, 0);
    }

    protected void useMemory(Pointer pointer, int i) {
        useMemory(pointer, i, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void useMemory(Pointer pointer, int i, boolean z) {
        try {
            this.nativeStrings.clear();
            if ((this instanceof ByValue) && !z) {
                int size = size();
                byte[] bArr = new byte[size];
                pointer.read(0L, bArr, 0, size);
                this.memory.write(0L, bArr, 0, size);
            } else {
                long j = i;
                this.memory = pointer.share(j);
                if (this.size == -1) {
                    this.size = calculateSize(false);
                }
                int i2 = this.size;
                if (i2 != -1) {
                    this.memory = pointer.share(j, i2);
                }
            }
            this.array = null;
            this.readCalled = false;
        } catch (IndexOutOfBoundsException e) {
            throw new IllegalArgumentException("Structure exceeds provided memory bounds", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void ensureAllocated() {
        ensureAllocated(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ensureAllocated(boolean z) {
        if (this.memory == null) {
            allocateMemory(z);
        } else if (this.size == -1) {
            int calculateSize = calculateSize(true, z);
            this.size = calculateSize;
            Pointer pointer = this.memory;
            if (pointer instanceof AutoAllocated) {
                return;
            }
            try {
                this.memory = pointer.share(0L, calculateSize);
            } catch (IndexOutOfBoundsException e) {
                throw new IllegalArgumentException("Structure exceeds provided memory bounds", e);
            }
        }
    }

    protected void allocateMemory() {
        allocateMemory(false);
    }

    private void allocateMemory(boolean z) {
        allocateMemory(calculateSize(true, z));
    }

    protected void allocateMemory(int i) {
        if (i == -1) {
            i = calculateSize(false);
        } else if (i <= 0) {
            throw new IllegalArgumentException("Structure size must be greater than zero: " + i);
        }
        if (i != -1) {
            Pointer pointer = this.memory;
            if (pointer == null || (pointer instanceof AutoAllocated)) {
                this.memory = autoAllocate(i);
            }
            this.size = i;
        }
    }

    public int size() {
        ensureAllocated();
        return this.size;
    }

    public void clear() {
        ensureAllocated();
        this.memory.clear(size());
    }

    public Pointer getPointer() {
        ensureAllocated();
        return this.memory;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class StructureSet extends AbstractCollection<Structure> implements Set<Structure> {
        private int count;
        Structure[] elements;

        StructureSet() {
        }

        private void ensureCapacity(int i) {
            Structure[] structureArr = this.elements;
            if (structureArr == null) {
                this.elements = new Structure[(i * 3) / 2];
            } else if (structureArr.length < i) {
                Structure[] structureArr2 = new Structure[(i * 3) / 2];
                System.arraycopy(structureArr, 0, structureArr2, 0, structureArr.length);
                this.elements = structureArr2;
            }
        }

        public Structure[] getElements() {
            return this.elements;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.count;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return indexOf((Structure) obj) != -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean add(Structure structure) {
            if (!contains(structure)) {
                ensureCapacity(this.count + 1);
                Structure[] structureArr = this.elements;
                int i = this.count;
                this.count = i + 1;
                structureArr[i] = structure;
            }
            return true;
        }

        private int indexOf(Structure structure) {
            for (int i = 0; i < this.count; i++) {
                Structure structure2 = this.elements[i];
                if (structure == structure2 || (structure.getClass() == structure2.getClass() && structure.size() == structure2.size() && structure.getPointer().equals(structure2.getPointer()))) {
                    return i;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int indexOf = indexOf((Structure) obj);
            if (indexOf != -1) {
                int i = this.count - 1;
                this.count = i;
                if (i >= 0) {
                    Structure[] structureArr = this.elements;
                    structureArr[indexOf] = structureArr[i];
                    structureArr[i] = null;
                }
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Structure> iterator() {
            int i = this.count;
            Structure[] structureArr = new Structure[i];
            if (i > 0) {
                System.arraycopy(this.elements, 0, structureArr, 0, i);
            }
            return Arrays.asList(structureArr).iterator();
        }
    }

    static Set<Structure> busy() {
        return busy.get();
    }

    static Map<Pointer, Structure> reading() {
        return reads.get();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void conditionalAutoRead() {
        if (this.readCalled) {
            return;
        }
        autoRead();
    }

    public void read() {
        if (this.memory == PLACEHOLDER_MEMORY) {
            return;
        }
        this.readCalled = true;
        ensureAllocated();
        if (busy().contains(this)) {
            return;
        }
        busy().add(this);
        if (this instanceof ByReference) {
            reading().put(getPointer(), this);
        }
        try {
            for (StructField structField : fields().values()) {
                readField(structField);
            }
        } finally {
            busy().remove(this);
            if (reading().get(getPointer()) == this) {
                reading().remove(getPointer());
            }
        }
    }

    protected int fieldOffset(String str) {
        ensureAllocated();
        StructField structField = fields().get(str);
        if (structField == null) {
            throw new IllegalArgumentException("No such field: " + str);
        }
        return structField.offset;
    }

    public Object readField(String str) {
        ensureAllocated();
        StructField structField = fields().get(str);
        if (structField == null) {
            throw new IllegalArgumentException("No such field: " + str);
        }
        return readField(structField);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Object getFieldValue(Field field) {
        try {
            return field.get(this);
        } catch (Exception e) {
            throw new Error("Exception reading field '" + field.getName() + "' in " + getClass(), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setFieldValue(Field field, Object obj) {
        setFieldValue(field, obj, false);
    }

    private void setFieldValue(Field field, Object obj, boolean z) {
        try {
            field.set(this, obj);
        } catch (IllegalAccessException e) {
            if (!Modifier.isFinal(field.getModifiers())) {
                throw new Error("Unexpectedly unable to write to field '" + field.getName() + "' within " + getClass(), e);
            } else if (z) {
                throw new UnsupportedOperationException("This VM does not support Structures with final fields (field '" + field.getName() + "' within " + getClass() + ")", e);
            } else {
                throw new UnsupportedOperationException("Attempt to write to read-only field '" + field.getName() + "' within " + getClass(), e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Structure updateStructureByReference(Class<?> cls, Structure structure, Pointer pointer) {
        if (pointer == null) {
            return null;
        }
        if (structure == null || !pointer.equals(structure.getPointer())) {
            Structure structure2 = reading().get(pointer);
            if (structure2 != null && cls.equals(structure2.getClass())) {
                structure2.autoRead();
                return structure2;
            }
            Structure newInstance = newInstance(cls, pointer);
            newInstance.conditionalAutoRead();
            return newInstance;
        }
        structure.autoRead();
        return structure;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Object readField(StructField structField) {
        int i = structField.offset;
        Class<?> cls = structField.type;
        FromNativeConverter fromNativeConverter = structField.readConverter;
        if (fromNativeConverter != null) {
            cls = fromNativeConverter.nativeType();
        }
        Object obj = null;
        Object fieldValue = (Structure.class.isAssignableFrom(cls) || Callback.class.isAssignableFrom(cls) || (Platform.HAS_BUFFERS && Buffer.class.isAssignableFrom(cls)) || Pointer.class.isAssignableFrom(cls) || NativeMapped.class.isAssignableFrom(cls) || cls.isArray()) ? getFieldValue(structField.field) : null;
        if (cls == String.class) {
            Pointer pointer = this.memory.getPointer(i);
            if (pointer != null) {
                obj = pointer.getString(0L, this.encoding);
            }
        } else {
            obj = this.memory.getValue(i, cls, fieldValue);
        }
        if (fromNativeConverter != null) {
            Object fromNative = fromNativeConverter.fromNative(obj, structField.context);
            if (fieldValue == null || !fieldValue.equals(fromNative)) {
                fieldValue = fromNative;
            }
        } else {
            fieldValue = obj;
        }
        if (cls.equals(String.class) || cls.equals(WString.class)) {
            Map<String, Object> map = this.nativeStrings;
            map.put(String.valueOf(structField.name) + ".ptr", this.memory.getPointer(i));
            Map<String, Object> map2 = this.nativeStrings;
            map2.put(String.valueOf(structField.name) + ".val", fieldValue);
        }
        setFieldValue(structField.field, fieldValue, true);
        return fieldValue;
    }

    public void write() {
        if (this.memory == PLACEHOLDER_MEMORY) {
            return;
        }
        ensureAllocated();
        if (this instanceof ByValue) {
            getTypeInfo();
        }
        if (busy().contains(this)) {
            return;
        }
        busy().add(this);
        try {
            for (StructField structField : fields().values()) {
                if (!structField.isVolatile) {
                    writeField(structField);
                }
            }
        } finally {
            busy().remove(this);
        }
    }

    public void writeField(String str) {
        ensureAllocated();
        StructField structField = fields().get(str);
        if (structField == null) {
            throw new IllegalArgumentException("No such field: " + str);
        }
        writeField(structField);
    }

    public void writeField(String str, Object obj) {
        ensureAllocated();
        StructField structField = fields().get(str);
        if (structField == null) {
            throw new IllegalArgumentException("No such field: " + str);
        }
        setFieldValue(structField.field, obj);
        writeField(structField);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void writeField(StructField structField) {
        NativeString nativeString;
        String str;
        if (structField.isReadOnly) {
            return;
        }
        int i = structField.offset;
        Pointer fieldValue = getFieldValue(structField.field);
        Class<?> cls = structField.type;
        ToNativeConverter toNativeConverter = structField.writeConverter;
        if (toNativeConverter != null) {
            fieldValue = toNativeConverter.toNative(fieldValue, new StructureWriteContext(this, structField.field));
            cls = toNativeConverter.nativeType();
        }
        if (String.class == cls || WString.class == cls) {
            boolean z = cls == WString.class;
            if (fieldValue != null) {
                if (this.nativeStrings.containsKey(String.valueOf(structField.name) + ".ptr")) {
                    if (fieldValue.equals(this.nativeStrings.get(String.valueOf(structField.name) + ".val"))) {
                        return;
                    }
                }
                if (z) {
                    nativeString = new NativeString(fieldValue.toString(), true);
                } else {
                    nativeString = new NativeString(fieldValue.toString(), this.encoding);
                }
                this.nativeStrings.put(structField.name, nativeString);
                fieldValue = nativeString.getPointer();
            } else {
                this.nativeStrings.remove(structField.name);
            }
            this.nativeStrings.remove(String.valueOf(structField.name) + ".ptr");
            this.nativeStrings.remove(String.valueOf(structField.name) + ".val");
        }
        try {
            this.memory.setValue(i, fieldValue, cls);
        } catch (IllegalArgumentException e) {
            StringBuilder sb = new StringBuilder("Structure field \"");
            sb.append(structField.name);
            sb.append("\" was declared as ");
            sb.append(structField.type);
            if (structField.type == cls) {
                str = "";
            } else {
                str = " (native type " + cls + ")";
            }
            sb.append(str);
            sb.append(", which is not supported within a Structure");
            throw new IllegalArgumentException(sb.toString(), e);
        }
    }

    @Deprecated
    protected final void setFieldOrder(String[] strArr) {
        throw new Error("This method is obsolete, use getFieldOrder() instead");
    }

    protected void sortFields(List<Field> list, List<String> list2) {
        for (int i = 0; i < list2.size(); i++) {
            String str = list2.get(i);
            int i2 = 0;
            while (true) {
                if (i2 < list.size()) {
                    if (str.equals(list.get(i2).getName())) {
                        Collections.swap(list, i, i2);
                        break;
                    }
                    i2++;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List<Field> getFieldList() {
        ArrayList arrayList = new ArrayList();
        for (Class<?> cls = getClass(); !cls.equals(Structure.class); cls = cls.getSuperclass()) {
            ArrayList arrayList2 = new ArrayList();
            Field[] declaredFields = cls.getDeclaredFields();
            for (int i = 0; i < declaredFields.length; i++) {
                int modifiers = declaredFields[i].getModifiers();
                if (!Modifier.isStatic(modifiers) && Modifier.isPublic(modifiers)) {
                    arrayList2.add(declaredFields[i]);
                }
            }
            arrayList.addAll(0, arrayList2);
        }
        return arrayList;
    }

    private List<String> fieldOrder() {
        List<String> list;
        Class<?> cls = getClass();
        Map<Class<?>, List<String>> map = fieldOrder;
        synchronized (map) {
            list = map.get(cls);
            if (list == null) {
                list = getFieldOrder();
                map.put(cls, list);
            }
        }
        return list;
    }

    public static List<String> createFieldsOrder(List<String> list, String... strArr) {
        return createFieldsOrder(list, Arrays.asList(strArr));
    }

    public static List<String> createFieldsOrder(List<String> list, List<String> list2) {
        ArrayList arrayList = new ArrayList(list.size() + list2.size());
        arrayList.addAll(list);
        arrayList.addAll(list2);
        return Collections.unmodifiableList(arrayList);
    }

    public static List<String> createFieldsOrder(String str) {
        return Collections.unmodifiableList(Collections.singletonList(str));
    }

    public static List<String> createFieldsOrder(String... strArr) {
        return Collections.unmodifiableList(Arrays.asList(strArr));
    }

    private static <T extends Comparable<T>> List<T> sort(Collection<? extends T> collection) {
        ArrayList arrayList = new ArrayList(collection);
        Collections.sort(arrayList);
        return arrayList;
    }

    protected List<Field> getFields(boolean z) {
        List<Field> fieldList = getFieldList();
        HashSet hashSet = new HashSet();
        for (Field field : fieldList) {
            hashSet.add(field.getName());
        }
        List<String> fieldOrder2 = fieldOrder();
        if (fieldOrder2.size() != fieldList.size() && fieldList.size() > 1) {
            if (z) {
                throw new Error("Structure.getFieldOrder() on " + getClass() + " does not provide enough names [" + fieldOrder2.size() + "] (" + sort(fieldOrder2) + ") to match declared fields [" + fieldList.size() + "] (" + sort(hashSet) + ")");
            } else {
                return null;
            }
        }
        if (!new HashSet(fieldOrder2).equals(hashSet)) {
            throw new Error("Structure.getFieldOrder() on " + getClass() + " returns names (" + sort(fieldOrder2) + ") which do not match declared field names (" + sort(hashSet) + ")");
        }
        sortFields(fieldList, fieldOrder2);
        return fieldList;
    }

    protected int calculateSize(boolean z) {
        return calculateSize(z, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int size(Class<?> cls) {
        return size(cls, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int size(Class<?> cls, Structure structure) {
        LayoutInfo layoutInfo2;
        Map<Class<?>, LayoutInfo> map = layoutInfo;
        synchronized (map) {
            layoutInfo2 = map.get(cls);
        }
        int i = (layoutInfo2 == null || layoutInfo2.variable) ? -1 : layoutInfo2.size;
        if (i == -1) {
            if (structure == null) {
                structure = newInstance(cls, PLACEHOLDER_MEMORY);
            }
            return structure.size();
        }
        return i;
    }

    int calculateSize(boolean z, boolean z2) {
        LayoutInfo layoutInfo2;
        Class<?> cls = getClass();
        Map<Class<?>, LayoutInfo> map = layoutInfo;
        synchronized (map) {
            layoutInfo2 = map.get(cls);
        }
        if (layoutInfo2 == null || this.alignType != layoutInfo2.alignType || this.typeMapper != layoutInfo2.typeMapper) {
            layoutInfo2 = deriveLayout(z, z2);
        }
        if (layoutInfo2 != null) {
            this.structAlignment = layoutInfo2.alignment;
            this.structFields = layoutInfo2.fields;
            if (!layoutInfo2.variable) {
                synchronized (map) {
                    if (!map.containsKey(cls) || this.alignType != 0 || this.typeMapper != null) {
                        map.put(cls, layoutInfo2);
                    }
                }
            }
            return layoutInfo2.size;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class LayoutInfo {
        private int alignType;
        private int alignment;
        private final Map<String, StructField> fields;
        private int size;
        private StructField typeInfoField;
        private TypeMapper typeMapper;
        private boolean variable;

        private LayoutInfo() {
            this.size = -1;
            this.alignment = 1;
            this.fields = Collections.synchronizedMap(new LinkedHashMap());
            this.alignType = 0;
        }

        /* synthetic */ LayoutInfo(LayoutInfo layoutInfo) {
            this();
        }
    }

    private void validateField(String str, Class<?> cls) {
        ToNativeConverter toNativeConverter;
        TypeMapper typeMapper = this.typeMapper;
        if (typeMapper != null && (toNativeConverter = typeMapper.getToNativeConverter(cls)) != null) {
            validateField(str, toNativeConverter.nativeType());
        } else if (cls.isArray()) {
            validateField(str, cls.getComponentType());
        } else {
            try {
                getNativeSize(cls);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Invalid Structure field in " + getClass() + ", field name '" + str + "' (" + cls + "): " + e.getMessage(), e);
            }
        }
    }

    private void validateFields() {
        for (Field field : getFieldList()) {
            validateField(field.getName(), field.getType());
        }
    }

    private LayoutInfo deriveLayout(boolean z, boolean z2) {
        Class<?> cls;
        List<Field> fields = getFields(z);
        LayoutInfo layoutInfo2 = null;
        if (fields == null) {
            return null;
        }
        LayoutInfo layoutInfo3 = new LayoutInfo(null);
        layoutInfo3.alignType = this.alignType;
        layoutInfo3.typeMapper = this.typeMapper;
        boolean z3 = true;
        int i = 0;
        boolean z4 = true;
        for (Field field : fields) {
            int modifiers = field.getModifiers();
            Class<?> type = field.getType();
            if (type.isArray()) {
                layoutInfo3.variable = z3;
            }
            StructField structField = new StructField();
            structField.isVolatile = Modifier.isVolatile(modifiers);
            structField.isReadOnly = Modifier.isFinal(modifiers);
            if (structField.isReadOnly) {
                if (!Platform.RO_FIELDS) {
                    throw new IllegalArgumentException("This VM does not support read-only fields (field '" + field.getName() + "' within " + getClass() + ")");
                }
                field.setAccessible(z3);
            }
            structField.field = field;
            structField.name = field.getName();
            structField.type = type;
            if (Callback.class.isAssignableFrom(type) && !type.isInterface()) {
                throw new IllegalArgumentException("Structure Callback field '" + field.getName() + "' must be an interface");
            } else if (type.isArray() && Structure.class.equals(type.getComponentType())) {
                throw new IllegalArgumentException("Nested Structure arrays must use a derived Structure type so that the size of the elements can be determined");
            } else {
                if (Modifier.isPublic(field.getModifiers())) {
                    Object fieldValue = getFieldValue(structField.field);
                    if (fieldValue == null && type.isArray()) {
                        if (z) {
                            throw new IllegalStateException("Array fields must be initialized");
                        }
                        return layoutInfo2;
                    }
                    if (NativeMapped.class.isAssignableFrom(type)) {
                        NativeMappedConverter nativeMappedConverter = NativeMappedConverter.getInstance(type);
                        cls = nativeMappedConverter.nativeType();
                        structField.writeConverter = nativeMappedConverter;
                        structField.readConverter = nativeMappedConverter;
                        structField.context = new StructureReadContext(this, field);
                    } else {
                        TypeMapper typeMapper = this.typeMapper;
                        if (typeMapper != null) {
                            ToNativeConverter toNativeConverter = typeMapper.getToNativeConverter(type);
                            FromNativeConverter fromNativeConverter = this.typeMapper.getFromNativeConverter(type);
                            if (toNativeConverter != null && fromNativeConverter != null) {
                                fieldValue = toNativeConverter.toNative(fieldValue, new StructureWriteContext(this, structField.field));
                                Class cls2 = fieldValue != null ? fieldValue.getClass() : Pointer.class;
                                structField.writeConverter = toNativeConverter;
                                structField.readConverter = fromNativeConverter;
                                structField.context = new StructureReadContext(this, field);
                                cls = cls2;
                            } else if (toNativeConverter != null || fromNativeConverter != null) {
                                throw new IllegalArgumentException("Structures require bidirectional type conversion for " + type);
                            }
                        }
                        cls = type;
                    }
                    if (fieldValue == null) {
                        fieldValue = initializeField(structField.field, type);
                    }
                    try {
                        structField.size = getNativeSize(cls, fieldValue);
                        int nativeAlignment = getNativeAlignment(cls, fieldValue, z4);
                        if (nativeAlignment != 0) {
                            layoutInfo3.alignment = Math.max(layoutInfo3.alignment, nativeAlignment);
                            int i2 = i % nativeAlignment;
                            if (i2 != 0) {
                                i += nativeAlignment - i2;
                            }
                            if (this instanceof Union) {
                                structField.offset = 0;
                                i = Math.max(i, structField.size);
                            } else {
                                structField.offset = i;
                                i += structField.size;
                            }
                            layoutInfo3.fields.put(structField.name, structField);
                            if (layoutInfo3.typeInfoField == null || layoutInfo3.typeInfoField.size < structField.size || (layoutInfo3.typeInfoField.size == structField.size && Structure.class.isAssignableFrom(structField.type))) {
                                layoutInfo3.typeInfoField = structField;
                            }
                        } else {
                            throw new Error("Field alignment is zero for field '" + structField.name + "' within " + getClass());
                        }
                    } catch (IllegalArgumentException e) {
                        if (z || this.typeMapper != null) {
                            throw new IllegalArgumentException("Invalid Structure field in " + getClass() + ", field name '" + structField.name + "' (" + structField.type + "): " + e.getMessage(), e);
                        }
                        return null;
                    }
                }
                layoutInfo2 = null;
                z3 = true;
                z4 = false;
            }
        }
        if (i > 0) {
            int addPadding = addPadding(i, layoutInfo3.alignment);
            if ((this instanceof ByValue) && !z2) {
                getTypeInfo();
            }
            layoutInfo3.size = addPadding;
            return layoutInfo3;
        }
        throw new IllegalArgumentException("Structure " + getClass() + " has unknown or zero size (ensure all fields are public)");
    }

    private void initializeFields() {
        for (Field field : getFieldList()) {
            try {
                if (field.get(this) == null) {
                    initializeField(field, field.getType());
                }
            } catch (Exception e) {
                throw new Error("Exception reading field '" + field.getName() + "' in " + getClass(), e);
            }
        }
    }

    private Object initializeField(Field field, Class<?> cls) {
        if (Structure.class.isAssignableFrom(cls) && !ByReference.class.isAssignableFrom(cls)) {
            try {
                Structure newInstance = newInstance(cls, PLACEHOLDER_MEMORY);
                setFieldValue(field, newInstance);
                return newInstance;
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Can't determine size of nested structure", e);
            }
        } else if (NativeMapped.class.isAssignableFrom(cls)) {
            NativeMapped defaultValue = NativeMappedConverter.getInstance(cls).defaultValue();
            setFieldValue(field, defaultValue);
            return defaultValue;
        } else {
            return null;
        }
    }

    private int addPadding(int i) {
        return addPadding(i, this.structAlignment);
    }

    private int addPadding(int i, int i2) {
        int i3;
        return (this.actualAlignType == 1 || (i3 = i % i2) == 0) ? i : i + (i2 - i3);
    }

    protected int getStructAlignment() {
        if (this.size == -1) {
            calculateSize(true);
        }
        return this.structAlignment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getNativeAlignment(Class<?> cls, Object obj, boolean z) {
        if (NativeMapped.class.isAssignableFrom(cls)) {
            NativeMappedConverter nativeMappedConverter = NativeMappedConverter.getInstance(cls);
            Class<?> nativeType = nativeMappedConverter.nativeType();
            obj = nativeMappedConverter.toNative(obj, new ToNativeContext());
            cls = nativeType;
        }
        int nativeSize = Native.getNativeSize(cls, obj);
        if (!cls.isPrimitive() && Long.class != cls && Integer.class != cls && Short.class != cls && Character.class != cls && Byte.class != cls && Boolean.class != cls && Float.class != cls && Double.class != cls) {
            if ((Pointer.class.isAssignableFrom(cls) && !Function.class.isAssignableFrom(cls)) || ((Platform.HAS_BUFFERS && Buffer.class.isAssignableFrom(cls)) || Callback.class.isAssignableFrom(cls) || WString.class == cls || String.class == cls)) {
                nativeSize = Pointer.SIZE;
            } else if (Structure.class.isAssignableFrom(cls)) {
                if (ByReference.class.isAssignableFrom(cls)) {
                    nativeSize = Pointer.SIZE;
                } else {
                    if (obj == null) {
                        obj = newInstance(cls, PLACEHOLDER_MEMORY);
                    }
                    nativeSize = ((Structure) obj).getStructAlignment();
                }
            } else if (cls.isArray()) {
                nativeSize = getNativeAlignment(cls.getComponentType(), null, z);
            } else {
                throw new IllegalArgumentException("Type " + cls + " has unknown native alignment");
            }
        }
        int i = this.actualAlignType;
        if (i == 1) {
            return 1;
        }
        if (i == 3) {
            return Math.min(8, nativeSize);
        }
        if (i == 2) {
            if (!z || !Platform.isMac() || !Platform.isPPC()) {
                nativeSize = Math.min(Native.MAX_ALIGNMENT, nativeSize);
            }
            if (z || !Platform.isAIX()) {
                return nativeSize;
            }
            if (cls == Double.TYPE || cls == Double.class) {
                return 4;
            }
            return nativeSize;
        }
        return nativeSize;
    }

    public String toString() {
        return toString(Boolean.getBoolean("jna.dump_memory"));
    }

    public String toString(boolean z) {
        return toString(0, true, z);
    }

    private String format(Class<?> cls) {
        String name = cls.getName();
        return name.substring(name.lastIndexOf(".") + 1);
    }

    private String toString(int i, boolean z, boolean z2) {
        String str;
        String str2;
        String str3;
        Structure structure = this;
        ensureAllocated();
        String property = System.getProperty("line.separator");
        String str4 = String.valueOf(structure.format(getClass())) + "(" + getPointer() + ")";
        if (!(getPointer() instanceof Memory)) {
            str4 = String.valueOf(str4) + " (" + size() + " bytes)";
        }
        String str5 = "";
        int i2 = 0;
        while (i2 < i) {
            str5 = String.valueOf(str5) + "  ";
            i2++;
            structure = this;
        }
        if (z) {
            Iterator<StructField> it = fields().values().iterator();
            String str6 = property;
            while (it.hasNext()) {
                StructField next = it.next();
                Object fieldValue = structure.getFieldValue(next.field);
                String format = structure.format(next.type);
                String str7 = String.valueOf(str6) + str5;
                if (!next.type.isArray() || fieldValue == null) {
                    str2 = "";
                } else {
                    format = structure.format(next.type.getComponentType());
                    str2 = "[" + Array.getLength(fieldValue) + "]";
                }
                String str8 = String.valueOf(str7) + "  " + format + " " + next.name + str2 + "@" + Integer.toHexString(next.offset);
                if (fieldValue instanceof Structure) {
                    fieldValue = ((Structure) fieldValue).toString(i + 1, !(fieldValue instanceof ByReference), z2);
                }
                String str9 = String.valueOf(str8) + "=";
                if (fieldValue instanceof Long) {
                    str3 = String.valueOf(str9) + Long.toHexString(((Long) fieldValue).longValue());
                } else if (fieldValue instanceof Integer) {
                    str3 = String.valueOf(str9) + Integer.toHexString(((Integer) fieldValue).intValue());
                } else if (fieldValue instanceof Short) {
                    str3 = String.valueOf(str9) + Integer.toHexString(((Short) fieldValue).shortValue());
                } else if (fieldValue instanceof Byte) {
                    str3 = String.valueOf(str9) + Integer.toHexString(((Byte) fieldValue).byteValue());
                } else {
                    str3 = String.valueOf(str9) + String.valueOf(fieldValue).trim();
                }
                str6 = String.valueOf(str3) + property;
                if (!it.hasNext()) {
                    str6 = String.valueOf(str6) + str5 + "}";
                }
                structure = this;
            }
            str = str6;
        } else {
            str = "...}";
        }
        if (i == 0 && z2) {
            String str10 = String.valueOf(str) + property + "memory dump" + property;
            byte[] byteArray = getPointer().getByteArray(0L, size());
            for (int i3 = 0; i3 < byteArray.length; i3++) {
                int i4 = i3 % 4;
                if (i4 == 0) {
                    str10 = String.valueOf(str10) + "[";
                }
                if (byteArray[i3] >= 0 && byteArray[i3] < 16) {
                    str10 = String.valueOf(str10) + "0";
                }
                str10 = String.valueOf(str10) + Integer.toHexString(byteArray[i3] & 255);
                if (i4 == 3 && i3 < byteArray.length - 1) {
                    str10 = String.valueOf(str10) + "]" + property;
                }
            }
            str = String.valueOf(str10) + "]";
        }
        return String.valueOf(str4) + " {" + str;
    }

    public Structure[] toArray(Structure[] structureArr) {
        ensureAllocated();
        Pointer pointer = this.memory;
        if (pointer instanceof AutoAllocated) {
            int length = structureArr.length * size();
            if (((Memory) pointer).size() < length) {
                useMemory(autoAllocate(length));
            }
        }
        structureArr[0] = this;
        int size = size();
        for (int i = 1; i < structureArr.length; i++) {
            structureArr[i] = newInstance(getClass(), this.memory.share(i * size, size));
            structureArr[i].conditionalAutoRead();
        }
        if (!(this instanceof ByValue)) {
            this.array = structureArr;
        }
        return structureArr;
    }

    public Structure[] toArray(int i) {
        return toArray((Structure[]) Array.newInstance(getClass(), i));
    }

    private Class<?> baseClass() {
        if (((this instanceof ByReference) || (this instanceof ByValue)) && Structure.class.isAssignableFrom(getClass().getSuperclass())) {
            return getClass().getSuperclass();
        }
        return getClass();
    }

    public boolean dataEquals(Structure structure) {
        return dataEquals(structure, false);
    }

    public boolean dataEquals(Structure structure, boolean z) {
        if (z) {
            structure.getPointer().clear(structure.size());
            structure.write();
            getPointer().clear(size());
            write();
        }
        byte[] byteArray = structure.getPointer().getByteArray(0L, structure.size());
        byte[] byteArray2 = getPointer().getByteArray(0L, size());
        if (byteArray.length == byteArray2.length) {
            for (int i = 0; i < byteArray.length; i++) {
                if (byteArray[i] != byteArray2[i]) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        return (obj instanceof Structure) && obj.getClass() == getClass() && ((Structure) obj).getPointer().equals(getPointer());
    }

    public int hashCode() {
        if (getPointer() != null) {
            return getPointer().hashCode();
        }
        return getClass().hashCode();
    }

    protected void cacheTypeInfo(Pointer pointer) {
        this.typeInfo = pointer.peer;
    }

    Pointer getFieldTypeInfo(StructField structField) {
        ToNativeConverter toNativeConverter;
        Class<?> cls = structField.type;
        Object fieldValue = getFieldValue(structField.field);
        TypeMapper typeMapper = this.typeMapper;
        if (typeMapper != null && (toNativeConverter = typeMapper.getToNativeConverter(cls)) != null) {
            cls = toNativeConverter.nativeType();
            fieldValue = toNativeConverter.toNative(fieldValue, new ToNativeContext());
        }
        return FFIType.get(fieldValue, cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Pointer getTypeInfo() {
        Pointer typeInfo = getTypeInfo(this);
        cacheTypeInfo(typeInfo);
        return typeInfo;
    }

    public void setAutoSynch(boolean z) {
        setAutoRead(z);
        setAutoWrite(z);
    }

    public void setAutoRead(boolean z) {
        this.autoRead = z;
    }

    public boolean getAutoRead() {
        return this.autoRead;
    }

    public void setAutoWrite(boolean z) {
        this.autoWrite = z;
    }

    public boolean getAutoWrite() {
        return this.autoWrite;
    }

    static Pointer getTypeInfo(Object obj) {
        return FFIType.get(obj);
    }

    private static Structure newInstance(Class<?> cls, long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        try {
            Structure newInstance = newInstance(cls, i == 0 ? PLACEHOLDER_MEMORY : new Pointer(j));
            if (i != 0) {
                newInstance.conditionalAutoRead();
            }
            return newInstance;
        } catch (Throwable th) {
            PrintStream printStream = System.err;
            printStream.println("JNA: Error creating structure: " + th);
            return null;
        }
    }

    public static Structure newInstance(Class<?> cls, Pointer pointer) throws IllegalArgumentException {
        try {
            return (Structure) cls.getConstructor(Pointer.class).newInstance(pointer);
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException("Instantiation of " + cls + " (Pointer) not allowed, is it public?", e);
        } catch (InstantiationException e2) {
            throw new IllegalArgumentException("Can't instantiate " + cls, e2);
        } catch (NoSuchMethodException | SecurityException unused) {
            Structure newInstance = newInstance(cls);
            if (pointer != PLACEHOLDER_MEMORY) {
                newInstance.useMemory(pointer);
            }
            return newInstance;
        } catch (InvocationTargetException e3) {
            String str = "Exception thrown while instantiating an instance of " + cls;
            e3.printStackTrace();
            throw new IllegalArgumentException(str, e3);
        }
    }

    public static Structure newInstance(Class<?> cls) throws IllegalArgumentException {
        try {
            Structure structure = (Structure) cls.newInstance();
            if (structure instanceof ByValue) {
                structure.allocateMemory();
            }
            return structure;
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException("Instantiation of " + cls + " not allowed, is it public?", e);
        } catch (InstantiationException e2) {
            throw new IllegalArgumentException("Can't instantiate " + cls, e2);
        }
    }

    StructField typeInfoField() {
        LayoutInfo layoutInfo2;
        Map<Class<?>, LayoutInfo> map = layoutInfo;
        synchronized (map) {
            layoutInfo2 = map.get(getClass());
        }
        if (layoutInfo2 != null) {
            return layoutInfo2.typeInfoField;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class StructField {
        public FromNativeContext context;
        public Field field;
        public boolean isReadOnly;
        public boolean isVolatile;
        public String name;
        public FromNativeConverter readConverter;
        public Class<?> type;
        public ToNativeConverter writeConverter;
        public int size = -1;
        public int offset = -1;

        protected StructField() {
        }

        public String toString() {
            return String.valueOf(this.name) + "@" + this.offset + "[" + this.size + "] (" + this.type + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class FFIType extends Structure {
        private static final int FFI_TYPE_STRUCT = 13;
        private static final Map<Object, Object> typeInfoMap;
        public short alignment;
        public Pointer elements;
        public size_t size;
        public short type = 13;

        /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
        public static class size_t extends IntegerType {
            private static final long serialVersionUID = 1;

            public size_t() {
                this(0L);
            }

            public size_t(long j) {
                super(Native.SIZE_T_SIZE, j);
            }
        }

        static {
            Pointer pointer;
            WeakHashMap weakHashMap = new WeakHashMap();
            typeInfoMap = weakHashMap;
            if (Native.POINTER_SIZE != 0) {
                if (FFITypes.ffi_type_void != null) {
                    weakHashMap.put(Void.TYPE, FFITypes.ffi_type_void);
                    weakHashMap.put(Void.class, FFITypes.ffi_type_void);
                    weakHashMap.put(Float.TYPE, FFITypes.ffi_type_float);
                    weakHashMap.put(Float.class, FFITypes.ffi_type_float);
                    weakHashMap.put(Double.TYPE, FFITypes.ffi_type_double);
                    weakHashMap.put(Double.class, FFITypes.ffi_type_double);
                    weakHashMap.put(Long.TYPE, FFITypes.ffi_type_sint64);
                    weakHashMap.put(Long.class, FFITypes.ffi_type_sint64);
                    weakHashMap.put(Integer.TYPE, FFITypes.ffi_type_sint32);
                    weakHashMap.put(Integer.class, FFITypes.ffi_type_sint32);
                    weakHashMap.put(Short.TYPE, FFITypes.ffi_type_sint16);
                    weakHashMap.put(Short.class, FFITypes.ffi_type_sint16);
                    if (Native.WCHAR_SIZE == 2) {
                        pointer = FFITypes.ffi_type_uint16;
                    } else {
                        pointer = FFITypes.ffi_type_uint32;
                    }
                    weakHashMap.put(Character.TYPE, pointer);
                    weakHashMap.put(Character.class, pointer);
                    weakHashMap.put(Byte.TYPE, FFITypes.ffi_type_sint8);
                    weakHashMap.put(Byte.class, FFITypes.ffi_type_sint8);
                    weakHashMap.put(Pointer.class, FFITypes.ffi_type_pointer);
                    weakHashMap.put(String.class, FFITypes.ffi_type_pointer);
                    weakHashMap.put(WString.class, FFITypes.ffi_type_pointer);
                    weakHashMap.put(Boolean.TYPE, FFITypes.ffi_type_uint32);
                    weakHashMap.put(Boolean.class, FFITypes.ffi_type_uint32);
                    return;
                }
                throw new Error("FFI types not initialized");
            }
            throw new Error("Native library not initialized");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
        public static class FFITypes {
            private static Pointer ffi_type_double;
            private static Pointer ffi_type_float;
            private static Pointer ffi_type_longdouble;
            private static Pointer ffi_type_pointer;
            private static Pointer ffi_type_sint16;
            private static Pointer ffi_type_sint32;
            private static Pointer ffi_type_sint64;
            private static Pointer ffi_type_sint8;
            private static Pointer ffi_type_uint16;
            private static Pointer ffi_type_uint32;
            private static Pointer ffi_type_uint64;
            private static Pointer ffi_type_uint8;
            private static Pointer ffi_type_void;

            private FFITypes() {
            }
        }

        private FFIType(Structure structure) {
            Pointer[] pointerArr;
            structure.ensureAllocated(true);
            int i = 0;
            if (structure instanceof Union) {
                StructField typeInfoField = ((Union) structure).typeInfoField();
                pointerArr = new Pointer[2];
                pointerArr[0] = get(structure.getFieldValue(typeInfoField.field), typeInfoField.type);
            } else {
                pointerArr = new Pointer[structure.fields().size() + 1];
                for (StructField structField : structure.fields().values()) {
                    pointerArr[i] = structure.getFieldTypeInfo(structField);
                    i++;
                }
            }
            init(pointerArr);
        }

        private FFIType(Object obj, Class<?> cls) {
            int length = Array.getLength(obj);
            Pointer[] pointerArr = new Pointer[length + 1];
            Pointer pointer = get(null, cls.getComponentType());
            for (int i = 0; i < length; i++) {
                pointerArr[i] = pointer;
            }
            init(pointerArr);
        }

        @Override // com.sun.jna.Structure
        protected List<String> getFieldOrder() {
            return Arrays.asList("size", "alignment", ISKeyConstant.KEY_HTTP_BLOCK_MESSAGE_TYPE, "elements");
        }

        private void init(Pointer[] pointerArr) {
            Memory memory = new Memory(Pointer.SIZE * pointerArr.length);
            this.elements = memory;
            memory.write(0L, pointerArr, 0, pointerArr.length);
            write();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static Pointer get(Object obj) {
            if (obj == null) {
                return FFITypes.ffi_type_pointer;
            }
            if (obj instanceof Class) {
                return get(null, (Class) obj);
            }
            return get(obj, obj.getClass());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Pointer get(Object obj, Class<?> cls) {
            ToNativeConverter toNativeConverter;
            TypeMapper typeMapper = Native.getTypeMapper(cls);
            if (typeMapper != null && (toNativeConverter = typeMapper.getToNativeConverter(cls)) != null) {
                cls = toNativeConverter.nativeType();
            }
            Map<Object, Object> map = typeInfoMap;
            synchronized (map) {
                Object obj2 = map.get(cls);
                if (obj2 instanceof Pointer) {
                    return (Pointer) obj2;
                }
                if (obj2 instanceof FFIType) {
                    return ((FFIType) obj2).getPointer();
                }
                if ((Platform.HAS_BUFFERS && Buffer.class.isAssignableFrom(cls)) || Callback.class.isAssignableFrom(cls)) {
                    map.put(cls, FFITypes.ffi_type_pointer);
                    return FFITypes.ffi_type_pointer;
                } else if (Structure.class.isAssignableFrom(cls)) {
                    if (obj == null) {
                        obj = newInstance(cls, Structure.PLACEHOLDER_MEMORY);
                    }
                    if (ByReference.class.isAssignableFrom(cls)) {
                        map.put(cls, FFITypes.ffi_type_pointer);
                        return FFITypes.ffi_type_pointer;
                    }
                    FFIType fFIType = new FFIType((Structure) obj);
                    map.put(cls, fFIType);
                    return fFIType.getPointer();
                } else if (NativeMapped.class.isAssignableFrom(cls)) {
                    NativeMappedConverter nativeMappedConverter = NativeMappedConverter.getInstance(cls);
                    return get(nativeMappedConverter.toNative(obj, new ToNativeContext()), nativeMappedConverter.nativeType());
                } else if (cls.isArray()) {
                    FFIType fFIType2 = new FFIType(obj, cls);
                    map.put(obj, fFIType2);
                    return fFIType2.getPointer();
                } else {
                    throw new IllegalArgumentException("Unsupported type " + cls);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class AutoAllocated extends Memory {
        public AutoAllocated(int i) {
            super(i);
            super.clear();
        }

        @Override // com.sun.jna.Memory, com.sun.jna.Pointer
        public String toString() {
            return "auto-" + super.toString();
        }
    }

    private static void structureArrayCheck(Structure[] structureArr) {
        if (ByReference[].class.isAssignableFrom(structureArr.getClass())) {
            return;
        }
        Pointer pointer = structureArr[0].getPointer();
        int size = structureArr[0].size();
        for (int i = 1; i < structureArr.length; i++) {
            if (structureArr[i].getPointer().peer != pointer.peer + (size * i)) {
                throw new IllegalArgumentException("Structure array elements must use contiguous memory (bad backing address at Structure array index " + i + ")");
            }
        }
    }

    public static void autoRead(Structure[] structureArr) {
        structureArrayCheck(structureArr);
        if (structureArr[0].array == structureArr) {
            structureArr[0].autoRead();
            return;
        }
        for (int i = 0; i < structureArr.length; i++) {
            if (structureArr[i] != null) {
                structureArr[i].autoRead();
            }
        }
    }

    public void autoRead() {
        if (!getAutoRead()) {
            return;
        }
        read();
        if (this.array == null) {
            return;
        }
        int i = 1;
        while (true) {
            Structure[] structureArr = this.array;
            if (i >= structureArr.length) {
                return;
            }
            structureArr[i].autoRead();
            i++;
        }
    }

    public static void autoWrite(Structure[] structureArr) {
        structureArrayCheck(structureArr);
        if (structureArr[0].array == structureArr) {
            structureArr[0].autoWrite();
            return;
        }
        for (int i = 0; i < structureArr.length; i++) {
            if (structureArr[i] != null) {
                structureArr[i].autoWrite();
            }
        }
    }

    public void autoWrite() {
        if (!getAutoWrite()) {
            return;
        }
        write();
        if (this.array == null) {
            return;
        }
        int i = 1;
        while (true) {
            Structure[] structureArr = this.array;
            if (i >= structureArr.length) {
                return;
            }
            structureArr[i].autoWrite();
            i++;
        }
    }

    protected int getNativeSize(Class<?> cls) {
        return getNativeSize(cls, null);
    }

    protected int getNativeSize(Class<?> cls, Object obj) {
        return Native.getNativeSize(cls, obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void validate(Class<?> cls) {
        newInstance(cls, PLACEHOLDER_MEMORY);
    }
}