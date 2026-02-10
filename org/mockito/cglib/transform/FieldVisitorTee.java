package org.mockito.cglib.transform;

import org.mockito.asm.AnnotationVisitor;
import org.mockito.asm.Attribute;
import org.mockito.asm.FieldVisitor;

public class FieldVisitorTee implements FieldVisitor {
    private FieldVisitor fv1;
    private FieldVisitor fv2;

    public FieldVisitorTee(FieldVisitor fieldVisitor, FieldVisitor fieldVisitor2) {
        this.fv1 = fieldVisitor;
        this.fv2 = fieldVisitor2;
    }

    @Override // org.mockito.asm.FieldVisitor
    public AnnotationVisitor visitAnnotation(String str, boolean z) {
        return AnnotationVisitorTee.getInstance(this.fv1.visitAnnotation(str, z), this.fv2.visitAnnotation(str, z));
    }

    @Override // org.mockito.asm.FieldVisitor
    public void visitAttribute(Attribute attribute) {
        this.fv1.visitAttribute(attribute);
        this.fv2.visitAttribute(attribute);
    }

    @Override // org.mockito.asm.FieldVisitor
    public void visitEnd() {
        this.fv1.visitEnd();
        this.fv2.visitEnd();
    }
}