package org.mockito.asm.tree.analysis;

import java.util.ArrayList;
import org.mockito.asm.Type;
import org.mockito.asm.tree.AbstractInsnNode;
import org.mockito.asm.tree.IincInsnNode;
import org.mockito.asm.tree.MethodInsnNode;
import org.mockito.asm.tree.MultiANewArrayInsnNode;
import org.mockito.asm.tree.VarInsnNode;

public class Frame {
    private int locals;

    /* renamed from: top  reason: collision with root package name */
    private int f1082top;
    private Value[] values;

    public Frame(int i, int i2) {
        this.values = new Value[i2 + i];
        this.locals = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Frame(Frame frame) {
        this(r0, frame.values.length - r0);
        int i = frame.locals;
        init(frame);
    }

    public Frame init(Frame frame) {
        Value[] valueArr = frame.values;
        Value[] valueArr2 = this.values;
        System.arraycopy(valueArr, 0, valueArr2, 0, valueArr2.length);
        this.f1082top = frame.f1082top;
        return this;
    }

    public int getLocals() {
        return this.locals;
    }

    public Value getLocal(int i) throws IndexOutOfBoundsException {
        if (i >= this.locals) {
            throw new IndexOutOfBoundsException("Trying to access an inexistant local variable");
        }
        return this.values[i];
    }

    public void setLocal(int i, Value value) throws IndexOutOfBoundsException {
        if (i >= this.locals) {
            throw new IndexOutOfBoundsException("Trying to access an inexistant local variable");
        }
        this.values[i] = value;
    }

    public int getStackSize() {
        return this.f1082top;
    }

    public Value getStack(int i) throws IndexOutOfBoundsException {
        return this.values[i + this.locals];
    }

    public void clearStack() {
        this.f1082top = 0;
    }

    public Value pop() throws IndexOutOfBoundsException {
        int i = this.f1082top;
        if (i == 0) {
            throw new IndexOutOfBoundsException("Cannot pop operand off an empty stack.");
        }
        Value[] valueArr = this.values;
        int i2 = i - 1;
        this.f1082top = i2;
        return valueArr[i2 + this.locals];
    }

    public void push(Value value) throws IndexOutOfBoundsException {
        int i = this.f1082top;
        int i2 = this.locals;
        int i3 = i + i2;
        Value[] valueArr = this.values;
        if (i3 >= valueArr.length) {
            throw new IndexOutOfBoundsException("Insufficient maximum stack size.");
        }
        this.f1082top = i + 1;
        valueArr[i + i2] = value;
    }

    public void execute(AbstractInsnNode abstractInsnNode, Interpreter interpreter) throws AnalyzerException {
        int i;
        Value local;
        int opcode = abstractInsnNode.getOpcode();
        switch (opcode) {
            case 0:
                return;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                push(interpreter.newOperation(abstractInsnNode));
                return;
            default:
                switch (opcode) {
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                        push(interpreter.copyOperation(abstractInsnNode, getLocal(((VarInsnNode) abstractInsnNode).var)));
                        return;
                    default:
                        switch (opcode) {
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                            case 50:
                            case 51:
                            case 52:
                            case 53:
                                push(interpreter.binaryOperation(abstractInsnNode, pop(), pop()));
                                return;
                            case 54:
                            case 55:
                            case 56:
                            case 57:
                            case 58:
                                Value copyOperation = interpreter.copyOperation(abstractInsnNode, pop());
                                int i2 = ((VarInsnNode) abstractInsnNode).var;
                                setLocal(i2, copyOperation);
                                if (copyOperation.getSize() == 2) {
                                    setLocal(i2 + 1, interpreter.newValue(null));
                                }
                                if (i2 <= 0 || (local = getLocal((i = i2 - 1))) == null || local.getSize() != 2) {
                                    return;
                                }
                                setLocal(i, interpreter.newValue(null));
                                return;
                            default:
                                switch (opcode) {
                                    case 79:
                                    case 80:
                                    case 81:
                                    case 82:
                                    case 83:
                                    case 84:
                                    case 85:
                                    case 86:
                                        interpreter.ternaryOperation(abstractInsnNode, pop(), pop(), pop());
                                        return;
                                    case 87:
                                        if (pop().getSize() == 2) {
                                            throw new AnalyzerException("Illegal use of POP");
                                        }
                                        return;
                                    case 88:
                                        if (pop().getSize() == 1 && pop().getSize() != 1) {
                                            throw new AnalyzerException("Illegal use of POP2");
                                        }
                                        return;
                                    case 89:
                                        Value pop = pop();
                                        if (pop.getSize() != 1) {
                                            throw new AnalyzerException("Illegal use of DUP");
                                        }
                                        push(interpreter.copyOperation(abstractInsnNode, pop));
                                        push(interpreter.copyOperation(abstractInsnNode, pop));
                                        return;
                                    case 90:
                                        Value pop2 = pop();
                                        Value pop3 = pop();
                                        if (pop2.getSize() != 1 || pop3.getSize() != 1) {
                                            throw new AnalyzerException("Illegal use of DUP_X1");
                                        }
                                        push(interpreter.copyOperation(abstractInsnNode, pop2));
                                        push(interpreter.copyOperation(abstractInsnNode, pop3));
                                        push(interpreter.copyOperation(abstractInsnNode, pop2));
                                        return;
                                    case 91:
                                        Value pop4 = pop();
                                        if (pop4.getSize() == 1) {
                                            Value pop5 = pop();
                                            if (pop5.getSize() == 1) {
                                                Value pop6 = pop();
                                                if (pop6.getSize() == 1) {
                                                    push(interpreter.copyOperation(abstractInsnNode, pop4));
                                                    push(interpreter.copyOperation(abstractInsnNode, pop6));
                                                    push(interpreter.copyOperation(abstractInsnNode, pop5));
                                                    push(interpreter.copyOperation(abstractInsnNode, pop4));
                                                    return;
                                                }
                                            } else {
                                                push(interpreter.copyOperation(abstractInsnNode, pop4));
                                                push(interpreter.copyOperation(abstractInsnNode, pop5));
                                                push(interpreter.copyOperation(abstractInsnNode, pop4));
                                                return;
                                            }
                                        }
                                        throw new AnalyzerException("Illegal use of DUP_X2");
                                    case 92:
                                        Value pop7 = pop();
                                        if (pop7.getSize() == 1) {
                                            Value pop8 = pop();
                                            if (pop8.getSize() == 1) {
                                                push(interpreter.copyOperation(abstractInsnNode, pop8));
                                                push(interpreter.copyOperation(abstractInsnNode, pop7));
                                                push(interpreter.copyOperation(abstractInsnNode, pop8));
                                                push(interpreter.copyOperation(abstractInsnNode, pop7));
                                                return;
                                            }
                                            throw new AnalyzerException("Illegal use of DUP2");
                                        }
                                        push(interpreter.copyOperation(abstractInsnNode, pop7));
                                        push(interpreter.copyOperation(abstractInsnNode, pop7));
                                        return;
                                    case 93:
                                        Value pop9 = pop();
                                        if (pop9.getSize() == 1) {
                                            Value pop10 = pop();
                                            if (pop10.getSize() == 1) {
                                                Value pop11 = pop();
                                                if (pop11.getSize() == 1) {
                                                    push(interpreter.copyOperation(abstractInsnNode, pop10));
                                                    push(interpreter.copyOperation(abstractInsnNode, pop9));
                                                    push(interpreter.copyOperation(abstractInsnNode, pop11));
                                                    push(interpreter.copyOperation(abstractInsnNode, pop10));
                                                    push(interpreter.copyOperation(abstractInsnNode, pop9));
                                                    return;
                                                }
                                            }
                                        } else {
                                            Value pop12 = pop();
                                            if (pop12.getSize() == 1) {
                                                push(interpreter.copyOperation(abstractInsnNode, pop9));
                                                push(interpreter.copyOperation(abstractInsnNode, pop12));
                                                push(interpreter.copyOperation(abstractInsnNode, pop9));
                                                return;
                                            }
                                        }
                                        throw new AnalyzerException("Illegal use of DUP2_X1");
                                    case 94:
                                        Value pop13 = pop();
                                        if (pop13.getSize() == 1) {
                                            Value pop14 = pop();
                                            if (pop14.getSize() == 1) {
                                                Value pop15 = pop();
                                                if (pop15.getSize() == 1) {
                                                    Value pop16 = pop();
                                                    if (pop16.getSize() == 1) {
                                                        push(interpreter.copyOperation(abstractInsnNode, pop14));
                                                        push(interpreter.copyOperation(abstractInsnNode, pop13));
                                                        push(interpreter.copyOperation(abstractInsnNode, pop16));
                                                        push(interpreter.copyOperation(abstractInsnNode, pop15));
                                                        push(interpreter.copyOperation(abstractInsnNode, pop14));
                                                        push(interpreter.copyOperation(abstractInsnNode, pop13));
                                                        return;
                                                    }
                                                } else {
                                                    push(interpreter.copyOperation(abstractInsnNode, pop14));
                                                    push(interpreter.copyOperation(abstractInsnNode, pop13));
                                                    push(interpreter.copyOperation(abstractInsnNode, pop15));
                                                    push(interpreter.copyOperation(abstractInsnNode, pop14));
                                                    push(interpreter.copyOperation(abstractInsnNode, pop13));
                                                    return;
                                                }
                                            }
                                        } else {
                                            Value pop17 = pop();
                                            if (pop17.getSize() == 1) {
                                                Value pop18 = pop();
                                                if (pop18.getSize() == 1) {
                                                    push(interpreter.copyOperation(abstractInsnNode, pop13));
                                                    push(interpreter.copyOperation(abstractInsnNode, pop18));
                                                    push(interpreter.copyOperation(abstractInsnNode, pop17));
                                                    push(interpreter.copyOperation(abstractInsnNode, pop13));
                                                    return;
                                                }
                                            } else {
                                                push(interpreter.copyOperation(abstractInsnNode, pop13));
                                                push(interpreter.copyOperation(abstractInsnNode, pop17));
                                                push(interpreter.copyOperation(abstractInsnNode, pop13));
                                                return;
                                            }
                                        }
                                        throw new AnalyzerException("Illegal use of DUP2_X2");
                                    case 95:
                                        Value pop19 = pop();
                                        Value pop20 = pop();
                                        if (pop20.getSize() != 1 || pop19.getSize() != 1) {
                                            throw new AnalyzerException("Illegal use of SWAP");
                                        }
                                        push(interpreter.copyOperation(abstractInsnNode, pop19));
                                        push(interpreter.copyOperation(abstractInsnNode, pop20));
                                        return;
                                    case 96:
                                    case 97:
                                    case 98:
                                    case 99:
                                    case 100:
                                    case 101:
                                    case 102:
                                    case 103:
                                    case 104:
                                    case 105:
                                    case 106:
                                    case 107:
                                    case 108:
                                    case 109:
                                    case 110:
                                    case 111:
                                    case 112:
                                    case 113:
                                    case 114:
                                    case 115:
                                        push(interpreter.binaryOperation(abstractInsnNode, pop(), pop()));
                                        return;
                                    case 116:
                                    case 117:
                                    case 118:
                                    case 119:
                                        push(interpreter.unaryOperation(abstractInsnNode, pop()));
                                        return;
                                    case 120:
                                    case 121:
                                    case 122:
                                    case 123:
                                    case 124:
                                    case 125:
                                    case 126:
                                    case 127:
                                    case 128:
                                    case 129:
                                    case 130:
                                    case 131:
                                        push(interpreter.binaryOperation(abstractInsnNode, pop(), pop()));
                                        return;
                                    case 132:
                                        int i3 = ((IincInsnNode) abstractInsnNode).var;
                                        setLocal(i3, interpreter.unaryOperation(abstractInsnNode, getLocal(i3)));
                                        return;
                                    case 133:
                                    case 134:
                                    case 135:
                                    case 136:
                                    case 137:
                                    case 138:
                                    case 139:
                                    case 140:
                                    case 141:
                                    case 142:
                                    case 143:
                                    case 144:
                                    case 145:
                                    case 146:
                                    case 147:
                                        push(interpreter.unaryOperation(abstractInsnNode, pop()));
                                        return;
                                    case 148:
                                    case 149:
                                    case 150:
                                    case 151:
                                    case 152:
                                        push(interpreter.binaryOperation(abstractInsnNode, pop(), pop()));
                                        return;
                                    case 153:
                                    case 154:
                                    case 155:
                                    case 156:
                                    case 157:
                                    case 158:
                                        interpreter.unaryOperation(abstractInsnNode, pop());
                                        return;
                                    case 159:
                                    case 160:
                                    case 161:
                                    case 162:
                                    case 163:
                                    case 164:
                                    case 165:
                                    case 166:
                                        interpreter.binaryOperation(abstractInsnNode, pop(), pop());
                                        return;
                                    case 167:
                                    case 169:
                                    case 177:
                                        return;
                                    case 168:
                                        push(interpreter.newOperation(abstractInsnNode));
                                        return;
                                    case 170:
                                    case 171:
                                    case 172:
                                    case 173:
                                    case 174:
                                    case 175:
                                    case 176:
                                        interpreter.unaryOperation(abstractInsnNode, pop());
                                        return;
                                    case 178:
                                        push(interpreter.newOperation(abstractInsnNode));
                                        return;
                                    case 179:
                                        interpreter.unaryOperation(abstractInsnNode, pop());
                                        return;
                                    case 180:
                                        push(interpreter.unaryOperation(abstractInsnNode, pop()));
                                        return;
                                    case 181:
                                        interpreter.binaryOperation(abstractInsnNode, pop(), pop());
                                        return;
                                    case 182:
                                    case 183:
                                    case 184:
                                    case 185:
                                        ArrayList arrayList = new ArrayList();
                                        String str = ((MethodInsnNode) abstractInsnNode).desc;
                                        for (int length = Type.getArgumentTypes(str).length; length > 0; length--) {
                                            arrayList.add(0, pop());
                                        }
                                        if (abstractInsnNode.getOpcode() != 184) {
                                            arrayList.add(0, pop());
                                        }
                                        if (Type.getReturnType(str) == Type.VOID_TYPE) {
                                            interpreter.naryOperation(abstractInsnNode, arrayList);
                                            return;
                                        } else {
                                            push(interpreter.naryOperation(abstractInsnNode, arrayList));
                                            return;
                                        }
                                    default:
                                        switch (opcode) {
                                            case 187:
                                                push(interpreter.newOperation(abstractInsnNode));
                                                return;
                                            case 188:
                                            case 189:
                                            case 190:
                                                push(interpreter.unaryOperation(abstractInsnNode, pop()));
                                                return;
                                            case 191:
                                                interpreter.unaryOperation(abstractInsnNode, pop());
                                                return;
                                            case 192:
                                            case 193:
                                                push(interpreter.unaryOperation(abstractInsnNode, pop()));
                                                return;
                                            case 194:
                                            case 195:
                                                interpreter.unaryOperation(abstractInsnNode, pop());
                                                return;
                                            default:
                                                switch (opcode) {
                                                    case 197:
                                                        ArrayList arrayList2 = new ArrayList();
                                                        for (int i4 = ((MultiANewArrayInsnNode) abstractInsnNode).dims; i4 > 0; i4--) {
                                                            arrayList2.add(0, pop());
                                                        }
                                                        push(interpreter.naryOperation(abstractInsnNode, arrayList2));
                                                        return;
                                                    case 198:
                                                    case 199:
                                                        interpreter.unaryOperation(abstractInsnNode, pop());
                                                        return;
                                                    default:
                                                        throw new RuntimeException("Illegal opcode");
                                                }
                                        }
                                }
                        }
                }
        }
    }

    public boolean merge(Frame frame, Interpreter interpreter) throws AnalyzerException {
        if (this.f1082top != frame.f1082top) {
            throw new AnalyzerException("Incompatible stack heights");
        }
        boolean z = false;
        for (int i = 0; i < this.locals + this.f1082top; i++) {
            Value merge = interpreter.merge(this.values[i], frame.values[i]);
            Value[] valueArr = this.values;
            if (merge != valueArr[i]) {
                valueArr[i] = merge;
                z |= true;
            }
        }
        return z;
    }

    public boolean merge(Frame frame, boolean[] zArr) {
        boolean z = false;
        for (int i = 0; i < this.locals; i++) {
            if (!zArr[i] && !this.values[i].equals(frame.values[i])) {
                this.values[i] = frame.values[i];
                z = true;
            }
        }
        return z;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < getLocals(); i++) {
            stringBuffer.append(getLocal(i));
        }
        stringBuffer.append(' ');
        for (int i2 = 0; i2 < getStackSize(); i2++) {
            stringBuffer.append(getStack(i2).toString());
        }
        return stringBuffer.toString();
    }
}