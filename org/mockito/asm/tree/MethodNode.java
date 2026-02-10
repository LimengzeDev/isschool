package org.mockito.asm.tree;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.mockito.asm.AnnotationVisitor;
import org.mockito.asm.Attribute;
import org.mockito.asm.ClassVisitor;
import org.mockito.asm.Label;
import org.mockito.asm.MethodVisitor;
import org.mockito.asm.Type;

public class MethodNode extends MemberNode implements MethodVisitor {
    public int access;
    public Object annotationDefault;
    public String desc;
    public List exceptions;
    public InsnList instructions;
    public List[] invisibleParameterAnnotations;
    public List localVariables;
    public int maxLocals;
    public int maxStack;
    public String name;
    public String signature;
    public List tryCatchBlocks;
    public List[] visibleParameterAnnotations;

    @Override // org.mockito.asm.MethodVisitor
    public void visitCode() {
    }

    public MethodNode() {
        this.instructions = new InsnList();
    }

    public MethodNode(int i, String str, String str2, String str3, String[] strArr) {
        this();
        this.access = i;
        this.name = str;
        this.desc = str2;
        this.signature = str3;
        this.exceptions = new ArrayList(strArr == null ? 0 : strArr.length);
        if (!((i & 1024) != 0)) {
            this.localVariables = new ArrayList(5);
        }
        this.tryCatchBlocks = new ArrayList();
        if (strArr != null) {
            this.exceptions.addAll(Arrays.asList(strArr));
        }
    }

    @Override // org.mockito.asm.MethodVisitor
    public AnnotationVisitor visitAnnotationDefault() {
        return new AnnotationNode(new ArrayList(0) { // from class: org.mockito.asm.tree.MethodNode.1
            @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
            public boolean add(Object obj) {
                MethodNode.this.annotationDefault = obj;
                return super.add(obj);
            }
        });
    }

    @Override // org.mockito.asm.MethodVisitor
    public AnnotationVisitor visitParameterAnnotation(int i, String str, boolean z) {
        AnnotationNode annotationNode = new AnnotationNode(str);
        if (z) {
            if (this.visibleParameterAnnotations == null) {
                this.visibleParameterAnnotations = new List[Type.getArgumentTypes(this.desc).length];
            }
            List[] listArr = this.visibleParameterAnnotations;
            if (listArr[i] == null) {
                listArr[i] = new ArrayList(1);
            }
            this.visibleParameterAnnotations[i].add(annotationNode);
        } else {
            if (this.invisibleParameterAnnotations == null) {
                this.invisibleParameterAnnotations = new List[Type.getArgumentTypes(this.desc).length];
            }
            List[] listArr2 = this.invisibleParameterAnnotations;
            if (listArr2[i] == null) {
                listArr2[i] = new ArrayList(1);
            }
            this.invisibleParameterAnnotations[i].add(annotationNode);
        }
        return annotationNode;
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitFrame(int i, int i2, Object[] objArr, int i3, Object[] objArr2) {
        this.instructions.add(new FrameNode(i, i2, objArr == null ? null : getLabelNodes(objArr), i3, objArr2 == null ? null : getLabelNodes(objArr2)));
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitInsn(int i) {
        this.instructions.add(new InsnNode(i));
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitIntInsn(int i, int i2) {
        this.instructions.add(new IntInsnNode(i, i2));
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitVarInsn(int i, int i2) {
        this.instructions.add(new VarInsnNode(i, i2));
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitTypeInsn(int i, String str) {
        this.instructions.add(new TypeInsnNode(i, str));
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitFieldInsn(int i, String str, String str2, String str3) {
        this.instructions.add(new FieldInsnNode(i, str, str2, str3));
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitMethodInsn(int i, String str, String str2, String str3) {
        this.instructions.add(new MethodInsnNode(i, str, str2, str3));
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitJumpInsn(int i, Label label) {
        this.instructions.add(new JumpInsnNode(i, getLabelNode(label)));
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitLabel(Label label) {
        this.instructions.add(getLabelNode(label));
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitLdcInsn(Object obj) {
        this.instructions.add(new LdcInsnNode(obj));
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitIincInsn(int i, int i2) {
        this.instructions.add(new IincInsnNode(i, i2));
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitTableSwitchInsn(int i, int i2, Label label, Label[] labelArr) {
        this.instructions.add(new TableSwitchInsnNode(i, i2, getLabelNode(label), getLabelNodes(labelArr)));
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitLookupSwitchInsn(Label label, int[] iArr, Label[] labelArr) {
        this.instructions.add(new LookupSwitchInsnNode(getLabelNode(label), iArr, getLabelNodes(labelArr)));
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitMultiANewArrayInsn(String str, int i) {
        this.instructions.add(new MultiANewArrayInsnNode(str, i));
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitTryCatchBlock(Label label, Label label2, Label label3, String str) {
        this.tryCatchBlocks.add(new TryCatchBlockNode(getLabelNode(label), getLabelNode(label2), getLabelNode(label3), str));
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitLocalVariable(String str, String str2, String str3, Label label, Label label2, int i) {
        this.localVariables.add(new LocalVariableNode(str, str2, str3, getLabelNode(label), getLabelNode(label2), i));
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitLineNumber(int i, Label label) {
        this.instructions.add(new LineNumberNode(i, getLabelNode(label)));
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitMaxs(int i, int i2) {
        this.maxStack = i;
        this.maxLocals = i2;
    }

    protected LabelNode getLabelNode(Label label) {
        if (!(label.info instanceof LabelNode)) {
            label.info = new LabelNode(label);
        }
        return (LabelNode) label.info;
    }

    private LabelNode[] getLabelNodes(Label[] labelArr) {
        LabelNode[] labelNodeArr = new LabelNode[labelArr.length];
        for (int i = 0; i < labelArr.length; i++) {
            labelNodeArr[i] = getLabelNode(labelArr[i]);
        }
        return labelNodeArr;
    }

    private Object[] getLabelNodes(Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (obj instanceof Label) {
                obj = getLabelNode((Label) obj);
            }
            objArr2[i] = obj;
        }
        return objArr2;
    }

    public void accept(ClassVisitor classVisitor) {
        String[] strArr = new String[this.exceptions.size()];
        this.exceptions.toArray(strArr);
        MethodVisitor visitMethod = classVisitor.visitMethod(this.access, this.name, this.desc, this.signature, strArr);
        if (visitMethod != null) {
            accept(visitMethod);
        }
    }

    public void accept(MethodVisitor methodVisitor) {
        if (this.annotationDefault != null) {
            AnnotationVisitor visitAnnotationDefault = methodVisitor.visitAnnotationDefault();
            AnnotationNode.accept(visitAnnotationDefault, null, this.annotationDefault);
            if (visitAnnotationDefault != null) {
                visitAnnotationDefault.visitEnd();
            }
        }
        int size = this.visibleAnnotations == null ? 0 : this.visibleAnnotations.size();
        for (int i = 0; i < size; i++) {
            AnnotationNode annotationNode = (AnnotationNode) this.visibleAnnotations.get(i);
            annotationNode.accept(methodVisitor.visitAnnotation(annotationNode.desc, true));
        }
        int size2 = this.invisibleAnnotations == null ? 0 : this.invisibleAnnotations.size();
        for (int i2 = 0; i2 < size2; i2++) {
            AnnotationNode annotationNode2 = (AnnotationNode) this.invisibleAnnotations.get(i2);
            annotationNode2.accept(methodVisitor.visitAnnotation(annotationNode2.desc, false));
        }
        List[] listArr = this.visibleParameterAnnotations;
        int length = listArr == null ? 0 : listArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            List list = this.visibleParameterAnnotations[i3];
            if (list != null) {
                for (int i4 = 0; i4 < list.size(); i4++) {
                    AnnotationNode annotationNode3 = (AnnotationNode) list.get(i4);
                    annotationNode3.accept(methodVisitor.visitParameterAnnotation(i3, annotationNode3.desc, true));
                }
            }
        }
        List[] listArr2 = this.invisibleParameterAnnotations;
        int length2 = listArr2 == null ? 0 : listArr2.length;
        for (int i5 = 0; i5 < length2; i5++) {
            List list2 = this.invisibleParameterAnnotations[i5];
            if (list2 != null) {
                for (int i6 = 0; i6 < list2.size(); i6++) {
                    AnnotationNode annotationNode4 = (AnnotationNode) list2.get(i6);
                    annotationNode4.accept(methodVisitor.visitParameterAnnotation(i5, annotationNode4.desc, false));
                }
            }
        }
        int size3 = this.attrs == null ? 0 : this.attrs.size();
        for (int i7 = 0; i7 < size3; i7++) {
            methodVisitor.visitAttribute((Attribute) this.attrs.get(i7));
        }
        if (this.instructions.size() > 0) {
            methodVisitor.visitCode();
            for (int i8 = 0; i8 < this.tryCatchBlocks.size(); i8++) {
                ((TryCatchBlockNode) this.tryCatchBlocks.get(i8)).accept(methodVisitor);
            }
            this.instructions.accept(methodVisitor);
            List list3 = this.localVariables;
            int size4 = list3 == null ? 0 : list3.size();
            for (int i9 = 0; i9 < size4; i9++) {
                ((LocalVariableNode) this.localVariables.get(i9)).accept(methodVisitor);
            }
            methodVisitor.visitMaxs(this.maxStack, this.maxLocals);
        }
        methodVisitor.visitEnd();
    }
}