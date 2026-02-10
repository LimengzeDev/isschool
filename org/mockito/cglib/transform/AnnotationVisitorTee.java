package org.mockito.cglib.transform;

import org.mockito.asm.AnnotationVisitor;

public class AnnotationVisitorTee implements AnnotationVisitor {
    private AnnotationVisitor av1;
    private AnnotationVisitor av2;

    public static AnnotationVisitor getInstance(AnnotationVisitor annotationVisitor, AnnotationVisitor annotationVisitor2) {
        return annotationVisitor == null ? annotationVisitor2 : annotationVisitor2 == null ? annotationVisitor : new AnnotationVisitorTee(annotationVisitor, annotationVisitor2);
    }

    public AnnotationVisitorTee(AnnotationVisitor annotationVisitor, AnnotationVisitor annotationVisitor2) {
        this.av1 = annotationVisitor;
        this.av2 = annotationVisitor2;
    }

    @Override // org.mockito.asm.AnnotationVisitor
    public void visit(String str, Object obj) {
        this.av2.visit(str, obj);
        this.av2.visit(str, obj);
    }

    @Override // org.mockito.asm.AnnotationVisitor
    public void visitEnum(String str, String str2, String str3) {
        this.av1.visitEnum(str, str2, str3);
        this.av2.visitEnum(str, str2, str3);
    }

    @Override // org.mockito.asm.AnnotationVisitor
    public AnnotationVisitor visitAnnotation(String str, String str2) {
        return getInstance(this.av1.visitAnnotation(str, str2), this.av2.visitAnnotation(str, str2));
    }

    @Override // org.mockito.asm.AnnotationVisitor
    public AnnotationVisitor visitArray(String str) {
        return getInstance(this.av1.visitArray(str), this.av2.visitArray(str));
    }

    @Override // org.mockito.asm.AnnotationVisitor
    public void visitEnd() {
        this.av1.visitEnd();
        this.av2.visitEnd();
    }
}