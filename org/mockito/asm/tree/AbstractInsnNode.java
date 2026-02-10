package org.mockito.asm.tree;

import java.util.List;
import java.util.Map;
import org.mockito.asm.MethodVisitor;

public abstract class AbstractInsnNode {
    public static final int FIELD_INSN = 4;
    public static final int FRAME = 13;
    public static final int IINC_INSN = 9;
    public static final int INSN = 0;
    public static final int INT_INSN = 1;
    public static final int JUMP_INSN = 6;
    public static final int LABEL = 7;
    public static final int LDC_INSN = 8;
    public static final int LINE = 14;
    public static final int LOOKUPSWITCH_INSN = 11;
    public static final int METHOD_INSN = 5;
    public static final int MULTIANEWARRAY_INSN = 12;
    public static final int TABLESWITCH_INSN = 10;
    public static final int TYPE_INSN = 3;
    public static final int VAR_INSN = 2;
    int index = -1;
    AbstractInsnNode next;
    protected int opcode;
    AbstractInsnNode prev;

    public abstract void accept(MethodVisitor methodVisitor);

    public abstract AbstractInsnNode clone(Map map);

    public abstract int getType();

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractInsnNode(int i) {
        this.opcode = i;
    }

    public int getOpcode() {
        return this.opcode;
    }

    public AbstractInsnNode getPrevious() {
        return this.prev;
    }

    public AbstractInsnNode getNext() {
        return this.next;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static LabelNode clone(LabelNode labelNode, Map map) {
        return (LabelNode) map.get(labelNode);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static LabelNode[] clone(List list, Map map) {
        int size = list.size();
        LabelNode[] labelNodeArr = new LabelNode[size];
        for (int i = 0; i < size; i++) {
            labelNodeArr[i] = (LabelNode) map.get(list.get(i));
        }
        return labelNodeArr;
    }
}