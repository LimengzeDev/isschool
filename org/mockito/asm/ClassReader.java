package org.mockito.asm;

import java.io.IOException;
import java.io.InputStream;
import org.mockito.cglib.core.Constants;

public class ClassReader {
    static final boolean ANNOTATIONS = true;
    public static final int EXPAND_FRAMES = 8;
    static final boolean FRAMES = true;
    static final boolean RESIZE = true;
    static final boolean SIGNATURES = true;
    public static final int SKIP_CODE = 1;
    public static final int SKIP_DEBUG = 2;
    public static final int SKIP_FRAMES = 4;
    static final boolean WRITER = true;
    public final byte[] b;
    public final int header;
    private final int[] items;
    private final int maxStringLength;
    private final String[] strings;

    public ClassReader(byte[] bArr) {
        this(bArr, 0, bArr.length);
    }

    public ClassReader(byte[] bArr, int i, int i2) {
        this.b = bArr;
        int[] iArr = new int[readUnsignedShort(i + 8)];
        this.items = iArr;
        int length = iArr.length;
        this.strings = new String[length];
        int i3 = i + 10;
        int i4 = 0;
        int i5 = 1;
        while (i5 < length) {
            int i6 = i3 + 1;
            this.items[i5] = i6;
            int i7 = 3;
            switch (bArr[i3]) {
                case 1:
                    i7 = 3 + readUnsignedShort(i6);
                    if (i7 <= i4) {
                        break;
                    } else {
                        i4 = i7;
                        break;
                    }
                case 3:
                case 4:
                case 9:
                case 10:
                case 11:
                case 12:
                    i7 = 5;
                    break;
                case 5:
                case 6:
                    i7 = 9;
                    i5++;
                    break;
            }
            i3 += i7;
            i5++;
        }
        this.maxStringLength = i4;
        this.header = i3;
    }

    public int getAccess() {
        return readUnsignedShort(this.header);
    }

    public String getClassName() {
        return readClass(this.header + 2, new char[this.maxStringLength]);
    }

    public String getSuperName() {
        int i = this.items[readUnsignedShort(this.header + 4)];
        if (i == 0) {
            return null;
        }
        return readUTF8(i, new char[this.maxStringLength]);
    }

    public String[] getInterfaces() {
        int i = this.header + 6;
        int readUnsignedShort = readUnsignedShort(i);
        String[] strArr = new String[readUnsignedShort];
        if (readUnsignedShort > 0) {
            char[] cArr = new char[this.maxStringLength];
            for (int i2 = 0; i2 < readUnsignedShort; i2++) {
                i += 2;
                strArr[i2] = readClass(i, cArr);
            }
        }
        return strArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void copyPool(ClassWriter classWriter) {
        char[] cArr = new char[this.maxStringLength];
        int length = this.items.length;
        Item[] itemArr = new Item[length];
        int i = 1;
        while (i < length) {
            int i2 = this.items[i];
            byte b = this.b[i2 - 1];
            Item item = new Item(i);
            switch (b) {
                case 1:
                    String[] strArr = this.strings;
                    String str = strArr[i];
                    if (str == null) {
                        int i3 = this.items[i];
                        str = readUTF(i3 + 2, readUnsignedShort(i3), cArr);
                        strArr[i] = str;
                    }
                    item.set(b, str, null, null);
                    continue;
                    int i4 = item.hashCode % length;
                    item.next = itemArr[i4];
                    itemArr[i4] = item;
                    i++;
                case 2:
                case 7:
                case 8:
                default:
                    item.set(b, readUTF8(i2, cArr), null, null);
                    continue;
                    int i42 = item.hashCode % length;
                    item.next = itemArr[i42];
                    itemArr[i42] = item;
                    i++;
                case 3:
                    item.set(readInt(i2));
                    continue;
                    int i422 = item.hashCode % length;
                    item.next = itemArr[i422];
                    itemArr[i422] = item;
                    i++;
                case 4:
                    item.set(Float.intBitsToFloat(readInt(i2)));
                    continue;
                    int i4222 = item.hashCode % length;
                    item.next = itemArr[i4222];
                    itemArr[i4222] = item;
                    i++;
                case 5:
                    item.set(readLong(i2));
                    break;
                case 6:
                    item.set(Double.longBitsToDouble(readLong(i2)));
                    break;
                case 9:
                case 10:
                case 11:
                    int i5 = this.items[readUnsignedShort(i2 + 2)];
                    item.set(b, readClass(i2, cArr), readUTF8(i5, cArr), readUTF8(i5 + 2, cArr));
                    continue;
                    int i42222 = item.hashCode % length;
                    item.next = itemArr[i42222];
                    itemArr[i42222] = item;
                    i++;
                case 12:
                    item.set(b, readUTF8(i2, cArr), readUTF8(i2 + 2, cArr), null);
                    continue;
                    int i422222 = item.hashCode % length;
                    item.next = itemArr[i422222];
                    itemArr[i422222] = item;
                    i++;
            }
            i++;
            int i4222222 = item.hashCode % length;
            item.next = itemArr[i4222222];
            itemArr[i4222222] = item;
            i++;
        }
        int i6 = this.items[1] - 1;
        classWriter.pool.putByteArray(this.b, i6, this.header - i6);
        classWriter.items = itemArr;
        classWriter.threshold = (int) (length * 0.75d);
        classWriter.index = length;
    }

    public ClassReader(InputStream inputStream) throws IOException {
        this(readClass(inputStream));
    }

    public ClassReader(String str) throws IOException {
        this(ClassLoader.getSystemResourceAsStream(str.replace('.', '/') + ".class"));
    }

    private static byte[] readClass(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            throw new IOException("Class not found");
        }
        byte[] bArr = new byte[inputStream.available()];
        int i = 0;
        while (true) {
            int read = inputStream.read(bArr, i, bArr.length - i);
            if (read == -1) {
                break;
            }
            i += read;
            if (i == bArr.length) {
                byte[] bArr2 = new byte[bArr.length + 1000];
                System.arraycopy(bArr, 0, bArr2, 0, i);
                bArr = bArr2;
            }
        }
        if (i < bArr.length) {
            byte[] bArr3 = new byte[i];
            System.arraycopy(bArr, 0, bArr3, 0, i);
            return bArr3;
        }
        return bArr;
    }

    public void accept(ClassVisitor classVisitor, int i) {
        accept(classVisitor, new Attribute[0], i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:236:0x0560, code lost:
        if (r0.exceptionCount == 0) goto L265;
     */
    /* JADX WARN: Code restructure failed: missing block: B:504:0x0cbb, code lost:
        if (r1 == 185) goto L532;
     */
    /* JADX WARN: Removed duplicated region for block: B:478:0x0b3e  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x0b5a  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0b8a  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0bcb  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0c0b  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x0c23  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x0c3a  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x0c52  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x0c6d  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x0c84  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0cbe  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x0cd0  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0cf4  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x0d07  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x0d1b  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x0d2d  */
    /* JADX WARN: Removed duplicated region for block: B:661:0x0b2c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:662:0x0a30 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void accept(ClassVisitor classVisitor, Attribute[] attributeArr, int i) {
        String str;
        String str2;
        byte[] bArr;
        String str3;
        String str4;
        String str5;
        ClassVisitor classVisitor2;
        String str6;
        String[] strArr;
        int i2;
        MethodVisitor methodVisitor;
        int i3;
        int i4;
        String str7;
        String str8;
        String str9;
        int i5;
        Object[] objArr;
        int i6;
        Object[] objArr2;
        int[] iArr;
        String str10;
        Object[] objArr3;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int readUnsignedShort;
        int i16;
        int readFrameType;
        int i17;
        int i18;
        int i19;
        int i20;
        String str11;
        Label[] labelArr;
        String str12;
        int i21;
        String str13;
        int i22;
        int i23;
        int i24;
        String str14;
        Label[] labelArr2;
        int i25;
        String str15;
        int i26;
        int i27;
        String str16;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        boolean z;
        int i36;
        String str17;
        String str18;
        int i37;
        int i38;
        String str19;
        int i39;
        int i40;
        String str20;
        Attribute attribute;
        int i41;
        String str21;
        String str22;
        int i42;
        int i43;
        byte[] bArr2 = this.b;
        char[] cArr = new char[this.maxStringLength];
        int i44 = this.header;
        int readUnsignedShort2 = readUnsignedShort(i44);
        String readClass = readClass(i44 + 2, cArr);
        int i45 = this.items[readUnsignedShort(i44 + 4)];
        String readUTF8 = i45 == 0 ? null : readUTF8(i45, cArr);
        int readUnsignedShort3 = readUnsignedShort(i44 + 6);
        String[] strArr2 = new String[readUnsignedShort3];
        int i46 = i44 + 8;
        for (int i47 = 0; i47 < readUnsignedShort3; i47++) {
            strArr2[i47] = readClass(i46, cArr);
            i46 += 2;
        }
        boolean z2 = (i & 1) != 0;
        boolean z3 = (i & 2) != 0;
        boolean z4 = (i & 8) != 0;
        int i48 = i46 + 2;
        int i49 = i48;
        for (int readUnsignedShort4 = readUnsignedShort(i46); readUnsignedShort4 > 0; readUnsignedShort4--) {
            i49 += 8;
            for (int readUnsignedShort5 = readUnsignedShort(i49 + 6); readUnsignedShort5 > 0; readUnsignedShort5--) {
                i49 += readInt(i49 + 2) + 6;
            }
        }
        int i50 = i49 + 2;
        for (int readUnsignedShort6 = readUnsignedShort(i49); readUnsignedShort6 > 0; readUnsignedShort6--) {
            i50 += 8;
            for (int readUnsignedShort7 = readUnsignedShort(i50 + 6); readUnsignedShort7 > 0; readUnsignedShort7--) {
                i50 += readInt(i50 + 2) + 6;
            }
        }
        int readUnsignedShort8 = readUnsignedShort(i50);
        int i51 = readUnsignedShort2;
        int i52 = i50 + 2;
        String str23 = null;
        String str24 = null;
        String str25 = null;
        String str26 = null;
        String str27 = null;
        String str28 = null;
        Attribute attribute2 = null;
        int i53 = 0;
        int i54 = 0;
        int i55 = 0;
        while (true) {
            str = "RuntimeInvisibleAnnotations";
            str2 = "Synthetic";
            bArr = bArr2;
            str3 = "Deprecated";
            str4 = str26;
            str5 = "RuntimeVisibleAnnotations";
            if (readUnsignedShort8 <= 0) {
                break;
            }
            String readUTF82 = readUTF8(i52, cArr);
            String str29 = str23;
            if ("SourceFile".equals(readUTF82)) {
                str25 = readUTF8(i52 + 6, cArr);
            } else if ("InnerClasses".equals(readUTF82)) {
                i55 = i52 + 6;
            } else if ("EnclosingMethod".equals(readUTF82)) {
                str23 = readClass(i52 + 6, cArr);
                int readUnsignedShort9 = readUnsignedShort(i52 + 8);
                if (readUnsignedShort9 != 0) {
                    str26 = readUTF8(this.items[readUnsignedShort9], cArr);
                    str28 = readUTF8(this.items[readUnsignedShort9] + 2, cArr);
                } else {
                    str26 = str4;
                }
                i42 = i52;
                i43 = i46;
                i52 = i42 + readInt(i42 + 2) + 6;
                readUnsignedShort8--;
                i46 = i43;
                bArr2 = bArr;
            } else if ("Signature".equals(readUTF82)) {
                str27 = readUTF8(i52 + 6, cArr);
            } else if ("RuntimeVisibleAnnotations".equals(readUTF82)) {
                i53 = i52 + 6;
            } else if ("Deprecated".equals(readUTF82)) {
                i51 |= 131072;
            } else if ("Synthetic".equals(readUTF82)) {
                i51 |= 4096;
            } else if ("SourceDebugExtension".equals(readUTF82)) {
                int readInt = readInt(i52 + 2);
                str24 = readUTF(i52 + 6, readInt, new char[readInt]);
            } else if ("RuntimeInvisibleAnnotations".equals(readUTF82)) {
                i54 = i52 + 6;
            } else {
                String str30 = str24;
                String str31 = str25;
                i42 = i52;
                int i56 = i51;
                i43 = i46;
                Attribute readAttribute = readAttribute(attributeArr, readUTF82, i52 + 6, readInt(i52 + 2), cArr, -1, null);
                Attribute attribute3 = attribute2;
                if (readAttribute != null) {
                    readAttribute.next = attribute3;
                    attribute2 = readAttribute;
                }
                str23 = str29;
                str26 = str4;
                i51 = i56;
                str24 = str30;
                str25 = str31;
                i52 = i42 + readInt(i42 + 2) + 6;
                readUnsignedShort8--;
                i46 = i43;
                bArr2 = bArr;
            }
            i42 = i52;
            i43 = i46;
            str26 = str4;
            str23 = str29;
            i52 = i42 + readInt(i42 + 2) + 6;
            readUnsignedShort8--;
            i46 = i43;
            bArr2 = bArr;
        }
        String str32 = str24;
        String str33 = str25;
        int i57 = i51;
        int i58 = i46;
        String str34 = str23;
        String str35 = readUTF8;
        Attribute attribute4 = attribute2;
        classVisitor.visit(readInt(4), i57, readClass, str27, str35, strArr2);
        if (z3 || (str33 == null && str32 == null)) {
            classVisitor2 = classVisitor;
            str6 = "Signature";
        } else {
            classVisitor2 = classVisitor;
            str6 = "Signature";
            classVisitor2.visitSource(str33, str32);
        }
        if (str34 != null) {
            classVisitor2.visitOuterClass(str34, str4, str28);
        }
        int i59 = 1;
        while (i59 >= 0) {
            int i60 = i59 == 0 ? i54 : i53;
            if (i60 != 0) {
                int i61 = i60 + 2;
                for (int readUnsignedShort10 = readUnsignedShort(i60); readUnsignedShort10 > 0; readUnsignedShort10--) {
                    i61 = readAnnotationValues(i61 + 2, cArr, true, classVisitor2.visitAnnotation(readUTF8(i61, cArr), i59 != 0));
                }
            }
            i59--;
        }
        while (attribute4 != null) {
            Attribute attribute5 = attribute4.next;
            attribute4.next = null;
            classVisitor2.visitAttribute(attribute4);
            attribute4 = attribute5;
        }
        int i62 = i55;
        if (i62 != 0) {
            int i63 = i62 + 2;
            for (int readUnsignedShort11 = readUnsignedShort(i62); readUnsignedShort11 > 0; readUnsignedShort11--) {
                int i64 = i63 + 2;
                int i65 = i63 + 4;
                classVisitor2.visitInnerClass(readUnsignedShort(i63) == 0 ? null : readClass(i63, cArr), readUnsignedShort(i64) == 0 ? null : readClass(i64, cArr), readUnsignedShort(i65) == 0 ? null : readUTF8(i65, cArr), readUnsignedShort(i63 + 6));
                i63 += 8;
            }
        }
        int readUnsignedShort12 = readUnsignedShort(i58);
        int i66 = i48;
        while (readUnsignedShort12 > 0) {
            int readUnsignedShort13 = readUnsignedShort(i66);
            String readUTF83 = readUTF8(i66 + 2, cArr);
            String readUTF84 = readUTF8(i66 + 4, cArr);
            int i67 = i66 + 8;
            int i68 = readUnsignedShort13;
            int readUnsignedShort14 = readUnsignedShort(i66 + 6);
            int i69 = 0;
            Attribute attribute6 = null;
            String str36 = null;
            int i70 = 0;
            int i71 = 0;
            while (readUnsignedShort14 > 0) {
                String readUTF85 = readUTF8(i67, cArr);
                if ("ConstantValue".equals(readUTF85)) {
                    i69 = readUnsignedShort(i67 + 6);
                } else if (str6.equals(readUTF85)) {
                    str36 = readUTF8(i67 + 6, cArr);
                } else if ("Deprecated".equals(readUTF85)) {
                    i68 |= 131072;
                } else if ("Synthetic".equals(readUTF85)) {
                    i68 |= 4096;
                } else if ("RuntimeVisibleAnnotations".equals(readUTF85)) {
                    i70 = i67 + 6;
                } else if (str.equals(readUTF85)) {
                    i71 = i67 + 6;
                } else {
                    int i72 = i69;
                    Attribute attribute7 = attribute6;
                    int i73 = i68;
                    i41 = i67;
                    str21 = str6;
                    str22 = str;
                    Attribute readAttribute2 = readAttribute(attributeArr, readUTF85, i67 + 6, readInt(i67 + 2), cArr, -1, null);
                    if (readAttribute2 != null) {
                        readAttribute2.next = attribute7;
                        attribute6 = readAttribute2;
                    } else {
                        attribute6 = attribute7;
                    }
                    i68 = i73;
                    i69 = i72;
                    i67 = i41 + readInt(i41 + 2) + 6;
                    readUnsignedShort14--;
                    str6 = str21;
                    str = str22;
                }
                i41 = i67;
                str21 = str6;
                str22 = str;
                i67 = i41 + readInt(i41 + 2) + 6;
                readUnsignedShort14--;
                str6 = str21;
                str = str22;
            }
            Attribute attribute8 = attribute6;
            int i74 = i67;
            String str37 = str6;
            String str38 = str;
            FieldVisitor visitField = classVisitor.visitField(i68, readUTF83, readUTF84, str36, i69 == 0 ? null : readConst(i69, cArr));
            if (visitField != null) {
                int i75 = 1;
                while (i75 >= 0) {
                    int i76 = i75 == 0 ? i71 : i70;
                    if (i76 != 0) {
                        int i77 = i76 + 2;
                        for (int readUnsignedShort15 = readUnsignedShort(i76); readUnsignedShort15 > 0; readUnsignedShort15--) {
                            i77 = readAnnotationValues(i77 + 2, cArr, true, visitField.visitAnnotation(readUTF8(i77, cArr), i75 != 0));
                        }
                    }
                    i75--;
                }
                Attribute attribute9 = attribute8;
                while (attribute9 != null) {
                    Attribute attribute10 = attribute9.next;
                    attribute9.next = null;
                    visitField.visitAttribute(attribute9);
                    attribute9 = attribute10;
                }
                visitField.visitEnd();
            }
            readUnsignedShort12--;
            i66 = i74;
            str6 = str37;
            str = str38;
        }
        String str39 = str6;
        String str40 = str;
        int readUnsignedShort16 = readUnsignedShort(i66);
        int i78 = i66 + 2;
        int i79 = readUnsignedShort16;
        while (i79 > 0) {
            int i80 = i78 + 6;
            int readUnsignedShort17 = readUnsignedShort(i78);
            String readUTF86 = readUTF8(i78 + 2, cArr);
            String readUTF87 = readUTF8(i78 + 4, cArr);
            int i81 = i78 + 8;
            int i82 = readUnsignedShort17;
            int readUnsignedShort18 = readUnsignedShort(i80);
            int i83 = 0;
            int i84 = 0;
            int i85 = 0;
            Attribute attribute11 = null;
            String str41 = null;
            int i86 = 0;
            int i87 = 0;
            int i88 = 0;
            int i89 = 0;
            while (readUnsignedShort18 > 0) {
                int i90 = i85;
                String readUTF88 = readUTF8(i81, cArr);
                int i91 = i83;
                int readInt2 = readInt(i81 + 2);
                int i92 = i81 + 6;
                if (!"Code".equals(readUTF88)) {
                    if ("Exceptions".equals(readUTF88)) {
                        i85 = i92;
                        i40 = i85;
                        str20 = readUTF87;
                    } else {
                        String str42 = str39;
                        if (str42.equals(readUTF88)) {
                            str17 = str42;
                            str41 = readUTF8(i92, cArr);
                        } else if (str3.equals(readUTF88)) {
                            str17 = str42;
                            i82 |= 131072;
                        } else if (str5.equals(readUTF88)) {
                            str17 = str42;
                            i88 = i92;
                            i40 = i88;
                            str20 = readUTF87;
                            i85 = i90;
                            i83 = i91;
                            str18 = str40;
                        } else {
                            str39 = str42;
                            if ("AnnotationDefault".equals(readUTF88)) {
                                i84 = i92;
                                i40 = i84;
                            } else if (str2.equals(readUTF88)) {
                                i82 |= 4096;
                                i40 = i92;
                            } else {
                                String str43 = str40;
                                if (str43.equals(readUTF88)) {
                                    i89 = i92;
                                    i40 = i89;
                                    str20 = readUTF87;
                                    i85 = i90;
                                    str17 = str39;
                                    str18 = str43;
                                    i83 = i91;
                                } else {
                                    str40 = str43;
                                    if ("RuntimeVisibleParameterAnnotations".equals(readUTF88)) {
                                        i86 = i92;
                                        i40 = i86;
                                    } else if ("RuntimeInvisibleParameterAnnotations".equals(readUTF88)) {
                                        i87 = i92;
                                        i40 = i87;
                                    } else {
                                        i36 = i91;
                                        str17 = str39;
                                        str18 = str40;
                                        i37 = i84;
                                        i38 = i90;
                                        str19 = str41;
                                        i39 = i82;
                                        i40 = i92;
                                        str20 = readUTF87;
                                        Attribute readAttribute3 = readAttribute(attributeArr, readUTF88, i92, readInt2, cArr, -1, null);
                                        attribute = attribute11;
                                        if (readAttribute3 != null) {
                                            readAttribute3.next = attribute;
                                            attribute11 = readAttribute3;
                                            str41 = str19;
                                            i82 = i39;
                                            i83 = i36;
                                            i84 = i37;
                                            i85 = i38;
                                        }
                                        attribute11 = attribute;
                                        str41 = str19;
                                        i82 = i39;
                                        i83 = i36;
                                        i84 = i37;
                                        i85 = i38;
                                    }
                                }
                            }
                            str20 = readUTF87;
                            i85 = i90;
                        }
                        i40 = i92;
                        str20 = readUTF87;
                        i85 = i90;
                        i83 = i91;
                        str18 = str40;
                    }
                    i83 = i91;
                    str17 = str39;
                    str18 = str40;
                } else if (z2) {
                    i37 = i84;
                    i39 = i82;
                    i40 = i92;
                    str20 = readUTF87;
                    i38 = i90;
                    i36 = i91;
                    str17 = str39;
                    str18 = str40;
                    attribute = attribute11;
                    str19 = str41;
                    attribute11 = attribute;
                    str41 = str19;
                    i82 = i39;
                    i83 = i36;
                    i84 = i37;
                    i85 = i38;
                } else {
                    i83 = i92;
                    i40 = i83;
                    str20 = readUTF87;
                    i85 = i90;
                    str17 = str39;
                    str18 = str40;
                }
                i81 = i40 + readInt2;
                readUnsignedShort18--;
                str40 = str18;
                readUTF87 = str20;
                str39 = str17;
            }
            int i93 = i83;
            int i94 = i84;
            String str44 = str41;
            int i95 = i82;
            String str45 = readUTF87;
            String str46 = str39;
            String str47 = str40;
            Attribute attribute12 = attribute11;
            if (i85 == 0) {
                i2 = i85;
                strArr = null;
            } else {
                int readUnsignedShort19 = readUnsignedShort(i85);
                String[] strArr3 = new String[readUnsignedShort19];
                int i96 = i85 + 2;
                for (int i97 = 0; i97 < readUnsignedShort19; i97++) {
                    strArr3[i97] = readClass(i96, cArr);
                    i96 += 2;
                }
                strArr = strArr3;
                i2 = i96;
            }
            String[] strArr4 = strArr;
            MethodVisitor visitMethod = classVisitor.visitMethod(i95, readUTF86, str45, str44, strArr4);
            if (visitMethod != null) {
                if (visitMethod instanceof MethodWriter) {
                    MethodWriter methodWriter = (MethodWriter) visitMethod;
                    if (methodWriter.cw.cr == this && str44 == methodWriter.signature) {
                        if (strArr4 != null) {
                            if (strArr4.length == methodWriter.exceptionCount) {
                                int length = strArr4.length - 1;
                                while (length >= 0) {
                                    int i98 = i2 - 2;
                                    if (methodWriter.exceptions[length] == readUnsignedShort(i98)) {
                                        length--;
                                        i2 = i98;
                                    }
                                }
                                z = true;
                            }
                            z = false;
                        }
                        if (z) {
                            methodWriter.classReaderOffset = i80;
                            methodWriter.classReaderLength = i81 - i80;
                            i3 = i81;
                            i4 = i79;
                            str7 = str2;
                            str8 = str3;
                            str9 = str5;
                            i79 = i4 - 1;
                            str40 = str47;
                            i78 = i3;
                            str5 = str9;
                            str2 = str7;
                            str3 = str8;
                            str39 = str46;
                        }
                    }
                }
                if (i94 != 0) {
                    AnnotationVisitor visitAnnotationDefault = visitMethod.visitAnnotationDefault();
                    readAnnotationValue(i94, cArr, null, visitAnnotationDefault);
                    if (visitAnnotationDefault != null) {
                        visitAnnotationDefault.visitEnd();
                    }
                }
                int i99 = 1;
                while (i99 >= 0) {
                    int i100 = i99 == 0 ? i89 : i88;
                    if (i100 != 0) {
                        int i101 = i100 + 2;
                        for (int readUnsignedShort20 = readUnsignedShort(i100); readUnsignedShort20 > 0; readUnsignedShort20--) {
                            i101 = readAnnotationValues(i101 + 2, cArr, true, visitMethod.visitAnnotation(readUTF8(i101, cArr), i99 != 0));
                        }
                    }
                    i99--;
                }
                if (i86 != 0) {
                    methodVisitor = visitMethod;
                    readParameterAnnotations(i86, str45, cArr, true, visitMethod);
                } else {
                    methodVisitor = visitMethod;
                }
                if (i87 != 0) {
                    readParameterAnnotations(i87, str45, cArr, false, methodVisitor);
                }
                Attribute attribute13 = attribute12;
                while (attribute13 != null) {
                    Attribute attribute14 = attribute13.next;
                    attribute13.next = null;
                    methodVisitor.visitAttribute(attribute13);
                    attribute13 = attribute14;
                }
            } else {
                methodVisitor = visitMethod;
            }
            if (methodVisitor == null || i93 == 0) {
                i3 = i81;
                i4 = i79;
                str7 = str2;
                str8 = str3;
                str9 = str5;
            } else {
                int readUnsignedShort21 = readUnsignedShort(i93);
                int readUnsignedShort22 = readUnsignedShort(i93 + 2);
                int readInt3 = readInt(i93 + 4);
                int i102 = i93 + 8;
                int i103 = i102 + readInt3;
                methodVisitor.visitCode();
                Label[] labelArr3 = new Label[readInt3 + 2];
                readLabel(readInt3 + 1, labelArr3);
                int i104 = i102;
                while (i104 < i103) {
                    int i105 = i104 - i102;
                    switch (ClassWriter.TYPE[bArr[i104] & 255]) {
                        case 0:
                        case 4:
                            i104++;
                            break;
                        case 1:
                        case 3:
                        case 10:
                            i104 += 2;
                            break;
                        case 2:
                        case 5:
                        case 6:
                        case 11:
                        case 12:
                            i104 += 3;
                            break;
                        case 7:
                            i104 += 5;
                            break;
                        case 8:
                            readLabel(i105 + readShort(i104 + 1), labelArr3);
                            i104 += 3;
                            break;
                        case 9:
                            readLabel(i105 + readInt(i104 + 1), labelArr3);
                            i104 += 5;
                            break;
                        case 13:
                            int i106 = (i104 + 4) - (i105 & 3);
                            readLabel(i105 + readInt(i106), labelArr3);
                            i104 = i106 + 12;
                            for (int readInt4 = (readInt(i106 + 8) - readInt(i106 + 4)) + 1; readInt4 > 0; readInt4--) {
                                readLabel(i105 + readInt(i104), labelArr3);
                                i104 += 4;
                            }
                            break;
                        case 14:
                            int i107 = (i104 + 4) - (i105 & 3);
                            readLabel(i105 + readInt(i107), labelArr3);
                            i104 = i107 + 8;
                            for (int readInt5 = readInt(i107 + 4); readInt5 > 0; readInt5--) {
                                readLabel(i105 + readInt(i104 + 4), labelArr3);
                                i104 += 8;
                            }
                            break;
                        case 15:
                        default:
                            i104 += 4;
                            break;
                        case 16:
                            if ((255 & bArr[i104 + 1]) == 132) {
                                i104 += 6;
                                break;
                            } else {
                                i104 += 4;
                                break;
                            }
                    }
                }
                int readUnsignedShort23 = readUnsignedShort(i104);
                int i108 = i104 + 2;
                while (readUnsignedShort23 > 0) {
                    Label readLabel = readLabel(readUnsignedShort(i108), labelArr3);
                    Label readLabel2 = readLabel(readUnsignedShort(i108 + 2), labelArr3);
                    int i109 = i103;
                    Label readLabel3 = readLabel(readUnsignedShort(i108 + 4), labelArr3);
                    int i110 = readUnsignedShort22;
                    int readUnsignedShort24 = readUnsignedShort(i108 + 6);
                    if (readUnsignedShort24 == 0) {
                        i35 = i81;
                        methodVisitor.visitTryCatchBlock(readLabel, readLabel2, readLabel3, null);
                    } else {
                        i35 = i81;
                        methodVisitor.visitTryCatchBlock(readLabel, readLabel2, readLabel3, readUTF8(this.items[readUnsignedShort24], cArr));
                    }
                    i108 += 8;
                    readUnsignedShort23--;
                    i103 = i109;
                    readUnsignedShort22 = i110;
                    i81 = i35;
                }
                int i111 = i103;
                int i112 = readUnsignedShort22;
                i3 = i81;
                int i113 = i108 + 2;
                int readUnsignedShort25 = readUnsignedShort(i108);
                int i114 = 0;
                int i115 = 0;
                Attribute attribute15 = null;
                boolean z5 = true;
                int i116 = 0;
                int i117 = 0;
                while (readUnsignedShort25 > 0) {
                    String readUTF89 = readUTF8(i113, cArr);
                    if (!"LocalVariableTable".equals(readUTF89)) {
                        i19 = i114;
                        if ("LocalVariableTypeTable".equals(readUTF89)) {
                            i114 = i113 + 6;
                            labelArr = labelArr3;
                            i22 = i113;
                            str11 = str2;
                            str12 = str3;
                            str13 = str5;
                            i21 = i111;
                        } else if ("LineNumberTable".equals(readUTF89)) {
                            if (!z3) {
                                int readUnsignedShort26 = readUnsignedShort(i113 + 6);
                                int i118 = i113 + 8;
                                while (readUnsignedShort26 > 0) {
                                    int readUnsignedShort27 = readUnsignedShort(i118);
                                    if (labelArr3[readUnsignedShort27] == null) {
                                        i32 = i115;
                                        readLabel(readUnsignedShort27, labelArr3).status |= 1;
                                    } else {
                                        i32 = i115;
                                    }
                                    labelArr3[readUnsignedShort27].line = readUnsignedShort(i118 + 2);
                                    i118 += 4;
                                    readUnsignedShort26--;
                                    i115 = i32;
                                }
                            }
                            i20 = i115;
                            labelArr = labelArr3;
                            str11 = str2;
                            str12 = str3;
                            i21 = i111;
                            i114 = i19;
                            i115 = i20;
                            i22 = i113;
                            str13 = str5;
                        } else {
                            i20 = i115;
                            if ("StackMapTable".equals(readUTF89)) {
                                if ((i & 4) == 0) {
                                    i116 = i113 + 8;
                                    i117 = readUnsignedShort(i113 + 6);
                                }
                            } else if (!"StackMap".equals(readUTF89)) {
                                Attribute[] attributeArr2 = attributeArr;
                                str11 = str2;
                                Attribute attribute16 = attribute15;
                                int i119 = 0;
                                while (i119 < attributeArr2.length) {
                                    if (attributeArr2[i119].type.equals(readUTF89)) {
                                        str15 = str3;
                                        str14 = readUTF89;
                                        labelArr2 = labelArr3;
                                        i25 = i119;
                                        i26 = i111;
                                        i27 = i19;
                                        str16 = str5;
                                        i28 = i20;
                                        int i120 = i112;
                                        i30 = i79;
                                        i31 = i120;
                                        i29 = i113;
                                        Attribute read = attributeArr2[i119].read(this, i113 + 6, readInt(i113 + 2), cArr, i102 - 8, labelArr2);
                                        if (read != null) {
                                            read.next = attribute16;
                                            attribute16 = read;
                                        }
                                    } else {
                                        str14 = readUTF89;
                                        labelArr2 = labelArr3;
                                        i25 = i119;
                                        str15 = str3;
                                        i26 = i111;
                                        i27 = i19;
                                        str16 = str5;
                                        i28 = i20;
                                        i29 = i113;
                                        int i121 = i112;
                                        i30 = i79;
                                        i31 = i121;
                                    }
                                    i119 = i25 + 1;
                                    attributeArr2 = attributeArr;
                                    i111 = i26;
                                    readUTF89 = str14;
                                    labelArr3 = labelArr2;
                                    i113 = i29;
                                    str3 = str15;
                                    i20 = i28;
                                    str5 = str16;
                                    i19 = i27;
                                    int i122 = i30;
                                    i112 = i31;
                                    i79 = i122;
                                }
                                labelArr = labelArr3;
                                str12 = str3;
                                i21 = i111;
                                int i123 = i19;
                                str13 = str5;
                                int i124 = i20;
                                i22 = i113;
                                int i125 = i112;
                                i23 = i79;
                                i24 = i125;
                                attribute15 = attribute16;
                                i115 = i124;
                                i114 = i123;
                                i113 = i22 + readInt(i22 + 2) + 6;
                                readUnsignedShort25--;
                                i111 = i21;
                                labelArr3 = labelArr;
                                str5 = str13;
                                str2 = str11;
                                str3 = str12;
                                int i126 = i23;
                                i112 = i24;
                                i79 = i126;
                            } else if ((i & 4) == 0) {
                                i116 = i113 + 8;
                                i117 = readUnsignedShort(i113 + 6);
                                labelArr = labelArr3;
                                str11 = str2;
                                str12 = str3;
                                i21 = i111;
                                i114 = i19;
                                i115 = i20;
                                z5 = false;
                                i22 = i113;
                                str13 = str5;
                            }
                            labelArr = labelArr3;
                            str11 = str2;
                            str12 = str3;
                            i21 = i111;
                            i114 = i19;
                            i115 = i20;
                            i22 = i113;
                            str13 = str5;
                        }
                    } else if (z3) {
                        i19 = i114;
                        i20 = i115;
                        labelArr = labelArr3;
                        str11 = str2;
                        str12 = str3;
                        i21 = i111;
                        i114 = i19;
                        i115 = i20;
                        i22 = i113;
                        str13 = str5;
                    } else {
                        i115 = i113 + 6;
                        int readUnsignedShort28 = readUnsignedShort(i115);
                        int i127 = i113 + 8;
                        while (readUnsignedShort28 > 0) {
                            int readUnsignedShort29 = readUnsignedShort(i127);
                            if (labelArr3[readUnsignedShort29] == null) {
                                i33 = i114;
                                i34 = i115;
                                readLabel(readUnsignedShort29, labelArr3).status |= 1;
                            } else {
                                i33 = i114;
                                i34 = i115;
                            }
                            int readUnsignedShort30 = readUnsignedShort29 + readUnsignedShort(i127 + 2);
                            if (labelArr3[readUnsignedShort30] == null) {
                                readLabel(readUnsignedShort30, labelArr3).status |= 1;
                            }
                            i127 += 10;
                            readUnsignedShort28--;
                            i114 = i33;
                            i115 = i34;
                        }
                        labelArr = labelArr3;
                        str11 = str2;
                        str12 = str3;
                        i21 = i111;
                        i22 = i113;
                        str13 = str5;
                    }
                    int i128 = i112;
                    i23 = i79;
                    i24 = i128;
                    i113 = i22 + readInt(i22 + 2) + 6;
                    readUnsignedShort25--;
                    i111 = i21;
                    labelArr3 = labelArr;
                    str5 = str13;
                    str2 = str11;
                    str3 = str12;
                    int i1262 = i23;
                    i112 = i24;
                    i79 = i1262;
                }
                Label[] labelArr4 = labelArr3;
                int i129 = i114;
                str7 = str2;
                str8 = str3;
                str9 = str5;
                int i130 = i111;
                int i131 = i115;
                int i132 = i112;
                i4 = i79;
                if (i116 != 0) {
                    objArr = new Object[i132];
                    Object[] objArr4 = new Object[readUnsignedShort21];
                    if (z4) {
                        if ((i95 & 8) == 0) {
                            if (Constants.CONSTRUCTOR_NAME.equals(readUTF86)) {
                                objArr[0] = Opcodes.UNINITIALIZED_THIS;
                            } else {
                                objArr[0] = readClass(this.header + 2, cArr);
                            }
                            i17 = 1;
                        } else {
                            i17 = 0;
                        }
                        i6 = i17;
                        int i133 = 1;
                        while (true) {
                            int i134 = i133 + 1;
                            String str48 = str45;
                            char charAt = str48.charAt(i133);
                            if (charAt == 'F') {
                                i18 = i6 + 1;
                                objArr[i6] = Opcodes.FLOAT;
                            } else if (charAt != 'L') {
                                if (charAt != 'S' && charAt != 'I') {
                                    if (charAt == 'J') {
                                        i18 = i6 + 1;
                                        objArr[i6] = Opcodes.LONG;
                                    } else if (charAt != 'Z') {
                                        if (charAt != '[') {
                                            switch (charAt) {
                                                case 'D':
                                                    i18 = i6 + 1;
                                                    objArr[i6] = Opcodes.DOUBLE;
                                                    break;
                                            }
                                        } else {
                                            while (str48.charAt(i134) == '[') {
                                                i134++;
                                            }
                                            if (str48.charAt(i134) == 'L') {
                                                do {
                                                    i134++;
                                                } while (str48.charAt(i134) != ';');
                                                int i135 = i134 + 1;
                                                objArr[i6] = str48.substring(i133, i135);
                                                i133 = i135;
                                                str45 = str48;
                                                i6++;
                                            } else {
                                                int i1352 = i134 + 1;
                                                objArr[i6] = str48.substring(i133, i1352);
                                                i133 = i1352;
                                                str45 = str48;
                                                i6++;
                                            }
                                        }
                                    }
                                }
                                i18 = i6 + 1;
                                objArr[i6] = Opcodes.INTEGER;
                            } else {
                                int i136 = i134;
                                while (str48.charAt(i136) != ';') {
                                    i136++;
                                }
                                objArr[i6] = str48.substring(i134, i136);
                                str45 = str48;
                                i6++;
                                i133 = i136 + 1;
                            }
                            str45 = str48;
                            i6 = i18;
                            i133 = i134;
                        }
                    } else {
                        i6 = 0;
                    }
                    objArr2 = objArr4;
                    i5 = -1;
                } else {
                    i5 = 0;
                    objArr = null;
                    i6 = 0;
                    objArr2 = null;
                }
                int i137 = i102;
                int i138 = 0;
                int i139 = 0;
                int i140 = 0;
                while (i137 < i130) {
                    int i141 = i6;
                    int i142 = i137 - i102;
                    Label[] labelArr5 = labelArr4;
                    int i143 = i5;
                    Label label = labelArr5[i142];
                    if (label != null) {
                        methodVisitor.visitLabel(label);
                        if (!z3) {
                            objArr3 = objArr;
                            if (label.line > 0) {
                                methodVisitor.visitLineNumber(label.line, label);
                            }
                            int i144 = i143;
                            while (objArr3 != null && (i144 == i142 || i144 == -1)) {
                                if (z5 || z4) {
                                    methodVisitor.visitFrame(-1, i141, objArr3, i140, objArr2);
                                } else if (i144 != -1) {
                                    methodVisitor.visitFrame(i138, i139, objArr3, i140, objArr2);
                                }
                                if (i117 <= 0) {
                                    if (z5) {
                                        i14 = i144;
                                        i12 = i116 + 1;
                                        i13 = bArr[i116] & 255;
                                    } else {
                                        i12 = i116;
                                        i13 = 255;
                                        i14 = -1;
                                    }
                                    if (i13 < 64) {
                                        i15 = i142;
                                        i116 = i12;
                                        i16 = 1;
                                        i138 = 3;
                                        i139 = 0;
                                        i140 = 0;
                                    } else {
                                        if (i13 < 128) {
                                            readUnsignedShort = i13 - 64;
                                            i15 = i142;
                                            readFrameType = readFrameType(objArr2, 0, i12, cArr, labelArr5);
                                        } else {
                                            i15 = i142;
                                            readUnsignedShort = readUnsignedShort(i12);
                                            int i145 = i12 + 2;
                                            if (i13 == 247) {
                                                readFrameType = readFrameType(objArr2, 0, i145, cArr, labelArr5);
                                            } else if (i13 >= 248 && i13 < 251) {
                                                int i146 = 251 - i13;
                                                i141 -= i146;
                                                i139 = i146;
                                                i13 = readUnsignedShort;
                                                i16 = 1;
                                                i140 = 0;
                                                i116 = i145;
                                                i138 = 2;
                                            } else if (i13 == 251) {
                                                i13 = readUnsignedShort;
                                                i16 = 1;
                                                i139 = 0;
                                                i140 = 0;
                                                i116 = i145;
                                                i138 = 3;
                                            } else if (i13 < 255) {
                                                int i147 = i13 - 251;
                                                int i148 = z4 ? i141 : 0;
                                                int i149 = i147;
                                                while (i149 > 0) {
                                                    i145 = readFrameType(objArr3, i148, i145, cArr, labelArr5);
                                                    i149--;
                                                    i148++;
                                                    i147 = i147;
                                                }
                                                int i150 = i147;
                                                i141 += i150;
                                                i13 = readUnsignedShort;
                                                i139 = i150;
                                                i16 = 1;
                                                i140 = 0;
                                                i116 = i145;
                                                i138 = 1;
                                            } else {
                                                i141 = readUnsignedShort(i145);
                                                int i151 = i145 + 2;
                                                int i152 = i141;
                                                int i153 = 0;
                                                while (i152 > 0) {
                                                    i151 = readFrameType(objArr3, i153, i151, cArr, labelArr5);
                                                    i152--;
                                                    i153++;
                                                }
                                                int readUnsignedShort31 = readUnsignedShort(i151);
                                                int i154 = i151 + 2;
                                                int i155 = readUnsignedShort31;
                                                int i156 = 0;
                                                while (i155 > 0) {
                                                    i154 = readFrameType(objArr2, i156, i154, cArr, labelArr5);
                                                    i155--;
                                                    i156++;
                                                }
                                                i139 = i141;
                                                i13 = readUnsignedShort;
                                                i140 = readUnsignedShort31;
                                                i16 = 1;
                                                i116 = i154;
                                                i138 = 0;
                                            }
                                        }
                                        i13 = readUnsignedShort;
                                        i138 = 4;
                                        i139 = 0;
                                        i140 = 1;
                                        i116 = readFrameType;
                                        i16 = 1;
                                    }
                                    i144 = i14 + i13 + i16;
                                    readLabel(i144, labelArr5);
                                    i117--;
                                    i142 = i15;
                                } else {
                                    objArr3 = null;
                                }
                            }
                            int i157 = i142;
                            i7 = bArr[i137] & 255;
                            switch (ClassWriter.TYPE[i7]) {
                                case 0:
                                    i8 = i144;
                                    i9 = i138;
                                    i10 = i139;
                                    i11 = i140;
                                    methodVisitor.visitInsn(i7);
                                    i137++;
                                    break;
                                case 1:
                                    i8 = i144;
                                    i9 = i138;
                                    i10 = i139;
                                    i11 = i140;
                                    methodVisitor.visitIntInsn(i7, bArr[i137 + 1]);
                                    i137 += 2;
                                    break;
                                case 2:
                                    i8 = i144;
                                    i9 = i138;
                                    i10 = i139;
                                    i11 = i140;
                                    methodVisitor.visitIntInsn(i7, readShort(i137 + 1));
                                    i137 += 3;
                                    break;
                                case 3:
                                    i8 = i144;
                                    i9 = i138;
                                    i10 = i139;
                                    i11 = i140;
                                    methodVisitor.visitVarInsn(i7, bArr[i137 + 1] & 255);
                                    i137 += 2;
                                    break;
                                case 4:
                                    i8 = i144;
                                    i9 = i138;
                                    i10 = i139;
                                    i11 = i140;
                                    if (i7 > 54) {
                                        int i158 = i7 - 59;
                                        methodVisitor.visitVarInsn((i158 >> 2) + 54, i158 & 3);
                                    } else {
                                        int i159 = i7 - 26;
                                        methodVisitor.visitVarInsn((i159 >> 2) + 21, i159 & 3);
                                    }
                                    i137++;
                                    break;
                                case 5:
                                    i8 = i144;
                                    i9 = i138;
                                    i10 = i139;
                                    i11 = i140;
                                    methodVisitor.visitTypeInsn(i7, readClass(i137 + 1, cArr));
                                    i137 += 3;
                                    break;
                                case 6:
                                case 7:
                                    i8 = i144;
                                    i9 = i138;
                                    i10 = i139;
                                    i11 = i140;
                                    int i160 = this.items[readUnsignedShort(i137 + 1)];
                                    String readClass2 = readClass(i160, cArr);
                                    int i161 = this.items[readUnsignedShort(i160 + 2)];
                                    String readUTF810 = readUTF8(i161, cArr);
                                    String readUTF811 = readUTF8(i161 + 2, cArr);
                                    if (i7 < 182) {
                                        methodVisitor.visitFieldInsn(i7, readClass2, readUTF810, readUTF811);
                                    } else {
                                        methodVisitor.visitMethodInsn(i7, readClass2, readUTF810, readUTF811);
                                    }
                                    break;
                                case 8:
                                    i8 = i144;
                                    i9 = i138;
                                    i10 = i139;
                                    i11 = i140;
                                    methodVisitor.visitJumpInsn(i7, labelArr5[i157 + readShort(i137 + 1)]);
                                    i137 += 3;
                                    break;
                                case 9:
                                    i8 = i144;
                                    i9 = i138;
                                    i10 = i139;
                                    i11 = i140;
                                    methodVisitor.visitJumpInsn(i7 - 33, labelArr5[i157 + readInt(i137 + 1)]);
                                    i137 += 5;
                                    break;
                                case 10:
                                    i8 = i144;
                                    i9 = i138;
                                    i10 = i139;
                                    i11 = i140;
                                    methodVisitor.visitLdcInsn(readConst(bArr[i137 + 1] & 255, cArr));
                                    i137 += 2;
                                    break;
                                case 11:
                                    i8 = i144;
                                    i9 = i138;
                                    i10 = i139;
                                    i11 = i140;
                                    methodVisitor.visitLdcInsn(readConst(readUnsignedShort(i137 + 1), cArr));
                                    i137 += 3;
                                    break;
                                case 12:
                                    i8 = i144;
                                    i9 = i138;
                                    i10 = i139;
                                    i11 = i140;
                                    methodVisitor.visitIincInsn(bArr[i137 + 1] & 255, bArr[i137 + 2]);
                                    i137 += 3;
                                    break;
                                case 13:
                                    i8 = i144;
                                    i9 = i138;
                                    i10 = i139;
                                    int i162 = (i137 + 4) - (i157 & 3);
                                    int readInt6 = i157 + readInt(i162);
                                    int readInt7 = readInt(i162 + 4);
                                    int readInt8 = readInt(i162 + 8);
                                    i137 = i162 + 12;
                                    int i163 = (readInt8 - readInt7) + 1;
                                    Label[] labelArr6 = new Label[i163];
                                    i11 = i140;
                                    for (int i164 = 0; i164 < i163; i164++) {
                                        labelArr6[i164] = labelArr5[i157 + readInt(i137)];
                                        i137 += 4;
                                    }
                                    methodVisitor.visitTableSwitchInsn(readInt7, readInt8, labelArr5[readInt6], labelArr6);
                                    break;
                                case 14:
                                    int i165 = (i137 + 4) - (i157 & 3);
                                    int readInt9 = i157 + readInt(i165);
                                    int readInt10 = readInt(i165 + 4);
                                    i137 = i165 + 8;
                                    i8 = i144;
                                    int[] iArr2 = new int[readInt10];
                                    i9 = i138;
                                    Label[] labelArr7 = new Label[readInt10];
                                    i10 = i139;
                                    int i166 = 0;
                                    while (i166 < readInt10) {
                                        iArr2[i166] = readInt(i137);
                                        labelArr7[i166] = labelArr5[i157 + readInt(i137 + 4)];
                                        i137 += 8;
                                        i166++;
                                        readInt10 = readInt10;
                                    }
                                    methodVisitor.visitLookupSwitchInsn(labelArr5[readInt9], iArr2, labelArr7);
                                    i11 = i140;
                                    break;
                                case 15:
                                default:
                                    i8 = i144;
                                    i9 = i138;
                                    i10 = i139;
                                    i11 = i140;
                                    methodVisitor.visitMultiANewArrayInsn(readClass(i137 + 1, cArr), bArr[i137 + 3] & 255);
                                    i137 += 4;
                                    break;
                                case 16:
                                    int i167 = bArr[i137 + 1] & 255;
                                    if (i167 == 132) {
                                        methodVisitor.visitIincInsn(readUnsignedShort(i137 + 2), readShort(i137 + 4));
                                        i137 += 6;
                                    } else {
                                        methodVisitor.visitVarInsn(i167, readUnsignedShort(i137 + 2));
                                        i137 += 4;
                                    }
                                    i8 = i144;
                                    i9 = i138;
                                    i10 = i139;
                                    i11 = i140;
                                    break;
                            }
                            i6 = i141;
                            i5 = i8;
                            objArr = objArr3;
                            i138 = i9;
                            i139 = i10;
                            i140 = i11;
                            labelArr4 = labelArr5;
                        }
                    }
                    objArr3 = objArr;
                    int i1442 = i143;
                    while (objArr3 != null) {
                        if (z5) {
                        }
                        methodVisitor.visitFrame(-1, i141, objArr3, i140, objArr2);
                        if (i117 <= 0) {
                        }
                    }
                    int i1572 = i142;
                    i7 = bArr[i137] & 255;
                    switch (ClassWriter.TYPE[i7]) {
                    }
                    i6 = i141;
                    i5 = i8;
                    objArr = objArr3;
                    i138 = i9;
                    i139 = i10;
                    i140 = i11;
                    labelArr4 = labelArr5;
                }
                Label[] labelArr8 = labelArr4;
                Label label2 = labelArr8[i130 - i102];
                if (label2 != null) {
                    methodVisitor.visitLabel(label2);
                }
                if (!z3 && i131 != 0) {
                    if (i129 != 0) {
                        int readUnsignedShort32 = readUnsignedShort(i129) * 3;
                        int i168 = i129 + 2;
                        iArr = new int[readUnsignedShort32];
                        while (readUnsignedShort32 > 0) {
                            int i169 = readUnsignedShort32 - 1;
                            iArr[i169] = i168 + 6;
                            int i170 = i169 - 1;
                            iArr[i170] = readUnsignedShort(i168 + 8);
                            readUnsignedShort32 = i170 - 1;
                            iArr[readUnsignedShort32] = readUnsignedShort(i168);
                            i168 += 10;
                        }
                    } else {
                        iArr = null;
                    }
                    int i171 = i131 + 2;
                    for (int readUnsignedShort33 = readUnsignedShort(i131); readUnsignedShort33 > 0; readUnsignedShort33--) {
                        int readUnsignedShort34 = readUnsignedShort(i171);
                        int readUnsignedShort35 = readUnsignedShort(i171 + 2);
                        int readUnsignedShort36 = readUnsignedShort(i171 + 8);
                        if (iArr != null) {
                            for (int i172 = 0; i172 < iArr.length; i172 += 3) {
                                if (iArr[i172] == readUnsignedShort34 && iArr[i172 + 1] == readUnsignedShort36) {
                                    str10 = readUTF8(iArr[i172 + 2], cArr);
                                    methodVisitor.visitLocalVariable(readUTF8(i171 + 4, cArr), readUTF8(i171 + 6, cArr), str10, labelArr8[readUnsignedShort34], labelArr8[readUnsignedShort34 + readUnsignedShort35], readUnsignedShort36);
                                    i171 += 10;
                                }
                            }
                        }
                        str10 = null;
                        methodVisitor.visitLocalVariable(readUTF8(i171 + 4, cArr), readUTF8(i171 + 6, cArr), str10, labelArr8[readUnsignedShort34], labelArr8[readUnsignedShort34 + readUnsignedShort35], readUnsignedShort36);
                        i171 += 10;
                    }
                }
                Attribute attribute17 = attribute15;
                while (attribute17 != null) {
                    Attribute attribute18 = attribute17.next;
                    attribute17.next = null;
                    methodVisitor.visitAttribute(attribute17);
                    attribute17 = attribute18;
                }
                methodVisitor.visitMaxs(readUnsignedShort21, i132);
            }
            if (methodVisitor != null) {
                methodVisitor.visitEnd();
            }
            i79 = i4 - 1;
            str40 = str47;
            i78 = i3;
            str5 = str9;
            str2 = str7;
            str3 = str8;
            str39 = str46;
        }
        classVisitor.visitEnd();
    }

    private void readParameterAnnotations(int i, String str, char[] cArr, boolean z, MethodVisitor methodVisitor) {
        int i2 = i + 1;
        int i3 = this.b[i] & 255;
        int length = Type.getArgumentTypes(str).length - i3;
        int i4 = 0;
        while (i4 < length) {
            AnnotationVisitor visitParameterAnnotation = methodVisitor.visitParameterAnnotation(i4, "Ljava/lang/Synthetic;", false);
            if (visitParameterAnnotation != null) {
                visitParameterAnnotation.visitEnd();
            }
            i4++;
        }
        while (i4 < i3 + length) {
            i2 += 2;
            for (int readUnsignedShort = readUnsignedShort(i2); readUnsignedShort > 0; readUnsignedShort--) {
                i2 = readAnnotationValues(i2 + 2, cArr, true, methodVisitor.visitParameterAnnotation(i4, readUTF8(i2, cArr), z));
            }
            i4++;
        }
    }

    private int readAnnotationValues(int i, char[] cArr, boolean z, AnnotationVisitor annotationVisitor) {
        int readUnsignedShort = readUnsignedShort(i);
        int i2 = i + 2;
        if (z) {
            while (readUnsignedShort > 0) {
                i2 = readAnnotationValue(i2 + 2, cArr, readUTF8(i2, cArr), annotationVisitor);
                readUnsignedShort--;
            }
        } else {
            while (readUnsignedShort > 0) {
                i2 = readAnnotationValue(i2, cArr, null, annotationVisitor);
                readUnsignedShort--;
            }
        }
        if (annotationVisitor != null) {
            annotationVisitor.visitEnd();
        }
        return i2;
    }

    private int readAnnotationValue(int i, char[] cArr, String str, AnnotationVisitor annotationVisitor) {
        int i2 = 0;
        if (annotationVisitor == null) {
            int i3 = this.b[i] & 255;
            if (i3 != 64) {
                if (i3 != 91) {
                    return i3 != 101 ? i + 3 : i + 5;
                }
                return readAnnotationValues(i + 1, cArr, false, null);
            }
            return readAnnotationValues(i + 3, cArr, true, null);
        }
        int i4 = i + 1;
        int i5 = this.b[i] & 255;
        if (i5 != 64) {
            if (i5 != 70) {
                if (i5 == 83) {
                    annotationVisitor.visit(str, new Short((short) readInt(this.items[readUnsignedShort(i4)])));
                } else if (i5 == 99) {
                    annotationVisitor.visit(str, Type.getType(readUTF8(i4, cArr)));
                } else if (i5 == 101) {
                    annotationVisitor.visitEnum(str, readUTF8(i4, cArr), readUTF8(i4 + 2, cArr));
                    return i4 + 4;
                } else if (i5 == 115) {
                    annotationVisitor.visit(str, readUTF8(i4, cArr));
                } else if (i5 != 73 && i5 != 74) {
                    if (i5 == 90) {
                        annotationVisitor.visit(str, readInt(this.items[readUnsignedShort(i4)]) == 0 ? Boolean.FALSE : Boolean.TRUE);
                    } else if (i5 != 91) {
                        switch (i5) {
                            case 66:
                                annotationVisitor.visit(str, new Byte((byte) readInt(this.items[readUnsignedShort(i4)])));
                                break;
                            case 67:
                                annotationVisitor.visit(str, new Character((char) readInt(this.items[readUnsignedShort(i4)])));
                                break;
                            case 68:
                                break;
                            default:
                                return i4;
                        }
                    } else {
                        int readUnsignedShort = readUnsignedShort(i4);
                        int i6 = i4 + 2;
                        if (readUnsignedShort == 0) {
                            return readAnnotationValues(i6 - 2, cArr, false, annotationVisitor.visitArray(str));
                        }
                        int i7 = i6 + 1;
                        int i8 = this.b[i6] & 255;
                        if (i8 == 70) {
                            float[] fArr = new float[readUnsignedShort];
                            while (i2 < readUnsignedShort) {
                                fArr[i2] = Float.intBitsToFloat(readInt(this.items[readUnsignedShort(i7)]));
                                i7 += 3;
                                i2++;
                            }
                            annotationVisitor.visit(str, fArr);
                        } else if (i8 == 83) {
                            short[] sArr = new short[readUnsignedShort];
                            while (i2 < readUnsignedShort) {
                                sArr[i2] = (short) readInt(this.items[readUnsignedShort(i7)]);
                                i7 += 3;
                                i2++;
                            }
                            annotationVisitor.visit(str, sArr);
                        } else if (i8 == 90) {
                            boolean[] zArr = new boolean[readUnsignedShort];
                            for (int i9 = 0; i9 < readUnsignedShort; i9++) {
                                zArr[i9] = readInt(this.items[readUnsignedShort(i7)]) != 0;
                                i7 += 3;
                            }
                            annotationVisitor.visit(str, zArr);
                        } else if (i8 == 73) {
                            int[] iArr = new int[readUnsignedShort];
                            while (i2 < readUnsignedShort) {
                                iArr[i2] = readInt(this.items[readUnsignedShort(i7)]);
                                i7 += 3;
                                i2++;
                            }
                            annotationVisitor.visit(str, iArr);
                        } else if (i8 != 74) {
                            switch (i8) {
                                case 66:
                                    byte[] bArr = new byte[readUnsignedShort];
                                    while (i2 < readUnsignedShort) {
                                        bArr[i2] = (byte) readInt(this.items[readUnsignedShort(i7)]);
                                        i7 += 3;
                                        i2++;
                                    }
                                    annotationVisitor.visit(str, bArr);
                                    break;
                                case 67:
                                    char[] cArr2 = new char[readUnsignedShort];
                                    while (i2 < readUnsignedShort) {
                                        cArr2[i2] = (char) readInt(this.items[readUnsignedShort(i7)]);
                                        i7 += 3;
                                        i2++;
                                    }
                                    annotationVisitor.visit(str, cArr2);
                                    break;
                                case 68:
                                    double[] dArr = new double[readUnsignedShort];
                                    while (i2 < readUnsignedShort) {
                                        dArr[i2] = Double.longBitsToDouble(readLong(this.items[readUnsignedShort(i7)]));
                                        i7 += 3;
                                        i2++;
                                    }
                                    annotationVisitor.visit(str, dArr);
                                    break;
                                default:
                                    return readAnnotationValues(i7 - 3, cArr, false, annotationVisitor.visitArray(str));
                            }
                        } else {
                            long[] jArr = new long[readUnsignedShort];
                            while (i2 < readUnsignedShort) {
                                jArr[i2] = readLong(this.items[readUnsignedShort(i7)]);
                                i7 += 3;
                                i2++;
                            }
                            annotationVisitor.visit(str, jArr);
                        }
                        return i7 - 1;
                    }
                }
                return i4 + 2;
            }
            annotationVisitor.visit(str, readConst(readUnsignedShort(i4), cArr));
            return i4 + 2;
        }
        return readAnnotationValues(i4 + 2, cArr, true, annotationVisitor.visitAnnotation(str, readUTF8(i4, cArr)));
    }

    private int readFrameType(Object[] objArr, int i, int i2, char[] cArr, Label[] labelArr) {
        int i3 = i2 + 1;
        switch (this.b[i2] & 255) {
            case 0:
                objArr[i] = Opcodes.TOP;
                return i3;
            case 1:
                objArr[i] = Opcodes.INTEGER;
                return i3;
            case 2:
                objArr[i] = Opcodes.FLOAT;
                return i3;
            case 3:
                objArr[i] = Opcodes.DOUBLE;
                return i3;
            case 4:
                objArr[i] = Opcodes.LONG;
                return i3;
            case 5:
                objArr[i] = Opcodes.NULL;
                return i3;
            case 6:
                objArr[i] = Opcodes.UNINITIALIZED_THIS;
                return i3;
            case 7:
                objArr[i] = readClass(i3, cArr);
                break;
            default:
                objArr[i] = readLabel(readUnsignedShort(i3), labelArr);
                break;
        }
        return i3 + 2;
    }

    protected Label readLabel(int i, Label[] labelArr) {
        if (labelArr[i] == null) {
            labelArr[i] = new Label();
        }
        return labelArr[i];
    }

    private Attribute readAttribute(Attribute[] attributeArr, String str, int i, int i2, char[] cArr, int i3, Label[] labelArr) {
        for (int i4 = 0; i4 < attributeArr.length; i4++) {
            if (attributeArr[i4].type.equals(str)) {
                return attributeArr[i4].read(this, i, i2, cArr, i3, labelArr);
            }
        }
        return new Attribute(str).read(this, i, i2, null, -1, null);
    }

    public int getItem(int i) {
        return this.items[i];
    }

    public int readByte(int i) {
        return this.b[i] & 255;
    }

    public int readUnsignedShort(int i) {
        byte[] bArr = this.b;
        return (bArr[i + 1] & 255) | ((bArr[i] & 255) << 8);
    }

    public short readShort(int i) {
        byte[] bArr = this.b;
        return (short) ((bArr[i + 1] & 255) | ((bArr[i] & 255) << 8));
    }

    public int readInt(int i) {
        byte[] bArr = this.b;
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public long readLong(int i) {
        return (readInt(i) << 32) | (readInt(i + 4) & 4294967295L);
    }

    public String readUTF8(int i, char[] cArr) {
        int readUnsignedShort = readUnsignedShort(i);
        String[] strArr = this.strings;
        String str = strArr[readUnsignedShort];
        if (str != null) {
            return str;
        }
        int i2 = this.items[readUnsignedShort];
        String readUTF = readUTF(i2 + 2, readUnsignedShort(i2), cArr);
        strArr[readUnsignedShort] = readUTF;
        return readUTF;
    }

    private String readUTF(int i, int i2, char[] cArr) {
        int i3;
        int i4 = i2 + i;
        byte[] bArr = this.b;
        int i5 = 0;
        while (i < i4) {
            int i6 = i + 1;
            int i7 = bArr[i] & 255;
            int i8 = i7 >> 4;
            if (i8 != 12 && i8 != 13) {
                switch (i8) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        i3 = i5 + 1;
                        cArr[i5] = (char) i7;
                        i = i6;
                        continue;
                    default:
                        int i9 = i6 + 1;
                        i3 = i5 + 1;
                        cArr[i5] = (char) (((i7 & 15) << 12) | ((bArr[i6] & 63) << 6) | (bArr[i9] & 63));
                        i = i9 + 1;
                        continue;
                }
            } else {
                i3 = i5 + 1;
                cArr[i5] = (char) (((i7 & 31) << 6) | (bArr[i6] & 63));
                i = i6 + 1;
            }
            i5 = i3;
        }
        return new String(cArr, 0, i5);
    }

    public String readClass(int i, char[] cArr) {
        return readUTF8(this.items[readUnsignedShort(i)], cArr);
    }

    public Object readConst(int i, char[] cArr) {
        int i2 = this.items[i];
        byte b = this.b[i2 - 1];
        if (b != 3) {
            if (b != 4) {
                if (b != 5) {
                    if (b != 6) {
                        if (b == 7) {
                            return Type.getObjectType(readUTF8(i2, cArr));
                        }
                        return readUTF8(i2, cArr);
                    }
                    return new Double(Double.longBitsToDouble(readLong(i2)));
                }
                return new Long(readLong(i2));
            }
            return new Float(Float.intBitsToFloat(readInt(i2)));
        }
        return new Integer(readInt(i2));
    }
}