package org.mockito.asm.tree.analysis;

import java.util.ArrayList;
import java.util.List;
import org.mockito.asm.tree.JumpInsnNode;
import org.mockito.asm.tree.LabelNode;

class Subroutine {
    boolean[] access;
    List callers;
    LabelNode start;

    private Subroutine() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Subroutine(LabelNode labelNode, int i, JumpInsnNode jumpInsnNode) {
        this.start = labelNode;
        this.access = new boolean[i];
        ArrayList arrayList = new ArrayList();
        this.callers = arrayList;
        arrayList.add(jumpInsnNode);
    }

    public Subroutine copy() {
        Subroutine subroutine = new Subroutine();
        subroutine.start = this.start;
        boolean[] zArr = new boolean[this.access.length];
        subroutine.access = zArr;
        boolean[] zArr2 = this.access;
        System.arraycopy(zArr2, 0, zArr, 0, zArr2.length);
        subroutine.callers = new ArrayList(this.callers);
        return subroutine;
    }

    public boolean merge(Subroutine subroutine) throws AnalyzerException {
        int i = 0;
        boolean z = false;
        while (true) {
            boolean[] zArr = this.access;
            if (i >= zArr.length) {
                break;
            }
            if (subroutine.access[i] && !zArr[i]) {
                zArr[i] = true;
                z = true;
            }
            i++;
        }
        if (subroutine.start == this.start) {
            for (int i2 = 0; i2 < subroutine.callers.size(); i2++) {
                Object obj = subroutine.callers.get(i2);
                if (!this.callers.contains(obj)) {
                    this.callers.add(obj);
                    z = true;
                }
            }
        }
        return z;
    }
}