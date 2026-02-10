package org.mockito.cglib.transform;

import org.mockito.asm.AnnotationVisitor;
import org.mockito.asm.Attribute;
import org.mockito.asm.ClassVisitor;
import org.mockito.asm.FieldVisitor;
import org.mockito.asm.MethodVisitor;

public abstract class AbstractClassFilterTransformer extends AbstractClassTransformer {
    private ClassTransformer pass;
    private ClassVisitor target;

    protected abstract boolean accept(int i, int i2, String str, String str2, String str3, String[] strArr);

    @Override // org.mockito.cglib.transform.AbstractClassTransformer, org.mockito.cglib.transform.ClassTransformer
    public void setTarget(ClassVisitor classVisitor) {
        super.setTarget(classVisitor);
        this.pass.setTarget(classVisitor);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractClassFilterTransformer(ClassTransformer classTransformer) {
        this.pass = classTransformer;
    }

    @Override // org.mockito.asm.ClassAdapter, org.mockito.asm.ClassVisitor
    public void visit(int i, int i2, String str, String str2, String str3, String[] strArr) {
        ClassVisitor classVisitor = accept(i, i2, str, str2, str3, strArr) ? this.pass : this.cv;
        this.target = classVisitor;
        classVisitor.visit(i, i2, str, str2, str3, strArr);
    }

    @Override // org.mockito.asm.ClassAdapter, org.mockito.asm.ClassVisitor
    public void visitSource(String str, String str2) {
        this.target.visitSource(str, str2);
    }

    @Override // org.mockito.asm.ClassAdapter, org.mockito.asm.ClassVisitor
    public void visitOuterClass(String str, String str2, String str3) {
        this.target.visitOuterClass(str, str2, str3);
    }

    @Override // org.mockito.asm.ClassAdapter, org.mockito.asm.ClassVisitor
    public AnnotationVisitor visitAnnotation(String str, boolean z) {
        return this.target.visitAnnotation(str, z);
    }

    @Override // org.mockito.asm.ClassAdapter, org.mockito.asm.ClassVisitor
    public void visitAttribute(Attribute attribute) {
        this.target.visitAttribute(attribute);
    }

    @Override // org.mockito.asm.ClassAdapter, org.mockito.asm.ClassVisitor
    public void visitInnerClass(String str, String str2, String str3, int i) {
        this.target.visitInnerClass(str, str2, str3, i);
    }

    @Override // org.mockito.asm.ClassAdapter, org.mockito.asm.ClassVisitor
    public FieldVisitor visitField(int i, String str, String str2, String str3, Object obj) {
        return this.target.visitField(i, str, str2, str3, obj);
    }

    @Override // org.mockito.asm.ClassAdapter, org.mockito.asm.ClassVisitor
    public MethodVisitor visitMethod(int i, String str, String str2, String str3, String[] strArr) {
        return this.target.visitMethod(i, str, str2, str3, strArr);
    }

    @Override // org.mockito.asm.ClassAdapter, org.mockito.asm.ClassVisitor
    public void visitEnd() {
        this.target.visitEnd();
        this.target = null;
    }
}