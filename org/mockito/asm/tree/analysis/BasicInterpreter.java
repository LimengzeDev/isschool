package org.mockito.asm.tree.analysis;

import java.util.List;
import org.mockito.asm.Opcodes;
import org.mockito.asm.Type;
import org.mockito.asm.tree.AbstractInsnNode;
import org.mockito.asm.tree.FieldInsnNode;
import org.mockito.asm.tree.IntInsnNode;
import org.mockito.asm.tree.LdcInsnNode;
import org.mockito.asm.tree.MethodInsnNode;
import org.mockito.asm.tree.MultiANewArrayInsnNode;
import org.mockito.asm.tree.TypeInsnNode;

public class BasicInterpreter implements Opcodes, Interpreter {
    @Override // org.mockito.asm.tree.analysis.Interpreter
    public Value copyOperation(AbstractInsnNode abstractInsnNode, Value value) throws AnalyzerException {
        return value;
    }

    @Override // org.mockito.asm.tree.analysis.Interpreter
    public Value ternaryOperation(AbstractInsnNode abstractInsnNode, Value value, Value value2, Value value3) throws AnalyzerException {
        return null;
    }

    @Override // org.mockito.asm.tree.analysis.Interpreter
    public Value newValue(Type type) {
        if (type == null) {
            return BasicValue.UNINITIALIZED_VALUE;
        }
        switch (type.getSort()) {
            case 0:
                return null;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return BasicValue.INT_VALUE;
            case 6:
                return BasicValue.FLOAT_VALUE;
            case 7:
                return BasicValue.LONG_VALUE;
            case 8:
                return BasicValue.DOUBLE_VALUE;
            case 9:
            case 10:
                return BasicValue.REFERENCE_VALUE;
            default:
                throw new Error("Internal error");
        }
    }

    @Override // org.mockito.asm.tree.analysis.Interpreter
    public Value newOperation(AbstractInsnNode abstractInsnNode) {
        int opcode = abstractInsnNode.getOpcode();
        if (opcode != 168) {
            if (opcode != 178) {
                if (opcode != 187) {
                    switch (opcode) {
                        case 1:
                            return newValue(Type.getObjectType("null"));
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                            return BasicValue.INT_VALUE;
                        case 9:
                        case 10:
                            return BasicValue.LONG_VALUE;
                        case 11:
                        case 12:
                        case 13:
                            return BasicValue.FLOAT_VALUE;
                        case 14:
                        case 15:
                            return BasicValue.DOUBLE_VALUE;
                        case 16:
                        case 17:
                            return BasicValue.INT_VALUE;
                        case 18:
                            Object obj = ((LdcInsnNode) abstractInsnNode).cst;
                            if (obj instanceof Integer) {
                                return BasicValue.INT_VALUE;
                            }
                            if (obj instanceof Float) {
                                return BasicValue.FLOAT_VALUE;
                            }
                            if (obj instanceof Long) {
                                return BasicValue.LONG_VALUE;
                            }
                            if (obj instanceof Double) {
                                return BasicValue.DOUBLE_VALUE;
                            }
                            if (obj instanceof Type) {
                                return newValue(Type.getObjectType("java/lang/Class"));
                            }
                            return newValue(Type.getType(obj.getClass()));
                        default:
                            throw new Error("Internal error.");
                    }
                }
                return newValue(Type.getObjectType(((TypeInsnNode) abstractInsnNode).desc));
            }
            return newValue(Type.getType(((FieldInsnNode) abstractInsnNode).desc));
        }
        return BasicValue.RETURNADDRESS_VALUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d2  */
    @Override // org.mockito.asm.tree.analysis.Interpreter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Value unaryOperation(AbstractInsnNode abstractInsnNode, Value value) throws AnalyzerException {
        int opcode = abstractInsnNode.getOpcode();
        if (opcode != 179) {
            if (opcode != 180) {
                if (opcode != 198 && opcode != 199) {
                    switch (opcode) {
                        case 116:
                            return BasicValue.INT_VALUE;
                        case 117:
                            return BasicValue.LONG_VALUE;
                        case 118:
                            return BasicValue.FLOAT_VALUE;
                        case 119:
                            return BasicValue.DOUBLE_VALUE;
                        default:
                            switch (opcode) {
                                case 132:
                                case 136:
                                case 139:
                                case 142:
                                case 145:
                                case 146:
                                case 147:
                                    break;
                                case 133:
                                case 140:
                                case 143:
                                    break;
                                case 134:
                                case 137:
                                case 144:
                                    break;
                                case 135:
                                case 138:
                                case 141:
                                    break;
                                default:
                                    switch (opcode) {
                                        case 153:
                                        case 154:
                                        case 155:
                                        case 156:
                                        case 157:
                                        case 158:
                                            break;
                                        default:
                                            switch (opcode) {
                                                case 170:
                                                case 171:
                                                case 172:
                                                case 173:
                                                case 174:
                                                case 175:
                                                case 176:
                                                    break;
                                                default:
                                                    switch (opcode) {
                                                        case 188:
                                                            switch (((IntInsnNode) abstractInsnNode).operand) {
                                                                case 4:
                                                                    return newValue(Type.getType("[Z"));
                                                                case 5:
                                                                    return newValue(Type.getType("[C"));
                                                                case 6:
                                                                    return newValue(Type.getType("[F"));
                                                                case 7:
                                                                    return newValue(Type.getType("[D"));
                                                                case 8:
                                                                    return newValue(Type.getType("[B"));
                                                                case 9:
                                                                    return newValue(Type.getType("[S"));
                                                                case 10:
                                                                    return newValue(Type.getType("[I"));
                                                                case 11:
                                                                    return newValue(Type.getType("[J"));
                                                                default:
                                                                    throw new AnalyzerException("Invalid array type");
                                                            }
                                                        case 189:
                                                            String str = ((TypeInsnNode) abstractInsnNode).desc;
                                                            return newValue(Type.getType("[" + Type.getObjectType(str)));
                                                        case 190:
                                                            return BasicValue.INT_VALUE;
                                                        case 191:
                                                            return null;
                                                        case 192:
                                                            return newValue(Type.getObjectType(((TypeInsnNode) abstractInsnNode).desc));
                                                        case 193:
                                                            return BasicValue.INT_VALUE;
                                                        case 194:
                                                        case 195:
                                                            break;
                                                        default:
                                                            throw new Error("Internal error.");
                                                    }
                                            }
                                    }
                            }
                    }
                }
                return null;
            }
            return newValue(Type.getType(((FieldInsnNode) abstractInsnNode).desc));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x002e  */
    @Override // org.mockito.asm.tree.analysis.Interpreter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Value binaryOperation(AbstractInsnNode abstractInsnNode, Value value, Value value2) throws AnalyzerException {
        int opcode = abstractInsnNode.getOpcode();
        if (opcode != 181) {
            switch (opcode) {
                case 46:
                case 51:
                case 52:
                case 53:
                    return BasicValue.INT_VALUE;
                case 47:
                    return BasicValue.LONG_VALUE;
                case 48:
                    return BasicValue.FLOAT_VALUE;
                case 49:
                    return BasicValue.DOUBLE_VALUE;
                case 50:
                    return BasicValue.REFERENCE_VALUE;
                default:
                    switch (opcode) {
                        case 96:
                        case 100:
                        case 104:
                        case 108:
                        case 112:
                            break;
                        case 97:
                        case 101:
                        case 105:
                        case 109:
                        case 113:
                            break;
                        case 98:
                        case 102:
                        case 106:
                        case 110:
                        case 114:
                            break;
                        case 99:
                        case 103:
                        case 107:
                        case 111:
                        case 115:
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
                                case 127:
                                case 129:
                                case 131:
                                    break;
                                default:
                                    switch (opcode) {
                                        case 148:
                                        case 149:
                                        case 150:
                                        case 151:
                                        case 152:
                                            return BasicValue.INT_VALUE;
                                        default:
                                            switch (opcode) {
                                                case 159:
                                                case 160:
                                                case 161:
                                                case 162:
                                                case 163:
                                                case 164:
                                                case 165:
                                                case 166:
                                                    return null;
                                                default:
                                                    throw new Error("Internal error.");
                                            }
                                    }
                            }
                    }
            }
        } else {
            return null;
        }
    }

    @Override // org.mockito.asm.tree.analysis.Interpreter
    public Value naryOperation(AbstractInsnNode abstractInsnNode, List list) throws AnalyzerException {
        if (abstractInsnNode.getOpcode() == 197) {
            return newValue(Type.getType(((MultiANewArrayInsnNode) abstractInsnNode).desc));
        }
        return newValue(Type.getReturnType(((MethodInsnNode) abstractInsnNode).desc));
    }

    @Override // org.mockito.asm.tree.analysis.Interpreter
    public Value merge(Value value, Value value2) {
        return !value.equals(value2) ? BasicValue.UNINITIALIZED_VALUE : value;
    }
}