package org.mockito.asm.util;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.mockito.asm.AnnotationVisitor;
import org.mockito.asm.Attribute;
import org.mockito.asm.Label;
import org.mockito.asm.MethodVisitor;
import org.mockito.asm.Type;
import org.mockito.asm.signature.SignatureReader;

public class TraceMethodVisitor extends TraceAbstractVisitor implements MethodVisitor {
    protected final Map labelNames;
    protected String ltab;
    protected MethodVisitor mv;
    protected String tab2;
    protected String tab3;

    public TraceMethodVisitor() {
        this(null);
    }

    public TraceMethodVisitor(MethodVisitor methodVisitor) {
        this.tab2 = "    ";
        this.tab3 = "      ";
        this.ltab = "   ";
        this.labelNames = new HashMap();
        this.mv = methodVisitor;
    }

    @Override // org.mockito.asm.util.TraceAbstractVisitor, org.mockito.asm.ClassVisitor
    public AnnotationVisitor visitAnnotation(String str, boolean z) {
        AnnotationVisitor visitAnnotation = super.visitAnnotation(str, z);
        MethodVisitor methodVisitor = this.mv;
        if (methodVisitor != null) {
            ((TraceAnnotationVisitor) visitAnnotation).av = methodVisitor.visitAnnotation(str, z);
        }
        return visitAnnotation;
    }

    @Override // org.mockito.asm.util.TraceAbstractVisitor, org.mockito.asm.ClassVisitor
    public void visitAttribute(Attribute attribute) {
        this.buf.setLength(0);
        StringBuffer stringBuffer = this.buf;
        stringBuffer.append(this.tab);
        stringBuffer.append("ATTRIBUTE ");
        appendDescriptor(-1, attribute.type);
        if (attribute instanceof Traceable) {
            ((Traceable) attribute).trace(this.buf, this.labelNames);
        } else {
            this.buf.append(" : unknown\n");
        }
        this.text.add(this.buf.toString());
        MethodVisitor methodVisitor = this.mv;
        if (methodVisitor != null) {
            methodVisitor.visitAttribute(attribute);
        }
    }

    @Override // org.mockito.asm.MethodVisitor
    public AnnotationVisitor visitAnnotationDefault() {
        List list = this.text;
        list.add(this.tab2 + "default=");
        TraceAnnotationVisitor createTraceAnnotationVisitor = createTraceAnnotationVisitor();
        this.text.add(createTraceAnnotationVisitor.getText());
        this.text.add("\n");
        MethodVisitor methodVisitor = this.mv;
        if (methodVisitor != null) {
            createTraceAnnotationVisitor.av = methodVisitor.visitAnnotationDefault();
        }
        return createTraceAnnotationVisitor;
    }

    @Override // org.mockito.asm.MethodVisitor
    public AnnotationVisitor visitParameterAnnotation(int i, String str, boolean z) {
        this.buf.setLength(0);
        StringBuffer stringBuffer = this.buf;
        stringBuffer.append(this.tab2);
        stringBuffer.append('@');
        appendDescriptor(1, str);
        this.buf.append('(');
        this.text.add(this.buf.toString());
        TraceAnnotationVisitor createTraceAnnotationVisitor = createTraceAnnotationVisitor();
        this.text.add(createTraceAnnotationVisitor.getText());
        this.text.add(z ? ") // parameter " : ") // invisible, parameter ");
        this.text.add(new Integer(i));
        this.text.add("\n");
        MethodVisitor methodVisitor = this.mv;
        if (methodVisitor != null) {
            createTraceAnnotationVisitor.av = methodVisitor.visitParameterAnnotation(i, str, z);
        }
        return createTraceAnnotationVisitor;
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitCode() {
        MethodVisitor methodVisitor = this.mv;
        if (methodVisitor != null) {
            methodVisitor.visitCode();
        }
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitFrame(int i, int i2, Object[] objArr, int i3, Object[] objArr2) {
        this.buf.setLength(0);
        this.buf.append(this.ltab);
        this.buf.append("FRAME ");
        if (i == -1 || i == 0) {
            this.buf.append("FULL [");
            appendFrameTypes(i2, objArr);
            this.buf.append("] [");
            appendFrameTypes(i3, objArr2);
            this.buf.append(']');
        } else if (i == 1) {
            this.buf.append("APPEND [");
            appendFrameTypes(i2, objArr);
            this.buf.append(']');
        } else if (i == 2) {
            StringBuffer stringBuffer = this.buf;
            stringBuffer.append("CHOP ");
            stringBuffer.append(i2);
        } else if (i == 3) {
            this.buf.append("SAME");
        } else if (i == 4) {
            this.buf.append("SAME1 ");
            appendFrameTypes(1, objArr2);
        }
        this.buf.append('\n');
        this.text.add(this.buf.toString());
        MethodVisitor methodVisitor = this.mv;
        if (methodVisitor != null) {
            methodVisitor.visitFrame(i, i2, objArr, i3, objArr2);
        }
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitInsn(int i) {
        this.buf.setLength(0);
        StringBuffer stringBuffer = this.buf;
        stringBuffer.append(this.tab2);
        stringBuffer.append(OPCODES[i]);
        stringBuffer.append('\n');
        this.text.add(this.buf.toString());
        MethodVisitor methodVisitor = this.mv;
        if (methodVisitor != null) {
            methodVisitor.visitInsn(i);
        }
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitIntInsn(int i, int i2) {
        this.buf.setLength(0);
        StringBuffer stringBuffer = this.buf;
        stringBuffer.append(this.tab2);
        stringBuffer.append(OPCODES[i]);
        stringBuffer.append(' ');
        stringBuffer.append(i == 188 ? TYPES[i2] : Integer.toString(i2));
        stringBuffer.append('\n');
        this.text.add(this.buf.toString());
        MethodVisitor methodVisitor = this.mv;
        if (methodVisitor != null) {
            methodVisitor.visitIntInsn(i, i2);
        }
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitVarInsn(int i, int i2) {
        this.buf.setLength(0);
        StringBuffer stringBuffer = this.buf;
        stringBuffer.append(this.tab2);
        stringBuffer.append(OPCODES[i]);
        stringBuffer.append(' ');
        stringBuffer.append(i2);
        stringBuffer.append('\n');
        this.text.add(this.buf.toString());
        MethodVisitor methodVisitor = this.mv;
        if (methodVisitor != null) {
            methodVisitor.visitVarInsn(i, i2);
        }
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitTypeInsn(int i, String str) {
        this.buf.setLength(0);
        StringBuffer stringBuffer = this.buf;
        stringBuffer.append(this.tab2);
        stringBuffer.append(OPCODES[i]);
        stringBuffer.append(' ');
        appendDescriptor(0, str);
        this.buf.append('\n');
        this.text.add(this.buf.toString());
        MethodVisitor methodVisitor = this.mv;
        if (methodVisitor != null) {
            methodVisitor.visitTypeInsn(i, str);
        }
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitFieldInsn(int i, String str, String str2, String str3) {
        this.buf.setLength(0);
        StringBuffer stringBuffer = this.buf;
        stringBuffer.append(this.tab2);
        stringBuffer.append(OPCODES[i]);
        stringBuffer.append(' ');
        appendDescriptor(0, str);
        StringBuffer stringBuffer2 = this.buf;
        stringBuffer2.append('.');
        stringBuffer2.append(str2);
        stringBuffer2.append(" : ");
        appendDescriptor(1, str3);
        this.buf.append('\n');
        this.text.add(this.buf.toString());
        MethodVisitor methodVisitor = this.mv;
        if (methodVisitor != null) {
            methodVisitor.visitFieldInsn(i, str, str2, str3);
        }
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitMethodInsn(int i, String str, String str2, String str3) {
        this.buf.setLength(0);
        StringBuffer stringBuffer = this.buf;
        stringBuffer.append(this.tab2);
        stringBuffer.append(OPCODES[i]);
        stringBuffer.append(' ');
        appendDescriptor(0, str);
        StringBuffer stringBuffer2 = this.buf;
        stringBuffer2.append('.');
        stringBuffer2.append(str2);
        stringBuffer2.append(' ');
        appendDescriptor(3, str3);
        this.buf.append('\n');
        this.text.add(this.buf.toString());
        MethodVisitor methodVisitor = this.mv;
        if (methodVisitor != null) {
            methodVisitor.visitMethodInsn(i, str, str2, str3);
        }
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitJumpInsn(int i, Label label) {
        this.buf.setLength(0);
        StringBuffer stringBuffer = this.buf;
        stringBuffer.append(this.tab2);
        stringBuffer.append(OPCODES[i]);
        stringBuffer.append(' ');
        appendLabel(label);
        this.buf.append('\n');
        this.text.add(this.buf.toString());
        MethodVisitor methodVisitor = this.mv;
        if (methodVisitor != null) {
            methodVisitor.visitJumpInsn(i, label);
        }
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitLabel(Label label) {
        this.buf.setLength(0);
        this.buf.append(this.ltab);
        appendLabel(label);
        this.buf.append('\n');
        this.text.add(this.buf.toString());
        MethodVisitor methodVisitor = this.mv;
        if (methodVisitor != null) {
            methodVisitor.visitLabel(label);
        }
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitLdcInsn(Object obj) {
        this.buf.setLength(0);
        StringBuffer stringBuffer = this.buf;
        stringBuffer.append(this.tab2);
        stringBuffer.append("LDC ");
        if (obj instanceof String) {
            AbstractVisitor.appendString(this.buf, (String) obj);
        } else if (obj instanceof Type) {
            StringBuffer stringBuffer2 = this.buf;
            stringBuffer2.append(((Type) obj).getDescriptor());
            stringBuffer2.append(".class");
        } else {
            this.buf.append(obj);
        }
        this.buf.append('\n');
        this.text.add(this.buf.toString());
        MethodVisitor methodVisitor = this.mv;
        if (methodVisitor != null) {
            methodVisitor.visitLdcInsn(obj);
        }
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitIincInsn(int i, int i2) {
        this.buf.setLength(0);
        StringBuffer stringBuffer = this.buf;
        stringBuffer.append(this.tab2);
        stringBuffer.append("IINC ");
        stringBuffer.append(i);
        stringBuffer.append(' ');
        stringBuffer.append(i2);
        stringBuffer.append('\n');
        this.text.add(this.buf.toString());
        MethodVisitor methodVisitor = this.mv;
        if (methodVisitor != null) {
            methodVisitor.visitIincInsn(i, i2);
        }
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitTableSwitchInsn(int i, int i2, Label label, Label[] labelArr) {
        this.buf.setLength(0);
        StringBuffer stringBuffer = this.buf;
        stringBuffer.append(this.tab2);
        stringBuffer.append("TABLESWITCH\n");
        for (int i3 = 0; i3 < labelArr.length; i3++) {
            StringBuffer stringBuffer2 = this.buf;
            stringBuffer2.append(this.tab3);
            stringBuffer2.append(i + i3);
            stringBuffer2.append(": ");
            appendLabel(labelArr[i3]);
            this.buf.append('\n');
        }
        StringBuffer stringBuffer3 = this.buf;
        stringBuffer3.append(this.tab3);
        stringBuffer3.append("default: ");
        appendLabel(label);
        this.buf.append('\n');
        this.text.add(this.buf.toString());
        MethodVisitor methodVisitor = this.mv;
        if (methodVisitor != null) {
            methodVisitor.visitTableSwitchInsn(i, i2, label, labelArr);
        }
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitLookupSwitchInsn(Label label, int[] iArr, Label[] labelArr) {
        this.buf.setLength(0);
        StringBuffer stringBuffer = this.buf;
        stringBuffer.append(this.tab2);
        stringBuffer.append("LOOKUPSWITCH\n");
        for (int i = 0; i < labelArr.length; i++) {
            StringBuffer stringBuffer2 = this.buf;
            stringBuffer2.append(this.tab3);
            stringBuffer2.append(iArr[i]);
            stringBuffer2.append(": ");
            appendLabel(labelArr[i]);
            this.buf.append('\n');
        }
        StringBuffer stringBuffer3 = this.buf;
        stringBuffer3.append(this.tab3);
        stringBuffer3.append("default: ");
        appendLabel(label);
        this.buf.append('\n');
        this.text.add(this.buf.toString());
        MethodVisitor methodVisitor = this.mv;
        if (methodVisitor != null) {
            methodVisitor.visitLookupSwitchInsn(label, iArr, labelArr);
        }
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitMultiANewArrayInsn(String str, int i) {
        this.buf.setLength(0);
        StringBuffer stringBuffer = this.buf;
        stringBuffer.append(this.tab2);
        stringBuffer.append("MULTIANEWARRAY ");
        appendDescriptor(1, str);
        StringBuffer stringBuffer2 = this.buf;
        stringBuffer2.append(' ');
        stringBuffer2.append(i);
        stringBuffer2.append('\n');
        this.text.add(this.buf.toString());
        MethodVisitor methodVisitor = this.mv;
        if (methodVisitor != null) {
            methodVisitor.visitMultiANewArrayInsn(str, i);
        }
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitTryCatchBlock(Label label, Label label2, Label label3, String str) {
        this.buf.setLength(0);
        StringBuffer stringBuffer = this.buf;
        stringBuffer.append(this.tab2);
        stringBuffer.append("TRYCATCHBLOCK ");
        appendLabel(label);
        this.buf.append(' ');
        appendLabel(label2);
        this.buf.append(' ');
        appendLabel(label3);
        this.buf.append(' ');
        appendDescriptor(0, str);
        this.buf.append('\n');
        this.text.add(this.buf.toString());
        MethodVisitor methodVisitor = this.mv;
        if (methodVisitor != null) {
            methodVisitor.visitTryCatchBlock(label, label2, label3, str);
        }
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitLocalVariable(String str, String str2, String str3, Label label, Label label2, int i) {
        this.buf.setLength(0);
        StringBuffer stringBuffer = this.buf;
        stringBuffer.append(this.tab2);
        stringBuffer.append("LOCALVARIABLE ");
        stringBuffer.append(str);
        stringBuffer.append(' ');
        appendDescriptor(1, str2);
        this.buf.append(' ');
        appendLabel(label);
        this.buf.append(' ');
        appendLabel(label2);
        StringBuffer stringBuffer2 = this.buf;
        stringBuffer2.append(' ');
        stringBuffer2.append(i);
        stringBuffer2.append('\n');
        if (str3 != null) {
            this.buf.append(this.tab2);
            appendDescriptor(2, str3);
            TraceSignatureVisitor traceSignatureVisitor = new TraceSignatureVisitor(0);
            new SignatureReader(str3).acceptType(traceSignatureVisitor);
            StringBuffer stringBuffer3 = this.buf;
            stringBuffer3.append(this.tab2);
            stringBuffer3.append("// declaration: ");
            stringBuffer3.append(traceSignatureVisitor.getDeclaration());
            stringBuffer3.append('\n');
        }
        this.text.add(this.buf.toString());
        MethodVisitor methodVisitor = this.mv;
        if (methodVisitor != null) {
            methodVisitor.visitLocalVariable(str, str2, str3, label, label2, i);
        }
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitLineNumber(int i, Label label) {
        this.buf.setLength(0);
        StringBuffer stringBuffer = this.buf;
        stringBuffer.append(this.tab2);
        stringBuffer.append("LINENUMBER ");
        stringBuffer.append(i);
        stringBuffer.append(' ');
        appendLabel(label);
        this.buf.append('\n');
        this.text.add(this.buf.toString());
        MethodVisitor methodVisitor = this.mv;
        if (methodVisitor != null) {
            methodVisitor.visitLineNumber(i, label);
        }
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitMaxs(int i, int i2) {
        this.buf.setLength(0);
        StringBuffer stringBuffer = this.buf;
        stringBuffer.append(this.tab2);
        stringBuffer.append("MAXSTACK = ");
        stringBuffer.append(i);
        stringBuffer.append('\n');
        this.text.add(this.buf.toString());
        this.buf.setLength(0);
        StringBuffer stringBuffer2 = this.buf;
        stringBuffer2.append(this.tab2);
        stringBuffer2.append("MAXLOCALS = ");
        stringBuffer2.append(i2);
        stringBuffer2.append('\n');
        this.text.add(this.buf.toString());
        MethodVisitor methodVisitor = this.mv;
        if (methodVisitor != null) {
            methodVisitor.visitMaxs(i, i2);
        }
    }

    @Override // org.mockito.asm.util.TraceAbstractVisitor, org.mockito.asm.AnnotationVisitor
    public void visitEnd() {
        super.visitEnd();
        MethodVisitor methodVisitor = this.mv;
        if (methodVisitor != null) {
            methodVisitor.visitEnd();
        }
    }

    private void appendFrameTypes(int i, Object[] objArr) {
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                this.buf.append(' ');
            }
            if (objArr[i2] instanceof String) {
                String str = (String) objArr[i2];
                if (str.startsWith("[")) {
                    appendDescriptor(1, str);
                } else {
                    appendDescriptor(0, str);
                }
            } else if (objArr[i2] instanceof Integer) {
                switch (((Integer) objArr[i2]).intValue()) {
                    case 0:
                        appendDescriptor(1, "T");
                        continue;
                    case 1:
                        appendDescriptor(1, "I");
                        continue;
                    case 2:
                        appendDescriptor(1, "F");
                        continue;
                    case 3:
                        appendDescriptor(1, "D");
                        continue;
                    case 4:
                        appendDescriptor(1, "J");
                        continue;
                    case 5:
                        appendDescriptor(1, "N");
                        continue;
                    case 6:
                        appendDescriptor(1, "U");
                        continue;
                }
            } else {
                appendLabel((Label) objArr[i2]);
            }
        }
    }

    protected void appendLabel(Label label) {
        String str = (String) this.labelNames.get(label);
        if (str == null) {
            str = "L" + this.labelNames.size();
            this.labelNames.put(label, str);
        }
        this.buf.append(str);
    }
}