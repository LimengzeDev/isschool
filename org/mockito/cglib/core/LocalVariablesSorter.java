package org.mockito.cglib.core;

import org.mockito.asm.Label;
import org.mockito.asm.MethodAdapter;
import org.mockito.asm.MethodVisitor;
import org.mockito.asm.Type;

public class LocalVariablesSorter extends MethodAdapter {
    protected final int firstLocal;
    private final State state;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class State {
        int[] mapping;
        int nextLocal;

        private State() {
            this.mapping = new int[40];
        }
    }

    public LocalVariablesSorter(int i, String str, MethodVisitor methodVisitor) {
        super(methodVisitor);
        State state = new State();
        this.state = state;
        Type[] argumentTypes = Type.getArgumentTypes(str);
        state.nextLocal = (i & 8) != 0 ? 0 : 1;
        for (Type type : argumentTypes) {
            this.state.nextLocal += type.getSize();
        }
        this.firstLocal = this.state.nextLocal;
    }

    public LocalVariablesSorter(LocalVariablesSorter localVariablesSorter) {
        super(localVariablesSorter.mv);
        this.state = localVariablesSorter.state;
        this.firstLocal = localVariablesSorter.firstLocal;
    }

    @Override // org.mockito.asm.MethodAdapter, org.mockito.asm.MethodVisitor
    public void visitVarInsn(int i, int i2) {
        this.mv.visitVarInsn(i, remap(i2, (i == 22 || i == 24 || i == 55 || i == 57) ? 2 : 1));
    }

    @Override // org.mockito.asm.MethodAdapter, org.mockito.asm.MethodVisitor
    public void visitIincInsn(int i, int i2) {
        this.mv.visitIincInsn(remap(i, 1), i2);
    }

    @Override // org.mockito.asm.MethodAdapter, org.mockito.asm.MethodVisitor
    public void visitMaxs(int i, int i2) {
        this.mv.visitMaxs(i, this.state.nextLocal);
    }

    @Override // org.mockito.asm.MethodAdapter, org.mockito.asm.MethodVisitor
    public void visitLocalVariable(String str, String str2, String str3, Label label, Label label2, int i) {
        this.mv.visitLocalVariable(str, str2, str3, label, label2, remap(i));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int newLocal(int i) {
        int i2 = this.state.nextLocal;
        this.state.nextLocal += i;
        return i2;
    }

    private int remap(int i, int i2) {
        if (i < this.firstLocal) {
            return i;
        }
        int i3 = ((i * 2) + i2) - 1;
        int length = this.state.mapping.length;
        if (i3 >= length) {
            int[] iArr = new int[Math.max(length * 2, i3 + 1)];
            System.arraycopy(this.state.mapping, 0, iArr, 0, length);
            this.state.mapping = iArr;
        }
        int i4 = this.state.mapping[i3];
        if (i4 == 0) {
            i4 = this.state.nextLocal + 1;
            this.state.mapping[i3] = i4;
            this.state.nextLocal += i2;
        }
        return i4 - 1;
    }

    private int remap(int i) {
        if (i < this.firstLocal) {
            return i;
        }
        int i2 = i * 2;
        int i3 = i2 < this.state.mapping.length ? this.state.mapping[i2] : 0;
        if (i3 == 0) {
            int i4 = i2 + 1;
            i3 = i4 < this.state.mapping.length ? this.state.mapping[i4] : 0;
        }
        if (i3 != 0) {
            return i3 - 1;
        }
        throw new IllegalStateException("Unknown local variable " + i);
    }
}