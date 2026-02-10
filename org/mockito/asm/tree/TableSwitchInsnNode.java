package org.mockito.asm.tree;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.mockito.asm.Label;
import org.mockito.asm.MethodVisitor;

public class TableSwitchInsnNode extends AbstractInsnNode {
    public LabelNode dflt;
    public List labels;
    public int max;
    public int min;

    @Override // org.mockito.asm.tree.AbstractInsnNode
    public int getType() {
        return 10;
    }

    public TableSwitchInsnNode(int i, int i2, LabelNode labelNode, LabelNode[] labelNodeArr) {
        super(170);
        this.min = i;
        this.max = i2;
        this.dflt = labelNode;
        ArrayList arrayList = new ArrayList();
        this.labels = arrayList;
        if (labelNodeArr != null) {
            arrayList.addAll(Arrays.asList(labelNodeArr));
        }
    }

    @Override // org.mockito.asm.tree.AbstractInsnNode
    public void accept(MethodVisitor methodVisitor) {
        int size = this.labels.size();
        Label[] labelArr = new Label[size];
        for (int i = 0; i < size; i++) {
            labelArr[i] = ((LabelNode) this.labels.get(i)).getLabel();
        }
        methodVisitor.visitTableSwitchInsn(this.min, this.max, this.dflt.getLabel(), labelArr);
    }

    @Override // org.mockito.asm.tree.AbstractInsnNode
    public AbstractInsnNode clone(Map map) {
        return new TableSwitchInsnNode(this.min, this.max, clone(this.dflt, map), clone(this.labels, map));
    }
}