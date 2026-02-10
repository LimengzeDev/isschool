package org.mockito.asm.tree;

import java.util.Map;
import org.mockito.asm.MethodVisitor;

public class InsnNode extends AbstractInsnNode {
    @Override // org.mockito.asm.tree.AbstractInsnNode
    public int getType() {
        return 0;
    }

    public InsnNode(int i) {
        super(i);
    }

    @Override // org.mockito.asm.tree.AbstractInsnNode
    public void accept(MethodVisitor methodVisitor) {
        methodVisitor.visitInsn(this.opcode);
    }

    @Override // org.mockito.asm.tree.AbstractInsnNode
    public AbstractInsnNode clone(Map map) {
        return new InsnNode(this.opcode);
    }
}