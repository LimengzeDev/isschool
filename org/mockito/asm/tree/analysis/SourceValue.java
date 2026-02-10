package org.mockito.asm.tree.analysis;

import java.util.Set;
import org.mockito.asm.tree.AbstractInsnNode;

public class SourceValue implements Value {
    public final Set insns;
    public final int size;

    public SourceValue(int i) {
        this(i, SmallSet.EMPTY_SET);
    }

    public SourceValue(int i, AbstractInsnNode abstractInsnNode) {
        this.size = i;
        this.insns = new SmallSet(abstractInsnNode, null);
    }

    public SourceValue(int i, Set set) {
        this.size = i;
        this.insns = set;
    }

    @Override // org.mockito.asm.tree.analysis.Value
    public int getSize() {
        return this.size;
    }

    public boolean equals(Object obj) {
        if (obj instanceof SourceValue) {
            SourceValue sourceValue = (SourceValue) obj;
            return this.size == sourceValue.size && this.insns.equals(sourceValue.insns);
        }
        return false;
    }

    public int hashCode() {
        return this.insns.hashCode();
    }
}