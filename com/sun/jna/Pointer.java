package com.sun.jna;

import com.sun.jna.Structure;
import java.lang.reflect.Array;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;

public class Pointer {
    public static final Pointer NULL;
    public static final int SIZE;
    protected long peer;

    static {
        int i = Native.POINTER_SIZE;
        SIZE = i;
        if (i == 0) {
            throw new Error("Native library not initialized");
        }
        NULL = null;
    }

    public static final Pointer createConstant(long j) {
        return new Opaque(j, null);
    }

    public static final Pointer createConstant(int i) {
        return new Opaque(i & (-1), null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Pointer() {
    }

    public Pointer(long j) {
        this.peer = j;
    }

    public Pointer share(long j) {
        return share(j, 0L);
    }

    public Pointer share(long j, long j2) {
        return j == 0 ? this : new Pointer(this.peer + j);
    }

    public void clear(long j) {
        setMemory(0L, j, (byte) 0);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj != null && (obj instanceof Pointer) && ((Pointer) obj).peer == this.peer;
    }

    public int hashCode() {
        long j = this.peer;
        return (int) ((j >>> 32) + (j & (-1)));
    }

    public long indexOf(long j, byte b) {
        return Native.indexOf(this.peer + j, b);
    }

    public void read(long j, byte[] bArr, int i, int i2) {
        Native.read(this.peer + j, bArr, i, i2);
    }

    public void read(long j, short[] sArr, int i, int i2) {
        Native.read(this.peer + j, sArr, i, i2);
    }

    public void read(long j, char[] cArr, int i, int i2) {
        Native.read(this.peer + j, cArr, i, i2);
    }

    public void read(long j, int[] iArr, int i, int i2) {
        Native.read(this.peer + j, iArr, i, i2);
    }

    public void read(long j, long[] jArr, int i, int i2) {
        Native.read(this.peer + j, jArr, i, i2);
    }

    public void read(long j, float[] fArr, int i, int i2) {
        Native.read(this.peer + j, fArr, i, i2);
    }

    public void read(long j, double[] dArr, int i, int i2) {
        Native.read(this.peer + j, dArr, i, i2);
    }

    public void read(long j, Pointer[] pointerArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            Pointer pointer = getPointer((SIZE * i3) + j);
            int i4 = i3 + i;
            Pointer pointer2 = pointerArr[i4];
            if (pointer2 == null || pointer == null || pointer.peer != pointer2.peer) {
                pointerArr[i4] = pointer;
            }
        }
    }

    public void write(long j, byte[] bArr, int i, int i2) {
        Native.write(this.peer + j, bArr, i, i2);
    }

    public void write(long j, short[] sArr, int i, int i2) {
        Native.write(this.peer + j, sArr, i, i2);
    }

    public void write(long j, char[] cArr, int i, int i2) {
        Native.write(this.peer + j, cArr, i, i2);
    }

    public void write(long j, int[] iArr, int i, int i2) {
        Native.write(this.peer + j, iArr, i, i2);
    }

    public void write(long j, long[] jArr, int i, int i2) {
        Native.write(this.peer + j, jArr, i, i2);
    }

    public void write(long j, float[] fArr, int i, int i2) {
        Native.write(this.peer + j, fArr, i, i2);
    }

    public void write(long j, double[] dArr, int i, int i2) {
        Native.write(this.peer + j, dArr, i, i2);
    }

    public void write(long j, Pointer[] pointerArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            setPointer((SIZE * i3) + j, pointerArr[i + i3]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v18, types: [com.sun.jna.Callback] */
    /* JADX WARN: Type inference failed for: r6v22, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v23, types: [com.sun.jna.Pointer] */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v26, types: [com.sun.jna.Structure] */
    /* JADX WARN: Type inference failed for: r9v10, types: [com.sun.jna.NativeMapped, java.lang.Object] */
    public Object getValue(long j, Class<?> cls, Object obj) {
        ?? fromNative;
        if (Structure.class.isAssignableFrom(cls)) {
            Structure structure = (Structure) obj;
            if (Structure.ByReference.class.isAssignableFrom(cls)) {
                fromNative = Structure.updateStructureByReference(cls, structure, getPointer(j));
            } else {
                structure.useMemory(this, (int) j, true);
                structure.read();
                return structure;
            }
        } else if (cls == Boolean.TYPE || cls == Boolean.class) {
            return Function.valueOf(getInt(j) != 0);
        } else if (cls == Byte.TYPE || cls == Byte.class) {
            return Byte.valueOf(getByte(j));
        } else {
            if (cls == Short.TYPE || cls == Short.class) {
                return Short.valueOf(getShort(j));
            }
            if (cls == Character.TYPE || cls == Character.class) {
                return Character.valueOf(getChar(j));
            }
            if (cls == Integer.TYPE || cls == Integer.class) {
                return Integer.valueOf(getInt(j));
            }
            if (cls == Long.TYPE || cls == Long.class) {
                return Long.valueOf(getLong(j));
            }
            if (cls == Float.TYPE || cls == Float.class) {
                return Float.valueOf(getFloat(j));
            }
            if (cls == Double.TYPE || cls == Double.class) {
                return Double.valueOf(getDouble(j));
            }
            if (Pointer.class.isAssignableFrom(cls)) {
                fromNative = getPointer(j);
                if (fromNative != 0) {
                    Pointer pointer = obj instanceof Pointer ? (Pointer) obj : null;
                    if (pointer != null && fromNative.peer == pointer.peer) {
                        return pointer;
                    }
                }
                return null;
            } else if (cls == String.class) {
                Pointer pointer2 = getPointer(j);
                if (pointer2 != null) {
                    fromNative = pointer2.getString(0L);
                }
                return null;
            } else {
                if (cls == WString.class) {
                    Pointer pointer3 = getPointer(j);
                    if (pointer3 != null) {
                        return new WString(pointer3.getWideString(0L));
                    }
                } else if (Callback.class.isAssignableFrom(cls)) {
                    Pointer pointer4 = getPointer(j);
                    if (pointer4 != null) {
                        Callback callback = (Callback) obj;
                        if (pointer4.equals(CallbackReference.getFunctionPointer(callback))) {
                            return callback;
                        }
                        fromNative = CallbackReference.getCallback(cls, pointer4);
                    }
                } else if (Platform.HAS_BUFFERS && Buffer.class.isAssignableFrom(cls)) {
                    Pointer pointer5 = getPointer(j);
                    if (pointer5 != null) {
                        Pointer directBufferPointer = obj != null ? Native.getDirectBufferPointer((Buffer) obj) : null;
                        if (directBufferPointer == null || !directBufferPointer.equals(pointer5)) {
                            throw new IllegalStateException("Can't autogenerate a direct buffer on memory read");
                        }
                        return obj;
                    }
                } else if (NativeMapped.class.isAssignableFrom(cls)) {
                    ?? r9 = (NativeMapped) obj;
                    if (r9 != 0) {
                        fromNative = r9.fromNative(getValue(j, r9.nativeType(), null), new FromNativeContext(cls));
                        if (r9.equals(fromNative)) {
                            return r9;
                        }
                    } else {
                        NativeMappedConverter nativeMappedConverter = NativeMappedConverter.getInstance(cls);
                        return nativeMappedConverter.fromNative(getValue(j, nativeMappedConverter.nativeType(), null), new FromNativeContext(cls));
                    }
                } else if (cls.isArray()) {
                    if (obj == null) {
                        throw new IllegalStateException("Need an initialized array");
                    }
                    readArray(j, obj, cls.getComponentType());
                    return obj;
                } else {
                    throw new IllegalArgumentException("Reading \"" + cls + "\" from memory is not supported");
                }
                return null;
            }
        }
        return fromNative;
    }

    private void readArray(long j, Object obj, Class<?> cls) {
        int length = Array.getLength(obj);
        if (cls == Byte.TYPE) {
            read(j, (byte[]) obj, 0, length);
        } else if (cls == Short.TYPE) {
            read(j, (short[]) obj, 0, length);
        } else if (cls == Character.TYPE) {
            read(j, (char[]) obj, 0, length);
        } else if (cls == Integer.TYPE) {
            read(j, (int[]) obj, 0, length);
        } else if (cls == Long.TYPE) {
            read(j, (long[]) obj, 0, length);
        } else if (cls == Float.TYPE) {
            read(j, (float[]) obj, 0, length);
        } else if (cls == Double.TYPE) {
            read(j, (double[]) obj, 0, length);
        } else if (Pointer.class.isAssignableFrom(cls)) {
            read(j, (Pointer[]) obj, 0, length);
        } else {
            int i = 0;
            if (Structure.class.isAssignableFrom(cls)) {
                Structure[] structureArr = (Structure[]) obj;
                if (Structure.ByReference.class.isAssignableFrom(cls)) {
                    Pointer[] pointerArray = getPointerArray(j, structureArr.length);
                    while (i < structureArr.length) {
                        structureArr[i] = Structure.updateStructureByReference(cls, structureArr[i], pointerArray[i]);
                        i++;
                    }
                    return;
                }
                Structure structure = structureArr[0];
                if (structure == null) {
                    structure = Structure.newInstance(cls, share(j));
                    structure.conditionalAutoRead();
                    structureArr[0] = structure;
                } else {
                    structure.useMemory(this, (int) j, true);
                    structure.read();
                }
                Structure[] array = structure.toArray(structureArr.length);
                for (int i2 = 1; i2 < structureArr.length; i2++) {
                    if (structureArr[i2] == null) {
                        structureArr[i2] = array[i2];
                    } else {
                        structureArr[i2].useMemory(this, (int) ((structureArr[i2].size() * i2) + j), true);
                        structureArr[i2].read();
                    }
                }
            } else if (NativeMapped.class.isAssignableFrom(cls)) {
                NativeMapped[] nativeMappedArr = (NativeMapped[]) obj;
                NativeMappedConverter nativeMappedConverter = NativeMappedConverter.getInstance(cls);
                int nativeSize = Native.getNativeSize(obj.getClass(), obj) / nativeMappedArr.length;
                while (i < nativeMappedArr.length) {
                    nativeMappedArr[i] = (NativeMapped) nativeMappedConverter.fromNative(getValue((nativeSize * i) + j, nativeMappedConverter.nativeType(), nativeMappedArr[i]), new FromNativeContext(cls));
                    i++;
                }
            } else {
                throw new IllegalArgumentException("Reading array of " + cls + " from memory not supported");
            }
        }
    }

    public byte getByte(long j) {
        return Native.getByte(this.peer + j);
    }

    public char getChar(long j) {
        return Native.getChar(this.peer + j);
    }

    public short getShort(long j) {
        return Native.getShort(this.peer + j);
    }

    public int getInt(long j) {
        return Native.getInt(this.peer + j);
    }

    public long getLong(long j) {
        return Native.getLong(this.peer + j);
    }

    public NativeLong getNativeLong(long j) {
        return new NativeLong(NativeLong.SIZE == 8 ? getLong(j) : getInt(j));
    }

    public float getFloat(long j) {
        return Native.getFloat(this.peer + j);
    }

    public double getDouble(long j) {
        return Native.getDouble(this.peer + j);
    }

    public Pointer getPointer(long j) {
        return Native.getPointer(this.peer + j);
    }

    public ByteBuffer getByteBuffer(long j, long j2) {
        return Native.getDirectByteBuffer(this.peer + j, j2).order(ByteOrder.nativeOrder());
    }

    @Deprecated
    public String getString(long j, boolean z) {
        return z ? getWideString(j) : getString(j);
    }

    public String getWideString(long j) {
        return Native.getWideString(this.peer + j);
    }

    public String getString(long j) {
        return getString(j, Native.getDefaultStringEncoding());
    }

    public String getString(long j, String str) {
        return Native.getString(this.peer + j, str);
    }

    public byte[] getByteArray(long j, int i) {
        byte[] bArr = new byte[i];
        read(j, bArr, 0, i);
        return bArr;
    }

    public char[] getCharArray(long j, int i) {
        char[] cArr = new char[i];
        read(j, cArr, 0, i);
        return cArr;
    }

    public short[] getShortArray(long j, int i) {
        short[] sArr = new short[i];
        read(j, sArr, 0, i);
        return sArr;
    }

    public int[] getIntArray(long j, int i) {
        int[] iArr = new int[i];
        read(j, iArr, 0, i);
        return iArr;
    }

    public long[] getLongArray(long j, int i) {
        long[] jArr = new long[i];
        read(j, jArr, 0, i);
        return jArr;
    }

    public float[] getFloatArray(long j, int i) {
        float[] fArr = new float[i];
        read(j, fArr, 0, i);
        return fArr;
    }

    public double[] getDoubleArray(long j, int i) {
        double[] dArr = new double[i];
        read(j, dArr, 0, i);
        return dArr;
    }

    public Pointer[] getPointerArray(long j) {
        ArrayList arrayList = new ArrayList();
        Pointer pointer = getPointer(j);
        int i = 0;
        while (pointer != null) {
            arrayList.add(pointer);
            i += SIZE;
            pointer = getPointer(i + j);
        }
        return (Pointer[]) arrayList.toArray(new Pointer[arrayList.size()]);
    }

    public Pointer[] getPointerArray(long j, int i) {
        Pointer[] pointerArr = new Pointer[i];
        read(j, pointerArr, 0, i);
        return pointerArr;
    }

    public String[] getStringArray(long j) {
        return getStringArray(j, -1, Native.getDefaultStringEncoding());
    }

    public String[] getStringArray(long j, String str) {
        return getStringArray(j, -1, str);
    }

    public String[] getStringArray(long j, int i) {
        return getStringArray(j, i, Native.getDefaultStringEncoding());
    }

    @Deprecated
    public String[] getStringArray(long j, boolean z) {
        return getStringArray(j, -1, z);
    }

    public String[] getWideStringArray(long j) {
        return getWideStringArray(j, -1);
    }

    public String[] getWideStringArray(long j, int i) {
        return getStringArray(j, i, "--WIDE-STRING--");
    }

    @Deprecated
    public String[] getStringArray(long j, int i, boolean z) {
        return getStringArray(j, i, z ? "--WIDE-STRING--" : Native.getDefaultStringEncoding());
    }

    public String[] getStringArray(long j, int i, String str) {
        String wideString;
        String wideString2;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        if (i != -1) {
            Pointer pointer = getPointer(0 + j);
            int i3 = 0;
            while (true) {
                int i4 = i2 + 1;
                if (i2 >= i) {
                    break;
                }
                if (pointer == null) {
                    wideString2 = null;
                } else {
                    wideString2 = "--WIDE-STRING--".equals(str) ? pointer.getWideString(0L) : pointer.getString(0L, str);
                }
                arrayList.add(wideString2);
                if (i4 < i) {
                    i3 += SIZE;
                    pointer = getPointer(i3 + j);
                }
                i2 = i4;
            }
        } else {
            while (true) {
                Pointer pointer2 = getPointer(i2 + j);
                if (pointer2 == null) {
                    break;
                }
                if (pointer2 == null) {
                    wideString = null;
                } else {
                    wideString = "--WIDE-STRING--".equals(str) ? pointer2.getWideString(0L) : pointer2.getString(0L, str);
                }
                arrayList.add(wideString);
                i2 += SIZE;
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setValue(long j, Object obj, Class<?> cls) {
        if (cls == Boolean.TYPE || cls == Boolean.class) {
            setInt(j, Boolean.TRUE.equals(obj) ? -1 : 0);
        } else if (cls == Byte.TYPE || cls == Byte.class) {
            setByte(j, obj != null ? ((Byte) obj).byteValue() : (byte) 0);
        } else if (cls == Short.TYPE || cls == Short.class) {
            setShort(j, obj != null ? ((Short) obj).shortValue() : (short) 0);
        } else if (cls == Character.TYPE || cls == Character.class) {
            setChar(j, obj != null ? ((Character) obj).charValue() : (char) 0);
        } else if (cls == Integer.TYPE || cls == Integer.class) {
            setInt(j, obj != null ? ((Integer) obj).intValue() : 0);
        } else if (cls == Long.TYPE || cls == Long.class) {
            setLong(j, obj == null ? 0L : ((Long) obj).longValue());
        } else if (cls == Float.TYPE || cls == Float.class) {
            setFloat(j, obj == null ? 0.0f : ((Float) obj).floatValue());
        } else if (cls == Double.TYPE || cls == Double.class) {
            setDouble(j, obj == null ? 0.0d : ((Double) obj).doubleValue());
        } else if (cls == Pointer.class) {
            setPointer(j, (Pointer) obj);
        } else if (cls == String.class) {
            setPointer(j, (Pointer) obj);
        } else if (cls == WString.class) {
            setPointer(j, (Pointer) obj);
        } else {
            if (Structure.class.isAssignableFrom(cls)) {
                Structure structure = (Structure) obj;
                if (Structure.ByReference.class.isAssignableFrom(cls)) {
                    setPointer(j, structure != null ? structure.getPointer() : null);
                    if (structure != null) {
                        structure.autoWrite();
                        return;
                    }
                    return;
                }
                structure.useMemory(this, (int) j, true);
                structure.write();
            } else if (Callback.class.isAssignableFrom(cls)) {
                setPointer(j, CallbackReference.getFunctionPointer((Callback) obj));
            } else if (Platform.HAS_BUFFERS && Buffer.class.isAssignableFrom(cls)) {
                setPointer(j, obj != null ? Native.getDirectBufferPointer((Buffer) obj) : null);
            } else if (NativeMapped.class.isAssignableFrom(cls)) {
                NativeMappedConverter nativeMappedConverter = NativeMappedConverter.getInstance(cls);
                setValue(j, nativeMappedConverter.toNative(obj, new ToNativeContext()), nativeMappedConverter.nativeType());
            } else if (cls.isArray()) {
                writeArray(j, obj, cls.getComponentType());
            } else {
                throw new IllegalArgumentException("Writing " + cls + " to memory is not supported");
            }
        }
    }

    private void writeArray(long j, Object obj, Class<?> cls) {
        if (cls == Byte.TYPE) {
            byte[] bArr = (byte[]) obj;
            write(j, bArr, 0, bArr.length);
        } else if (cls == Short.TYPE) {
            short[] sArr = (short[]) obj;
            write(j, sArr, 0, sArr.length);
        } else if (cls == Character.TYPE) {
            char[] cArr = (char[]) obj;
            write(j, cArr, 0, cArr.length);
        } else if (cls == Integer.TYPE) {
            int[] iArr = (int[]) obj;
            write(j, iArr, 0, iArr.length);
        } else if (cls == Long.TYPE) {
            long[] jArr = (long[]) obj;
            write(j, jArr, 0, jArr.length);
        } else if (cls == Float.TYPE) {
            float[] fArr = (float[]) obj;
            write(j, fArr, 0, fArr.length);
        } else if (cls == Double.TYPE) {
            double[] dArr = (double[]) obj;
            write(j, dArr, 0, dArr.length);
        } else if (Pointer.class.isAssignableFrom(cls)) {
            Pointer[] pointerArr = (Pointer[]) obj;
            write(j, pointerArr, 0, pointerArr.length);
        } else {
            int i = 0;
            if (Structure.class.isAssignableFrom(cls)) {
                Structure[] structureArr = (Structure[]) obj;
                if (Structure.ByReference.class.isAssignableFrom(cls)) {
                    int length = structureArr.length;
                    Pointer[] pointerArr2 = new Pointer[length];
                    while (i < structureArr.length) {
                        if (structureArr[i] == null) {
                            pointerArr2[i] = null;
                        } else {
                            pointerArr2[i] = structureArr[i].getPointer();
                            structureArr[i].write();
                        }
                        i++;
                    }
                    write(j, pointerArr2, 0, length);
                    return;
                }
                Structure structure = structureArr[0];
                if (structure == null) {
                    structure = Structure.newInstance(cls, share(j));
                    structureArr[0] = structure;
                } else {
                    structure.useMemory(this, (int) j, true);
                }
                structure.write();
                Structure[] array = structure.toArray(structureArr.length);
                for (int i2 = 1; i2 < structureArr.length; i2++) {
                    if (structureArr[i2] == null) {
                        structureArr[i2] = array[i2];
                    } else {
                        structureArr[i2].useMemory(this, (int) ((structureArr[i2].size() * i2) + j), true);
                    }
                    structureArr[i2].write();
                }
            } else if (NativeMapped.class.isAssignableFrom(cls)) {
                NativeMapped[] nativeMappedArr = (NativeMapped[]) obj;
                NativeMappedConverter nativeMappedConverter = NativeMappedConverter.getInstance(cls);
                Class<?> nativeType = nativeMappedConverter.nativeType();
                int nativeSize = Native.getNativeSize(obj.getClass(), obj) / nativeMappedArr.length;
                while (i < nativeMappedArr.length) {
                    setValue((i * nativeSize) + j, nativeMappedConverter.toNative(nativeMappedArr[i], new ToNativeContext()), nativeType);
                    i++;
                }
            } else {
                throw new IllegalArgumentException("Writing array of " + cls + " to memory not supported");
            }
        }
    }

    public void setMemory(long j, long j2, byte b) {
        Native.setMemory(this.peer + j, j2, b);
    }

    public void setByte(long j, byte b) {
        Native.setByte(this.peer + j, b);
    }

    public void setShort(long j, short s) {
        Native.setShort(this.peer + j, s);
    }

    public void setChar(long j, char c) {
        Native.setChar(this.peer + j, c);
    }

    public void setInt(long j, int i) {
        Native.setInt(this.peer + j, i);
    }

    public void setLong(long j, long j2) {
        Native.setLong(this.peer + j, j2);
    }

    public void setNativeLong(long j, NativeLong nativeLong) {
        if (NativeLong.SIZE == 8) {
            setLong(j, nativeLong.longValue());
        } else {
            setInt(j, nativeLong.intValue());
        }
    }

    public void setFloat(long j, float f) {
        Native.setFloat(this.peer + j, f);
    }

    public void setDouble(long j, double d) {
        Native.setDouble(this.peer + j, d);
    }

    public void setPointer(long j, Pointer pointer) {
        Native.setPointer(this.peer + j, pointer != null ? pointer.peer : 0L);
    }

    @Deprecated
    public void setString(long j, String str, boolean z) {
        if (z) {
            setWideString(j, str);
        } else {
            setString(j, str);
        }
    }

    public void setWideString(long j, String str) {
        Native.setWideString(this.peer + j, str);
    }

    public void setString(long j, WString wString) {
        setWideString(j, wString == null ? null : wString.toString());
    }

    public void setString(long j, String str) {
        setString(j, str, Native.getDefaultStringEncoding());
    }

    public void setString(long j, String str, String str2) {
        byte[] bytes = Native.getBytes(str, str2);
        write(j, bytes, 0, bytes.length);
        setByte(j + bytes.length, (byte) 0);
    }

    public String dump(long j, int i) {
        String property = System.getProperty("line.separator");
        String str = "memory dump" + property;
        byte[] byteArray = getByteArray(j, i);
        for (int i2 = 0; i2 < byteArray.length; i2++) {
            int i3 = i2 % 4;
            if (i3 == 0) {
                str = String.valueOf(str) + "[";
            }
            if (byteArray[i2] >= 0 && byteArray[i2] < 16) {
                str = String.valueOf(str) + "0";
            }
            str = String.valueOf(str) + Integer.toHexString(byteArray[i2] & 255);
            if (i3 == 3 && i2 < byteArray.length - 1) {
                str = String.valueOf(str) + "]" + property;
            }
        }
        if (str.endsWith("]" + property)) {
            return str;
        }
        return String.valueOf(str) + "]" + property;
    }

    public String toString() {
        return "native@0x" + Long.toHexString(this.peer);
    }

    public static long nativeValue(Pointer pointer) {
        if (pointer == null) {
            return 0L;
        }
        return pointer.peer;
    }

    public static void nativeValue(Pointer pointer, long j) {
        pointer.peer = j;
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    private static class Opaque extends Pointer {
        private final String MSG;

        private Opaque(long j) {
            super(j);
            this.MSG = "This pointer is opaque: " + this;
        }

        /* synthetic */ Opaque(long j, Opaque opaque) {
            this(j);
        }

        @Override // com.sun.jna.Pointer
        public Pointer share(long j, long j2) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public void clear(long j) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public long indexOf(long j, byte b) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public void read(long j, byte[] bArr, int i, int i2) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public void read(long j, char[] cArr, int i, int i2) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public void read(long j, short[] sArr, int i, int i2) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public void read(long j, int[] iArr, int i, int i2) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public void read(long j, long[] jArr, int i, int i2) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public void read(long j, float[] fArr, int i, int i2) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public void read(long j, double[] dArr, int i, int i2) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public void read(long j, Pointer[] pointerArr, int i, int i2) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public void write(long j, byte[] bArr, int i, int i2) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public void write(long j, char[] cArr, int i, int i2) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public void write(long j, short[] sArr, int i, int i2) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public void write(long j, int[] iArr, int i, int i2) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public void write(long j, long[] jArr, int i, int i2) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public void write(long j, float[] fArr, int i, int i2) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public void write(long j, double[] dArr, int i, int i2) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public void write(long j, Pointer[] pointerArr, int i, int i2) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public ByteBuffer getByteBuffer(long j, long j2) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public byte getByte(long j) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public char getChar(long j) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public short getShort(long j) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public int getInt(long j) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public long getLong(long j) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public float getFloat(long j) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public double getDouble(long j) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public Pointer getPointer(long j) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public String getString(long j, String str) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public String getWideString(long j) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public void setByte(long j, byte b) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public void setChar(long j, char c) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public void setShort(long j, short s) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public void setInt(long j, int i) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public void setLong(long j, long j2) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public void setFloat(long j, float f) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public void setDouble(long j, double d) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public void setPointer(long j, Pointer pointer) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public void setString(long j, String str, String str2) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public void setWideString(long j, String str) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public void setMemory(long j, long j2, byte b) {
            throw new UnsupportedOperationException(this.MSG);
        }

        @Override // com.sun.jna.Pointer
        public String toString() {
            return "const@0x" + Long.toHexString(this.peer);
        }
    }
}