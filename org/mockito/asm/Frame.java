package org.mockito.asm;

import com.tencent.tbs.reader.ITbsReader;

/* JADX INFO: Access modifiers changed from: package-private */
public final class Frame {
    static final int ARRAY_OF = 268435456;
    static final int BASE = 16777216;
    static final int BASE_KIND = 267386880;
    static final int BASE_VALUE = 1048575;
    static final int BOOLEAN = 16777225;
    static final int BYTE = 16777226;
    static final int CHAR = 16777227;
    static final int DIM = -268435456;
    static final int DOUBLE = 16777219;
    static final int ELEMENT_OF = -268435456;
    static final int FLOAT = 16777218;
    static final int INTEGER = 16777217;
    static final int KIND = 251658240;
    private static final int LOCAL = 33554432;
    static final int LONG = 16777220;
    static final int NULL = 16777221;
    static final int OBJECT = 24117248;
    static final int SHORT = 16777228;
    static final int[] SIZE;
    private static final int STACK = 50331648;
    static final int TOP = 16777216;
    static final int UNINITIALIZED = 25165824;
    static final int UNINITIALIZED_THIS = 16777222;
    static final int VALUE = 16777215;
    private int initializationCount;
    private int[] initializations;
    int[] inputLocals;
    int[] inputStack;
    private int[] outputLocals;
    private int[] outputStack;
    private int outputStackTop;
    Label owner;

    static {
        int[] iArr = new int[202];
        for (int i = 0; i < 202; i++) {
            iArr[i] = "EFFFFFFFFGGFFFGGFFFEEFGFGFEEEEEEEEEEEEEEEEEEEEDEDEDDDDDCDCDEEEEEEEEEEEEEEEEEEEEBABABBBBDCFFFGGGEDCDCDCDCDCDCDCDCDCDCEEEEDDDDDDDCDCDCEFEFDDEEFFDEDEEEBDDBBDDDDDDCCCCCCCCEFEDDDCDCDEEEEEEEEEEFEEEEEEDDEEDDEE".charAt(i) - 'E';
        }
        SIZE = iArr;
    }

    private int get(int i) {
        int[] iArr = this.outputLocals;
        if (iArr == null || i >= iArr.length) {
            return i | 33554432;
        }
        int i2 = iArr[i];
        if (i2 == 0) {
            int i3 = i | 33554432;
            iArr[i] = i3;
            return i3;
        }
        return i2;
    }

    private void set(int i, int i2) {
        if (this.outputLocals == null) {
            this.outputLocals = new int[10];
        }
        int length = this.outputLocals.length;
        if (i >= length) {
            int[] iArr = new int[Math.max(i + 1, length * 2)];
            System.arraycopy(this.outputLocals, 0, iArr, 0, length);
            this.outputLocals = iArr;
        }
        this.outputLocals[i] = i2;
    }

    private void push(int i) {
        if (this.outputStack == null) {
            this.outputStack = new int[10];
        }
        int length = this.outputStack.length;
        int i2 = this.outputStackTop;
        if (i2 >= length) {
            int[] iArr = new int[Math.max(i2 + 1, length * 2)];
            System.arraycopy(this.outputStack, 0, iArr, 0, length);
            this.outputStack = iArr;
        }
        int[] iArr2 = this.outputStack;
        int i3 = this.outputStackTop;
        this.outputStackTop = i3 + 1;
        iArr2[i3] = i;
        int i4 = this.owner.inputStackTop + this.outputStackTop;
        if (i4 > this.owner.outputStackMax) {
            this.owner.outputStackMax = i4;
        }
    }

    private void push(ClassWriter classWriter, String str) {
        int type = type(classWriter, str);
        if (type != 0) {
            push(type);
            if (type == LONG || type == DOUBLE) {
                push(ITbsReader.READER_MENU_ID_OPEN_THIRDPARTY);
            }
        }
    }

    private static int type(ClassWriter classWriter, String str) {
        int indexOf = str.charAt(0) == '(' ? str.indexOf(41) + 1 : 0;
        char charAt = str.charAt(indexOf);
        int i = FLOAT;
        if (charAt != 'F') {
            if (charAt != 'L') {
                if (charAt != 'S') {
                    if (charAt == 'V') {
                        return 0;
                    }
                    if (charAt != 'Z' && charAt != 'I') {
                        if (charAt != 'J') {
                            switch (charAt) {
                                case 'B':
                                case 'C':
                                    break;
                                case 'D':
                                    return DOUBLE;
                                default:
                                    int i2 = indexOf + 1;
                                    while (str.charAt(i2) == '[') {
                                        i2++;
                                    }
                                    char charAt2 = str.charAt(i2);
                                    if (charAt2 != 'F') {
                                        if (charAt2 == 'S') {
                                            i = SHORT;
                                        } else if (charAt2 == 'Z') {
                                            i = BOOLEAN;
                                        } else if (charAt2 == 'I') {
                                            i = INTEGER;
                                        } else if (charAt2 != 'J') {
                                            switch (charAt2) {
                                                case 'B':
                                                    i = BYTE;
                                                    break;
                                                case 'C':
                                                    i = CHAR;
                                                    break;
                                                case 'D':
                                                    i = DOUBLE;
                                                    break;
                                                default:
                                                    i = classWriter.addType(str.substring(i2 + 1, str.length() - 1)) | OBJECT;
                                                    break;
                                            }
                                        } else {
                                            i = LONG;
                                        }
                                    }
                                    return ((i2 - indexOf) << 28) | i;
                            }
                        } else {
                            return LONG;
                        }
                    }
                }
                return INTEGER;
            }
            return classWriter.addType(str.substring(indexOf + 1, str.length() - 1)) | OBJECT;
        }
        return FLOAT;
    }

    private int pop() {
        int i = this.outputStackTop;
        if (i > 0) {
            int[] iArr = this.outputStack;
            int i2 = i - 1;
            this.outputStackTop = i2;
            return iArr[i2];
        }
        Label label = this.owner;
        int i3 = label.inputStackTop - 1;
        label.inputStackTop = i3;
        return STACK | (-i3);
    }

    private void pop(int i) {
        int i2 = this.outputStackTop;
        if (i2 >= i) {
            this.outputStackTop = i2 - i;
            return;
        }
        this.owner.inputStackTop -= i - this.outputStackTop;
        this.outputStackTop = 0;
    }

    private void pop(String str) {
        char charAt = str.charAt(0);
        if (charAt == '(') {
            pop((MethodWriter.getArgumentsAndReturnSizes(str) >> 2) - 1);
        } else if (charAt == 'J' || charAt == 'D') {
            pop(2);
        } else {
            pop(1);
        }
    }

    private void init(int i) {
        if (this.initializations == null) {
            this.initializations = new int[2];
        }
        int length = this.initializations.length;
        int i2 = this.initializationCount;
        if (i2 >= length) {
            int[] iArr = new int[Math.max(i2 + 1, length * 2)];
            System.arraycopy(this.initializations, 0, iArr, 0, length);
            this.initializations = iArr;
        }
        int[] iArr2 = this.initializations;
        int i3 = this.initializationCount;
        this.initializationCount = i3 + 1;
        iArr2[i3] = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0051 A[LOOP:0: B:10:0x0026->B:21:0x0051, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int init(ClassWriter classWriter, int i) {
        int addType;
        int i2;
        if (i != UNINITIALIZED_THIS) {
            if (((-1048576) & i) == UNINITIALIZED) {
                addType = classWriter.addType(classWriter.typeTable[BASE_VALUE & i].strVal1);
            }
            return i;
        }
        addType = classWriter.addType(classWriter.thisName);
        int i3 = addType | OBJECT;
        for (int i4 = 0; i4 < this.initializationCount; i4++) {
            int i5 = this.initializations[i4];
            int i6 = (-268435456) & i5;
            int i7 = KIND & i5;
            if (i7 == 33554432) {
                i2 = this.inputLocals[i5 & VALUE];
            } else {
                if (i7 == STACK) {
                    int[] iArr = this.inputStack;
                    i2 = iArr[iArr.length - (i5 & VALUE)];
                }
                if (i != i5) {
                    return i3;
                }
            }
            i5 = i2 + i6;
            if (i != i5) {
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void initInputFrame(ClassWriter classWriter, int i, Type[] typeArr, int i2) {
        int[] iArr = new int[i2];
        this.inputLocals = iArr;
        this.inputStack = new int[0];
        int i3 = 1;
        if ((i & 8) != 0) {
            i3 = 0;
        } else if ((i & 262144) == 0) {
            iArr[0] = OBJECT | classWriter.addType(classWriter.thisName);
        } else {
            iArr[0] = UNINITIALIZED_THIS;
        }
        for (Type type : typeArr) {
            int type2 = type(classWriter, type.getDescriptor());
            int[] iArr2 = this.inputLocals;
            int i4 = i3 + 1;
            iArr2[i3] = type2;
            if (type2 == LONG || type2 == DOUBLE) {
                iArr2[i4] = 16777216;
                i3 = i4 + 1;
            } else {
                i3 = i4;
            }
        }
        while (i3 < i2) {
            this.inputLocals[i3] = 16777216;
            i3++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x028b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void execute(int i, int i2, ClassWriter classWriter, Item item) {
        if (i != 198 && i != 199) {
            switch (i) {
                case 0:
                    return;
                case 1:
                    push(NULL);
                    return;
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 16:
                case 17:
                    push(INTEGER);
                    return;
                case 9:
                case 10:
                    push(LONG);
                    push(ITbsReader.READER_MENU_ID_OPEN_THIRDPARTY);
                    return;
                case 11:
                case 12:
                case 13:
                    push(FLOAT);
                    return;
                case 14:
                case 15:
                    push(DOUBLE);
                    push(ITbsReader.READER_MENU_ID_OPEN_THIRDPARTY);
                    return;
                case 18:
                    int i3 = item.type;
                    if (i3 == 3) {
                        push(INTEGER);
                        return;
                    } else if (i3 == 4) {
                        push(FLOAT);
                        return;
                    } else if (i3 == 5) {
                        push(LONG);
                        push(ITbsReader.READER_MENU_ID_OPEN_THIRDPARTY);
                        return;
                    } else if (i3 == 6) {
                        push(DOUBLE);
                        push(ITbsReader.READER_MENU_ID_OPEN_THIRDPARTY);
                        return;
                    } else if (i3 == 7) {
                        push(classWriter.addType("java/lang/Class") | OBJECT);
                        return;
                    } else {
                        push(classWriter.addType("java/lang/String") | OBJECT);
                        return;
                    }
                default:
                    switch (i) {
                        case 21:
                            break;
                        case 22:
                            break;
                        case 23:
                            break;
                        case 24:
                            break;
                        case 25:
                            push(get(i2));
                            return;
                        default:
                            switch (i) {
                                case 46:
                                case 51:
                                case 52:
                                case 53:
                                    pop(2);
                                    push(INTEGER);
                                    return;
                                case 47:
                                    pop(2);
                                    push(LONG);
                                    push(ITbsReader.READER_MENU_ID_OPEN_THIRDPARTY);
                                    return;
                                case 48:
                                    pop(2);
                                    push(FLOAT);
                                    return;
                                case 49:
                                    pop(2);
                                    push(DOUBLE);
                                    push(ITbsReader.READER_MENU_ID_OPEN_THIRDPARTY);
                                    return;
                                case 50:
                                    pop(1);
                                    push(pop() - 268435456);
                                    return;
                                case 54:
                                case 56:
                                case 58:
                                    set(i2, pop());
                                    if (i2 > 0) {
                                        int i4 = i2 - 1;
                                        int i5 = get(i4);
                                        if (i5 == LONG || i5 == DOUBLE) {
                                            set(i4, ITbsReader.READER_MENU_ID_OPEN_THIRDPARTY);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                case 55:
                                case 57:
                                    pop(1);
                                    set(i2, pop());
                                    set(i2 + 1, ITbsReader.READER_MENU_ID_OPEN_THIRDPARTY);
                                    if (i2 > 0) {
                                        int i6 = i2 - 1;
                                        int i7 = get(i6);
                                        if (i7 == LONG || i7 == DOUBLE) {
                                            set(i6, ITbsReader.READER_MENU_ID_OPEN_THIRDPARTY);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    switch (i) {
                                        case 79:
                                        case 81:
                                        case 83:
                                        case 84:
                                        case 85:
                                        case 86:
                                            pop(3);
                                            return;
                                        case 80:
                                        case 82:
                                            pop(4);
                                            return;
                                        case 87:
                                        case 153:
                                        case 154:
                                        case 155:
                                        case 156:
                                        case 157:
                                        case 158:
                                        case 170:
                                        case 171:
                                        case 172:
                                        case 174:
                                        case 176:
                                            break;
                                        case 88:
                                        case 159:
                                        case 160:
                                        case 161:
                                        case 162:
                                        case 163:
                                        case 164:
                                        case 165:
                                        case 166:
                                        case 173:
                                        case 175:
                                            pop(2);
                                            return;
                                        case 89:
                                            int pop = pop();
                                            push(pop);
                                            push(pop);
                                            return;
                                        case 90:
                                            int pop2 = pop();
                                            int pop3 = pop();
                                            push(pop2);
                                            push(pop3);
                                            push(pop2);
                                            return;
                                        case 91:
                                            int pop4 = pop();
                                            int pop5 = pop();
                                            int pop6 = pop();
                                            push(pop4);
                                            push(pop6);
                                            push(pop5);
                                            push(pop4);
                                            return;
                                        case 92:
                                            int pop7 = pop();
                                            int pop8 = pop();
                                            push(pop8);
                                            push(pop7);
                                            push(pop8);
                                            push(pop7);
                                            return;
                                        case 93:
                                            int pop9 = pop();
                                            int pop10 = pop();
                                            int pop11 = pop();
                                            push(pop10);
                                            push(pop9);
                                            push(pop11);
                                            push(pop10);
                                            push(pop9);
                                            return;
                                        case 94:
                                            int pop12 = pop();
                                            int pop13 = pop();
                                            int pop14 = pop();
                                            int pop15 = pop();
                                            push(pop13);
                                            push(pop12);
                                            push(pop15);
                                            push(pop14);
                                            push(pop13);
                                            push(pop12);
                                            return;
                                        case 95:
                                            int pop16 = pop();
                                            int pop17 = pop();
                                            push(pop16);
                                            push(pop17);
                                            return;
                                        case 96:
                                        case 100:
                                        case 104:
                                        case 108:
                                        case 112:
                                        case 120:
                                        case 122:
                                        case 124:
                                        case 126:
                                        case 128:
                                        case 130:
                                        case 136:
                                        case 142:
                                        case 149:
                                        case 150:
                                            pop(2);
                                            push(INTEGER);
                                            return;
                                        case 97:
                                        case 101:
                                        case 105:
                                        case 109:
                                        case 113:
                                        case 127:
                                        case 129:
                                        case 131:
                                            pop(4);
                                            push(LONG);
                                            push(ITbsReader.READER_MENU_ID_OPEN_THIRDPARTY);
                                            return;
                                        case 98:
                                        case 102:
                                        case 106:
                                        case 110:
                                        case 114:
                                        case 137:
                                        case 144:
                                            pop(2);
                                            push(FLOAT);
                                            return;
                                        case 99:
                                        case 103:
                                        case 107:
                                        case 111:
                                        case 115:
                                            pop(4);
                                            push(DOUBLE);
                                            push(ITbsReader.READER_MENU_ID_OPEN_THIRDPARTY);
                                            return;
                                        case 116:
                                        case 117:
                                        case 118:
                                        case 119:
                                        case 145:
                                        case 146:
                                        case 147:
                                        case 167:
                                        case 177:
                                            return;
                                        case 121:
                                        case 123:
                                        case 125:
                                            pop(3);
                                            push(LONG);
                                            push(ITbsReader.READER_MENU_ID_OPEN_THIRDPARTY);
                                            return;
                                        case 132:
                                            set(i2, INTEGER);
                                            return;
                                        case 133:
                                        case 140:
                                            pop(1);
                                            push(LONG);
                                            push(ITbsReader.READER_MENU_ID_OPEN_THIRDPARTY);
                                            return;
                                        case 134:
                                            pop(1);
                                            push(FLOAT);
                                            return;
                                        case 135:
                                        case 141:
                                            pop(1);
                                            push(DOUBLE);
                                            push(ITbsReader.READER_MENU_ID_OPEN_THIRDPARTY);
                                            return;
                                        case 138:
                                            break;
                                        case 139:
                                            pop(1);
                                            push(INTEGER);
                                            return;
                                        case 143:
                                            break;
                                        case 148:
                                        case 151:
                                        case 152:
                                            pop(4);
                                            push(INTEGER);
                                            return;
                                        case 168:
                                        case 169:
                                            throw new RuntimeException("JSR/RET are not supported with computeFrames option");
                                        case 178:
                                            push(classWriter, item.strVal3);
                                            return;
                                        case 179:
                                            pop(item.strVal3);
                                            return;
                                        case 180:
                                            pop(1);
                                            push(classWriter, item.strVal3);
                                            return;
                                        case 181:
                                            pop(item.strVal3);
                                            pop();
                                            return;
                                        case 182:
                                        case 183:
                                        case 184:
                                        case 185:
                                            pop(item.strVal3);
                                            if (i != 184) {
                                                int pop18 = pop();
                                                if (i == 183 && item.strVal2.charAt(0) == '<') {
                                                    init(pop18);
                                                }
                                            }
                                            push(classWriter, item.strVal3);
                                            return;
                                        default:
                                            switch (i) {
                                                case 187:
                                                    push(UNINITIALIZED | classWriter.addUninitializedType(item.strVal1, i2));
                                                    return;
                                                case 188:
                                                    pop();
                                                    switch (i2) {
                                                        case 4:
                                                            push(285212681);
                                                            return;
                                                        case 5:
                                                            push(285212683);
                                                            return;
                                                        case 6:
                                                            push(285212674);
                                                            return;
                                                        case 7:
                                                            push(285212675);
                                                            return;
                                                        case 8:
                                                            push(285212682);
                                                            return;
                                                        case 9:
                                                            push(285212684);
                                                            return;
                                                        case 10:
                                                            push(285212673);
                                                            return;
                                                        default:
                                                            push(285212676);
                                                            return;
                                                    }
                                                case 189:
                                                    String str = item.strVal1;
                                                    pop();
                                                    if (str.charAt(0) == '[') {
                                                        push(classWriter, '[' + str);
                                                        return;
                                                    }
                                                    push(classWriter.addType(str) | 292552704);
                                                    return;
                                                case 190:
                                                case 193:
                                                    break;
                                                case 191:
                                                case 194:
                                                case 195:
                                                    break;
                                                case 192:
                                                    String str2 = item.strVal1;
                                                    pop();
                                                    if (str2.charAt(0) == '[') {
                                                        push(classWriter, str2);
                                                        return;
                                                    } else {
                                                        push(classWriter.addType(str2) | OBJECT);
                                                        return;
                                                    }
                                                default:
                                                    pop(i2);
                                                    push(classWriter, item.strVal1);
                                                    return;
                                            }
                                    }
                            }
                    }
            }
        }
        pop(1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean merge(ClassWriter classWriter, Frame frame, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        int length = this.inputLocals.length;
        int length2 = this.inputStack.length;
        boolean z2 = true;
        if (frame.inputLocals == null) {
            frame.inputLocals = new int[length];
            z = true;
        } else {
            z = false;
        }
        for (int i5 = 0; i5 < length; i5++) {
            int[] iArr = this.outputLocals;
            if (iArr != null && i5 < iArr.length) {
                i3 = iArr[i5];
                if (i3 == 0) {
                    i3 = this.inputLocals[i5];
                } else {
                    int i6 = (-268435456) & i3;
                    int i7 = KIND & i3;
                    if (i7 == 33554432) {
                        i4 = this.inputLocals[i3 & VALUE];
                    } else if (i7 == STACK) {
                        i4 = this.inputStack[length2 - (i3 & VALUE)];
                    }
                    i3 = i4 + i6;
                }
            } else {
                i3 = this.inputLocals[i5];
            }
            if (this.initializations != null) {
                i3 = init(classWriter, i3);
            }
            z |= merge(classWriter, i3, frame.inputLocals, i5);
        }
        if (i > 0) {
            for (int i8 = 0; i8 < length; i8++) {
                z |= merge(classWriter, this.inputLocals[i8], frame.inputLocals, i8);
            }
            if (frame.inputStack == null) {
                frame.inputStack = new int[1];
            } else {
                z2 = z;
            }
            return merge(classWriter, i, frame.inputStack, 0) | z2;
        }
        int length3 = this.inputStack.length + this.owner.inputStackTop;
        if (frame.inputStack == null) {
            frame.inputStack = new int[this.outputStackTop + length3];
        } else {
            z2 = z;
        }
        for (int i9 = 0; i9 < length3; i9++) {
            int i10 = this.inputStack[i9];
            if (this.initializations != null) {
                i10 = init(classWriter, i10);
            }
            z2 |= merge(classWriter, i10, frame.inputStack, i9);
        }
        for (int i11 = 0; i11 < this.outputStackTop; i11++) {
            int i12 = this.outputStack[i11];
            int i13 = i12 & (-268435456);
            int i14 = i12 & KIND;
            if (i14 == 33554432) {
                i2 = this.inputLocals[i12 & VALUE];
            } else {
                if (i14 == STACK) {
                    i2 = this.inputStack[length2 - (i12 & VALUE)];
                }
                if (this.initializations == null) {
                    i12 = init(classWriter, i12);
                }
                z2 |= merge(classWriter, i12, frame.inputStack, length3 + i11);
            }
            i12 = i2 + i13;
            if (this.initializations == null) {
            }
            z2 |= merge(classWriter, i12, frame.inputStack, length3 + i11);
        }
        return z2;
    }

    private static boolean merge(ClassWriter classWriter, int i, int[] iArr, int i2) {
        int addType;
        int i3 = iArr[i2];
        if (i3 == i) {
            return false;
        }
        if ((268435455 & i) == NULL) {
            if (i3 == NULL) {
                return false;
            }
            i = NULL;
        }
        if (i3 == 0) {
            iArr[i2] = i;
            return true;
        }
        int i4 = i3 & BASE_KIND;
        int i5 = ITbsReader.READER_MENU_ID_OPEN_THIRDPARTY;
        if (i4 == OBJECT || (i3 & (-268435456)) != 0) {
            if (i == NULL) {
                return false;
            }
            if ((i & (-1048576)) == ((-1048576) & i3)) {
                if (i4 == OBJECT) {
                    i5 = (i & (-268435456)) | OBJECT | classWriter.getMergedType(i & BASE_VALUE, BASE_VALUE & i3);
                } else {
                    addType = classWriter.addType("java/lang/Object");
                    i5 = addType | OBJECT;
                }
            } else if ((i & BASE_KIND) == OBJECT || (i & (-268435456)) != 0) {
                addType = classWriter.addType("java/lang/Object");
                i5 = addType | OBJECT;
            }
        } else if (i3 == NULL) {
            if ((i & BASE_KIND) != OBJECT && (i & (-268435456)) == 0) {
                i = ITbsReader.READER_MENU_ID_OPEN_THIRDPARTY;
            }
            i5 = i;
        }
        if (i3 != i5) {
            iArr[i2] = i5;
            return true;
        }
        return false;
    }
}