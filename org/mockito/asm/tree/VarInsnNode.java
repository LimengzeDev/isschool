package org.mockito.asm.tree;

import java.util.Map;
import org.mockito.asm.MethodVisitor;

public class VarInsnNode extends AbstractInsnNode {
    public int var;

    @Override // org.mockito.asm.tree.AbstractInsnNode
    public int getType() {
        return 2;
    }

    public VarInsnNode(int i, int i2) {
        super(i);
        this.var = i2;
    }

    public void setOpcode(int i) {
        this.opcode = i;
    }

    @Override // org.mockito.asm.tree.AbstractInsnNode
    public void accept(MethodVisitor methodVisitor) {
        methodVisitor.visitVarInsn(this.opcode, this.var);
    }

    @Override // org.mockito.asm.tree.AbstractInsnNode
    public AbstractInsnNode clone(Map map) {
        return new VarInsnNode(this.opcode, this.var);
    }
}