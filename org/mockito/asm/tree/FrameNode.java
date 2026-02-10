package org.mockito.asm.tree;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.mockito.asm.MethodVisitor;

public class FrameNode extends AbstractInsnNode {
    public List local;
    public List stack;
    public int type;

    @Override // org.mockito.asm.tree.AbstractInsnNode
    public int getType() {
        return 13;
    }

    private FrameNode() {
        super(-1);
    }

    public FrameNode(int i, int i2, Object[] objArr, int i3, Object[] objArr2) {
        super(-1);
        this.type = i;
        if (i == -1 || i == 0) {
            this.local = asList(i2, objArr);
            this.stack = asList(i3, objArr2);
        } else if (i == 1) {
            this.local = asList(i2, objArr);
        } else if (i == 2) {
            this.local = asList(i2, objArr);
        } else if (i != 4) {
        } else {
            this.stack = asList(1, objArr2);
        }
    }

    @Override // org.mockito.asm.tree.AbstractInsnNode
    public void accept(MethodVisitor methodVisitor) {
        int i = this.type;
        if (i == -1 || i == 0) {
            methodVisitor.visitFrame(i, this.local.size(), asArray(this.local), this.stack.size(), asArray(this.stack));
        } else if (i == 1) {
            methodVisitor.visitFrame(i, this.local.size(), asArray(this.local), 0, null);
        } else if (i == 2) {
            methodVisitor.visitFrame(i, this.local.size(), asArray(this.local), 0, null);
        } else if (i == 3) {
            methodVisitor.visitFrame(i, 0, null, 0, null);
        } else if (i != 4) {
        } else {
            methodVisitor.visitFrame(i, 0, null, 1, asArray(this.stack));
        }
    }

    @Override // org.mockito.asm.tree.AbstractInsnNode
    public AbstractInsnNode clone(Map map) {
        FrameNode frameNode = new FrameNode();
        frameNode.type = this.type;
        if (this.local != null) {
            frameNode.local = new ArrayList();
            for (int i = 0; i < this.local.size(); i++) {
                Object obj = this.local.get(i);
                if (obj instanceof LabelNode) {
                    obj = map.get(obj);
                }
                frameNode.local.add(obj);
            }
        }
        if (this.stack != null) {
            frameNode.stack = new ArrayList();
            for (int i2 = 0; i2 < this.stack.size(); i2++) {
                Object obj2 = this.stack.get(i2);
                if (obj2 instanceof LabelNode) {
                    obj2 = map.get(obj2);
                }
                frameNode.stack.add(obj2);
            }
        }
        return frameNode;
    }

    private static List asList(int i, Object[] objArr) {
        return Arrays.asList(objArr).subList(0, i);
    }

    private static Object[] asArray(List list) {
        int size = list.size();
        Object[] objArr = new Object[size];
        for (int i = 0; i < size; i++) {
            Object obj = list.get(i);
            if (obj instanceof LabelNode) {
                obj = ((LabelNode) obj).getLabel();
            }
            objArr[i] = obj;
        }
        return objArr;
    }
}