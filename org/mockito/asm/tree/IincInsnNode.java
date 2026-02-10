package org.mockito.asm.tree;

import java.util.Map;
import org.mockito.asm.MethodVisitor;

public class IincInsnNode extends AbstractInsnNode {
    public int incr;
    public int var;

    @Override // org.mockito.asm.tree.AbstractInsnNode
    public int getType() {
        return 9;
    }

    public IincInsnNode(int i, int i2) {
        super(132);
        this.var = i;
        this.incr = i2;
    }

    @Override // org.mockito.asm.tree.AbstractInsnNode
    public void accept(MethodVisitor methodVisitor) {
        methodVisitor.visitIincInsn(this.var, this.incr);
    }

    @Override // org.mockito.asm.tree.AbstractInsnNode
    public AbstractInsnNode clone(Map map) {
        return new IincInsnNode(this.var, this.incr);
    }
}