package org.mockito.cglib.core;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.mockito.asm.Type;

public class TypeUtils {
    private static final Map rtransforms;
    private static final Map transforms;

    public static int DCONST(double d) {
        if (d == 0.0d) {
            return 14;
        }
        return d == 1.0d ? 15 : -1;
    }

    public static int FCONST(float f) {
        if (f == 0.0f) {
            return 11;
        }
        if (f == 1.0f) {
            return 12;
        }
        return f == 2.0f ? 13 : -1;
    }

    public static int ICONST(int i) {
        switch (i) {
            case -1:
                return 2;
            case 0:
                return 3;
            case 1:
                return 4;
            case 2:
                return 5;
            case 3:
                return 6;
            case 4:
                return 7;
            case 5:
                return 8;
            default:
                return -1;
        }
    }

    public static int LCONST(long j) {
        if (j == 0) {
            return 9;
        }
        return j == 1 ? 10 : -1;
    }

    public static boolean isAbstract(int i) {
        return (i & 1024) != 0;
    }

    public static boolean isFinal(int i) {
        return (i & 16) != 0;
    }

    public static boolean isInterface(int i) {
        return (i & 512) != 0;
    }

    public static boolean isPrivate(int i) {
        return (i & 2) != 0;
    }

    public static boolean isProtected(int i) {
        return (i & 4) != 0;
    }

    public static boolean isPublic(int i) {
        return (i & 1) != 0;
    }

    public static boolean isStatic(int i) {
        return (i & 8) != 0;
    }

    public static boolean isSynthetic(int i) {
        return (i & 4096) != 0;
    }

    static {
        HashMap hashMap = new HashMap();
        transforms = hashMap;
        HashMap hashMap2 = new HashMap();
        rtransforms = hashMap2;
        hashMap.put("void", "V");
        hashMap.put("byte", "B");
        hashMap.put("char", "C");
        hashMap.put("double", "D");
        hashMap.put("float", "F");
        hashMap.put("int", "I");
        hashMap.put("long", "J");
        hashMap.put("short", "S");
        hashMap.put("boolean", "Z");
        CollectionUtils.reverse(hashMap, hashMap2);
    }

    private TypeUtils() {
    }

    public static Type getType(String str) {
        return Type.getType("L" + str.replace('.', '/') + ";");
    }

    public static String getPackageName(Type type) {
        return getPackageName(getClassName(type));
    }

    public static String getPackageName(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        return lastIndexOf < 0 ? "" : str.substring(0, lastIndexOf);
    }

    public static String upperFirst(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    public static String getClassName(Type type) {
        if (isPrimitive(type)) {
            return (String) rtransforms.get(type.getDescriptor());
        }
        if (isArray(type)) {
            return getClassName(getComponentType(type)) + "[]";
        }
        return type.getClassName();
    }

    public static Type[] add(Type[] typeArr, Type type) {
        if (typeArr == null) {
            return new Type[]{type};
        }
        if (Arrays.asList(typeArr).contains(type)) {
            return typeArr;
        }
        Type[] typeArr2 = new Type[typeArr.length + 1];
        System.arraycopy(typeArr, 0, typeArr2, 0, typeArr.length);
        typeArr2[typeArr.length] = type;
        return typeArr2;
    }

    public static Type[] add(Type[] typeArr, Type[] typeArr2) {
        Type[] typeArr3 = new Type[typeArr.length + typeArr2.length];
        System.arraycopy(typeArr, 0, typeArr3, 0, typeArr.length);
        System.arraycopy(typeArr2, 0, typeArr3, typeArr.length, typeArr2.length);
        return typeArr3;
    }

    public static Type fromInternalName(String str) {
        return Type.getType("L" + str + ";");
    }

    public static Type[] fromInternalNames(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        Type[] typeArr = new Type[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            typeArr[i] = fromInternalName(strArr[i]);
        }
        return typeArr;
    }

    public static int getStackSize(Type[] typeArr) {
        int i = 0;
        for (Type type : typeArr) {
            i += type.getSize();
        }
        return i;
    }

    public static String[] toInternalNames(Type[] typeArr) {
        if (typeArr == null) {
            return null;
        }
        String[] strArr = new String[typeArr.length];
        for (int i = 0; i < typeArr.length; i++) {
            strArr[i] = typeArr[i].getInternalName();
        }
        return strArr;
    }

    public static Signature parseSignature(String str) {
        int indexOf = str.indexOf(32);
        int indexOf2 = str.indexOf(40, indexOf);
        int indexOf3 = str.indexOf(41, indexOf2);
        String substring = str.substring(0, indexOf);
        String substring2 = str.substring(indexOf + 1, indexOf2);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append('(');
        for (Object obj : parseTypes(str, indexOf2 + 1, indexOf3)) {
            stringBuffer.append(obj);
        }
        stringBuffer.append(')');
        stringBuffer.append(map(substring));
        return new Signature(substring2, stringBuffer.toString());
    }

    public static Type parseType(String str) {
        return Type.getType(map(str));
    }

    public static Type[] parseTypes(String str) {
        List parseTypes = parseTypes(str, 0, str.length());
        int size = parseTypes.size();
        Type[] typeArr = new Type[size];
        for (int i = 0; i < size; i++) {
            typeArr[i] = Type.getType((String) parseTypes.get(i));
        }
        return typeArr;
    }

    public static Signature parseConstructor(Type[] typeArr) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("(");
        for (Type type : typeArr) {
            stringBuffer.append(type.getDescriptor());
        }
        stringBuffer.append(")");
        stringBuffer.append("V");
        return new Signature(Constants.CONSTRUCTOR_NAME, stringBuffer.toString());
    }

    public static Signature parseConstructor(String str) {
        return parseSignature("void <init>(" + str + ")");
    }

    private static List parseTypes(String str, int i, int i2) {
        ArrayList arrayList = new ArrayList(5);
        while (true) {
            int indexOf = str.indexOf(44, i);
            if (indexOf >= 0) {
                arrayList.add(map(str.substring(i, indexOf).trim()));
                i = indexOf + 1;
            } else {
                arrayList.add(map(str.substring(i, i2).trim()));
                return arrayList;
            }
        }
    }

    private static String map(String str) {
        if (str.equals("")) {
            return str;
        }
        String str2 = (String) transforms.get(str);
        if (str2 != null) {
            return str2;
        }
        if (str.indexOf(46) < 0) {
            return map("java.lang." + str);
        }
        StringBuffer stringBuffer = new StringBuffer();
        int i = 0;
        while (true) {
            i = str.indexOf("[]", i) + 1;
            if (i > 0) {
                stringBuffer.append('[');
            } else {
                String substring = str.substring(0, str.length() - (stringBuffer.length() * 2));
                stringBuffer.append('L');
                stringBuffer.append(substring.replace('.', '/'));
                stringBuffer.append(';');
                return stringBuffer.toString();
            }
        }
    }

    public static Type getBoxedType(Type type) {
        switch (type.getSort()) {
            case 1:
                return Constants.TYPE_BOOLEAN;
            case 2:
                return Constants.TYPE_CHARACTER;
            case 3:
                return Constants.TYPE_BYTE;
            case 4:
                return Constants.TYPE_SHORT;
            case 5:
                return Constants.TYPE_INTEGER;
            case 6:
                return Constants.TYPE_FLOAT;
            case 7:
                return Constants.TYPE_LONG;
            case 8:
                return Constants.TYPE_DOUBLE;
            default:
                return type;
        }
    }

    public static Type getUnboxedType(Type type) {
        if (Constants.TYPE_INTEGER.equals(type)) {
            return Type.INT_TYPE;
        }
        if (Constants.TYPE_BOOLEAN.equals(type)) {
            return Type.BOOLEAN_TYPE;
        }
        if (Constants.TYPE_DOUBLE.equals(type)) {
            return Type.DOUBLE_TYPE;
        }
        if (Constants.TYPE_LONG.equals(type)) {
            return Type.LONG_TYPE;
        }
        if (Constants.TYPE_CHARACTER.equals(type)) {
            return Type.CHAR_TYPE;
        }
        if (Constants.TYPE_BYTE.equals(type)) {
            return Type.BYTE_TYPE;
        }
        if (Constants.TYPE_FLOAT.equals(type)) {
            return Type.FLOAT_TYPE;
        }
        return Constants.TYPE_SHORT.equals(type) ? Type.SHORT_TYPE : type;
    }

    public static boolean isArray(Type type) {
        return type.getSort() == 9;
    }

    public static Type getComponentType(Type type) {
        if (!isArray(type)) {
            throw new IllegalArgumentException("Type " + type + " is not an array");
        }
        return Type.getType(type.getDescriptor().substring(1));
    }

    public static boolean isPrimitive(Type type) {
        int sort = type.getSort();
        return (sort == 9 || sort == 10) ? false : true;
    }

    public static String emulateClassGetName(Type type) {
        if (isArray(type)) {
            return type.getDescriptor().replace('/', '.');
        }
        return getClassName(type);
    }

    public static boolean isConstructor(MethodInfo methodInfo) {
        return methodInfo.getSignature().getName().equals(Constants.CONSTRUCTOR_NAME);
    }

    public static Type[] getTypes(Class[] clsArr) {
        if (clsArr == null) {
            return null;
        }
        Type[] typeArr = new Type[clsArr.length];
        for (int i = 0; i < clsArr.length; i++) {
            typeArr[i] = Type.getType(clsArr[i]);
        }
        return typeArr;
    }

    public static int NEWARRAY(Type type) {
        switch (type.getSort()) {
            case 1:
                return 4;
            case 2:
                return 5;
            case 3:
                return 8;
            case 4:
                return 9;
            case 5:
                return 10;
            case 6:
                return 6;
            case 7:
                return 11;
            case 8:
                return 7;
            default:
                return -1;
        }
    }

    public static String escapeType(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt == '$') {
                stringBuffer.append("$24");
            } else if (charAt == ';') {
                stringBuffer.append("$3B");
            } else if (charAt == '[') {
                stringBuffer.append("$5B");
            } else if (charAt == '(') {
                stringBuffer.append("$28");
            } else if (charAt == ')') {
                stringBuffer.append("$29");
            } else if (charAt == '.') {
                stringBuffer.append("$2E");
            } else if (charAt == '/') {
                stringBuffer.append("$2F");
            } else {
                stringBuffer.append(charAt);
            }
        }
        return stringBuffer.toString();
    }
}