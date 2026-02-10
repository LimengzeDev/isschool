package org.mockito.asm.tree;

import java.util.Map;
import org.mockito.asm.MethodVisitor;

public class LineNumberNode extends AbstractInsnNode {
    public int line;
    public LabelNode start;

    @Override // org.mockito.asm.tree.AbstractInsnNode
    public int getType() {
        return 14;
    }

    public LineNumberNode(int i, LabelNode labelNode) {
        super(-1);
        this.line = i;
        this.start = labelNode;
    }

    @Override // org.mockito.asm.tree.AbstractInsnNode
    public void accept(MethodVisitor methodVisitor) {
        methodVisitor.visitLineNumber(this.line, this.start.getLabel());
    }

    @Override // org.mockito.asm.tree.AbstractInsnNode
    public AbstractInsnNode clone(Map map) {
        return new LineNumberNode(this.line, clone(this.start, map));
    }
}