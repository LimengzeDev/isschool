package org.mockito.asm.tree;

import java.util.Map;
import org.mockito.asm.MethodVisitor;

public class MultiANewArrayInsnNode extends AbstractInsnNode {
    public String desc;
    public int dims;

    @Override // org.mockito.asm.tree.AbstractInsnNode
    public int getType() {
        return 12;
    }

    public MultiANewArrayInsnNode(String str, int i) {
        super(197);
        this.desc = str;
        this.dims = i;
    }

    @Override // org.mockito.asm.tree.AbstractInsnNode
    public void accept(MethodVisitor methodVisitor) {
        methodVisitor.visitMultiANewArrayInsn(this.desc, this.dims);
    }

    @Override // org.mockito.asm.tree.AbstractInsnNode
    public AbstractInsnNode clone(Map map) {
        return new MultiANewArrayInsnNode(this.desc, this.dims);
    }
}