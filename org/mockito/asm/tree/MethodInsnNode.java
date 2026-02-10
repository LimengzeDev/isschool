package org.mockito.asm.tree;

import java.util.Map;
import org.mockito.asm.MethodVisitor;

public class MethodInsnNode extends AbstractInsnNode {
    public String desc;
    public String name;
    public String owner;

    @Override // org.mockito.asm.tree.AbstractInsnNode
    public int getType() {
        return 5;
    }

    public MethodInsnNode(int i, String str, String str2, String str3) {
        super(i);
        this.owner = str;
        this.name = str2;
        this.desc = str3;
    }

    public void setOpcode(int i) {
        this.opcode = i;
    }

    @Override // org.mockito.asm.tree.AbstractInsnNode
    public void accept(MethodVisitor methodVisitor) {
        methodVisitor.visitMethodInsn(this.opcode, this.owner, this.name, this.desc);
    }

    @Override // org.mockito.asm.tree.AbstractInsnNode
    public AbstractInsnNode clone(Map map) {
        return new MethodInsnNode(this.opcode, this.owner, this.name, this.desc);
    }
}