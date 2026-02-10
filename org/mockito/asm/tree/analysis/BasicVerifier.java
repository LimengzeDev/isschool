package org.mockito.asm.tree.analysis;

import java.util.List;
import org.mockito.asm.Type;
import org.mockito.asm.tree.AbstractInsnNode;
import org.mockito.asm.tree.FieldInsnNode;
import org.mockito.asm.tree.MethodInsnNode;

public class BasicVerifier extends BasicInterpreter {
    protected boolean isSubTypeOf(Value value, Value value2) {
        return value == value2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003e  */
    @Override // org.mockito.asm.tree.analysis.BasicInterpreter, org.mockito.asm.tree.analysis.Interpreter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Value copyOperation(AbstractInsnNode abstractInsnNode, Value value) throws AnalyzerException {
        Value value2;
        int opcode = abstractInsnNode.getOpcode();
        switch (opcode) {
            case 21:
                value2 = BasicValue.INT_VALUE;
                break;
            case 22:
                value2 = BasicValue.LONG_VALUE;
                break;
            case 23:
                value2 = BasicValue.FLOAT_VALUE;
                break;
            case 24:
                value2 = BasicValue.DOUBLE_VALUE;
                break;
            case 25:
                if (((BasicValue) value).isReference()) {
                    return value;
                }
                throw new AnalyzerException(null, "an object reference", value);
            default:
                switch (opcode) {
                    case 54:
                        break;
                    case 55:
                        break;
                    case 56:
                        break;
                    case 57:
                        break;
                    case 58:
                        if (((BasicValue) value).isReference() || value == BasicValue.RETURNADDRESS_VALUE) {
                            return value;
                        }
                        throw new AnalyzerException(null, "an object reference or a return address", value);
                    default:
                        return value;
                }
        }
        if (value == value2) {
            return value;
        }
        throw new AnalyzerException(null, value2, value);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e A[FALL_THROUGH] */
    @Override // org.mockito.asm.tree.analysis.BasicInterpreter, org.mockito.asm.tree.analysis.Interpreter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Value unaryOperation(AbstractInsnNode abstractInsnNode, Value value) throws AnalyzerException {
        Value newValue;
        int opcode = abstractInsnNode.getOpcode();
        if (opcode == 179) {
            newValue = newValue(Type.getType(((FieldInsnNode) abstractInsnNode).desc));
        } else if (opcode == 180) {
            newValue = newValue(Type.getObjectType(((FieldInsnNode) abstractInsnNode).owner));
        } else {
            if (opcode != 198 && opcode != 199) {
                switch (opcode) {
                    case 116:
                        newValue = BasicValue.INT_VALUE;
                        break;
                    case 117:
                        newValue = BasicValue.LONG_VALUE;
                        break;
                    case 118:
                        newValue = BasicValue.FLOAT_VALUE;
                        break;
                    case 119:
                        newValue = BasicValue.DOUBLE_VALUE;
                        break;
                    default:
                        switch (opcode) {
                            case 132:
                            case 133:
                            case 134:
                            case 135:
                            case 145:
                            case 146:
                            case 147:
                                break;
                            case 136:
                            case 137:
                            case 138:
                                break;
                            case 139:
                            case 140:
                            case 141:
                                break;
                            case 142:
                            case 143:
                            case 144:
                                break;
                            default:
                                switch (opcode) {
                                    default:
                                        switch (opcode) {
                                            case 170:
                                            case 171:
                                            case 172:
                                                break;
                                            case 173:
                                                break;
                                            case 174:
                                                break;
                                            case 175:
                                                break;
                                            case 176:
                                                break;
                                            default:
                                                switch (opcode) {
                                                    case 188:
                                                    case 189:
                                                        break;
                                                    case 190:
                                                        if (!isArrayValue(value)) {
                                                            throw new AnalyzerException(null, "an array reference", value);
                                                        }
                                                        return super.unaryOperation(abstractInsnNode, value);
                                                    case 191:
                                                    case 193:
                                                    case 194:
                                                    case 195:
                                                        break;
                                                    case 192:
                                                        if (!((BasicValue) value).isReference()) {
                                                            throw new AnalyzerException(null, "an object reference", value);
                                                        }
                                                        return super.unaryOperation(abstractInsnNode, value);
                                                    default:
                                                        throw new Error("Internal error.");
                                                }
                                        }
                                    case 153:
                                    case 154:
                                    case 155:
                                    case 156:
                                    case 157:
                                    case 158:
                                        break;
                                }
                        }
                }
            }
            if (!((BasicValue) value).isReference()) {
                throw new AnalyzerException(null, "an object reference", value);
            }
            return super.unaryOperation(abstractInsnNode, value);
        }
        if (!isSubTypeOf(value, newValue)) {
            throw new AnalyzerException(null, newValue, value);
        }
        return super.unaryOperation(abstractInsnNode, value);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    @Override // org.mockito.asm.tree.analysis.BasicInterpreter, org.mockito.asm.tree.analysis.Interpreter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Value binaryOperation(AbstractInsnNode abstractInsnNode, Value value, Value value2) throws AnalyzerException {
        Value newValue;
        Value value3;
        int opcode = abstractInsnNode.getOpcode();
        if (opcode != 181) {
            switch (opcode) {
                case 46:
                    value3 = newValue(Type.getType("[I"));
                    newValue = BasicValue.INT_VALUE;
                    break;
                case 47:
                    value3 = newValue(Type.getType("[J"));
                    newValue = BasicValue.INT_VALUE;
                    break;
                case 48:
                    value3 = newValue(Type.getType("[F"));
                    newValue = BasicValue.INT_VALUE;
                    break;
                case 49:
                    value3 = newValue(Type.getType("[D"));
                    newValue = BasicValue.INT_VALUE;
                    break;
                case 50:
                    value3 = newValue(Type.getType("[Ljava/lang/Object;"));
                    newValue = BasicValue.INT_VALUE;
                    break;
                case 51:
                    if (isSubTypeOf(value, newValue(Type.getType("[Z")))) {
                        value3 = newValue(Type.getType("[Z"));
                    } else {
                        value3 = newValue(Type.getType("[B"));
                    }
                    newValue = BasicValue.INT_VALUE;
                    break;
                case 52:
                    value3 = newValue(Type.getType("[C"));
                    newValue = BasicValue.INT_VALUE;
                    break;
                case 53:
                    value3 = newValue(Type.getType("[S"));
                    newValue = BasicValue.INT_VALUE;
                    break;
                default:
                    switch (opcode) {
                        case 96:
                        case 100:
                        case 104:
                        case 108:
                        case 112:
                            value3 = BasicValue.INT_VALUE;
                            newValue = BasicValue.INT_VALUE;
                            break;
                        case 97:
                        case 101:
                        case 105:
                        case 109:
                        case 113:
                            value3 = BasicValue.LONG_VALUE;
                            newValue = BasicValue.LONG_VALUE;
                            break;
                        case 98:
                        case 102:
                        case 106:
                        case 110:
                        case 114:
                            value3 = BasicValue.FLOAT_VALUE;
                            newValue = BasicValue.FLOAT_VALUE;
                            break;
                        case 99:
                        case 103:
                        case 107:
                        case 111:
                        case 115:
                            value3 = BasicValue.DOUBLE_VALUE;
                            newValue = BasicValue.DOUBLE_VALUE;
                            break;
                        default:
                            switch (opcode) {
                                case 120:
                                case 122:
                                case 124:
                                case 126:
                                case 128:
                                case 130:
                                    break;
                                case 121:
                                case 123:
                                case 125:
                                    value3 = BasicValue.LONG_VALUE;
                                    newValue = BasicValue.INT_VALUE;
                                    break;
                                case 127:
                                case 129:
                                case 131:
                                    break;
                                default:
                                    switch (opcode) {
                                        case 148:
                                            break;
                                        case 149:
                                        case 150:
                                            break;
                                        case 151:
                                        case 152:
                                            break;
                                        default:
                                            switch (opcode) {
                                                case 159:
                                                case 160:
                                                case 161:
                                                case 162:
                                                case 163:
                                                case 164:
                                                    break;
                                                case 165:
                                                case 166:
                                                    value3 = BasicValue.REFERENCE_VALUE;
                                                    newValue = BasicValue.REFERENCE_VALUE;
                                                    break;
                                                default:
                                                    throw new Error("Internal error.");
                                            }
                                    }
                            }
                    }
            }
        } else {
            FieldInsnNode fieldInsnNode = (FieldInsnNode) abstractInsnNode;
            Value newValue2 = newValue(Type.getObjectType(fieldInsnNode.owner));
            newValue = newValue(Type.getType(fieldInsnNode.desc));
            value3 = newValue2;
        }
        if (!isSubTypeOf(value, value3)) {
            throw new AnalyzerException("First argument", value3, value);
        }
        if (!isSubTypeOf(value2, newValue)) {
            throw new AnalyzerException("Second argument", newValue, value2);
        }
        if (abstractInsnNode.getOpcode() == 50) {
            return getElementValue(value);
        }
        return super.binaryOperation(abstractInsnNode, value, value2);
    }

    @Override // org.mockito.asm.tree.analysis.BasicInterpreter, org.mockito.asm.tree.analysis.Interpreter
    public Value ternaryOperation(AbstractInsnNode abstractInsnNode, Value value, Value value2, Value value3) throws AnalyzerException {
        Value newValue;
        Value value4;
        switch (abstractInsnNode.getOpcode()) {
            case 79:
                newValue = newValue(Type.getType("[I"));
                value4 = BasicValue.INT_VALUE;
                break;
            case 80:
                newValue = newValue(Type.getType("[J"));
                value4 = BasicValue.LONG_VALUE;
                break;
            case 81:
                newValue = newValue(Type.getType("[F"));
                value4 = BasicValue.FLOAT_VALUE;
                break;
            case 82:
                newValue = newValue(Type.getType("[D"));
                value4 = BasicValue.DOUBLE_VALUE;
                break;
            case 83:
                value4 = BasicValue.REFERENCE_VALUE;
                newValue = value;
                break;
            case 84:
                if (isSubTypeOf(value, newValue(Type.getType("[Z")))) {
                    newValue = newValue(Type.getType("[Z"));
                } else {
                    newValue = newValue(Type.getType("[B"));
                }
                value4 = BasicValue.INT_VALUE;
                break;
            case 85:
                newValue = newValue(Type.getType("[C"));
                value4 = BasicValue.INT_VALUE;
                break;
            case 86:
                newValue = newValue(Type.getType("[S"));
                value4 = BasicValue.INT_VALUE;
                break;
            default:
                throw new Error("Internal error.");
        }
        if (!isSubTypeOf(value, newValue)) {
            throw new AnalyzerException("First argument", "a " + newValue + " array reference", value);
        } else if (value2 != BasicValue.INT_VALUE) {
            throw new AnalyzerException("Second argument", BasicValue.INT_VALUE, value2);
        } else {
            if (isSubTypeOf(value3, value4)) {
                return null;
            }
            throw new AnalyzerException("Third argument", value4, value3);
        }
    }

    @Override // org.mockito.asm.tree.analysis.BasicInterpreter, org.mockito.asm.tree.analysis.Interpreter
    public Value naryOperation(AbstractInsnNode abstractInsnNode, List list) throws AnalyzerException {
        int i;
        int opcode = abstractInsnNode.getOpcode();
        int i2 = 0;
        if (opcode == 197) {
            while (i2 < list.size()) {
                if (list.get(i2) != BasicValue.INT_VALUE) {
                    throw new AnalyzerException(null, BasicValue.INT_VALUE, (Value) list.get(i2));
                }
                i2++;
            }
        } else {
            if (opcode != 184) {
                Type objectType = Type.getObjectType(((MethodInsnNode) abstractInsnNode).owner);
                if (!isSubTypeOf((Value) list.get(0), newValue(objectType))) {
                    throw new AnalyzerException("Method owner", newValue(objectType), (Value) list.get(0));
                }
                i = 1;
            } else {
                i = 0;
            }
            Type[] argumentTypes = Type.getArgumentTypes(((MethodInsnNode) abstractInsnNode).desc);
            while (i < list.size()) {
                int i3 = i2 + 1;
                Value newValue = newValue(argumentTypes[i2]);
                int i4 = i + 1;
                Value value = (Value) list.get(i);
                if (!isSubTypeOf(value, newValue)) {
                    throw new AnalyzerException("Argument " + i3, newValue, value);
                }
                i2 = i3;
                i = i4;
            }
        }
        return super.naryOperation(abstractInsnNode, list);
    }

    protected boolean isArrayValue(Value value) {
        return ((BasicValue) value).isReference();
    }

    protected Value getElementValue(Value value) throws AnalyzerException {
        return BasicValue.REFERENCE_VALUE;
    }
}