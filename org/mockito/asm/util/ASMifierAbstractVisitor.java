package org.mockito.asm.util;

import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import org.mockito.asm.AnnotationVisitor;
import org.mockito.asm.Attribute;
import org.mockito.asm.Type;

public class ASMifierAbstractVisitor extends AbstractVisitor {
    Map labelNames;
    protected String name;

    /* JADX INFO: Access modifiers changed from: protected */
    public ASMifierAbstractVisitor(String str) {
        this.name = str;
    }

    public AnnotationVisitor visitAnnotation(String str, boolean z) {
        this.buf.setLength(0);
        StringBuffer stringBuffer = this.buf;
        stringBuffer.append("{\n");
        stringBuffer.append("av0 = ");
        stringBuffer.append(this.name);
        stringBuffer.append(".visitAnnotation(");
        appendConstant(str);
        StringBuffer stringBuffer2 = this.buf;
        stringBuffer2.append(", ");
        stringBuffer2.append(z);
        stringBuffer2.append(");\n");
        this.text.add(this.buf.toString());
        ASMifierAnnotationVisitor aSMifierAnnotationVisitor = new ASMifierAnnotationVisitor(0);
        this.text.add(aSMifierAnnotationVisitor.getText());
        this.text.add("}\n");
        return aSMifierAnnotationVisitor;
    }

    public void visitAttribute(Attribute attribute) {
        this.buf.setLength(0);
        StringBuffer stringBuffer = this.buf;
        stringBuffer.append("// ATTRIBUTE ");
        stringBuffer.append(attribute.type);
        stringBuffer.append('\n');
        if (attribute instanceof ASMifiable) {
            this.buf.append("{\n");
            ((ASMifiable) attribute).asmify(this.buf, "attr", this.labelNames);
            StringBuffer stringBuffer2 = this.buf;
            stringBuffer2.append(this.name);
            stringBuffer2.append(".visitAttribute(attr);\n");
            this.buf.append("}\n");
        }
        this.text.add(this.buf.toString());
    }

    public void visitEnd() {
        this.buf.setLength(0);
        StringBuffer stringBuffer = this.buf;
        stringBuffer.append(this.name);
        stringBuffer.append(".visitEnd();\n");
        this.text.add(this.buf.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void appendConstant(Object obj) {
        appendConstant(this.buf, obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void appendConstant(StringBuffer stringBuffer, Object obj) {
        if (obj == null) {
            stringBuffer.append("null");
        } else if (obj instanceof String) {
            appendString(stringBuffer, (String) obj);
        } else if (obj instanceof Type) {
            stringBuffer.append("Type.getType(\"");
            stringBuffer.append(((Type) obj).getDescriptor());
            stringBuffer.append("\")");
        } else if (obj instanceof Byte) {
            stringBuffer.append("new Byte((byte)");
            stringBuffer.append(obj);
            stringBuffer.append(')');
        } else if (obj instanceof Boolean) {
            stringBuffer.append(((Boolean) obj).booleanValue() ? "Boolean.TRUE" : "Boolean.FALSE");
        } else if (obj instanceof Short) {
            stringBuffer.append("new Short((short)");
            stringBuffer.append(obj);
            stringBuffer.append(')');
        } else if (obj instanceof Character) {
            char charValue = ((Character) obj).charValue();
            stringBuffer.append("new Character((char)");
            stringBuffer.append((int) charValue);
            stringBuffer.append(')');
        } else if (obj instanceof Integer) {
            stringBuffer.append("new Integer(");
            stringBuffer.append(obj);
            stringBuffer.append(')');
        } else if (obj instanceof Float) {
            stringBuffer.append("new Float(\"");
            stringBuffer.append(obj);
            stringBuffer.append("\")");
        } else if (obj instanceof Long) {
            stringBuffer.append("new Long(");
            stringBuffer.append(obj);
            stringBuffer.append("L)");
        } else if (obj instanceof Double) {
            stringBuffer.append("new Double(\"");
            stringBuffer.append(obj);
            stringBuffer.append("\")");
        } else {
            int i = 0;
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                stringBuffer.append("new byte[] {");
                while (i < bArr.length) {
                    stringBuffer.append(i == 0 ? "" : Constants.ACCEPT_TIME_SEPARATOR_SP);
                    stringBuffer.append((int) bArr[i]);
                    i++;
                }
                stringBuffer.append('}');
            } else if (obj instanceof boolean[]) {
                boolean[] zArr = (boolean[]) obj;
                stringBuffer.append("new boolean[] {");
                while (i < zArr.length) {
                    stringBuffer.append(i == 0 ? "" : Constants.ACCEPT_TIME_SEPARATOR_SP);
                    stringBuffer.append(zArr[i]);
                    i++;
                }
                stringBuffer.append('}');
            } else if (obj instanceof short[]) {
                short[] sArr = (short[]) obj;
                stringBuffer.append("new short[] {");
                while (i < sArr.length) {
                    stringBuffer.append(i == 0 ? "" : Constants.ACCEPT_TIME_SEPARATOR_SP);
                    stringBuffer.append("(short)");
                    stringBuffer.append((int) sArr[i]);
                    i++;
                }
                stringBuffer.append('}');
            } else if (obj instanceof char[]) {
                char[] cArr = (char[]) obj;
                stringBuffer.append("new char[] {");
                while (i < cArr.length) {
                    stringBuffer.append(i == 0 ? "" : Constants.ACCEPT_TIME_SEPARATOR_SP);
                    stringBuffer.append("(char)");
                    stringBuffer.append((int) cArr[i]);
                    i++;
                }
                stringBuffer.append('}');
            } else if (obj instanceof int[]) {
                int[] iArr = (int[]) obj;
                stringBuffer.append("new int[] {");
                while (i < iArr.length) {
                    stringBuffer.append(i == 0 ? "" : Constants.ACCEPT_TIME_SEPARATOR_SP);
                    stringBuffer.append(iArr[i]);
                    i++;
                }
                stringBuffer.append('}');
            } else if (obj instanceof long[]) {
                long[] jArr = (long[]) obj;
                stringBuffer.append("new long[] {");
                while (i < jArr.length) {
                    stringBuffer.append(i == 0 ? "" : Constants.ACCEPT_TIME_SEPARATOR_SP);
                    stringBuffer.append(jArr[i]);
                    stringBuffer.append('L');
                    i++;
                }
                stringBuffer.append('}');
            } else if (obj instanceof float[]) {
                float[] fArr = (float[]) obj;
                stringBuffer.append("new float[] {");
                while (i < fArr.length) {
                    stringBuffer.append(i == 0 ? "" : Constants.ACCEPT_TIME_SEPARATOR_SP);
                    stringBuffer.append(fArr[i]);
                    stringBuffer.append('f');
                    i++;
                }
                stringBuffer.append('}');
            } else if (obj instanceof double[]) {
                double[] dArr = (double[]) obj;
                stringBuffer.append("new double[] {");
                while (i < dArr.length) {
                    stringBuffer.append(i == 0 ? "" : Constants.ACCEPT_TIME_SEPARATOR_SP);
                    stringBuffer.append(dArr[i]);
                    stringBuffer.append('d');
                    i++;
                }
                stringBuffer.append('}');
            }
        }
    }
}