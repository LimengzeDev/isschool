package org.mockito.asm.tree.analysis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.mockito.asm.Opcodes;
import org.mockito.asm.Type;
import org.mockito.asm.tree.AbstractInsnNode;
import org.mockito.asm.tree.IincInsnNode;
import org.mockito.asm.tree.InsnList;
import org.mockito.asm.tree.JumpInsnNode;
import org.mockito.asm.tree.LabelNode;
import org.mockito.asm.tree.LookupSwitchInsnNode;
import org.mockito.asm.tree.MethodNode;
import org.mockito.asm.tree.TableSwitchInsnNode;
import org.mockito.asm.tree.TryCatchBlockNode;
import org.mockito.asm.tree.VarInsnNode;

public class Analyzer implements Opcodes {
    private Frame[] frames;
    private List[] handlers;
    private InsnList insns;
    private final Interpreter interpreter;
    private int n;
    private int[] queue;
    private boolean[] queued;
    private Subroutine[] subroutines;

    /* renamed from: top  reason: collision with root package name */
    private int f1081top;

    protected void newControlFlowEdge(int i, int i2) {
    }

    protected boolean newControlFlowExceptionEdge(int i, int i2) {
        return true;
    }

    public Analyzer(Interpreter interpreter) {
        this.interpreter = interpreter;
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x0276, code lost:
        throw new org.mockito.asm.tree.analysis.AnalyzerException("RET instruction outside of a sub routine");
     */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0318 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Frame[] analyze(String str, MethodNode methodNode) throws AnalyzerException {
        int i;
        Frame frame;
        List list;
        Type objectType;
        Subroutine subroutine;
        Subroutine subroutine2;
        Frame frame2;
        MethodNode methodNode2 = methodNode;
        boolean z = false;
        if ((methodNode2.access & 1280) != 0) {
            Frame[] frameArr = new Frame[0];
            this.frames = frameArr;
            return frameArr;
        }
        this.n = methodNode2.instructions.size();
        this.insns = methodNode2.instructions;
        int i2 = this.n;
        this.handlers = new List[i2];
        this.frames = new Frame[i2];
        this.subroutines = new Subroutine[i2];
        this.queued = new boolean[i2];
        this.queue = new int[i2];
        this.f1081top = 0;
        for (int i3 = 0; i3 < methodNode2.tryCatchBlocks.size(); i3++) {
            TryCatchBlockNode tryCatchBlockNode = (TryCatchBlockNode) methodNode2.tryCatchBlocks.get(i3);
            int indexOf = this.insns.indexOf(tryCatchBlockNode.end);
            for (int indexOf2 = this.insns.indexOf(tryCatchBlockNode.start); indexOf2 < indexOf; indexOf2++) {
                List list2 = this.handlers[indexOf2];
                if (list2 == null) {
                    list2 = new ArrayList();
                    this.handlers[indexOf2] = list2;
                }
                list2.add(tryCatchBlockNode);
            }
        }
        Subroutine subroutine3 = null;
        Subroutine subroutine4 = new Subroutine(null, methodNode2.maxLocals, null);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        findSubroutine(0, subroutine4, arrayList);
        while (!arrayList.isEmpty()) {
            JumpInsnNode jumpInsnNode = (JumpInsnNode) arrayList.remove(0);
            Subroutine subroutine5 = (Subroutine) hashMap.get(jumpInsnNode.label);
            if (subroutine5 == null) {
                Subroutine subroutine6 = new Subroutine(jumpInsnNode.label, methodNode2.maxLocals, jumpInsnNode);
                hashMap.put(jumpInsnNode.label, subroutine6);
                findSubroutine(this.insns.indexOf(jumpInsnNode.label), subroutine6, arrayList);
            } else {
                subroutine5.callers.add(jumpInsnNode);
            }
        }
        for (int i4 = 0; i4 < this.n; i4++) {
            Subroutine[] subroutineArr = this.subroutines;
            if (subroutineArr[i4] != null && subroutineArr[i4].start == null) {
                this.subroutines[i4] = null;
            }
        }
        Frame newFrame = newFrame(methodNode2.maxLocals, methodNode2.maxStack);
        Frame newFrame2 = newFrame(methodNode2.maxLocals, methodNode2.maxStack);
        Type[] argumentTypes = Type.getArgumentTypes(methodNode2.desc);
        if ((methodNode2.access & 8) == 0) {
            newFrame.setLocal(0, this.interpreter.newValue(Type.getObjectType(str)));
            i = 1;
        } else {
            i = 0;
        }
        for (int i5 = 0; i5 < argumentTypes.length; i5++) {
            int i6 = i + 1;
            newFrame.setLocal(i, this.interpreter.newValue(argumentTypes[i5]));
            if (argumentTypes[i5].getSize() == 2) {
                i = i6 + 1;
                newFrame.setLocal(i6, this.interpreter.newValue(null));
            } else {
                i = i6;
            }
        }
        while (i < methodNode2.maxLocals) {
            newFrame.setLocal(i, this.interpreter.newValue(null));
            i++;
        }
        merge(0, newFrame, null);
        while (true) {
            int i7 = this.f1081top;
            if (i7 > 0) {
                int[] iArr = this.queue;
                int i8 = i7 - 1;
                this.f1081top = i8;
                int i9 = iArr[i8];
                Frame frame3 = this.frames[i9];
                Subroutine subroutine7 = this.subroutines[i9];
                this.queued[i9] = z;
                try {
                    AbstractInsnNode abstractInsnNode = methodNode2.instructions.get(i9);
                    int opcode = abstractInsnNode.getOpcode();
                    int type = abstractInsnNode.getType();
                    if (type != 7 && type != 14 && type != 13) {
                        newFrame.init(frame3).execute(abstractInsnNode, this.interpreter);
                        Subroutine copy = subroutine7 == null ? subroutine3 : subroutine7.copy();
                        if (abstractInsnNode instanceof JumpInsnNode) {
                            JumpInsnNode jumpInsnNode2 = (JumpInsnNode) abstractInsnNode;
                            if (opcode != 167 && opcode != 168) {
                                int i10 = i9 + 1;
                                merge(i10, newFrame, copy);
                                newControlFlowEdge(i9, i10);
                            }
                            int indexOf3 = this.insns.indexOf(jumpInsnNode2.label);
                            if (opcode == 168) {
                                merge(indexOf3, newFrame, new Subroutine(jumpInsnNode2.label, methodNode2.maxLocals, jumpInsnNode2));
                            } else {
                                merge(indexOf3, newFrame, copy);
                            }
                            newControlFlowEdge(i9, indexOf3);
                        } else if (abstractInsnNode instanceof LookupSwitchInsnNode) {
                            LookupSwitchInsnNode lookupSwitchInsnNode = (LookupSwitchInsnNode) abstractInsnNode;
                            int indexOf4 = this.insns.indexOf(lookupSwitchInsnNode.dflt);
                            merge(indexOf4, newFrame, copy);
                            newControlFlowEdge(i9, indexOf4);
                            for (int i11 = 0; i11 < lookupSwitchInsnNode.labels.size(); i11++) {
                                int indexOf5 = this.insns.indexOf((LabelNode) lookupSwitchInsnNode.labels.get(i11));
                                merge(indexOf5, newFrame, copy);
                                newControlFlowEdge(i9, indexOf5);
                            }
                        } else if (abstractInsnNode instanceof TableSwitchInsnNode) {
                            TableSwitchInsnNode tableSwitchInsnNode = (TableSwitchInsnNode) abstractInsnNode;
                            int indexOf6 = this.insns.indexOf(tableSwitchInsnNode.dflt);
                            merge(indexOf6, newFrame, copy);
                            newControlFlowEdge(i9, indexOf6);
                            for (int i12 = 0; i12 < tableSwitchInsnNode.labels.size(); i12++) {
                                int indexOf7 = this.insns.indexOf((LabelNode) tableSwitchInsnNode.labels.get(i12));
                                merge(indexOf7, newFrame, copy);
                                newControlFlowEdge(i9, indexOf7);
                            }
                        } else if (opcode != 169) {
                            subroutine = copy;
                            frame = frame3;
                            if (opcode != 191 && (opcode < 172 || opcode > 177)) {
                                if (subroutine != null) {
                                    if (abstractInsnNode instanceof VarInsnNode) {
                                        int i13 = ((VarInsnNode) abstractInsnNode).var;
                                        subroutine.access[i13] = true;
                                        if (opcode == 22 || opcode == 24 || opcode == 55 || opcode == 57) {
                                            subroutine.access[i13 + 1] = true;
                                        }
                                    } else if (abstractInsnNode instanceof IincInsnNode) {
                                        subroutine.access[((IincInsnNode) abstractInsnNode).var] = true;
                                        int i14 = i9 + 1;
                                        merge(i14, newFrame, subroutine);
                                        newControlFlowEdge(i9, i14);
                                        subroutine7 = subroutine;
                                        list = this.handlers[i9];
                                        if (list != null) {
                                            for (int i15 = 0; i15 < list.size(); i15++) {
                                                TryCatchBlockNode tryCatchBlockNode2 = (TryCatchBlockNode) list.get(i15);
                                                if (tryCatchBlockNode2.type == null) {
                                                    objectType = Type.getObjectType("java/lang/Throwable");
                                                } else {
                                                    objectType = Type.getObjectType(tryCatchBlockNode2.type);
                                                }
                                                int indexOf8 = this.insns.indexOf(tryCatchBlockNode2.handler);
                                                if (newControlFlowExceptionEdge(i9, indexOf8)) {
                                                    newFrame2.init(frame);
                                                    newFrame2.clearStack();
                                                    newFrame2.push(this.interpreter.newValue(objectType));
                                                    merge(indexOf8, newFrame2, subroutine7);
                                                }
                                            }
                                        }
                                        methodNode2 = methodNode;
                                        z = false;
                                        subroutine3 = null;
                                    }
                                }
                                int i142 = i9 + 1;
                                merge(i142, newFrame, subroutine);
                                newControlFlowEdge(i9, i142);
                                subroutine7 = subroutine;
                                list = this.handlers[i9];
                                if (list != null) {
                                }
                                methodNode2 = methodNode;
                                z = false;
                                subroutine3 = null;
                            }
                            subroutine7 = subroutine;
                            list = this.handlers[i9];
                            if (list != null) {
                            }
                            methodNode2 = methodNode;
                            z = false;
                            subroutine3 = null;
                        } else if (copy == null) {
                            break;
                        } else {
                            int i16 = 0;
                            while (i16 < copy.callers.size()) {
                                int indexOf9 = this.insns.indexOf((AbstractInsnNode) copy.callers.get(i16));
                                Frame[] frameArr2 = this.frames;
                                if (frameArr2[indexOf9] != null) {
                                    int i17 = indexOf9 + 1;
                                    subroutine2 = copy;
                                    frame2 = frame3;
                                    merge(i17, frameArr2[indexOf9], newFrame, this.subroutines[indexOf9], copy.access);
                                    newControlFlowEdge(i9, i17);
                                } else {
                                    subroutine2 = copy;
                                    frame2 = frame3;
                                }
                                i16++;
                                frame3 = frame2;
                                copy = subroutine2;
                            }
                        }
                        subroutine = copy;
                        frame = frame3;
                        subroutine7 = subroutine;
                        list = this.handlers[i9];
                        if (list != null) {
                        }
                        methodNode2 = methodNode;
                        z = false;
                        subroutine3 = null;
                    }
                    frame = frame3;
                    int i18 = i9 + 1;
                    merge(i18, frame, subroutine7);
                    newControlFlowEdge(i9, i18);
                    list = this.handlers[i9];
                    if (list != null) {
                    }
                    methodNode2 = methodNode;
                    z = false;
                    subroutine3 = null;
                } catch (AnalyzerException e) {
                    throw new AnalyzerException("Error at instruction " + i9 + ": " + e.getMessage(), e);
                } catch (Exception e2) {
                    throw new AnalyzerException("Error at instruction " + i9 + ": " + e2.getMessage(), e2);
                }
            } else {
                return this.frames;
            }
        }
    }

    private void findSubroutine(int i, Subroutine subroutine, List list) throws AnalyzerException {
        while (i >= 0 && i < this.n) {
            Subroutine[] subroutineArr = this.subroutines;
            if (subroutineArr[i] != null) {
                return;
            }
            subroutineArr[i] = subroutine.copy();
            AbstractInsnNode abstractInsnNode = this.insns.get(i);
            if (abstractInsnNode instanceof JumpInsnNode) {
                if (abstractInsnNode.getOpcode() == 168) {
                    list.add(abstractInsnNode);
                } else {
                    findSubroutine(this.insns.indexOf(((JumpInsnNode) abstractInsnNode).label), subroutine, list);
                }
            } else if (abstractInsnNode instanceof TableSwitchInsnNode) {
                TableSwitchInsnNode tableSwitchInsnNode = (TableSwitchInsnNode) abstractInsnNode;
                findSubroutine(this.insns.indexOf(tableSwitchInsnNode.dflt), subroutine, list);
                for (int size = tableSwitchInsnNode.labels.size() - 1; size >= 0; size--) {
                    findSubroutine(this.insns.indexOf((LabelNode) tableSwitchInsnNode.labels.get(size)), subroutine, list);
                }
            } else if (abstractInsnNode instanceof LookupSwitchInsnNode) {
                LookupSwitchInsnNode lookupSwitchInsnNode = (LookupSwitchInsnNode) abstractInsnNode;
                findSubroutine(this.insns.indexOf(lookupSwitchInsnNode.dflt), subroutine, list);
                for (int size2 = lookupSwitchInsnNode.labels.size() - 1; size2 >= 0; size2--) {
                    findSubroutine(this.insns.indexOf((LabelNode) lookupSwitchInsnNode.labels.get(size2)), subroutine, list);
                }
            }
            List list2 = this.handlers[i];
            if (list2 != null) {
                for (int i2 = 0; i2 < list2.size(); i2++) {
                    findSubroutine(this.insns.indexOf(((TryCatchBlockNode) list2.get(i2)).handler), subroutine, list);
                }
            }
            int opcode = abstractInsnNode.getOpcode();
            if (opcode == 167 || opcode == 191) {
                return;
            }
            switch (opcode) {
                case 169:
                case 170:
                case 171:
                case 172:
                case 173:
                case 174:
                case 175:
                case 176:
                case 177:
                    return;
                default:
                    i++;
            }
        }
        throw new AnalyzerException("Execution can fall off end of the code");
    }

    public Frame[] getFrames() {
        return this.frames;
    }

    public List getHandlers(int i) {
        return this.handlers[i];
    }

    protected Frame newFrame(int i, int i2) {
        return new Frame(i, i2);
    }

    protected Frame newFrame(Frame frame) {
        return new Frame(frame);
    }

    private void merge(int i, Frame frame, Subroutine subroutine) throws AnalyzerException {
        boolean merge;
        Frame[] frameArr = this.frames;
        Frame frame2 = frameArr[i];
        Subroutine subroutine2 = this.subroutines[i];
        if (frame2 == null) {
            frameArr[i] = newFrame(frame);
            merge = true;
        } else {
            merge = frame2.merge(frame, this.interpreter);
        }
        if (subroutine2 == null) {
            if (subroutine != null) {
                this.subroutines[i] = subroutine.copy();
                merge = true;
            }
        } else if (subroutine != null) {
            merge |= subroutine2.merge(subroutine);
        }
        if (merge) {
            boolean[] zArr = this.queued;
            if (zArr[i]) {
                return;
            }
            zArr[i] = true;
            int[] iArr = this.queue;
            int i2 = this.f1081top;
            this.f1081top = i2 + 1;
            iArr[i2] = i;
        }
    }

    private void merge(int i, Frame frame, Frame frame2, Subroutine subroutine, boolean[] zArr) throws AnalyzerException {
        boolean merge;
        Frame frame3 = this.frames[i];
        Subroutine subroutine2 = this.subroutines[i];
        frame2.merge(frame, zArr);
        if (frame3 == null) {
            this.frames[i] = newFrame(frame2);
            merge = true;
        } else {
            merge = frame3.merge(frame2, zArr);
        }
        if (subroutine2 != null && subroutine != null) {
            merge |= subroutine2.merge(subroutine);
        }
        if (merge) {
            boolean[] zArr2 = this.queued;
            if (zArr2[i]) {
                return;
            }
            zArr2[i] = true;
            int[] iArr = this.queue;
            int i2 = this.f1081top;
            this.f1081top = i2 + 1;
            iArr[i2] = i;
        }
    }
}