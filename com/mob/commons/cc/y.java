package com.mob.commons.cc;

import com.mob.commons.cc.aa;
import com.mob.commons.cc.x;
import com.mob.commons.cc.z;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class y {
    public int a;
    public String b;
    public int c;
    public String d;
    public String e;
    public String f;
    public int g;
    public String h;
    public int i;
    public int j;
    public int k;
    public String l;
    public Object[] m;
    public String n;
    public String[] o;
    public String p;
    public Object q;
    public int r;
    public int s;

    public y(int i) {
        this.a = i;
    }

    public y() {
    }

    public void a(x.a aVar) throws Throwable {
        int i = 0;
        switch (this.a) {
            case 1:
                this.h = (String) aVar.b();
                aVar.a();
                return;
            case 2:
                this.q = aVar.b();
                return;
            case 3:
                this.h = (String) aVar.b();
                return;
            case 4:
                this.k = ((Integer) aVar.b()).intValue();
                return;
            case 5:
                this.k = ((Integer) aVar.b()).intValue();
                return;
            case 6:
                this.s = ((Integer) aVar.b()).intValue();
                return;
            case 7:
                this.r = ((Integer) aVar.b()).intValue();
                return;
            case 8:
            case 15:
            case 23:
            case 25:
            case 28:
            case 30:
            case 33:
            case 34:
            default:
                return;
            case 9:
                this.h = (String) aVar.b();
                return;
            case 10:
                this.d = (String) aVar.b();
                this.e = (String) aVar.b();
                return;
            case 11:
                this.l = (String) aVar.b();
                return;
            case 12:
                this.p = (String) aVar.b();
                this.i = ((Integer) aVar.b()).intValue();
                return;
            case 13:
                this.n = (String) aVar.b();
                this.l = (String) aVar.b();
                return;
            case 14:
                this.n = (String) aVar.b();
                this.p = (String) aVar.b();
                this.i = ((Integer) aVar.b()).intValue();
                return;
            case 16:
                this.i = ((Integer) aVar.b()).intValue();
                return;
            case 17:
                this.n = (String) aVar.b();
                return;
            case 18:
                this.n = (String) aVar.b();
                this.i = ((Integer) aVar.b()).intValue();
                return;
            case 19:
                this.h = (String) aVar.b();
                return;
            case 20:
                this.f = (String) aVar.b();
                return;
            case 21:
                this.f = (String) aVar.b();
                int intValue = ((Integer) aVar.b()).intValue();
                this.g = intValue;
                this.g = intValue + aVar.c();
                return;
            case 22:
                this.f = (String) aVar.b();
                int intValue2 = ((Integer) aVar.b()).intValue();
                this.g = intValue2;
                this.g = intValue2 + aVar.c();
                return;
            case 24:
                this.l = (String) aVar.b();
                return;
            case 26:
                this.n = (String) aVar.b();
                this.l = (String) aVar.b();
                return;
            case 27:
                this.n = (String) aVar.b();
                return;
            case 29:
                this.h = (String) aVar.b();
                this.i = ((Integer) aVar.b()).intValue();
                int intValue3 = ((Integer) aVar.b()).intValue();
                this.j = intValue3;
                this.j = intValue3 + aVar.c();
                return;
            case 31:
                this.h = (String) aVar.b();
                this.i = ((Integer) aVar.b()).intValue();
                return;
            case 32:
                this.i = ((Integer) aVar.b()).intValue();
                return;
            case 35:
                this.d = (String) aVar.b();
                this.e = (String) aVar.b();
                return;
            case 36:
                int intValue4 = ((Integer) aVar.b()).intValue();
                this.o = new String[intValue4];
                while (i < intValue4) {
                    this.o[i] = (String) aVar.b();
                    aVar.a();
                    i++;
                }
                return;
            case 37:
                int intValue5 = ((Integer) aVar.b()).intValue();
                this.m = new Object[intValue5];
                while (i < intValue5) {
                    this.m[i] = aVar.b();
                    i++;
                }
                return;
            case 38:
                int intValue6 = ((Integer) aVar.b()).intValue();
                this.o = new String[intValue6];
                while (i < intValue6) {
                    this.o[i] = (String) aVar.b();
                    i++;
                }
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:419:0x0a6b  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0a84  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0a97 A[LOOP:13: B:427:0x0a94->B:429:0x0a97, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:432:0x0aa4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(a aVar) throws Throwable {
        Object bigInteger;
        Object valueOf;
        InputStream byteArrayInputStream;
        boolean z;
        OutputStream outputStream;
        int read;
        int length;
        int intValue;
        Object substring;
        int i;
        Object zVar;
        int i2 = 0;
        int i3 = 0;
        try {
            switch (this.a) {
                case 1:
                    aVar.b(this.h, aVar.a());
                    return;
                case 2:
                    aVar.a(this.q);
                    return;
                case 3:
                    aVar.a(aVar.b(this.h));
                    return;
                case 4:
                    Object a2 = aVar.a();
                    Object a3 = aVar.a();
                    switch (this.k) {
                        case 12:
                            if (a2 == null) {
                                if (a3 == null) {
                                    aVar.a((Object) true);
                                    return;
                                } else {
                                    aVar.a((Object) false);
                                    return;
                                }
                            } else if ((a2 instanceof Number) && (a3 instanceof Number)) {
                                aVar.a(Boolean.valueOf(((Number) a2).doubleValue() == ((Number) a3).doubleValue()));
                                return;
                            } else {
                                aVar.a(Boolean.valueOf(a2.equals(a3)));
                                return;
                            }
                        case 13:
                            if (a2 == null) {
                                if (a3 == null) {
                                    aVar.a((Object) false);
                                    return;
                                } else {
                                    aVar.a((Object) true);
                                    return;
                                }
                            } else if ((a2 instanceof Number) && (a3 instanceof Number)) {
                                aVar.a(Boolean.valueOf(((Number) a2).doubleValue() != ((Number) a3).doubleValue()));
                                return;
                            } else {
                                aVar.a(Boolean.valueOf(!a2.equals(a3)));
                                return;
                            }
                        case 14:
                            if ((a2 instanceof Number) && (a3 instanceof Number)) {
                                aVar.a(Boolean.valueOf(((Number) a2).doubleValue() < ((Number) a3).doubleValue()));
                                return;
                            } else {
                                aVar.a(Boolean.valueOf(((Comparable) a2).compareTo(a3) < 0));
                                return;
                            }
                        case 15:
                            if ((a2 instanceof Number) && (a3 instanceof Number)) {
                                aVar.a(Boolean.valueOf(((Number) a2).doubleValue() > ((Number) a3).doubleValue()));
                                return;
                            } else {
                                aVar.a(Boolean.valueOf(((Comparable) a2).compareTo(a3) > 0));
                                return;
                            }
                        case 16:
                            if ((a2 instanceof Number) && (a3 instanceof Number)) {
                                aVar.a(Boolean.valueOf(((Number) a2).doubleValue() <= ((Number) a3).doubleValue()));
                                return;
                            } else {
                                aVar.a(Boolean.valueOf(((Comparable) a2).compareTo(a3) <= 0));
                                return;
                            }
                        case 17:
                            if ((a2 instanceof Number) && (a3 instanceof Number)) {
                                aVar.a(Boolean.valueOf(((Number) a2).doubleValue() >= ((Number) a3).doubleValue()));
                                return;
                            } else {
                                aVar.a(Boolean.valueOf(((Comparable) a2).compareTo(a3) >= 0));
                                return;
                            }
                        case 18:
                            if (String.class.equals(a3)) {
                                aVar.a(a2 == null ? null : String.valueOf(a2));
                                return;
                            } else if (Number.class.equals(a3)) {
                                String valueOf2 = String.valueOf(a2);
                                if (valueOf2.contains(".")) {
                                    try {
                                        try {
                                            valueOf = Float.valueOf(Float.parseFloat(valueOf2));
                                        } catch (Throwable unused) {
                                            valueOf = Double.valueOf(Double.parseDouble(valueOf2));
                                        }
                                    } catch (Throwable unused2) {
                                        bigInteger = new BigDecimal(valueOf2);
                                        valueOf = bigInteger;
                                        aVar.a(valueOf);
                                        return;
                                    }
                                    aVar.a(valueOf);
                                    return;
                                }
                                try {
                                    try {
                                        valueOf = Integer.valueOf(Integer.parseInt(valueOf2));
                                    } catch (Throwable unused3) {
                                        bigInteger = new BigInteger(valueOf2);
                                        valueOf = bigInteger;
                                        aVar.a(valueOf);
                                        return;
                                    }
                                } catch (Throwable unused4) {
                                    valueOf = Long.valueOf(Long.parseLong(valueOf2));
                                }
                                aVar.a(valueOf);
                                return;
                            } else if (Double.class.equals(a3) || Double.TYPE.equals(a3)) {
                                aVar.a(Double.valueOf(String.valueOf(a2)));
                                return;
                            } else if (Float.class.equals(a3) || Float.TYPE.equals(a3)) {
                                aVar.a(Float.valueOf(Double.valueOf(String.valueOf(a2)).floatValue()));
                                return;
                            } else if (Integer.class.equals(a3) || Integer.TYPE.equals(a3)) {
                                aVar.a(Integer.valueOf(Double.valueOf(String.valueOf(a2)).intValue()));
                                return;
                            } else if (Long.class.equals(a3) || Long.TYPE.equals(a3)) {
                                aVar.a(Long.valueOf(Double.valueOf(String.valueOf(a2)).longValue()));
                                return;
                            } else if (Short.class.equals(a3) || Short.TYPE.equals(a3)) {
                                aVar.a(Short.valueOf(Double.valueOf(String.valueOf(a2)).shortValue()));
                                return;
                            } else if (Character.class.equals(a3) || Character.TYPE.equals(a3)) {
                                if (a2 instanceof Integer) {
                                    aVar.a(Character.valueOf((char) ((Integer) a2).intValue()));
                                    return;
                                } else if (a2 instanceof Long) {
                                    aVar.a(Character.valueOf((char) ((Long) a2).longValue()));
                                    return;
                                } else if (a2 instanceof Short) {
                                    aVar.a(Character.valueOf((char) ((Short) a2).shortValue()));
                                    return;
                                } else if (a2 instanceof Byte) {
                                    aVar.a(Character.valueOf((char) ((Byte) a2).byteValue()));
                                    return;
                                } else if (a2 instanceof Double) {
                                    aVar.a(Character.valueOf((char) ((Double) a2).doubleValue()));
                                    return;
                                } else if (a2 instanceof Float) {
                                    aVar.a(Character.valueOf((char) ((Float) a2).floatValue()));
                                    return;
                                } else {
                                    throw new RuntimeException("Bad operator at line: " + this.b + "(" + this.c + ")");
                                }
                            } else if (Byte.class.equals(a3) || Byte.TYPE.equals(a3)) {
                                aVar.a(Byte.valueOf(Double.valueOf(String.valueOf(a2)).byteValue()));
                                return;
                            } else if (!Boolean.class.equals(a3)) {
                                if (BigInteger.class.equals(a3)) {
                                    aVar.a(new BigInteger(String.valueOf(a2)));
                                    return;
                                } else if (BigDecimal.class.equals(a3)) {
                                    aVar.a(new BigDecimal(String.valueOf(a2)));
                                    return;
                                } else {
                                    aVar.a(((Class) a3).cast(a2));
                                    return;
                                }
                            } else if (a2 == null) {
                                aVar.a((Object) false);
                                return;
                            } else if (a2 instanceof Number) {
                                aVar.a(Boolean.valueOf(Double.valueOf(a2.toString()).doubleValue() == 0.0d));
                                return;
                            } else if (a2 instanceof String) {
                                aVar.a(Boolean.valueOf(((String) a2).trim().toLowerCase().equals(com.mob.commons.s.a("004iDdjdg,f"))));
                                return;
                            } else if (a2 instanceof Boolean) {
                                aVar.a(a2);
                                return;
                            } else {
                                aVar.a((Object) true);
                                return;
                            }
                        case 19:
                            aVar.a(Boolean.valueOf(((Class) a3).isInstance(a2)));
                            return;
                        case 20:
                            if (a2 instanceof Collection) {
                                if (a3 instanceof Collection) {
                                    ((Collection) a2).addAll((Collection) a3);
                                    return;
                                } else {
                                    ((Collection) a2).add(a3);
                                    return;
                                }
                            } else if ((a2 instanceof Map) && (a3 instanceof Map)) {
                                ((Map) a2).putAll((Map) a3);
                                return;
                            } else {
                                if (a3 instanceof String) {
                                    byteArrayInputStream = new ByteArrayInputStream(((String) a3).getBytes("utf-8"));
                                } else if (a3 instanceof byte[]) {
                                    byteArrayInputStream = new ByteArrayInputStream((byte[]) a3);
                                } else if (a3 instanceof File) {
                                    byteArrayInputStream = new FileInputStream((File) a3);
                                } else if (a3 instanceof InputStream) {
                                    byteArrayInputStream = (InputStream) a3;
                                    z = false;
                                    if (!(a2 instanceof File)) {
                                        File file = (File) a2;
                                        if (!file.getParentFile().exists()) {
                                            file.getParentFile().mkdirs();
                                        }
                                        outputStream = new FileOutputStream(file, true);
                                    } else if (a2 instanceof OutputStream) {
                                        outputStream = (OutputStream) a2;
                                        z = false;
                                    } else {
                                        throw new RuntimeException("Bad operator at line: " + this.b + "(" + this.c + ")");
                                    }
                                    byte[] bArr = new byte[1024];
                                    for (read = byteArrayInputStream.read(bArr); read != -1; read = byteArrayInputStream.read(bArr)) {
                                        outputStream.write(bArr, 0, read);
                                    }
                                    outputStream.flush();
                                    if (z) {
                                        byteArrayInputStream.close();
                                    }
                                    outputStream.close();
                                    return;
                                } else if (a3 instanceof Serializable) {
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                                    objectOutputStream.writeObject(a3);
                                    objectOutputStream.flush();
                                    objectOutputStream.close();
                                    byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                                } else {
                                    throw new RuntimeException("Bad operator at line: " + this.b + "(" + this.c + ")");
                                }
                                z = true;
                                if (!(a2 instanceof File)) {
                                }
                                byte[] bArr2 = new byte[1024];
                                while (read != -1) {
                                }
                                outputStream.flush();
                                if (z) {
                                }
                                outputStream.close();
                                return;
                            }
                        case 21:
                            if (a2 == null) {
                                a2 = "null";
                            }
                            if (a3 == null) {
                                a3 = "null";
                            }
                            if ((a2 instanceof Number) && (a3 instanceof Number)) {
                                if ((a2 instanceof Double) || (a3 instanceof Double)) {
                                    aVar.a(Double.valueOf(((Number) a2).doubleValue() + ((Number) a3).doubleValue()));
                                    return;
                                } else if ((a2 instanceof Float) || (a3 instanceof Float)) {
                                    aVar.a(Float.valueOf(((Number) a2).floatValue() + ((Number) a3).floatValue()));
                                    return;
                                } else if ((a2 instanceof Long) || (a3 instanceof Long)) {
                                    aVar.a(Long.valueOf(((Number) a2).longValue() + ((Number) a3).longValue()));
                                    return;
                                } else if ((a2 instanceof Integer) || (a3 instanceof Integer)) {
                                    aVar.a(Integer.valueOf(((Number) a2).intValue() + ((Number) a3).intValue()));
                                    return;
                                } else if ((a2 instanceof Short) || (a3 instanceof Short)) {
                                    aVar.a(Integer.valueOf(((Number) a2).shortValue() + ((Number) a3).shortValue()));
                                    return;
                                } else {
                                    aVar.a(Integer.valueOf(((Number) a2).byteValue() + ((Number) a3).byteValue()));
                                    return;
                                }
                            }
                            aVar.a(String.valueOf(a2) + String.valueOf(a3));
                            return;
                        case 22:
                            if ((a2 instanceof Number) && (a3 instanceof Number)) {
                                if ((a2 instanceof Double) || (a3 instanceof Double)) {
                                    aVar.a(Double.valueOf(((Number) a2).doubleValue() - ((Number) a3).doubleValue()));
                                    return;
                                } else if ((a2 instanceof Float) || (a3 instanceof Float)) {
                                    aVar.a(Float.valueOf(((Number) a2).floatValue() - ((Number) a3).floatValue()));
                                    return;
                                } else if ((a2 instanceof Long) || (a3 instanceof Long)) {
                                    aVar.a(Long.valueOf(((Number) a2).longValue() - ((Number) a3).longValue()));
                                    return;
                                } else if ((a2 instanceof Integer) || (a3 instanceof Integer)) {
                                    aVar.a(Integer.valueOf(((Number) a2).intValue() - ((Number) a3).intValue()));
                                    return;
                                } else if ((a2 instanceof Short) || (a3 instanceof Short)) {
                                    aVar.a(Integer.valueOf(((Number) a2).shortValue() - ((Number) a3).shortValue()));
                                    return;
                                } else {
                                    aVar.a(Integer.valueOf(((Number) a2).byteValue() - ((Number) a3).byteValue()));
                                    return;
                                }
                            }
                            throw new RuntimeException("Bad operator at line: " + this.b + "(" + this.c + ")");
                        case 23:
                            if ((a2 instanceof Number) && (a3 instanceof Number)) {
                                if ((a2 instanceof Double) || (a3 instanceof Double)) {
                                    aVar.a(Double.valueOf(((Number) a2).doubleValue() * ((Number) a3).doubleValue()));
                                    return;
                                } else if ((a2 instanceof Float) || (a3 instanceof Float)) {
                                    aVar.a(Float.valueOf(((Number) a2).floatValue() * ((Number) a3).floatValue()));
                                    return;
                                } else if ((a2 instanceof Long) || (a3 instanceof Long)) {
                                    aVar.a(Long.valueOf(((Number) a2).longValue() * ((Number) a3).longValue()));
                                    return;
                                } else if ((a2 instanceof Integer) || (a3 instanceof Integer)) {
                                    aVar.a(Integer.valueOf(((Number) a2).intValue() * ((Number) a3).intValue()));
                                    return;
                                } else if ((a2 instanceof Short) || (a3 instanceof Short)) {
                                    aVar.a(Integer.valueOf(((Number) a2).shortValue() * ((Number) a3).shortValue()));
                                    return;
                                } else {
                                    aVar.a(Integer.valueOf(((Number) a2).byteValue() * ((Number) a3).byteValue()));
                                    return;
                                }
                            }
                            throw new RuntimeException("Bad operator at line: " + this.b + "(" + this.c + ")");
                        case 24:
                            if ((a2 instanceof Number) && (a3 instanceof Number)) {
                                if ((a2 instanceof Double) || (a3 instanceof Double)) {
                                    aVar.a(Double.valueOf(((Number) a2).doubleValue() / ((Number) a3).doubleValue()));
                                    return;
                                } else if ((a2 instanceof Float) || (a3 instanceof Float)) {
                                    aVar.a(Float.valueOf(((Number) a2).floatValue() / ((Number) a3).floatValue()));
                                    return;
                                } else if ((a2 instanceof Long) || (a3 instanceof Long)) {
                                    aVar.a(Long.valueOf(((Number) a2).longValue() / ((Number) a3).longValue()));
                                    return;
                                } else if ((a2 instanceof Integer) || (a3 instanceof Integer)) {
                                    aVar.a(Integer.valueOf(((Number) a2).intValue() / ((Number) a3).intValue()));
                                    return;
                                } else if ((a2 instanceof Short) || (a3 instanceof Short)) {
                                    aVar.a(Integer.valueOf(((Number) a2).shortValue() / ((Number) a3).shortValue()));
                                    return;
                                } else {
                                    aVar.a(Integer.valueOf(((Number) a2).byteValue() / ((Number) a3).byteValue()));
                                    return;
                                }
                            }
                            throw new RuntimeException("Bad operator at line: " + this.b + "(" + this.c + ")");
                        case 25:
                            if ((a2 instanceof Number) && (a3 instanceof Number)) {
                                if ((a2 instanceof Double) || (a3 instanceof Double)) {
                                    aVar.a(Double.valueOf(((Number) a2).doubleValue() % ((Number) a3).doubleValue()));
                                    return;
                                } else if ((a2 instanceof Float) || (a3 instanceof Float)) {
                                    aVar.a(Float.valueOf(((Number) a2).floatValue() % ((Number) a3).floatValue()));
                                    return;
                                } else if ((a2 instanceof Long) || (a3 instanceof Long)) {
                                    aVar.a(Long.valueOf(((Number) a2).longValue() % ((Number) a3).longValue()));
                                    return;
                                } else if ((a2 instanceof Integer) || (a3 instanceof Integer)) {
                                    aVar.a(Integer.valueOf(((Number) a2).intValue() % ((Number) a3).intValue()));
                                    return;
                                } else if ((a2 instanceof Short) || (a3 instanceof Short)) {
                                    aVar.a(Integer.valueOf(((Number) a2).shortValue() % ((Number) a3).shortValue()));
                                    return;
                                } else {
                                    aVar.a(Integer.valueOf(((Number) a2).byteValue() % ((Number) a3).byteValue()));
                                    return;
                                }
                            }
                            throw new RuntimeException("Bad operator at line: " + this.b + "(" + this.c + ")");
                        default:
                            throw new RuntimeException("Bad operator at line: " + this.b + "(" + this.c + ")");
                    }
                case 5:
                    Object a4 = aVar.a();
                    if (this.k == 26) {
                        aVar.a(Boolean.valueOf(!((Boolean) a4).booleanValue()));
                        return;
                    }
                    throw new RuntimeException("Bad operator at line: " + this.b + "(" + this.c + ")");
                case 6:
                    ArrayList arrayList = new ArrayList();
                    if (this.s == 1) {
                        Object a5 = aVar.a();
                        if (a5 != null && a5.getClass().isArray()) {
                            int length2 = Array.getLength(a5);
                            for (int i4 = 0; i4 < length2; i4++) {
                                arrayList.add(Array.get(a5, i4));
                            }
                        } else {
                            arrayList.add(a5);
                        }
                    } else {
                        for (int i5 = 0; i5 < this.s; i5++) {
                            arrayList.add(aVar.a());
                        }
                    }
                    aVar.a(arrayList);
                    return;
                case 7:
                    HashMap hashMap = new HashMap();
                    for (int i6 = 0; i6 < this.r; i6++) {
                        hashMap.put(aVar.a(), aVar.a());
                    }
                    aVar.a(hashMap);
                    return;
                case 8:
                    Object a6 = aVar.a();
                    Object a7 = aVar.a();
                    if (a6 instanceof List) {
                        List list = (List) a6;
                        if (a7 instanceof aa) {
                            Number[] b = ((aa) a7).b();
                            int intValue2 = b[0].intValue();
                            if (intValue2 < 0) {
                                intValue2 += list.size();
                            }
                            int intValue3 = b[1].intValue();
                            if (intValue3 < 0) {
                                intValue3 += list.size();
                            }
                            substring = list.subList(intValue2, intValue3);
                        } else {
                            int intValue4 = ((Integer) a7).intValue();
                            if (intValue4 < 0) {
                                intValue4 += list.size();
                            }
                            substring = list.get(intValue4);
                        }
                    } else if (a6 instanceof Map) {
                        substring = ((Map) a6).get(a7);
                    } else if (a6.getClass().isArray()) {
                        if (a7 instanceof aa) {
                            int length3 = Array.getLength(a6);
                            Number[] b2 = ((aa) a7).b();
                            int intValue5 = b2[0].intValue();
                            if (intValue5 < 0) {
                                intValue5 += length3;
                            }
                            int intValue6 = b2[1].intValue();
                            if (intValue6 < 0) {
                                intValue6 += length3;
                            }
                            int i7 = intValue6 - intValue5;
                            Object newInstance = Array.newInstance(a6.getClass().getComponentType(), i7);
                            System.arraycopy(a6, intValue5, newInstance, 0, i7);
                            substring = newInstance;
                        } else {
                            int intValue7 = ((Integer) a7).intValue();
                            if (intValue7 < 0) {
                                intValue7 += Array.getLength(a6);
                            }
                            substring = Array.get(a6, intValue7);
                        }
                    } else if (a6 instanceof String) {
                        String str = (String) a6;
                        if (a7 instanceof aa) {
                            Number[] b3 = ((aa) a7).b();
                            intValue = b3[0].intValue();
                            length = b3[1].intValue();
                        } else {
                            length = str.length();
                            intValue = ((Integer) a7).intValue();
                        }
                        if (intValue < 0) {
                            intValue += str.length();
                        }
                        if (length < 0) {
                            length += str.length();
                        }
                        substring = str.substring(intValue, length);
                    } else {
                        throw new IllegalArgumentException(a6.getClass().getName() + " is not entry");
                    }
                    aVar.a(substring);
                    return;
                case 9:
                    aVar.a(aVar.a(this.h));
                    return;
                case 10:
                    aVar.a(this.e, Class.forName(this.d));
                    return;
                case 11:
                    a(aVar.a(), aVar.b);
                    return;
                case 12:
                    Object a8 = aVar.a();
                    Object[] objArr = new Object[this.i];
                    for (int i8 = 0; i8 < this.i; i8++) {
                        objArr[i8] = aVar.a();
                    }
                    a(a8, objArr, aVar.b);
                    return;
                case 13:
                    a(aVar.a(this.n), aVar.b);
                    return;
                case 14:
                    Class<?> a9 = aVar.a(this.n);
                    Object[] objArr2 = new Object[this.i];
                    for (int i9 = 0; i9 < this.i; i9++) {
                        objArr2[i9] = aVar.a();
                    }
                    a(a9, objArr2, aVar.b);
                    return;
                case 15:
                    Object a10 = aVar.a();
                    y yVar = new y(11);
                    yVar.b = this.b;
                    yVar.c = this.c;
                    yVar.l = (String) aVar.a();
                    yVar.a(a10, aVar.b);
                    return;
                case 16:
                    Object a11 = aVar.a();
                    y yVar2 = new y(12);
                    yVar2.b = this.b;
                    yVar2.c = this.c;
                    yVar2.p = (String) aVar.a();
                    yVar2.i = this.i;
                    Object[] objArr3 = new Object[this.i];
                    for (int i10 = 0; i10 < this.i; i10++) {
                        objArr3[i10] = aVar.a();
                    }
                    yVar2.a(a11, objArr3, aVar.b);
                    return;
                case 17:
                    Class<?> a12 = aVar.a(this.n);
                    y yVar3 = new y(13);
                    yVar3.b = this.b;
                    yVar3.c = this.c;
                    yVar3.l = (String) aVar.a();
                    yVar3.a(a12, aVar.b);
                    return;
                case 18:
                    Class<?> a13 = aVar.a(this.n);
                    y yVar4 = new y(14);
                    yVar4.b = this.b;
                    yVar4.c = this.c;
                    yVar4.n = this.n;
                    yVar4.p = (String) aVar.a();
                    yVar4.i = this.i;
                    Object[] objArr4 = new Object[this.i];
                    for (int i11 = 0; i11 < this.i; i11++) {
                        objArr4[i11] = aVar.a();
                    }
                    yVar4.a(a13, objArr4, aVar.b);
                    return;
                case 19:
                    aVar.a(this.h, aVar.a());
                    return;
                case 20:
                default:
                    return;
                case 21:
                    if (((Boolean) aVar.a()).booleanValue()) {
                        return;
                    }
                    aVar.a = this.g;
                    return;
                case 22:
                    aVar.a = this.g;
                    return;
                case 23:
                    Object a14 = aVar.a();
                    Object a15 = aVar.a();
                    Object a16 = aVar.a();
                    if (a14 instanceof List) {
                        List list2 = (List) a14;
                        int intValue8 = ((Integer) a15).intValue();
                        if (intValue8 < 0) {
                            intValue8 += list2.size();
                        }
                        list2.set(intValue8, a16);
                        return;
                    } else if (a14 instanceof Map) {
                        ((Map) a14).put(a15, a16);
                        return;
                    } else if (a14.getClass().isArray()) {
                        int intValue9 = ((Integer) a15).intValue();
                        if (intValue9 < 0) {
                            intValue9 += Array.getLength(a14);
                        }
                        Array.set(a14, intValue9, a16);
                        return;
                    } else {
                        throw new IllegalArgumentException(a14.getClass().getName() + " is not entry");
                    }
                case 24:
                    b(aVar.a(), aVar.b);
                    return;
                case 25:
                    Object a17 = aVar.a();
                    y yVar5 = new y(24);
                    yVar5.b = this.b;
                    yVar5.c = this.c;
                    yVar5.l = (String) aVar.a();
                    yVar5.b(a17, aVar.b);
                    return;
                case 26:
                    b(aVar.a(this.n), aVar.b);
                    return;
                case 27:
                    Class<?> a18 = aVar.a(this.n);
                    y yVar6 = new y(26);
                    yVar6.b = this.b;
                    yVar6.c = this.c;
                    yVar6.l = (String) aVar.a();
                    yVar6.b(a18, aVar.b);
                    return;
                case 28:
                    if (aVar.c != null) {
                        aVar.c.add(aVar.a());
                    }
                    aVar.d = true;
                    aVar.e = true;
                    return;
                case 29:
                    int i12 = aVar.a;
                    int i13 = this.j;
                    if (i13 > 0) {
                        aVar.a = i13;
                        i = this.j;
                    } else {
                        i = aVar.a;
                        int i14 = aVar.a + 1;
                        int i15 = 1;
                        while (i15 > 0) {
                            int i16 = aVar.f.get(i14).a;
                            if (i16 == 29) {
                                i15++;
                            } else if (i16 == 30) {
                                i15--;
                            }
                            if (i15 == 0) {
                                aVar.a = i14;
                                i = i14;
                            }
                            i14++;
                        }
                    }
                    int i17 = i12 + 1;
                    if (i17 == i) {
                        zVar = z.a(this.h, this.i, aVar.f, aVar.g, i17, i, aVar.b);
                    } else {
                        zVar = new z(this.h, this.i, aVar.f, aVar.g, i17, i, aVar.b);
                    }
                    String str2 = this.h;
                    if (str2 != null) {
                        aVar.b(str2, zVar);
                        return;
                    } else {
                        aVar.a(zVar);
                        return;
                    }
                case 30:
                    aVar.e = true;
                    return;
                case 31:
                    Object b4 = aVar.b(this.h);
                    if (b4 instanceof z) {
                        z zVar2 = (z) b4;
                        Object[] objArr5 = new Object[this.i];
                        for (int i18 = 0; i18 < this.i; i18++) {
                            objArr5[i18] = aVar.a();
                        }
                        LinkedList<Object> b5 = zVar2.b(objArr5);
                        if (b5.size() > 0) {
                            aVar.a(b5.get(0));
                            return;
                        }
                        return;
                    } else if (b4 instanceof Method) {
                        aVar.b.a((Method) b4, this.i);
                        return;
                    } else {
                        throw new NoSuchMethodException(this.h + " at line: " + this.b + "(" + this.c + ")");
                    }
                case 32:
                    Object a19 = aVar.a();
                    if (a19 instanceof z) {
                        z zVar3 = (z) a19;
                        Object[] objArr6 = new Object[this.i];
                        for (int i19 = 0; i19 < this.i; i19++) {
                            objArr6[i19] = aVar.a();
                        }
                        LinkedList<Object> b6 = zVar3.b(objArr6);
                        if (b6.size() > 0) {
                            aVar.a(b6.get(0));
                            return;
                        }
                        return;
                    } else if (a19 instanceof Method) {
                        aVar.b.a((Method) a19, this.i);
                        return;
                    } else {
                        throw new RuntimeException("at line: " + this.b + "(" + this.c + ")");
                    }
                case 33:
                    aVar.b = aVar.b.b();
                    return;
                case 34:
                    aVar.b = aVar.b.c();
                    return;
                case 35:
                    aVar.a(this.e, aVar.a(this.d));
                    return;
                case 36:
                    while (true) {
                        String[] strArr = this.o;
                        if (i3 >= strArr.length) {
                            return;
                        }
                        aVar.b(strArr[i3], aVar.a());
                        i3++;
                    }
                case 37:
                    while (true) {
                        Object[] objArr7 = this.m;
                        if (i2 >= objArr7.length) {
                            return;
                        }
                        aVar.a(objArr7[i2]);
                        i2++;
                    }
                case 38:
                    for (String str3 : this.o) {
                        aVar.a(aVar.b(str3));
                    }
                    return;
            }
        } catch (Throwable unused5) {
        }
    }

    void a(Object obj, s sVar) throws Throwable {
        if (obj instanceof Map) {
            sVar.a(((Map) obj).get(this.l));
        } else if (com.mob.commons.s.a("006gfe>ej1ih").equals(this.l) && obj.getClass().isArray()) {
            sVar.a(Integer.valueOf(Array.getLength(obj)));
        } else {
            for (Class<?> cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
                Field field = null;
                try {
                    field = cls.getDeclaredField(this.l);
                } catch (Throwable unused) {
                }
                if (field != null && !Modifier.isStatic(field.getModifiers())) {
                    field.setAccessible(true);
                    sVar.a(field.get(obj));
                    return;
                }
            }
            y yVar = new y(12);
            yVar.b = this.b;
            yVar.c = this.c;
            yVar.p = com.mob.commons.s.a("0039ej>fi") + Character.toUpperCase(this.l.charAt(0)) + this.l.substring(1);
            yVar.i = 0;
            yVar.a(obj, new Object[0], sVar);
        }
    }

    void b(Object obj, s sVar) throws Throwable {
        Object a2 = sVar.a();
        if (obj instanceof Map) {
            ((Map) obj).put(this.l, a2);
            return;
        }
        for (Class<?> cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
            Field field = null;
            try {
                field = cls.getDeclaredField(this.l);
            } catch (Throwable unused) {
            }
            if (field != null && !Modifier.isStatic(field.getModifiers())) {
                field.setAccessible(true);
                field.set(obj, a2);
                return;
            }
        }
        y yVar = new y(12);
        yVar.b = this.b;
        yVar.c = this.c;
        yVar.p = "set" + Character.toUpperCase(this.l.charAt(0)) + this.l.substring(1);
        yVar.i = 1;
        yVar.a(obj, new Object[]{a2}, sVar);
    }

    void a(Class<?> cls, s sVar) throws Throwable {
        Field field;
        while (true) {
            if (cls != null) {
                if ("class".equals(this.l)) {
                    sVar.a(cls);
                    return;
                } else if (cls.equals(x.class) && com.mob.commons.s.a("007+ddGfAdjfididk'e").equals(this.l)) {
                    sVar.a((Object) 70);
                    return;
                } else if (cls.isEnum()) {
                    Object[] enumConstants = cls.getEnumConstants();
                    if (enumConstants != null) {
                        for (Object obj : enumConstants) {
                            if (((Enum) obj).name().equals(this.l)) {
                                sVar.a(obj);
                                return;
                            }
                        }
                        continue;
                    } else {
                        continue;
                    }
                } else {
                    try {
                        field = cls.getDeclaredField(this.l);
                    } catch (Throwable unused) {
                        field = null;
                    }
                    if (field != null && Modifier.isStatic(field.getModifiers())) {
                        field.setAccessible(true);
                        sVar.a(field.get(null));
                        return;
                    }
                    cls = cls.getSuperclass();
                }
            } else {
                y yVar = new y(14);
                yVar.b = this.b;
                yVar.c = this.c;
                yVar.n = this.n;
                yVar.p = com.mob.commons.s.a("003Qej(fi") + Character.toUpperCase(this.l.charAt(0)) + this.l.substring(1);
                yVar.i = 1;
                yVar.a(cls, new Object[0], sVar);
                return;
            }
        }
    }

    void b(Class<?> cls, s sVar) throws Throwable {
        Field field;
        Object a2 = sVar.a();
        while (cls != null) {
            try {
                field = cls.getDeclaredField(this.l);
            } catch (Throwable unused) {
                field = null;
            }
            if (field != null && Modifier.isStatic(field.getModifiers())) {
                field.setAccessible(true);
                field.set(null, a2);
                return;
            }
            cls = cls.getSuperclass();
        }
        y yVar = new y(14);
        yVar.b = this.b;
        yVar.c = this.c;
        yVar.n = this.n;
        yVar.p = "set" + Character.toUpperCase(this.l.charAt(0)) + this.l.substring(1);
        yVar.i = 1;
        yVar.a(cls, new Object[]{a2}, sVar);
    }

    void a(Class<?> cls, Object[] objArr, s sVar) throws Throwable {
        Method[] declaredMethods;
        Class<?>[] parameterTypes;
        boolean[] zArr;
        boolean[] a2;
        Constructor<?>[] declaredConstructors;
        Map map;
        List list;
        Class<?> cls2 = cls;
        if ("new".equals(this.p)) {
            if (List.class.isAssignableFrom(cls2) && objArr.length == 1 && objArr[0] != null && objArr[0].getClass().isArray()) {
                int length = Array.getLength(objArr[0]);
                if (cls2.equals(List.class)) {
                    list = new ArrayList(length);
                } else {
                    list = (List) cls.newInstance();
                }
                for (int i = 0; i < length; i++) {
                    list.add(Array.get(objArr[0], i));
                }
                sVar.a(list);
            } else if (Map.class.isAssignableFrom(cls2) && objArr.length == 1 && objArr[0] != null) {
                if (cls2.equals(Map.class)) {
                    map = new HashMap();
                } else {
                    map = (Map) cls.newInstance();
                }
                if (objArr[0] instanceof Map) {
                    map.putAll((Map) objArr[0]);
                } else {
                    Class<?> cls3 = Class.forName("org.json.JSONObject");
                    a(map, a(objArr[0], cls3), cls3, Class.forName("org.json.JSONArray"));
                }
                sVar.a(map);
            } else if (cls2.equals(aa.class)) {
                if (objArr.length == 2) {
                    sVar.a(new aa((Number) objArr[0], (Number) objArr[1], null));
                } else if (objArr.length == 3) {
                    sVar.a(new aa((Number) objArr[0], (Number) objArr[1], (Number) objArr[2]));
                } else {
                    throw new NoSuchMethodException("method name: new at line: " + this.b + "(" + this.c + ")");
                }
            } else {
                boolean[][] zArr2 = new boolean[2];
                Constructor a3 = sVar.g().a(cls2, objArr, zArr2);
                if (a3 != null) {
                    Object[] a4 = !zArr2[1][0] ? sVar.g().a(sVar, a3.getParameterTypes(), objArr, zArr2[0]) : objArr;
                    a3.setAccessible(true);
                    sVar.a(a3.newInstance(a4));
                    return;
                }
                for (Constructor<?> constructor : cls.getDeclaredConstructors()) {
                    Class<?>[] parameterTypes2 = constructor.getParameterTypes();
                    boolean[] zArr3 = new boolean[1];
                    boolean[] a5 = sVar.g().a(parameterTypes2, objArr, zArr3);
                    if (a5 != null) {
                        Object[] a6 = !zArr3[0] ? sVar.g().a(sVar, parameterTypes2, objArr, a5) : objArr;
                        constructor.setAccessible(true);
                        sVar.a(constructor.newInstance(a6));
                        return;
                    }
                }
                throw new NoSuchMethodException("method name: new at line: " + this.b + "(" + this.c + ")");
            }
        } else if ("fromJson".equals(this.p) && Map.class.isAssignableFrom(cls2) && objArr.length == 1 && objArr[0] != null) {
            this.p = "new";
            a(cls, objArr, sVar);
        } else {
            if (cls2.equals(Array.class)) {
                if (this.p.equals(com.mob.commons.s.a("011ef%fgeeAeTfi8idecf")) && objArr.length == 2 && (objArr[1] instanceof Integer)) {
                    sVar.a(Array.newInstance((Class) objArr[0], ((Integer) objArr[1]).intValue()));
                    return;
                } else if ("copy".equals(this.p)) {
                    int i2 = this.i;
                    if (i2 == 5) {
                        System.arraycopy(objArr[0], Integer.parseInt(String.valueOf(objArr[1])), objArr[2], Integer.parseInt(String.valueOf(objArr[3])), Integer.parseInt(String.valueOf(objArr[44])));
                        return;
                    } else if (i2 == 2) {
                        System.arraycopy(objArr[0], 0, objArr[1], 0, Math.min(Array.getLength(objArr[0]), Array.getLength(objArr[1])));
                        return;
                    } else {
                        throw new NoSuchMethodException("method name: copy at line: " + this.b + "(" + this.c + ")");
                    }
                }
            } else if ("quit".equals(this.p) && cls2.equals(x.class)) {
                sVar.e();
                return;
            }
            if (sVar.g().a((Object) null, cls, this.p, objArr, sVar)) {
                return;
            }
            for (Class<? super Object> cls4 = cls2; cls4 != null; cls4 = cls4.getSuperclass()) {
                boolean[][] zArr4 = new boolean[2];
                Method a7 = sVar.g().a(cls4, this.p, true, objArr, zArr4);
                if (a7 != null) {
                    Object[] a8 = !zArr4[1][0] ? sVar.g().a(sVar, a7.getParameterTypes(), objArr, zArr4[0]) : objArr;
                    a7.setAccessible(true);
                    if (a7.getReturnType() == Void.TYPE) {
                        a7.invoke(null, a8);
                        return;
                    } else {
                        sVar.a(a7.invoke(null, a8));
                        return;
                    }
                }
            }
            while (cls2 != null) {
                for (Method method : cls2.getDeclaredMethods()) {
                    if (method.getName().equals(this.p) && Modifier.isStatic(method.getModifiers()) && (a2 = sVar.g().a((parameterTypes = method.getParameterTypes()), objArr, (zArr = new boolean[1]))) != null) {
                        Object[] a9 = !zArr[0] ? sVar.g().a(sVar, parameterTypes, objArr, a2) : objArr;
                        method.setAccessible(true);
                        if (method.getReturnType() == Void.TYPE) {
                            method.invoke(null, a9);
                            return;
                        } else {
                            sVar.a(method.invoke(null, a9));
                            return;
                        }
                    }
                }
                cls2 = cls2.getSuperclass();
            }
            throw new NoSuchMethodException("method name: " + this.p + " at line: " + this.b + "(" + this.c + ")");
        }
    }

    private Object a(Object obj, Class<?> cls) throws Throwable {
        if (obj instanceof ByteArrayOutputStream) {
            return a(((ByteArrayOutputStream) obj).toByteArray(), cls);
        }
        if (obj instanceof byte[]) {
            return a(new String((byte[]) obj, "utf-8"), cls);
        }
        if ((obj instanceof StringBuffer) || (obj instanceof StringBuilder)) {
            return a(obj.toString(), cls);
        }
        if (obj instanceof String) {
            return cls.getConstructor(String.class).newInstance(obj);
        }
        if (obj.getClass().equals(cls)) {
            return obj;
        }
        throw new ClassCastException("Failed to cast " + obj + " to be " + cls.getName() + " at line: " + this.b + "(" + this.c + ")");
    }

    private void a(Map map, Object obj, Class<?> cls, Class<?> cls2) throws Throwable {
        Field declaredField = cls.getDeclaredField("nameValuePairs");
        declaredField.setAccessible(true);
        Field declaredField2 = cls.getDeclaredField("NULL");
        declaredField2.setAccessible(true);
        Object obj2 = declaredField2.get(null);
        for (Map.Entry entry : ((Map) declaredField.get(obj)).entrySet()) {
            map.put(entry.getKey(), a(entry.getValue(), obj2, cls, cls2));
        }
    }

    private Object a(Object obj, Object obj2, Class<?> cls, Class<?> cls2) throws Throwable {
        if (obj == null || obj2.equals(obj)) {
            return null;
        }
        if (obj.getClass().equals(cls)) {
            HashMap hashMap = new HashMap();
            a((Map) hashMap, obj, cls, cls2);
            return hashMap;
        } else if (obj.getClass().equals(cls2)) {
            Field declaredField = cls2.getDeclaredField("values");
            declaredField.setAccessible(true);
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : (List) declaredField.get(obj)) {
                arrayList.add(a(obj3, obj2, cls, cls2));
            }
            return arrayList;
        } else {
            return obj;
        }
    }

    void a(Object obj, Object[] objArr, s sVar) throws Throwable {
        byte[] bArr;
        String[] strArr;
        z zVar;
        String str;
        Method[] declaredMethods;
        Class<?>[] parameterTypes;
        boolean[] zArr;
        boolean[] a2;
        Class<?>[] clsArr;
        Object[] objArr2 = objArr;
        int i = 0;
        if (obj instanceof Map) {
            Map map = (Map) obj;
            Object obj2 = map.get(this.p);
            if (obj2 != null) {
                if (obj2 instanceof z) {
                    LinkedList<Object> b = ((z) obj2).b(objArr2);
                    if (b.size() > 0) {
                        sVar.a(b.get(0));
                        return;
                    }
                    return;
                } else if (obj2 instanceof Method) {
                    sVar.a((Method) obj2, objArr2);
                    return;
                }
            } else if ((com.mob.commons.s.a("005j>djdkeiec").equals(this.p) || com.mob.commons.s.a("0115dg.eKfi)d(ef6f8gldjdkeiec").equals(this.p)) && objArr2.length == 1 && objArr2[0] != null) {
                if (objArr2[0] instanceof Class) {
                    clsArr = new Class[]{(Class) objArr2[0]};
                } else if (objArr2[0] instanceof List) {
                    List list = (List) objArr2[0];
                    clsArr = (Class[]) list.toArray(new Class[list.size()]);
                } else {
                    throw new NoSuchMethodException("method name: " + this.p + " at line: " + this.b + "(" + this.c + ")");
                }
                sVar.a(sVar.a(obj, com.mob.commons.s.a("005j@djdkeiec").equals(this.p), clsArr));
                return;
            } else if ("iterator".equals(this.p) && objArr2.length == 0) {
                sVar.a(map.entrySet().iterator());
                return;
            } else if ("toJson".equals(this.p) && objArr2.length == 0) {
                sVar.a(Class.forName("org.json.JSONObject").getDeclaredConstructor(Map.class).newInstance(obj));
                return;
            }
        } else if (obj instanceof z) {
            z zVar2 = (z) obj;
            if (com.mob.commons.s.a("004ifIfiDi").equals(this.p)) {
                sVar.a(zVar2.a(objArr2));
                return;
            } else if (com.mob.commons.s.a("008cMdgdjdjecdiEe-ej").equals(this.p)) {
                sVar.a(zVar2.a(sVar, this.b, this.c));
                return;
            }
        } else if (obj instanceof Method) {
            if (com.mob.commons.s.a("004if4fi(i").equals(this.p)) {
                z.a aVar = new z.a();
                s b2 = sVar.b();
                try {
                    b2.a((Method) obj, objArr2);
                    aVar.b = b2.a();
                } catch (Throwable th) {
                    aVar.a = th;
                }
                sVar.a(aVar);
                return;
            } else if (com.mob.commons.s.a("0133fi.fiQfdQccf fifidiff1gf").equals(this.p) && objArr2.length == 1) {
                ((Method) obj).setAccessible(((Boolean) objArr2[0]).booleanValue());
                return;
            }
        } else if (obj instanceof Collection) {
            Collection<Object> collection = (Collection) obj;
            int size = collection.size();
            if ("toArray".equals(this.p) && objArr2.length == 1 && objArr2[0] != null && (objArr2[0] instanceof Class)) {
                Object newInstance = Array.newInstance((Class) objArr2[0], size);
                for (Object obj3 : collection) {
                    Array.set(newInstance, i, obj3);
                    i++;
                }
                sVar.a(newInstance);
                return;
            }
        } else if (obj.getClass().isArray()) {
            if ("iterator".equals(this.p) && objArr2.length == 0) {
                ArrayList arrayList = new ArrayList();
                int length = Array.getLength(obj);
                while (i < length) {
                    arrayList.add(Array.get(obj, i));
                    i++;
                }
                sVar.a(arrayList.iterator());
                return;
            } else if ("toList".equals(this.p) && objArr2.length == 0) {
                ArrayList arrayList2 = new ArrayList();
                int length2 = Array.getLength(obj);
                while (i < length2) {
                    arrayList2.add(Array.get(obj, i));
                    i++;
                }
                sVar.a(arrayList2);
                return;
            } else if (obj.getClass().getComponentType() == Byte.TYPE) {
                if (com.mob.commons.s.a("003!dfdchi").equals(this.p) && objArr2.length == 0) {
                    byte[] bArr2 = (byte[]) obj;
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr2, 0, bArr2.length);
                    Object a3 = a(byteArrayInputStream);
                    byteArrayInputStream.close();
                    sVar.a(a3);
                    return;
                } else if ("hex".equals(this.p) && objArr2.length == 0) {
                    sVar.a(a((byte[]) obj));
                    return;
                } else if ("sha".equals(this.p) && objArr2.length == 1) {
                    MessageDigest messageDigest = MessageDigest.getInstance((String) objArr2[0]);
                    messageDigest.update((byte[]) obj);
                    sVar.a(messageDigest.digest());
                    return;
                }
            }
        } else if (Iterator.class.isAssignableFrom(obj.getClass())) {
            if ("hasNext".equals(this.p)) {
                sVar.a(Boolean.valueOf(((Iterator) obj).hasNext()));
                return;
            } else if ("next".equals(this.p)) {
                sVar.a(((Iterator) obj).next());
                return;
            } else if ("remove".equals(this.p)) {
                ((Iterator) obj).remove();
                return;
            }
        } else if (obj instanceof aa.a) {
            if ("hasNext".equals(this.p) && objArr2.length == 0) {
                sVar.a(Boolean.valueOf(((aa.a) obj).a()));
                return;
            } else if ("next".equals(this.p) && objArr2.length == 0) {
                sVar.a(((aa.a) obj).b());
                return;
            }
        } else if (obj instanceof aa) {
            if ("iterator".equals(this.p) && objArr2.length == 0) {
                sVar.a(((aa) obj).a());
                return;
            } else if ("isInRange".equals(this.p) && objArr2.length == 1) {
                sVar.a(Boolean.valueOf(((aa) obj).a((Number) objArr2[0])));
                return;
            } else if ("contains".equals(this.p) && objArr2.length == 1) {
                sVar.a(Boolean.valueOf(((aa) obj).b((Number) objArr2[0])));
                return;
            } else if ("boundary".equals(this.p) && objArr2.length == 0) {
                sVar.a(((aa) obj).b());
                return;
            }
        } else if (obj instanceof String) {
            if ("getBytes".equals(this.p)) {
                if (objArr2.length == 0) {
                    sVar.a(((String) obj).getBytes());
                    return;
                } else if (objArr2.length == 1 && (objArr2[0] instanceof String)) {
                    sVar.a(((String) obj).getBytes((String) objArr2[0]));
                    return;
                }
            } else if ("input".equals(this.p)) {
                if (objArr2.length == 0) {
                    sVar.a(new FileInputStream((String) obj));
                    return;
                } else if (objArr2.length == 1 && (objArr2[0] instanceof z)) {
                    FileInputStream fileInputStream = new FileInputStream((String) obj);
                    ((z) objArr2[0]).b(fileInputStream);
                    fileInputStream.close();
                    return;
                }
            } else if ("output".equals(this.p)) {
                if (objArr2.length == 0) {
                    sVar.a(new FileOutputStream((String) obj));
                    return;
                } else if (objArr2.length == 1 && (objArr2[0] instanceof z)) {
                    FileOutputStream fileOutputStream = new FileOutputStream((String) obj);
                    ((z) objArr2[0]).b(fileOutputStream);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    return;
                }
            } else {
                File file = null;
                String valueOf = null;
                String valueOf2 = null;
                FileInputStream fileInputStream2 = null;
                r3 = null;
                Collection<Object> collection2 = null;
                file = null;
                if (com.mob.commons.s.a("012?djYfd<dcgcdjdkdfgcdi<gf").equals(this.p)) {
                    if (objArr2.length == 0) {
                        valueOf = "utf-8";
                    } else if (objArr2.length == 1) {
                        valueOf = String.valueOf(objArr2[0]);
                    }
                    if (valueOf != null) {
                        FileInputStream fileInputStream3 = new FileInputStream((String) obj);
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr3 = new byte[4096];
                        for (int read = fileInputStream3.read(bArr3); read != -1; read = fileInputStream3.read(bArr3)) {
                            byteArrayOutputStream.write(bArr3, 0, read);
                        }
                        fileInputStream3.close();
                        byteArrayOutputStream.flush();
                        byteArrayOutputStream.close();
                        sVar.a(new String(byteArrayOutputStream.toByteArray(), valueOf));
                        return;
                    }
                } else if (com.mob.commons.s.a("011QfgdjdiUif5fcdkgcdi]gf").equals(this.p)) {
                    if (objArr2.length == 1) {
                        valueOf2 = String.valueOf(objArr2[0]);
                        str = "utf-8";
                    } else if (objArr2.length == 2) {
                        valueOf2 = String.valueOf(objArr2[0]);
                        str = String.valueOf(objArr2[1]);
                    } else {
                        str = null;
                    }
                    if (valueOf2 != null) {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(valueOf2);
                        fileOutputStream2.write(((String) obj).getBytes(str));
                        fileOutputStream2.flush();
                        fileOutputStream2.close();
                        return;
                    }
                } else if (com.mob.commons.s.a("009)djTfdTdcfedi%ef+fi").equals(this.p)) {
                    String str2 = "utf-8";
                    if (objArr2.length == 0) {
                        zVar = null;
                        fileInputStream2 = new FileInputStream((String) obj);
                    } else if (objArr2.length == 1) {
                        if (objArr2[0] instanceof String) {
                            fileInputStream2 = new FileInputStream((String) obj);
                            str2 = (String) objArr2[0];
                            zVar = null;
                        } else {
                            if (objArr2[0] instanceof z) {
                                fileInputStream2 = new FileInputStream((String) obj);
                                zVar = (z) objArr2[0];
                            }
                            zVar = null;
                        }
                    } else {
                        if (objArr2.length == 2 && (objArr2[0] instanceof String) && (objArr2[1] instanceof z)) {
                            fileInputStream2 = new FileInputStream((String) obj);
                            str2 = (String) objArr2[0];
                            zVar = (z) objArr2[1];
                        }
                        zVar = null;
                    }
                    if (fileInputStream2 != null) {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream2, str2));
                        String readLine = bufferedReader.readLine();
                        if (zVar == null) {
                            ArrayList arrayList3 = new ArrayList();
                            while (readLine != null) {
                                arrayList3.add(readLine);
                                readLine = bufferedReader.readLine();
                            }
                            sVar.a(arrayList3);
                        } else {
                            while (readLine != null) {
                                zVar.b(readLine);
                                readLine = bufferedReader.readLine();
                            }
                        }
                        bufferedReader.close();
                        return;
                    }
                } else if (com.mob.commons.s.a("010CfgdjdiNifJfedi6ef]fi").equals(this.p)) {
                    String str3 = "utf-8";
                    if (objArr2.length >= 1) {
                        if (objArr2.length == 2 && (objArr2[1] instanceof String)) {
                            str3 = (String) objArr2[1];
                        }
                        if (objArr2[0] instanceof String) {
                            collection2 = new ArrayList();
                            collection2.add(objArr2[0]);
                        } else if (objArr2[0] instanceof Collection) {
                            collection2 = (Collection) objArr2[0];
                        } else if (objArr2[0].getClass().isArray()) {
                            collection2 = new ArrayList();
                            int length3 = Array.getLength(objArr2[0]);
                            for (int i2 = 0; i2 < length3; i2++) {
                                collection2.add(Array.get(objArr2[0], i2));
                            }
                        }
                    }
                    if (collection2 != null) {
                        FileOutputStream fileOutputStream3 = new FileOutputStream((String) obj);
                        for (Object obj4 : collection2) {
                            fileOutputStream3.write((obj4 + "\r\n").getBytes(str3));
                        }
                        fileOutputStream3.flush();
                        fileOutputStream3.close();
                        return;
                    }
                } else if (com.mob.commons.s.a("004fMei,fc").equals(this.p)) {
                    if (objArr2.length == 0) {
                        sVar.a(Runtime.getRuntime().exec((String) obj));
                        return;
                    } else if (objArr2.length == 1 || objArr2.length == 2) {
                        if (objArr2[0] instanceof String[]) {
                            strArr = (String[]) objArr2[0];
                        } else if (objArr2[0] instanceof List) {
                            List list2 = (List) objArr2[0];
                            int size2 = list2.size();
                            String[] strArr2 = new String[size2];
                            for (int i3 = 0; i3 < size2; i3++) {
                                Object obj5 = list2.get(i3);
                                strArr2[i3] = obj5 == null ? null : String.valueOf(obj5);
                            }
                            strArr = strArr2;
                        } else {
                            strArr = null;
                        }
                        if (objArr2.length == 2 && (objArr2[1] instanceof File)) {
                            file = (File) objArr2[1];
                        }
                        if (strArr != null) {
                            sVar.a(Runtime.getRuntime().exec((String) obj, strArr, file));
                            return;
                        }
                    }
                } else if (com.mob.commons.s.a("007PefdjdkdffkVf$ei").equals(this.p) && objArr2.length == 0) {
                    String str4 = (String) obj;
                    int length4 = str4.length();
                    if (length4 % 2 == 1) {
                        length4++;
                        bArr = new byte[length4 / 2];
                        str4 = "0" + str4;
                    } else {
                        bArr = new byte[length4 / 2];
                    }
                    int i4 = 0;
                    while (i < length4) {
                        int i5 = i + 2;
                        bArr[i4] = (byte) Integer.parseInt(str4.substring(i, i5), 16);
                        i4++;
                        i = i5;
                    }
                    sVar.a(bArr);
                    return;
                }
            }
        } else if (obj instanceof InputStream) {
            if (com.mob.commons.s.a("017iTdkfl<didSeeWej(dgYiRelQiHdj6fd3df").equals(this.p) && objArr2.length == 0) {
                sVar.a(new DataInputStream((InputStream) obj));
                return;
            } else if (com.mob.commons.s.a("021iVdkfjdgefef>fVdjJf%dceeVejXdg iCel!i8dj>fdKdf").equals(this.p) && objArr2.length == 0) {
                sVar.a(new BufferedInputStream((InputStream) obj));
                return;
            } else if (com.mob.commons.s.a("017i?dkidijeeglee=ejWdgDi4el+i$dj@fdJdf").equals(this.p) && objArr2.length == 0) {
                sVar.a(new GZIPInputStream((InputStream) obj));
                return;
            } else if (com.mob.commons.s.a("019i9dkghffhgUfci:ee+ej'dgOiGel+i<dj4fdDdf").equals(this.p) && objArr2.length == 0) {
                sVar.a(new ObjectInputStream((InputStream) obj));
                return;
            } else if (com.mob.commons.s.a("003=dfdchi").equals(this.p) && objArr2.length == 0) {
                a((InputStream) obj);
            }
        } else if (obj instanceof OutputStream) {
            if (com.mob.commons.s.a("018iXdkflGdid-ghdg[ij_dg+iFel1i+dj(fd)df").equals(this.p) && objArr2.length == 0) {
                sVar.a(new DataOutputStream((OutputStream) obj));
                return;
            } else if (com.mob.commons.s.a("022i6dkfjdgefefUf:dj fLdcghdgOij)dgTiIel(i+djBfd@df").equals(this.p) && objArr2.length == 0) {
                sVar.a(new BufferedOutputStream((OutputStream) obj));
                return;
            } else if (com.mob.commons.s.a("018i)dkidijeeglghdg[ijMdgAiFel5iIdj:fd>df").equals(this.p) && objArr2.length == 0) {
                sVar.a(new GZIPOutputStream((OutputStream) obj));
                return;
            } else if (com.mob.commons.s.a("020iWdkghffhg?fci0ghdg>ijVdgLiMelDiVdj*fd_df").equals(this.p) && objArr2.length == 0) {
                sVar.a(new ObjectOutputStream((OutputStream) obj));
                return;
            }
        } else if (obj instanceof Class) {
            if (com.mob.commons.s.a("006NdidfCjGdkdjEi").equals(this.p)) {
                if (objArr2.length == 0) {
                    Class<?> cls = (Class) obj;
                    sVar.a(cls.getSimpleName(), cls);
                    return;
                } else if (objArr2.length == 1 && (objArr2[0] instanceof String)) {
                    sVar.a((String) objArr2[0], (Class) obj);
                    return;
                }
            }
        } else if (obj instanceof Throwable) {
            if (com.mob.commons.s.a("005ih-djdkfg").equals(this.p) && objArr2.length == 0) {
                throw ((Throwable) obj);
            }
        } else if (AccessibleObject.class.isAssignableFrom(obj.getClass()) && com.mob.commons.s.a("013%fi>fi6fdQccf4fifidiff>gf").equals(this.p) && objArr2.length == 1) {
            ((AccessibleObject) obj).setAccessible(((Boolean) objArr2[0]).booleanValue());
            return;
        }
        if (com.mob.commons.s.a("004g6dk%c$eh").equals(this.p) && objArr2.length > 0 && (objArr2[0] instanceof z)) {
            synchronized (obj) {
                z zVar3 = (z) objArr2[0];
                int length5 = objArr2.length - 1;
                Object[] objArr3 = new Object[length5];
                if (objArr2.length > 1) {
                    System.arraycopy(objArr2, 1, objArr3, 0, length5);
                }
                LinkedList<Object> b3 = zVar3.b(objArr3);
                if (!b3.isEmpty()) {
                    sVar.a(b3.get(0));
                }
            }
            return;
        }
        Class<?> cls2 = obj.getClass();
        if (sVar.g().a(obj, cls2, this.p, objArr, sVar)) {
            return;
        }
        for (Class<?> cls3 = cls2; cls3 != null; cls3 = cls3.getSuperclass()) {
            boolean[][] zArr2 = new boolean[2];
            Method a4 = sVar.g().a(cls3, this.p, false, objArr, zArr2);
            if (a4 != null) {
                if (!zArr2[1][0]) {
                    objArr2 = sVar.g().a(sVar, a4.getParameterTypes(), objArr2, zArr2[0]);
                }
                a4.setAccessible(true);
                if (a4.getReturnType() == Void.TYPE) {
                    a4.invoke(obj, objArr2);
                    return;
                } else {
                    sVar.a(a4.invoke(obj, objArr2));
                    return;
                }
            }
        }
        while (cls2 != null) {
            for (Method method : cls2.getDeclaredMethods()) {
                if (method.getName().equals(this.p) && !Modifier.isStatic(method.getModifiers()) && (a2 = sVar.g().a((parameterTypes = method.getParameterTypes()), objArr2, (zArr = new boolean[1]))) != null) {
                    if (!zArr[0]) {
                        objArr2 = sVar.g().a(sVar, parameterTypes, objArr2, a2);
                    }
                    method.setAccessible(true);
                    if (method.getReturnType() == Void.TYPE) {
                        method.invoke(obj, objArr2);
                        return;
                    } else {
                        sVar.a(method.invoke(obj, objArr2));
                        return;
                    }
                }
            }
            cls2 = cls2.getSuperclass();
        }
        throw new NoSuchMethodException("method name: " + this.p + " at line: " + this.b + "(" + this.c + ")");
    }

    private String a(InputStream inputStream) throws Throwable {
        if (inputStream == null) {
            return null;
        }
        byte[] bArr = new byte[1024];
        MessageDigest messageDigest = MessageDigest.getInstance(com.mob.commons.s.a("003+hcflhi"));
        int read = inputStream.read(bArr);
        while (read != -1) {
            messageDigest.update(bArr, 0, read);
            read = inputStream.read(bArr);
        }
        return a(messageDigest.digest());
    }

    private String a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < length; i++) {
            stringBuffer.append(String.format("%02x", Byte.valueOf(bArr[i])));
        }
        return stringBuffer.toString();
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class a {
        public int a;
        public s b;
        public List<Object> c;
        public boolean d;
        public boolean e;
        public ArrayList<y> f;
        public ArrayList<Object> g;

        public Object a() {
            return this.b.a();
        }

        public void a(Object obj) {
            this.b.a(obj);
        }

        public Class<?> a(String str) {
            return this.b.b(str);
        }

        public void a(String str, Class<?> cls) {
            this.b.a(str, cls);
        }

        public Object b(String str) {
            return this.b.a(str);
        }

        public void a(String str, Object obj) {
            this.b.b(str, obj);
        }

        public void b(String str, Object obj) {
            this.b.a(str, obj);
        }
    }
}