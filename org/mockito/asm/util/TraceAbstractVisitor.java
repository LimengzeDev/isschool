package org.mockito.asm.util;

import org.mockito.asm.AnnotationVisitor;
import org.mockito.asm.Attribute;

public abstract class TraceAbstractVisitor extends AbstractVisitor {
    public static final int CLASS_DECLARATION = 7;
    public static final int CLASS_SIGNATURE = 5;
    public static final int FIELD_DESCRIPTOR = 1;
    public static final int FIELD_SIGNATURE = 2;
    public static final int INTERNAL_NAME = 0;
    public static final int METHOD_DESCRIPTOR = 3;
    public static final int METHOD_SIGNATURE = 4;
    public static final int PARAMETERS_DECLARATION = 8;
    public static final int TYPE_DECLARATION = 6;
    protected String tab = "  ";

    public void visitEnd() {
    }

    public AnnotationVisitor visitAnnotation(String str, boolean z) {
        this.buf.setLength(0);
        StringBuffer stringBuffer = this.buf;
        stringBuffer.append(this.tab);
        stringBuffer.append('@');
        appendDescriptor(1, str);
        this.buf.append('(');
        this.text.add(this.buf.toString());
        TraceAnnotationVisitor createTraceAnnotationVisitor = createTraceAnnotationVisitor();
        this.text.add(createTraceAnnotationVisitor.getText());
        this.text.add(z ? ")\n" : ") // invisible\n");
        return createTraceAnnotationVisitor;
    }

    public void visitAttribute(Attribute attribute) {
        this.buf.setLength(0);
        StringBuffer stringBuffer = this.buf;
        stringBuffer.append(this.tab);
        stringBuffer.append("ATTRIBUTE ");
        appendDescriptor(-1, attribute.type);
        if (attribute instanceof Traceable) {
            ((Traceable) attribute).trace(this.buf, null);
        } else {
            this.buf.append(" : unknown\n");
        }
        this.text.add(this.buf.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public TraceAnnotationVisitor createTraceAnnotationVisitor() {
        return new TraceAnnotationVisitor();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void appendDescriptor(int i, String str) {
        if (i != 5 && i != 2 && i != 4) {
            this.buf.append(str);
        } else if (str != null) {
            StringBuffer stringBuffer = this.buf;
            stringBuffer.append("// signature ");
            stringBuffer.append(str);
            stringBuffer.append('\n');
        }
    }
}