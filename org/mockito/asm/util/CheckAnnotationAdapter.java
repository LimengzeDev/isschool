package org.mockito.asm.util;

import org.mockito.asm.AnnotationVisitor;
import org.mockito.asm.Type;

public class CheckAnnotationAdapter implements AnnotationVisitor {
    private final AnnotationVisitor av;
    private boolean end;
    private final boolean named;

    public CheckAnnotationAdapter(AnnotationVisitor annotationVisitor) {
        this(annotationVisitor, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CheckAnnotationAdapter(AnnotationVisitor annotationVisitor, boolean z) {
        this.av = annotationVisitor;
        this.named = z;
    }

    @Override // org.mockito.asm.AnnotationVisitor
    public void visit(String str, Object obj) {
        checkEnd();
        checkName(str);
        if (!(obj instanceof Byte) && !(obj instanceof Boolean) && !(obj instanceof Character) && !(obj instanceof Short) && !(obj instanceof Integer) && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Double) && !(obj instanceof String) && !(obj instanceof Type) && !(obj instanceof byte[]) && !(obj instanceof boolean[]) && !(obj instanceof char[]) && !(obj instanceof short[]) && !(obj instanceof int[]) && !(obj instanceof long[]) && !(obj instanceof float[]) && !(obj instanceof double[])) {
            throw new IllegalArgumentException("Invalid annotation value");
        }
        AnnotationVisitor annotationVisitor = this.av;
        if (annotationVisitor != null) {
            annotationVisitor.visit(str, obj);
        }
    }

    @Override // org.mockito.asm.AnnotationVisitor
    public void visitEnum(String str, String str2, String str3) {
        checkEnd();
        checkName(str);
        CheckMethodAdapter.checkDesc(str2, false);
        if (str3 == null) {
            throw new IllegalArgumentException("Invalid enum value");
        }
        AnnotationVisitor annotationVisitor = this.av;
        if (annotationVisitor != null) {
            annotationVisitor.visitEnum(str, str2, str3);
        }
    }

    @Override // org.mockito.asm.AnnotationVisitor
    public AnnotationVisitor visitAnnotation(String str, String str2) {
        checkEnd();
        checkName(str);
        CheckMethodAdapter.checkDesc(str2, false);
        AnnotationVisitor annotationVisitor = this.av;
        return new CheckAnnotationAdapter(annotationVisitor == null ? null : annotationVisitor.visitAnnotation(str, str2));
    }

    @Override // org.mockito.asm.AnnotationVisitor
    public AnnotationVisitor visitArray(String str) {
        checkEnd();
        checkName(str);
        AnnotationVisitor annotationVisitor = this.av;
        return new CheckAnnotationAdapter(annotationVisitor == null ? null : annotationVisitor.visitArray(str), false);
    }

    @Override // org.mockito.asm.AnnotationVisitor
    public void visitEnd() {
        checkEnd();
        this.end = true;
        AnnotationVisitor annotationVisitor = this.av;
        if (annotationVisitor != null) {
            annotationVisitor.visitEnd();
        }
    }

    private void checkEnd() {
        if (this.end) {
            throw new IllegalStateException("Cannot call a visit method after visitEnd has been called");
        }
    }

    private void checkName(String str) {
        if (this.named && str == null) {
            throw new IllegalArgumentException("Annotation value name must not be null");
        }
    }
}