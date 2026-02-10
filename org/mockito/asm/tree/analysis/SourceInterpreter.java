package org.mockito.asm.tree.analysis;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.mockito.asm.Opcodes;
import org.mockito.asm.Type;
import org.mockito.asm.tree.AbstractInsnNode;
import org.mockito.asm.tree.FieldInsnNode;
import org.mockito.asm.tree.LdcInsnNode;
import org.mockito.asm.tree.MethodInsnNode;

public class SourceInterpreter implements Opcodes, Interpreter {
    @Override // org.mockito.asm.tree.analysis.Interpreter
    public Value newValue(Type type) {
        return new SourceValue(type == null ? 1 : type.getSize());
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0038, code lost:
        if ((r0 instanceof java.lang.Double) == false) goto L14;
     */
    @Override // org.mockito.asm.tree.analysis.Interpreter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Value newOperation(AbstractInsnNode abstractInsnNode) {
        int opcode = abstractInsnNode.getOpcode();
        int i = 1;
        if (opcode != 9 && opcode != 10 && opcode != 14 && opcode != 15) {
            if (opcode == 18) {
                Object obj = ((LdcInsnNode) abstractInsnNode).cst;
                if (!(obj instanceof Long)) {
                }
            } else if (opcode == 178) {
                i = Type.getType(((FieldInsnNode) abstractInsnNode).desc).getSize();
            }
            return new SourceValue(i, abstractInsnNode);
        }
        i = 2;
        return new SourceValue(i, abstractInsnNode);
    }

    @Override // org.mockito.asm.tree.analysis.Interpreter
    public Value copyOperation(AbstractInsnNode abstractInsnNode, Value value) {
        return new SourceValue(value.getSize(), abstractInsnNode);
    }

    @Override // org.mockito.asm.tree.analysis.Interpreter
    public Value unaryOperation(AbstractInsnNode abstractInsnNode, Value value) {
        int i;
        int opcode = abstractInsnNode.getOpcode();
        if (opcode != 117 && opcode != 119 && opcode != 133 && opcode != 135 && opcode != 138 && opcode != 143) {
            if (opcode == 180) {
                i = Type.getType(((FieldInsnNode) abstractInsnNode).desc).getSize();
            } else if (opcode != 140 && opcode != 141) {
                i = 1;
            }
            return new SourceValue(i, abstractInsnNode);
        }
        i = 2;
        return new SourceValue(i, abstractInsnNode);
    }

    @Override // org.mockito.asm.tree.analysis.Interpreter
    public Value binaryOperation(AbstractInsnNode abstractInsnNode, Value value, Value value2) {
        int i;
        switch (abstractInsnNode.getOpcode()) {
            case 47:
            case 49:
            case 97:
            case 99:
            case 101:
            case 103:
            case 105:
            case 107:
            case 109:
            case 111:
            case 113:
            case 115:
            case 121:
            case 123:
            case 125:
            case 127:
            case 129:
            case 131:
                i = 2;
                break;
            default:
                i = 1;
                break;
        }
        return new SourceValue(i, abstractInsnNode);
    }

    @Override // org.mockito.asm.tree.analysis.Interpreter
    public Value ternaryOperation(AbstractInsnNode abstractInsnNode, Value value, Value value2, Value value3) {
        return new SourceValue(1, abstractInsnNode);
    }

    @Override // org.mockito.asm.tree.analysis.Interpreter
    public Value naryOperation(AbstractInsnNode abstractInsnNode, List list) {
        return new SourceValue(abstractInsnNode.getOpcode() == 197 ? 1 : Type.getReturnType(((MethodInsnNode) abstractInsnNode).desc).getSize(), abstractInsnNode);
    }

    @Override // org.mockito.asm.tree.analysis.Interpreter
    public Value merge(Value value, Value value2) {
        SourceValue sourceValue = (SourceValue) value;
        SourceValue sourceValue2 = (SourceValue) value2;
        if ((sourceValue.insns instanceof SmallSet) && (sourceValue2.insns instanceof SmallSet)) {
            Set union = ((SmallSet) sourceValue.insns).union((SmallSet) sourceValue2.insns);
            return (union == sourceValue.insns && sourceValue.size == sourceValue2.size) ? value : new SourceValue(Math.min(sourceValue.size, sourceValue2.size), union);
        } else if (sourceValue.size == sourceValue2.size && sourceValue.insns.containsAll(sourceValue2.insns)) {
            return value;
        } else {
            HashSet hashSet = new HashSet();
            hashSet.addAll(sourceValue.insns);
            hashSet.addAll(sourceValue2.insns);
            return new SourceValue(Math.min(sourceValue.size, sourceValue2.size), hashSet);
        }
    }
}