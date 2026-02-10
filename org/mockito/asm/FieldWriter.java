package org.mockito.asm;

import org.MediaPlayer.PlayM4.Player;

/* JADX INFO: Access modifiers changed from: package-private */
public final class FieldWriter implements FieldVisitor {
    private final int access;
    private AnnotationWriter anns;
    private Attribute attrs;
    private final ClassWriter cw;
    private final int desc;
    private AnnotationWriter ianns;
    private final int name;
    FieldWriter next;
    private int signature;
    private int value;

    @Override // org.mockito.asm.FieldVisitor
    public void visitEnd() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FieldWriter(ClassWriter classWriter, int i, String str, String str2, String str3, Object obj) {
        if (classWriter.firstField == null) {
            classWriter.firstField = this;
        } else {
            classWriter.lastField.next = this;
        }
        classWriter.lastField = this;
        this.cw = classWriter;
        this.access = i;
        this.name = classWriter.newUTF8(str);
        this.desc = classWriter.newUTF8(str2);
        if (str3 != null) {
            this.signature = classWriter.newUTF8(str3);
        }
        if (obj != null) {
            this.value = classWriter.newConstItem(obj).index;
        }
    }

    @Override // org.mockito.asm.FieldVisitor
    public AnnotationVisitor visitAnnotation(String str, boolean z) {
        ByteVector byteVector = new ByteVector();
        byteVector.putShort(this.cw.newUTF8(str)).putShort(0);
        AnnotationWriter annotationWriter = new AnnotationWriter(this.cw, true, byteVector, byteVector, 2);
        if (z) {
            annotationWriter.next = this.anns;
            this.anns = annotationWriter;
        } else {
            annotationWriter.next = this.ianns;
            this.ianns = annotationWriter;
        }
        return annotationWriter;
    }

    @Override // org.mockito.asm.FieldVisitor
    public void visitAttribute(Attribute attribute) {
        attribute.next = this.attrs;
        this.attrs = attribute;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getSize() {
        int i;
        if (this.value != 0) {
            this.cw.newUTF8("ConstantValue");
            i = 16;
        } else {
            i = 8;
        }
        if ((this.access & 4096) != 0 && (this.cw.version & Player.VOLUME_MAX) < 49) {
            this.cw.newUTF8("Synthetic");
            i += 6;
        }
        if ((this.access & 131072) != 0) {
            this.cw.newUTF8("Deprecated");
            i += 6;
        }
        if (this.signature != 0) {
            this.cw.newUTF8("Signature");
            i += 8;
        }
        if (this.anns != null) {
            this.cw.newUTF8("RuntimeVisibleAnnotations");
            i += this.anns.getSize() + 8;
        }
        if (this.ianns != null) {
            this.cw.newUTF8("RuntimeInvisibleAnnotations");
            i += this.ianns.getSize() + 8;
        }
        Attribute attribute = this.attrs;
        return attribute != null ? i + attribute.getSize(this.cw, null, 0, -1, -1) : i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void put(ByteVector byteVector) {
        byteVector.putShort(this.access).putShort(this.name).putShort(this.desc);
        int i = this.value != 0 ? 1 : 0;
        if ((this.access & 4096) != 0 && (this.cw.version & Player.VOLUME_MAX) < 49) {
            i++;
        }
        if ((this.access & 131072) != 0) {
            i++;
        }
        if (this.signature != 0) {
            i++;
        }
        if (this.anns != null) {
            i++;
        }
        if (this.ianns != null) {
            i++;
        }
        Attribute attribute = this.attrs;
        if (attribute != null) {
            i += attribute.getCount();
        }
        byteVector.putShort(i);
        if (this.value != 0) {
            byteVector.putShort(this.cw.newUTF8("ConstantValue"));
            byteVector.putInt(2).putShort(this.value);
        }
        if ((this.access & 4096) != 0 && (this.cw.version & Player.VOLUME_MAX) < 49) {
            byteVector.putShort(this.cw.newUTF8("Synthetic")).putInt(0);
        }
        if ((this.access & 131072) != 0) {
            byteVector.putShort(this.cw.newUTF8("Deprecated")).putInt(0);
        }
        if (this.signature != 0) {
            byteVector.putShort(this.cw.newUTF8("Signature"));
            byteVector.putInt(2).putShort(this.signature);
        }
        if (this.anns != null) {
            byteVector.putShort(this.cw.newUTF8("RuntimeVisibleAnnotations"));
            this.anns.put(byteVector);
        }
        if (this.ianns != null) {
            byteVector.putShort(this.cw.newUTF8("RuntimeInvisibleAnnotations"));
            this.ianns.put(byteVector);
        }
        Attribute attribute2 = this.attrs;
        if (attribute2 != null) {
            attribute2.put(this.cw, null, 0, -1, -1, byteVector);
        }
    }
}