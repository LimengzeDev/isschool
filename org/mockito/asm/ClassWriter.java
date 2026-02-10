package org.mockito.asm;

import org.MediaPlayer.PlayM4.Player;

public class ClassWriter implements ClassVisitor {
    static final int CLASS = 7;
    public static final int COMPUTE_FRAMES = 2;
    public static final int COMPUTE_MAXS = 1;
    static final int DOUBLE = 6;
    static final int FIELD = 9;
    static final int FIELDORMETH_INSN = 6;
    static final int FLOAT = 4;
    static final int IINC_INSN = 12;
    static final int IMETH = 11;
    static final int IMPLVAR_INSN = 4;
    static final int INT = 3;
    static final int ITFMETH_INSN = 7;
    static final int LABELW_INSN = 9;
    static final int LABEL_INSN = 8;
    static final int LDCW_INSN = 11;
    static final int LDC_INSN = 10;
    static final int LONG = 5;
    static final int LOOK_INSN = 14;
    static final int MANA_INSN = 15;
    static final int METH = 10;
    static final int NAME_TYPE = 12;
    static final int NOARG_INSN = 0;
    static final int SBYTE_INSN = 1;
    static final int SHORT_INSN = 2;
    static final int STR = 8;
    static final int TABL_INSN = 13;
    static final byte[] TYPE;
    static final int TYPE_INSN = 5;
    static final int TYPE_MERGED = 15;
    static final int TYPE_NORMAL = 13;
    static final int TYPE_UNINIT = 14;
    static final int UTF8 = 1;
    static final int VAR_INSN = 3;
    static final int WIDE_INSN = 16;
    private int access;
    private AnnotationWriter anns;
    private Attribute attrs;
    private final boolean computeFrames;
    private final boolean computeMaxs;
    ClassReader cr;
    private int enclosingMethod;
    private int enclosingMethodOwner;
    FieldWriter firstField;
    MethodWriter firstMethod;
    private AnnotationWriter ianns;
    int index;
    private ByteVector innerClasses;
    private int innerClassesCount;
    private int interfaceCount;
    private int[] interfaces;
    boolean invalidFrames;
    Item[] items;
    final Item key;
    final Item key2;
    final Item key3;
    FieldWriter lastField;
    MethodWriter lastMethod;
    private int name;
    final ByteVector pool;
    private int signature;
    private ByteVector sourceDebug;
    private int sourceFile;
    private int superName;
    String thisName;
    int threshold;
    private short typeCount;
    Item[] typeTable;
    int version;

    @Override // org.mockito.asm.ClassVisitor
    public void visitEnd() {
    }

    static {
        byte[] bArr = new byte[220];
        for (int i = 0; i < 220; i++) {
            bArr[i] = (byte) ("AAAAAAAAAAAAAAAABCKLLDDDDDEEEEEEEEEEEEEEEEEEEEAAAAAAAADDDDDEEEEEEEEEEEEEEEEEEEEAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAMAAAAAAAAAAAAAAAAAAAAIIIIIIIIIIIIIIIIDNOAAAAAAGGGGGGGHAFBFAAFFAAQPIIJJIIIIIIIIIIIIIIIIII".charAt(i) - 'A');
        }
        TYPE = bArr;
    }

    public ClassWriter(int i) {
        this.index = 1;
        this.pool = new ByteVector();
        Item[] itemArr = new Item[256];
        this.items = itemArr;
        this.threshold = (int) (itemArr.length * 0.75d);
        this.key = new Item();
        this.key2 = new Item();
        this.key3 = new Item();
        this.computeMaxs = (i & 1) != 0;
        this.computeFrames = (i & 2) != 0;
    }

    public ClassWriter(ClassReader classReader, int i) {
        this(i);
        classReader.copyPool(this);
        this.cr = classReader;
    }

    @Override // org.mockito.asm.ClassVisitor
    public void visit(int i, int i2, String str, String str2, String str3, String[] strArr) {
        this.version = i;
        this.access = i2;
        this.name = newClass(str);
        this.thisName = str;
        if (str2 != null) {
            this.signature = newUTF8(str2);
        }
        this.superName = str3 == null ? 0 : newClass(str3);
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        int length = strArr.length;
        this.interfaceCount = length;
        this.interfaces = new int[length];
        for (int i3 = 0; i3 < this.interfaceCount; i3++) {
            this.interfaces[i3] = newClass(strArr[i3]);
        }
    }

    @Override // org.mockito.asm.ClassVisitor
    public void visitSource(String str, String str2) {
        if (str != null) {
            this.sourceFile = newUTF8(str);
        }
        if (str2 != null) {
            this.sourceDebug = new ByteVector().putUTF8(str2);
        }
    }

    @Override // org.mockito.asm.ClassVisitor
    public void visitOuterClass(String str, String str2, String str3) {
        this.enclosingMethodOwner = newClass(str);
        if (str2 == null || str3 == null) {
            return;
        }
        this.enclosingMethod = newNameType(str2, str3);
    }

    @Override // org.mockito.asm.ClassVisitor
    public AnnotationVisitor visitAnnotation(String str, boolean z) {
        ByteVector byteVector = new ByteVector();
        byteVector.putShort(newUTF8(str)).putShort(0);
        AnnotationWriter annotationWriter = new AnnotationWriter(this, true, byteVector, byteVector, 2);
        if (z) {
            annotationWriter.next = this.anns;
            this.anns = annotationWriter;
        } else {
            annotationWriter.next = this.ianns;
            this.ianns = annotationWriter;
        }
        return annotationWriter;
    }

    @Override // org.mockito.asm.ClassVisitor
    public void visitAttribute(Attribute attribute) {
        attribute.next = this.attrs;
        this.attrs = attribute;
    }

    @Override // org.mockito.asm.ClassVisitor
    public void visitInnerClass(String str, String str2, String str3, int i) {
        if (this.innerClasses == null) {
            this.innerClasses = new ByteVector();
        }
        this.innerClassesCount++;
        this.innerClasses.putShort(str == null ? 0 : newClass(str));
        this.innerClasses.putShort(str2 == null ? 0 : newClass(str2));
        this.innerClasses.putShort(str3 != null ? newUTF8(str3) : 0);
        this.innerClasses.putShort(i);
    }

    @Override // org.mockito.asm.ClassVisitor
    public FieldVisitor visitField(int i, String str, String str2, String str3, Object obj) {
        return new FieldWriter(this, i, str, str2, str3, obj);
    }

    @Override // org.mockito.asm.ClassVisitor
    public MethodVisitor visitMethod(int i, String str, String str2, String str3, String[] strArr) {
        return new MethodWriter(this, i, str, str2, str3, strArr, this.computeMaxs, this.computeFrames);
    }

    public byte[] toByteArray() {
        int i;
        String str;
        String str2;
        String str3;
        int i2;
        int i3;
        ByteVector byteVector;
        int i4 = (this.interfaceCount * 2) + 24;
        int i5 = 0;
        for (FieldWriter fieldWriter = this.firstField; fieldWriter != null; fieldWriter = fieldWriter.next) {
            i5++;
            i4 += fieldWriter.getSize();
        }
        int i6 = 0;
        for (MethodWriter methodWriter = this.firstMethod; methodWriter != null; methodWriter = methodWriter.next) {
            i6++;
            i4 += methodWriter.getSize();
        }
        if (this.signature != 0) {
            i4 += 8;
            newUTF8("Signature");
            i = 1;
        } else {
            i = 0;
        }
        if (this.sourceFile != 0) {
            i++;
            i4 += 8;
            newUTF8("SourceFile");
        }
        ByteVector byteVector2 = this.sourceDebug;
        if (byteVector2 != null) {
            i++;
            i4 += byteVector2.length + 4;
            newUTF8("SourceDebugExtension");
        }
        if (this.enclosingMethodOwner != 0) {
            i++;
            i4 += 10;
            newUTF8("EnclosingMethod");
        }
        if ((this.access & 131072) != 0) {
            i++;
            i4 += 6;
            newUTF8("Deprecated");
        }
        if ((this.access & 4096) != 0 && (this.version & Player.VOLUME_MAX) < 49) {
            i++;
            i4 += 6;
            newUTF8("Synthetic");
        }
        ByteVector byteVector3 = this.innerClasses;
        if (byteVector3 != null) {
            i++;
            i4 += byteVector3.length + 8;
            newUTF8("InnerClasses");
        }
        AnnotationWriter annotationWriter = this.anns;
        if (annotationWriter != null) {
            i++;
            i4 += annotationWriter.getSize() + 8;
            newUTF8("RuntimeVisibleAnnotations");
        }
        AnnotationWriter annotationWriter2 = this.ianns;
        if (annotationWriter2 != null) {
            i++;
            i4 += annotationWriter2.getSize() + 8;
            newUTF8("RuntimeInvisibleAnnotations");
        }
        int i7 = i4;
        Attribute attribute = this.attrs;
        if (attribute != null) {
            int count = i + attribute.getCount();
            str = "Synthetic";
            str2 = "RuntimeInvisibleAnnotations";
            str3 = "Deprecated";
            i7 += this.attrs.getSize(this, null, 0, -1, -1);
            i = count;
        } else {
            str = "Synthetic";
            str2 = "RuntimeInvisibleAnnotations";
            str3 = "Deprecated";
        }
        ByteVector byteVector4 = new ByteVector(i7 + this.pool.length);
        byteVector4.putInt(-889275714).putInt(this.version);
        byteVector4.putShort(this.index).putByteArray(this.pool.data, 0, this.pool.length);
        byteVector4.putShort(this.access).putShort(this.name).putShort(this.superName);
        byteVector4.putShort(this.interfaceCount);
        for (int i8 = 0; i8 < this.interfaceCount; i8++) {
            byteVector4.putShort(this.interfaces[i8]);
        }
        byteVector4.putShort(i5);
        for (FieldWriter fieldWriter2 = this.firstField; fieldWriter2 != null; fieldWriter2 = fieldWriter2.next) {
            fieldWriter2.put(byteVector4);
        }
        byteVector4.putShort(i6);
        for (MethodWriter methodWriter2 = this.firstMethod; methodWriter2 != null; methodWriter2 = methodWriter2.next) {
            methodWriter2.put(byteVector4);
        }
        byteVector4.putShort(i);
        if (this.signature != 0) {
            i2 = 2;
            byteVector4.putShort(newUTF8("Signature")).putInt(2).putShort(this.signature);
        } else {
            i2 = 2;
        }
        if (this.sourceFile != 0) {
            byteVector4.putShort(newUTF8("SourceFile")).putInt(i2).putShort(this.sourceFile);
        }
        ByteVector byteVector5 = this.sourceDebug;
        if (byteVector5 != null) {
            int i9 = byteVector5.length - i2;
            byteVector4.putShort(newUTF8("SourceDebugExtension")).putInt(i9);
            byteVector4.putByteArray(this.sourceDebug.data, i2, i9);
        }
        if (this.enclosingMethodOwner != 0) {
            byteVector4.putShort(newUTF8("EnclosingMethod")).putInt(4);
            byteVector4.putShort(this.enclosingMethodOwner).putShort(this.enclosingMethod);
        }
        if ((this.access & 131072) != 0) {
            i3 = 0;
            byteVector4.putShort(newUTF8(str3)).putInt(0);
        } else {
            i3 = 0;
        }
        if ((this.access & 4096) != 0 && (this.version & Player.VOLUME_MAX) < 49) {
            byteVector4.putShort(newUTF8(str)).putInt(i3);
        }
        if (this.innerClasses != null) {
            byteVector4.putShort(newUTF8("InnerClasses"));
            byteVector4.putInt(this.innerClasses.length + 2).putShort(this.innerClassesCount);
            byteVector4.putByteArray(this.innerClasses.data, 0, this.innerClasses.length);
        }
        if (this.anns != null) {
            byteVector4.putShort(newUTF8("RuntimeVisibleAnnotations"));
            this.anns.put(byteVector4);
        }
        if (this.ianns != null) {
            byteVector4.putShort(newUTF8(str2));
            this.ianns.put(byteVector4);
        }
        Attribute attribute2 = this.attrs;
        if (attribute2 != null) {
            byteVector = byteVector4;
            attribute2.put(this, null, 0, -1, -1, byteVector);
        } else {
            byteVector = byteVector4;
        }
        if (this.invalidFrames) {
            ClassWriter classWriter = new ClassWriter(2);
            new ClassReader(byteVector.data).accept(classWriter, 4);
            return classWriter.toByteArray();
        }
        return byteVector.data;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Item newConstItem(Object obj) {
        if (obj instanceof Integer) {
            return newInteger(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return newInteger(((Byte) obj).intValue());
        }
        if (obj instanceof Character) {
            return newInteger(((Character) obj).charValue());
        }
        if (obj instanceof Short) {
            return newInteger(((Short) obj).intValue());
        }
        if (obj instanceof Boolean) {
            return newInteger(((Boolean) obj).booleanValue() ? 1 : 0);
        }
        if (obj instanceof Float) {
            return newFloat(((Float) obj).floatValue());
        }
        if (obj instanceof Long) {
            return newLong(((Long) obj).longValue());
        }
        if (obj instanceof Double) {
            return newDouble(((Double) obj).doubleValue());
        }
        if (obj instanceof String) {
            return newString((String) obj);
        }
        if (obj instanceof Type) {
            Type type = (Type) obj;
            return newClassItem(type.getSort() == 10 ? type.getInternalName() : type.getDescriptor());
        }
        throw new IllegalArgumentException("value " + obj);
    }

    public int newConst(Object obj) {
        return newConstItem(obj).index;
    }

    public int newUTF8(String str) {
        this.key.set(1, str, null, null);
        Item item = get(this.key);
        if (item == null) {
            this.pool.putByte(1).putUTF8(str);
            int i = this.index;
            this.index = i + 1;
            item = new Item(i, this.key);
            put(item);
        }
        return item.index;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Item newClassItem(String str) {
        this.key2.set(7, str, null, null);
        Item item = get(this.key2);
        if (item == null) {
            this.pool.put12(7, newUTF8(str));
            int i = this.index;
            this.index = i + 1;
            Item item2 = new Item(i, this.key2);
            put(item2);
            return item2;
        }
        return item;
    }

    public int newClass(String str) {
        return newClassItem(str).index;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Item newFieldItem(String str, String str2, String str3) {
        this.key3.set(9, str, str2, str3);
        Item item = get(this.key3);
        if (item == null) {
            put122(9, newClass(str), newNameType(str2, str3));
            int i = this.index;
            this.index = i + 1;
            Item item2 = new Item(i, this.key3);
            put(item2);
            return item2;
        }
        return item;
    }

    public int newField(String str, String str2, String str3) {
        return newFieldItem(str, str2, str3).index;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Item newMethodItem(String str, String str2, String str3, boolean z) {
        int i = z ? 11 : 10;
        this.key3.set(i, str, str2, str3);
        Item item = get(this.key3);
        if (item == null) {
            put122(i, newClass(str), newNameType(str2, str3));
            int i2 = this.index;
            this.index = i2 + 1;
            Item item2 = new Item(i2, this.key3);
            put(item2);
            return item2;
        }
        return item;
    }

    public int newMethod(String str, String str2, String str3, boolean z) {
        return newMethodItem(str, str2, str3, z).index;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Item newInteger(int i) {
        this.key.set(i);
        Item item = get(this.key);
        if (item == null) {
            this.pool.putByte(3).putInt(i);
            int i2 = this.index;
            this.index = i2 + 1;
            Item item2 = new Item(i2, this.key);
            put(item2);
            return item2;
        }
        return item;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Item newFloat(float f) {
        this.key.set(f);
        Item item = get(this.key);
        if (item == null) {
            this.pool.putByte(4).putInt(this.key.intVal);
            int i = this.index;
            this.index = i + 1;
            Item item2 = new Item(i, this.key);
            put(item2);
            return item2;
        }
        return item;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Item newLong(long j) {
        this.key.set(j);
        Item item = get(this.key);
        if (item == null) {
            this.pool.putByte(5).putLong(j);
            Item item2 = new Item(this.index, this.key);
            put(item2);
            this.index += 2;
            return item2;
        }
        return item;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Item newDouble(double d) {
        this.key.set(d);
        Item item = get(this.key);
        if (item == null) {
            this.pool.putByte(6).putLong(this.key.longVal);
            Item item2 = new Item(this.index, this.key);
            put(item2);
            this.index += 2;
            return item2;
        }
        return item;
    }

    private Item newString(String str) {
        this.key2.set(8, str, null, null);
        Item item = get(this.key2);
        if (item == null) {
            this.pool.put12(8, newUTF8(str));
            int i = this.index;
            this.index = i + 1;
            Item item2 = new Item(i, this.key2);
            put(item2);
            return item2;
        }
        return item;
    }

    public int newNameType(String str, String str2) {
        this.key2.set(12, str, str2, null);
        Item item = get(this.key2);
        if (item == null) {
            put122(12, newUTF8(str), newUTF8(str2));
            int i = this.index;
            this.index = i + 1;
            item = new Item(i, this.key2);
            put(item);
        }
        return item.index;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int addType(String str) {
        this.key.set(13, str, null, null);
        Item item = get(this.key);
        if (item == null) {
            item = addType(this.key);
        }
        return item.index;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int addUninitializedType(String str, int i) {
        this.key.type = 14;
        this.key.intVal = i;
        this.key.strVal1 = str;
        this.key.hashCode = (str.hashCode() + 14 + i) & Integer.MAX_VALUE;
        Item item = get(this.key);
        if (item == null) {
            item = addType(this.key);
        }
        return item.index;
    }

    private Item addType(Item item) {
        short s = (short) (this.typeCount + 1);
        this.typeCount = s;
        Item item2 = new Item(s, this.key);
        put(item2);
        if (this.typeTable == null) {
            this.typeTable = new Item[16];
        }
        short s2 = this.typeCount;
        Item[] itemArr = this.typeTable;
        if (s2 == itemArr.length) {
            Item[] itemArr2 = new Item[itemArr.length * 2];
            System.arraycopy(itemArr, 0, itemArr2, 0, itemArr.length);
            this.typeTable = itemArr2;
        }
        this.typeTable[this.typeCount] = item2;
        return item2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getMergedType(int i, int i2) {
        this.key2.type = 15;
        this.key2.longVal = i | (i2 << 32);
        this.key2.hashCode = (i + 15 + i2) & Integer.MAX_VALUE;
        Item item = get(this.key2);
        if (item == null) {
            String str = this.typeTable[i].strVal1;
            String str2 = this.typeTable[i2].strVal1;
            this.key2.intVal = addType(getCommonSuperClass(str, str2));
            item = new Item(0, this.key2);
            put(item);
        }
        return item.intVal;
    }

    protected String getCommonSuperClass(String str, String str2) {
        try {
            Class<?> cls = Class.forName(str.replace('/', '.'));
            Class<?> cls2 = Class.forName(str2.replace('/', '.'));
            if (cls.isAssignableFrom(cls2)) {
                return str;
            }
            if (cls2.isAssignableFrom(cls)) {
                return str2;
            }
            if (cls.isInterface() || cls2.isInterface()) {
                return "java/lang/Object";
            }
            do {
                cls = cls.getSuperclass();
            } while (!cls.isAssignableFrom(cls2));
            return cls.getName().replace('.', '/');
        } catch (Exception e) {
            throw new RuntimeException(e.toString());
        }
    }

    private Item get(Item item) {
        Item item2 = this.items[item.hashCode % this.items.length];
        while (item2 != null && !item.isEqualTo(item2)) {
            item2 = item2.next;
        }
        return item2;
    }

    private void put(Item item) {
        if (this.index > this.threshold) {
            int length = this.items.length;
            int i = (length * 2) + 1;
            Item[] itemArr = new Item[i];
            for (int i2 = length - 1; i2 >= 0; i2--) {
                Item item2 = this.items[i2];
                while (item2 != null) {
                    int i3 = item2.hashCode % i;
                    Item item3 = item2.next;
                    item2.next = itemArr[i3];
                    itemArr[i3] = item2;
                    item2 = item3;
                }
            }
            this.items = itemArr;
            this.threshold = (int) (i * 0.75d);
        }
        int i4 = item.hashCode;
        Item[] itemArr2 = this.items;
        int length2 = i4 % itemArr2.length;
        item.next = itemArr2[length2];
        this.items[length2] = item;
    }

    private void put122(int i, int i2, int i3) {
        this.pool.put12(i, i2).putShort(i3);
    }
}