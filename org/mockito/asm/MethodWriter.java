package org.mockito.asm;

import com.neutral.netsdk.NET_DVR_LOG_TYPE;
import org.MediaPlayer.PlayM4.Player;
import org.mockito.cglib.core.Constants;

/* JADX INFO: Access modifiers changed from: package-private */
public class MethodWriter implements MethodVisitor {
    static final int ACC_CONSTRUCTOR = 262144;
    static final int APPEND_FRAME = 252;
    static final int CHOP_FRAME = 248;
    private static final int FRAMES = 0;
    static final int FULL_FRAME = 255;
    private static final int MAXS = 1;
    private static final int NOTHING = 2;
    static final int RESERVED = 128;
    static final int SAME_FRAME = 0;
    static final int SAME_FRAME_EXTENDED = 251;
    static final int SAME_LOCALS_1_STACK_ITEM_FRAME = 64;
    static final int SAME_LOCALS_1_STACK_ITEM_FRAME_EXTENDED = 247;
    private int access;
    private ByteVector annd;
    private AnnotationWriter anns;
    private Attribute attrs;
    private Attribute cattrs;
    int classReaderLength;
    int classReaderOffset;
    private ByteVector code = new ByteVector();
    private final int compute;
    private Label currentBlock;
    final ClassWriter cw;
    private final int desc;
    private final String descriptor;
    int exceptionCount;
    int[] exceptions;
    private Handler firstHandler;
    private int[] frame;
    private int frameCount;
    private int frameIndex;
    private int handlerCount;
    private AnnotationWriter ianns;
    private AnnotationWriter[] ipanns;
    private Label labels;
    private Handler lastHandler;
    private ByteVector lineNumber;
    private int lineNumberCount;
    private ByteVector localVar;
    private int localVarCount;
    private ByteVector localVarType;
    private int localVarTypeCount;
    private int maxLocals;
    private int maxStack;
    private int maxStackSize;
    private final int name;
    MethodWriter next;
    private AnnotationWriter[] panns;
    private Label previousBlock;
    private int[] previousFrame;
    private int previousFrameOffset;
    private boolean resize;
    String signature;
    private ByteVector stackMap;
    private int stackSize;
    private int subroutines;
    private int synthetics;

    @Override // org.mockito.asm.MethodVisitor
    public void visitCode() {
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitEnd() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MethodWriter(ClassWriter classWriter, int i, String str, String str2, String str3, String[] strArr, boolean z, boolean z2) {
        if (classWriter.firstMethod == null) {
            classWriter.firstMethod = this;
        } else {
            classWriter.lastMethod.next = this;
        }
        classWriter.lastMethod = this;
        this.cw = classWriter;
        this.access = i;
        this.name = classWriter.newUTF8(str);
        this.desc = classWriter.newUTF8(str2);
        this.descriptor = str2;
        this.signature = str3;
        if (strArr != null && strArr.length > 0) {
            int length = strArr.length;
            this.exceptionCount = length;
            this.exceptions = new int[length];
            for (int i2 = 0; i2 < this.exceptionCount; i2++) {
                this.exceptions[i2] = classWriter.newClass(strArr[i2]);
            }
        }
        this.compute = z2 ? 0 : z ? 1 : 2;
        if (z || z2) {
            if (z2 && Constants.CONSTRUCTOR_NAME.equals(str)) {
                this.access |= ACC_CONSTRUCTOR;
            }
            int argumentsAndReturnSizes = getArgumentsAndReturnSizes(this.descriptor) >> 2;
            this.maxLocals = (i & 8) != 0 ? argumentsAndReturnSizes - 1 : argumentsAndReturnSizes;
            Label label = new Label();
            this.labels = label;
            label.status |= 8;
            visitLabel(this.labels);
        }
    }

    @Override // org.mockito.asm.MethodVisitor
    public AnnotationVisitor visitAnnotationDefault() {
        ByteVector byteVector = new ByteVector();
        this.annd = byteVector;
        return new AnnotationWriter(this.cw, false, byteVector, null, 0);
    }

    @Override // org.mockito.asm.MethodVisitor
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

    @Override // org.mockito.asm.MethodVisitor
    public AnnotationVisitor visitParameterAnnotation(int i, String str, boolean z) {
        ByteVector byteVector = new ByteVector();
        if ("Ljava/lang/Synthetic;".equals(str)) {
            this.synthetics = Math.max(this.synthetics, i + 1);
            return new AnnotationWriter(this.cw, false, byteVector, null, 0);
        }
        byteVector.putShort(this.cw.newUTF8(str)).putShort(0);
        AnnotationWriter annotationWriter = new AnnotationWriter(this.cw, true, byteVector, byteVector, 2);
        if (z) {
            if (this.panns == null) {
                this.panns = new AnnotationWriter[Type.getArgumentTypes(this.descriptor).length];
            }
            annotationWriter.next = this.panns[i];
            this.panns[i] = annotationWriter;
        } else {
            if (this.ipanns == null) {
                this.ipanns = new AnnotationWriter[Type.getArgumentTypes(this.descriptor).length];
            }
            annotationWriter.next = this.ipanns[i];
            this.ipanns[i] = annotationWriter;
        }
        return annotationWriter;
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitAttribute(Attribute attribute) {
        if (attribute.isCodeAttribute()) {
            attribute.next = this.cattrs;
            this.cattrs = attribute;
            return;
        }
        attribute.next = this.attrs;
        this.attrs = attribute;
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitFrame(int i, int i2, Object[] objArr, int i3, Object[] objArr2) {
        int i4;
        if (this.compute == 0) {
            return;
        }
        int i5 = 0;
        if (i == -1) {
            startFrame(this.code.length, i2, i3);
            for (int i6 = 0; i6 < i2; i6++) {
                if (objArr[i6] instanceof String) {
                    int[] iArr = this.frame;
                    int i7 = this.frameIndex;
                    this.frameIndex = i7 + 1;
                    iArr[i7] = 24117248 | this.cw.addType((String) objArr[i6]);
                } else if (objArr[i6] instanceof Integer) {
                    int[] iArr2 = this.frame;
                    int i8 = this.frameIndex;
                    this.frameIndex = i8 + 1;
                    iArr2[i8] = ((Integer) objArr[i6]).intValue();
                } else {
                    int[] iArr3 = this.frame;
                    int i9 = this.frameIndex;
                    this.frameIndex = i9 + 1;
                    iArr3[i9] = this.cw.addUninitializedType("", ((Label) objArr[i6]).position) | 25165824;
                }
            }
            while (i5 < i3) {
                if (objArr2[i5] instanceof String) {
                    int[] iArr4 = this.frame;
                    int i10 = this.frameIndex;
                    this.frameIndex = i10 + 1;
                    iArr4[i10] = this.cw.addType((String) objArr2[i5]) | 24117248;
                } else if (objArr2[i5] instanceof Integer) {
                    int[] iArr5 = this.frame;
                    int i11 = this.frameIndex;
                    this.frameIndex = i11 + 1;
                    iArr5[i11] = ((Integer) objArr2[i5]).intValue();
                } else {
                    int[] iArr6 = this.frame;
                    int i12 = this.frameIndex;
                    this.frameIndex = i12 + 1;
                    iArr6[i12] = this.cw.addUninitializedType("", ((Label) objArr2[i5]).position) | 25165824;
                }
                i5++;
            }
            endFrame();
            return;
        }
        if (this.stackMap == null) {
            this.stackMap = new ByteVector();
            i4 = this.code.length;
        } else {
            i4 = (this.code.length - this.previousFrameOffset) - 1;
        }
        if (i == 0) {
            this.stackMap.putByte(255).putShort(i4).putShort(i2);
            for (int i13 = 0; i13 < i2; i13++) {
                writeFrameType(objArr[i13]);
            }
            this.stackMap.putShort(i3);
            while (i5 < i3) {
                writeFrameType(objArr2[i5]);
                i5++;
            }
        } else if (i == 1) {
            this.stackMap.putByte(i2 + 251).putShort(i4);
            while (i5 < i2) {
                writeFrameType(objArr[i5]);
                i5++;
            }
        } else if (i == 2) {
            this.stackMap.putByte(251 - i2).putShort(i4);
        } else if (i != 3) {
            if (i == 4) {
                if (i4 < 64) {
                    this.stackMap.putByte(i4 + 64);
                } else {
                    this.stackMap.putByte(SAME_LOCALS_1_STACK_ITEM_FRAME_EXTENDED).putShort(i4);
                }
                writeFrameType(objArr2[0]);
            }
        } else if (i4 < 64) {
            this.stackMap.putByte(i4);
        } else {
            this.stackMap.putByte(251).putShort(i4);
        }
        this.previousFrameOffset = this.code.length;
        this.frameCount++;
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitInsn(int i) {
        this.code.putByte(i);
        Label label = this.currentBlock;
        if (label != null) {
            if (this.compute == 0) {
                label.frame.execute(i, 0, null, null);
            } else {
                int i2 = this.stackSize + Frame.SIZE[i];
                if (i2 > this.maxStackSize) {
                    this.maxStackSize = i2;
                }
                this.stackSize = i2;
            }
            if ((i < 172 || i > 177) && i != 191) {
                return;
            }
            noSuccessor();
        }
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitIntInsn(int i, int i2) {
        Label label = this.currentBlock;
        if (label != null) {
            if (this.compute == 0) {
                label.frame.execute(i, i2, null, null);
            } else if (i != 188) {
                int i3 = this.stackSize + 1;
                if (i3 > this.maxStackSize) {
                    this.maxStackSize = i3;
                }
                this.stackSize = i3;
            }
        }
        if (i == 17) {
            this.code.put12(i, i2);
        } else {
            this.code.put11(i, i2);
        }
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitVarInsn(int i, int i2) {
        Label label = this.currentBlock;
        if (label != null) {
            if (this.compute == 0) {
                label.frame.execute(i, i2, null, null);
            } else if (i == 169) {
                label.status |= 256;
                this.currentBlock.inputStackTop = this.stackSize;
                noSuccessor();
            } else {
                int i3 = this.stackSize + Frame.SIZE[i];
                if (i3 > this.maxStackSize) {
                    this.maxStackSize = i3;
                }
                this.stackSize = i3;
            }
        }
        if (this.compute != 2) {
            int i4 = (i == 22 || i == 24 || i == 55 || i == 57) ? i2 + 2 : i2 + 1;
            if (i4 > this.maxLocals) {
                this.maxLocals = i4;
            }
        }
        if (i2 < 4 && i != 169) {
            this.code.putByte((i < 54 ? ((i - 21) << 2) + 26 : ((i - 54) << 2) + 59) + i2);
        } else if (i2 >= 256) {
            this.code.putByte(NET_DVR_LOG_TYPE.MINOR_SET_PLANTABLE).put12(i, i2);
        } else {
            this.code.put11(i, i2);
        }
        if (i < 54 || this.compute != 0 || this.handlerCount <= 0) {
            return;
        }
        visitLabel(new Label());
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitTypeInsn(int i, String str) {
        Item newClassItem = this.cw.newClassItem(str);
        Label label = this.currentBlock;
        if (label != null) {
            if (this.compute == 0) {
                label.frame.execute(i, this.code.length, this.cw, newClassItem);
            } else if (i == 187) {
                int i2 = this.stackSize + 1;
                if (i2 > this.maxStackSize) {
                    this.maxStackSize = i2;
                }
                this.stackSize = i2;
            }
        }
        this.code.put12(i, newClassItem.index);
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitFieldInsn(int i, String str, String str2, String str3) {
        int i2;
        int i3;
        Item newFieldItem = this.cw.newFieldItem(str, str2, str3);
        Label label = this.currentBlock;
        if (label != null) {
            int i4 = 0;
            if (this.compute == 0) {
                label.frame.execute(i, 0, this.cw, newFieldItem);
            } else {
                char charAt = str3.charAt(0);
                int i5 = 1;
                int i6 = -2;
                switch (i) {
                    case 178:
                        i2 = this.stackSize + ((charAt == 'D' || charAt == 'J') ? 2 : 2);
                        break;
                    case 179:
                        i3 = this.stackSize;
                        if (charAt != 'D' && charAt != 'J') {
                            i6 = -1;
                        }
                        i2 = i6 + i3;
                        break;
                    case 180:
                        i2 = this.stackSize + ((charAt == 'D' || charAt == 'J') ? 1 : 1);
                        break;
                    default:
                        i3 = this.stackSize;
                        if (charAt == 'D' || charAt == 'J') {
                            i6 = -3;
                        }
                        i2 = i6 + i3;
                        break;
                }
                if (i2 > this.maxStackSize) {
                    this.maxStackSize = i2;
                }
                this.stackSize = i2;
            }
        }
        this.code.put12(i, newFieldItem.index);
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitMethodInsn(int i, String str, String str2, String str3) {
        int i2;
        boolean z = i == 185;
        Item newMethodItem = this.cw.newMethodItem(str, str2, str3, z);
        int i3 = newMethodItem.intVal;
        Label label = this.currentBlock;
        if (label != null) {
            if (this.compute == 0) {
                label.frame.execute(i, 0, this.cw, newMethodItem);
            } else {
                if (i3 == 0) {
                    i3 = getArgumentsAndReturnSizes(str3);
                    newMethodItem.intVal = i3;
                }
                if (i == 184) {
                    i2 = (this.stackSize - (i3 >> 2)) + (i3 & 3) + 1;
                } else {
                    i2 = (i3 & 3) + (this.stackSize - (i3 >> 2));
                }
                if (i2 > this.maxStackSize) {
                    this.maxStackSize = i2;
                }
                this.stackSize = i2;
            }
        }
        if (z) {
            if (i3 == 0) {
                i3 = getArgumentsAndReturnSizes(str3);
                newMethodItem.intVal = i3;
            }
            this.code.put12(185, newMethodItem.index).put11(i3 >> 2, 0);
            return;
        }
        this.code.put12(i, newMethodItem.index);
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitJumpInsn(int i, Label label) {
        Label label2 = this.currentBlock;
        Label label3 = null;
        if (label2 != null) {
            if (this.compute == 0) {
                label2.frame.execute(i, 0, null, null);
                label.getFirst().status |= 16;
                addSuccessor(0, label);
                if (i != 167) {
                    label3 = new Label();
                }
            } else if (i == 168) {
                if ((label.status & 512) == 0) {
                    label.status |= 512;
                    this.subroutines++;
                }
                this.currentBlock.status |= 128;
                addSuccessor(this.stackSize + 1, label);
                label3 = new Label();
            } else {
                int i2 = this.stackSize + Frame.SIZE[i];
                this.stackSize = i2;
                addSuccessor(i2, label);
            }
        }
        if ((label.status & 2) != 0 && label.position - this.code.length < -32768) {
            if (i == 167) {
                this.code.putByte(200);
            } else if (i == 168) {
                this.code.putByte(201);
            } else {
                if (label3 != null) {
                    label3.status |= 16;
                }
                this.code.putByte(i <= 166 ? ((i + 1) ^ 1) - 1 : i ^ 1);
                this.code.putShort(8);
                this.code.putByte(200);
            }
            ByteVector byteVector = this.code;
            label.put(this, byteVector, byteVector.length - 1, true);
        } else {
            this.code.putByte(i);
            ByteVector byteVector2 = this.code;
            label.put(this, byteVector2, byteVector2.length - 1, false);
        }
        if (this.currentBlock != null) {
            if (label3 != null) {
                visitLabel(label3);
            }
            if (i == 167) {
                noSuccessor();
            }
        }
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitLabel(Label label) {
        this.resize |= label.resolve(this, this.code.length, this.code.data);
        if ((label.status & 1) != 0) {
            return;
        }
        int i = this.compute;
        if (i != 0) {
            if (i == 1) {
                Label label2 = this.currentBlock;
                if (label2 != null) {
                    label2.outputStackMax = this.maxStackSize;
                    addSuccessor(this.stackSize, label);
                }
                this.currentBlock = label;
                this.stackSize = 0;
                this.maxStackSize = 0;
                Label label3 = this.previousBlock;
                if (label3 != null) {
                    label3.successor = label;
                }
                this.previousBlock = label;
                return;
            }
            return;
        }
        if (this.currentBlock != null) {
            if (label.position == this.currentBlock.position) {
                this.currentBlock.status |= label.status & 16;
                label.frame = this.currentBlock.frame;
                return;
            }
            addSuccessor(0, label);
        }
        this.currentBlock = label;
        if (label.frame == null) {
            label.frame = new Frame();
            label.frame.owner = label;
        }
        if (this.previousBlock != null) {
            if (label.position == this.previousBlock.position) {
                this.previousBlock.status |= label.status & 16;
                label.frame = this.previousBlock.frame;
                this.currentBlock = this.previousBlock;
                return;
            }
            this.previousBlock.successor = label;
        }
        this.previousBlock = label;
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitLdcInsn(Object obj) {
        int i;
        Item newConstItem = this.cw.newConstItem(obj);
        Label label = this.currentBlock;
        if (label != null) {
            if (this.compute == 0) {
                label.frame.execute(18, 0, this.cw, newConstItem);
            } else {
                if (newConstItem.type == 5 || newConstItem.type == 6) {
                    i = this.stackSize + 2;
                } else {
                    i = this.stackSize + 1;
                }
                if (i > this.maxStackSize) {
                    this.maxStackSize = i;
                }
                this.stackSize = i;
            }
        }
        int i2 = newConstItem.index;
        if (newConstItem.type == 5 || newConstItem.type == 6) {
            this.code.put12(20, i2);
        } else if (i2 >= 256) {
            this.code.put12(19, i2);
        } else {
            this.code.put11(18, i2);
        }
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitIincInsn(int i, int i2) {
        int i3;
        Label label = this.currentBlock;
        if (label != null && this.compute == 0) {
            label.frame.execute(132, i, null, null);
        }
        if (this.compute != 2 && (i3 = i + 1) > this.maxLocals) {
            this.maxLocals = i3;
        }
        if (i > 255 || i2 > 127 || i2 < -128) {
            this.code.putByte(NET_DVR_LOG_TYPE.MINOR_SET_PLANTABLE).put12(132, i).putShort(i2);
        } else {
            this.code.putByte(132).put11(i, i2);
        }
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitTableSwitchInsn(int i, int i2, Label label, Label[] labelArr) {
        int i3 = this.code.length;
        this.code.putByte(170);
        this.code.length += (4 - (this.code.length % 4)) % 4;
        label.put(this, this.code, i3, true);
        this.code.putInt(i).putInt(i2);
        for (Label label2 : labelArr) {
            label2.put(this, this.code, i3, true);
        }
        visitSwitchInsn(label, labelArr);
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitLookupSwitchInsn(Label label, int[] iArr, Label[] labelArr) {
        int i = this.code.length;
        this.code.putByte(171);
        this.code.length += (4 - (this.code.length % 4)) % 4;
        label.put(this, this.code, i, true);
        this.code.putInt(labelArr.length);
        for (int i2 = 0; i2 < labelArr.length; i2++) {
            this.code.putInt(iArr[i2]);
            labelArr[i2].put(this, this.code, i, true);
        }
        visitSwitchInsn(label, labelArr);
    }

    private void visitSwitchInsn(Label label, Label[] labelArr) {
        Label label2 = this.currentBlock;
        if (label2 != null) {
            if (this.compute == 0) {
                label2.frame.execute(171, 0, null, null);
                addSuccessor(0, label);
                label.getFirst().status |= 16;
                for (int i = 0; i < labelArr.length; i++) {
                    addSuccessor(0, labelArr[i]);
                    labelArr[i].getFirst().status |= 16;
                }
            } else {
                int i2 = this.stackSize - 1;
                this.stackSize = i2;
                addSuccessor(i2, label);
                for (Label label3 : labelArr) {
                    addSuccessor(this.stackSize, label3);
                }
            }
            noSuccessor();
        }
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitMultiANewArrayInsn(String str, int i) {
        Item newClassItem = this.cw.newClassItem(str);
        Label label = this.currentBlock;
        if (label != null) {
            if (this.compute == 0) {
                label.frame.execute(197, i, this.cw, newClassItem);
            } else {
                this.stackSize += 1 - i;
            }
        }
        this.code.put12(197, newClassItem.index).putByte(i);
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitTryCatchBlock(Label label, Label label2, Label label3, String str) {
        this.handlerCount++;
        Handler handler = new Handler();
        handler.start = label;
        handler.end = label2;
        handler.handler = label3;
        handler.desc = str;
        handler.type = str != null ? this.cw.newClass(str) : 0;
        Handler handler2 = this.lastHandler;
        if (handler2 == null) {
            this.firstHandler = handler;
        } else {
            handler2.next = handler;
        }
        this.lastHandler = handler;
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitLocalVariable(String str, String str2, String str3, Label label, Label label2, int i) {
        int i2 = 1;
        if (str3 != null) {
            if (this.localVarType == null) {
                this.localVarType = new ByteVector();
            }
            this.localVarTypeCount++;
            this.localVarType.putShort(label.position).putShort(label2.position - label.position).putShort(this.cw.newUTF8(str)).putShort(this.cw.newUTF8(str3)).putShort(i);
        }
        if (this.localVar == null) {
            this.localVar = new ByteVector();
        }
        this.localVarCount++;
        this.localVar.putShort(label.position).putShort(label2.position - label.position).putShort(this.cw.newUTF8(str)).putShort(this.cw.newUTF8(str2)).putShort(i);
        if (this.compute != 2) {
            char charAt = str2.charAt(0);
            int i3 = i + ((charAt == 'J' || charAt == 'D') ? 2 : 2);
            if (i3 > this.maxLocals) {
                this.maxLocals = i3;
            }
        }
    }

    @Override // org.mockito.asm.MethodVisitor
    public void visitLineNumber(int i, Label label) {
        if (this.lineNumber == null) {
            this.lineNumber = new ByteVector();
        }
        this.lineNumberCount++;
        this.lineNumber.putShort(label.position);
        this.lineNumber.putShort(i);
    }

    /*  JADX ERROR: JadxOverflowException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxOverflowException: LoopRegionVisitor.assignOnlyInLoop endless recursion
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:56)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:30)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:18)
        */
    @Override // org.mockito.asm.MethodVisitor
    public void visitMaxs(int r13, int r14) {
        /*
            Method dump skipped, instructions count: 473
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mockito.asm.MethodWriter.visitMaxs(int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getArgumentsAndReturnSizes(String str) {
        int i;
        char charAt;
        int i2 = 1;
        int i3 = 1;
        int i4 = 1;
        while (true) {
            i = i3 + 1;
            char charAt2 = str.charAt(i3);
            if (charAt2 == ')') {
                break;
            } else if (charAt2 == 'L') {
                while (true) {
                    i3 = i + 1;
                    if (str.charAt(i) == ';') {
                        break;
                    }
                    i = i3;
                }
                i4++;
            } else {
                if (charAt2 == '[') {
                    while (true) {
                        charAt = str.charAt(i);
                        if (charAt != '[') {
                            break;
                        }
                        i++;
                    }
                    if (charAt == 'D' || charAt == 'J') {
                        i4--;
                    }
                } else {
                    i4 = (charAt2 == 'D' || charAt2 == 'J') ? i4 + 2 : i4 + 1;
                }
                i3 = i;
            }
        }
        char charAt3 = str.charAt(i);
        int i5 = i4 << 2;
        if (charAt3 == 'V') {
            i2 = 0;
        } else if (charAt3 == 'D' || charAt3 == 'J') {
            i2 = 2;
        }
        return i5 | i2;
    }

    private void addSuccessor(int i, Label label) {
        Edge edge = new Edge();
        edge.info = i;
        edge.successor = label;
        edge.next = this.currentBlock.successors;
        this.currentBlock.successors = edge;
    }

    private void noSuccessor() {
        if (this.compute == 0) {
            Label label = new Label();
            label.frame = new Frame();
            label.frame.owner = label;
            label.resolve(this, this.code.length, this.code.data);
            this.previousBlock.successor = label;
            this.previousBlock = label;
        } else {
            this.currentBlock.outputStackMax = this.maxStackSize;
        }
        this.currentBlock = null;
    }

    private void visitFrame(Frame frame) {
        int[] iArr = frame.inputLocals;
        int[] iArr2 = frame.inputStack;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < iArr.length) {
            int i5 = iArr[i2];
            if (i5 == 16777216) {
                i4++;
            } else {
                i3 += i4 + 1;
                i4 = 0;
            }
            if (i5 == 16777220 || i5 == 16777219) {
                i2++;
            }
            i2++;
        }
        int i6 = 0;
        int i7 = 0;
        while (i6 < iArr2.length) {
            int i8 = iArr2[i6];
            i7++;
            if (i8 == 16777220 || i8 == 16777219) {
                i6++;
            }
            i6++;
        }
        startFrame(frame.owner.position, i3, i7);
        int i9 = 0;
        while (i3 > 0) {
            int i10 = iArr[i9];
            int[] iArr3 = this.frame;
            int i11 = this.frameIndex;
            this.frameIndex = i11 + 1;
            iArr3[i11] = i10;
            if (i10 == 16777220 || i10 == 16777219) {
                i9++;
            }
            i9++;
            i3--;
        }
        while (i < iArr2.length) {
            int i12 = iArr2[i];
            int[] iArr4 = this.frame;
            int i13 = this.frameIndex;
            this.frameIndex = i13 + 1;
            iArr4[i13] = i12;
            if (i12 == 16777220 || i12 == 16777219) {
                i++;
            }
            i++;
        }
        endFrame();
    }

    private void startFrame(int i, int i2, int i3) {
        int i4 = i2 + 3 + i3;
        int[] iArr = this.frame;
        if (iArr == null || iArr.length < i4) {
            this.frame = new int[i4];
        }
        int[] iArr2 = this.frame;
        iArr2[0] = i;
        iArr2[1] = i2;
        iArr2[2] = i3;
        this.frameIndex = 3;
    }

    private void endFrame() {
        if (this.previousFrame != null) {
            if (this.stackMap == null) {
                this.stackMap = new ByteVector();
            }
            writeFrame();
            this.frameCount++;
        }
        this.previousFrame = this.frame;
        this.frame = null;
    }

    private void writeFrame() {
        int i;
        int i2;
        char c;
        int[] iArr = this.frame;
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = 0;
        if ((this.cw.version & Player.VOLUME_MAX) < 50) {
            this.stackMap.putShort(this.frame[0]).putShort(i3);
            int i6 = i3 + 3;
            writeFrameTypes(3, i6);
            this.stackMap.putShort(i4);
            writeFrameTypes(i6, i4 + i6);
            return;
        }
        int[] iArr2 = this.previousFrame;
        int i7 = iArr2[1];
        if (this.frameCount == 0) {
            i = this.frame[0];
        } else {
            i = (this.frame[0] - iArr2[0]) - 1;
        }
        if (i4 == 0) {
            i2 = i3 - i7;
            switch (i2) {
                case -3:
                case -2:
                case -1:
                    i7 = i3;
                    c = 248;
                    break;
                case 0:
                    if (i >= 64) {
                        c = 251;
                        break;
                    } else {
                        c = 0;
                        break;
                    }
                case 1:
                case 2:
                case 3:
                    c = 252;
                    break;
                default:
                    c = 255;
                    break;
            }
        } else if (i3 == i7 && i4 == 1) {
            c = i < 63 ? '@' : (char) 247;
            i2 = 0;
        } else {
            i2 = 0;
            c = 255;
        }
        if (c != 255) {
            int i8 = 3;
            while (true) {
                if (i5 < i7) {
                    if (this.frame[i8] != this.previousFrame[i8]) {
                        c = 255;
                    } else {
                        i8++;
                        i5++;
                    }
                }
            }
        }
        if (c == 0) {
            this.stackMap.putByte(i);
        } else if (c == '@') {
            this.stackMap.putByte(i + 64);
            writeFrameTypes(i3 + 3, i3 + 4);
        } else if (c == SAME_LOCALS_1_STACK_ITEM_FRAME_EXTENDED) {
            this.stackMap.putByte(SAME_LOCALS_1_STACK_ITEM_FRAME_EXTENDED).putShort(i);
            writeFrameTypes(i3 + 3, i3 + 4);
        } else if (c == CHOP_FRAME) {
            this.stackMap.putByte(i2 + 251).putShort(i);
        } else if (c == 251) {
            this.stackMap.putByte(251).putShort(i);
        } else if (c == 252) {
            this.stackMap.putByte(i2 + 251).putShort(i);
            writeFrameTypes(i7 + 3, i3 + 3);
        } else {
            this.stackMap.putByte(255).putShort(i).putShort(i3);
            int i9 = i3 + 3;
            writeFrameTypes(3, i9);
            this.stackMap.putShort(i4);
            writeFrameTypes(i9, i4 + i9);
        }
    }

    private void writeFrameTypes(int i, int i2) {
        while (i < i2) {
            int i3 = this.frame[i];
            int i4 = (-268435456) & i3;
            if (i4 == 0) {
                int i5 = i3 & 1048575;
                int i6 = i3 & 267386880;
                if (i6 == 24117248) {
                    ByteVector putByte = this.stackMap.putByte(7);
                    ClassWriter classWriter = this.cw;
                    putByte.putShort(classWriter.newClass(classWriter.typeTable[i5].strVal1));
                } else if (i6 == 25165824) {
                    this.stackMap.putByte(8).putShort(this.cw.typeTable[i5].intVal);
                } else {
                    this.stackMap.putByte(i5);
                }
            } else {
                StringBuffer stringBuffer = new StringBuffer();
                int i7 = i4 >> 28;
                while (true) {
                    int i8 = i7 - 1;
                    if (i7 > 0) {
                        stringBuffer.append('[');
                        i7 = i8;
                    } else {
                        if ((i3 & 267386880) == 24117248) {
                            stringBuffer.append('L');
                            stringBuffer.append(this.cw.typeTable[i3 & 1048575].strVal1);
                            stringBuffer.append(';');
                        } else {
                            int i9 = i3 & 15;
                            if (i9 == 1) {
                                stringBuffer.append('I');
                            } else if (i9 == 2) {
                                stringBuffer.append('F');
                            } else if (i9 == 3) {
                                stringBuffer.append('D');
                            } else {
                                switch (i9) {
                                    case 9:
                                        stringBuffer.append('Z');
                                        break;
                                    case 10:
                                        stringBuffer.append('B');
                                        break;
                                    case 11:
                                        stringBuffer.append('C');
                                        break;
                                    case 12:
                                        stringBuffer.append('S');
                                        break;
                                    default:
                                        stringBuffer.append('J');
                                        break;
                                }
                            }
                        }
                        this.stackMap.putByte(7).putShort(this.cw.newClass(stringBuffer.toString()));
                    }
                }
            }
            i++;
        }
    }

    private void writeFrameType(Object obj) {
        if (obj instanceof String) {
            this.stackMap.putByte(7).putShort(this.cw.newClass((String) obj));
        } else if (obj instanceof Integer) {
            this.stackMap.putByte(((Integer) obj).intValue());
        } else {
            this.stackMap.putByte(8).putShort(((Label) obj).position);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int getSize() {
        int i;
        if (this.classReaderOffset != 0) {
            return this.classReaderLength + 6;
        }
        if (this.resize) {
            resizeInstructions();
        }
        if (this.code.length > 0) {
            this.cw.newUTF8("Code");
            i = this.code.length + 18 + (this.handlerCount * 8) + 8;
            if (this.localVar != null) {
                this.cw.newUTF8("LocalVariableTable");
                i += this.localVar.length + 8;
            }
            if (this.localVarType != null) {
                this.cw.newUTF8("LocalVariableTypeTable");
                i += this.localVarType.length + 8;
            }
            if (this.lineNumber != null) {
                this.cw.newUTF8("LineNumberTable");
                i += this.lineNumber.length + 8;
            }
            if (this.stackMap != null) {
                this.cw.newUTF8((this.cw.version & Player.VOLUME_MAX) >= 50 ? "StackMapTable" : "StackMap");
                i += this.stackMap.length + 8;
            }
            Attribute attribute = this.cattrs;
            if (attribute != null) {
                i += attribute.getSize(this.cw, this.code.data, this.code.length, this.maxStack, this.maxLocals);
            }
        } else {
            i = 8;
        }
        if (this.exceptionCount > 0) {
            this.cw.newUTF8("Exceptions");
            i += (this.exceptionCount * 2) + 8;
        }
        if ((this.access & 4096) != 0 && (65535 & this.cw.version) < 49) {
            this.cw.newUTF8("Synthetic");
            i += 6;
        }
        if ((this.access & 131072) != 0) {
            this.cw.newUTF8("Deprecated");
            i += 6;
        }
        if (this.signature != null) {
            this.cw.newUTF8("Signature");
            this.cw.newUTF8(this.signature);
            i += 8;
        }
        if (this.annd != null) {
            this.cw.newUTF8("AnnotationDefault");
            i += this.annd.length + 6;
        }
        if (this.anns != null) {
            this.cw.newUTF8("RuntimeVisibleAnnotations");
            i += this.anns.getSize() + 8;
        }
        if (this.ianns != null) {
            this.cw.newUTF8("RuntimeInvisibleAnnotations");
            i += this.ianns.getSize() + 8;
        }
        if (this.panns != null) {
            this.cw.newUTF8("RuntimeVisibleParameterAnnotations");
            AnnotationWriter[] annotationWriterArr = this.panns;
            i += ((annotationWriterArr.length - this.synthetics) * 2) + 7;
            for (int length = annotationWriterArr.length - 1; length >= this.synthetics; length--) {
                AnnotationWriter[] annotationWriterArr2 = this.panns;
                i += annotationWriterArr2[length] == null ? 0 : annotationWriterArr2[length].getSize();
            }
        }
        if (this.ipanns != null) {
            this.cw.newUTF8("RuntimeInvisibleParameterAnnotations");
            AnnotationWriter[] annotationWriterArr3 = this.ipanns;
            i += ((annotationWriterArr3.length - this.synthetics) * 2) + 7;
            for (int length2 = annotationWriterArr3.length - 1; length2 >= this.synthetics; length2--) {
                AnnotationWriter[] annotationWriterArr4 = this.ipanns;
                i += annotationWriterArr4[length2] == null ? 0 : annotationWriterArr4[length2].getSize();
            }
        }
        Attribute attribute2 = this.attrs;
        return attribute2 != null ? i + attribute2.getSize(this.cw, null, 0, -1, -1) : i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void put(ByteVector byteVector) {
        byteVector.putShort(this.access).putShort(this.name).putShort(this.desc);
        if (this.classReaderOffset != 0) {
            byteVector.putByteArray(this.cw.cr.b, this.classReaderOffset, this.classReaderLength);
            return;
        }
        int i = this.code.length > 0 ? 1 : 0;
        if (this.exceptionCount > 0) {
            i++;
        }
        if ((this.access & 4096) != 0 && (this.cw.version & Player.VOLUME_MAX) < 49) {
            i++;
        }
        if ((this.access & 131072) != 0) {
            i++;
        }
        if (this.signature != null) {
            i++;
        }
        if (this.annd != null) {
            i++;
        }
        if (this.anns != null) {
            i++;
        }
        if (this.ianns != null) {
            i++;
        }
        if (this.panns != null) {
            i++;
        }
        if (this.ipanns != null) {
            i++;
        }
        Attribute attribute = this.attrs;
        if (attribute != null) {
            i += attribute.getCount();
        }
        byteVector.putShort(i);
        if (this.code.length > 0) {
            int i2 = this.code.length + 12 + (this.handlerCount * 8);
            ByteVector byteVector2 = this.localVar;
            if (byteVector2 != null) {
                i2 += byteVector2.length + 8;
            }
            ByteVector byteVector3 = this.localVarType;
            if (byteVector3 != null) {
                i2 += byteVector3.length + 8;
            }
            ByteVector byteVector4 = this.lineNumber;
            if (byteVector4 != null) {
                i2 += byteVector4.length + 8;
            }
            ByteVector byteVector5 = this.stackMap;
            if (byteVector5 != null) {
                i2 += byteVector5.length + 8;
            }
            Attribute attribute2 = this.cattrs;
            if (attribute2 != null) {
                i2 += attribute2.getSize(this.cw, this.code.data, this.code.length, this.maxStack, this.maxLocals);
            }
            byteVector.putShort(this.cw.newUTF8("Code")).putInt(i2);
            byteVector.putShort(this.maxStack).putShort(this.maxLocals);
            byteVector.putInt(this.code.length).putByteArray(this.code.data, 0, this.code.length);
            byteVector.putShort(this.handlerCount);
            if (this.handlerCount > 0) {
                for (Handler handler = this.firstHandler; handler != null; handler = handler.next) {
                    byteVector.putShort(handler.start.position).putShort(handler.end.position).putShort(handler.handler.position).putShort(handler.type);
                }
            }
            int i3 = this.localVar != null ? 1 : 0;
            if (this.localVarType != null) {
                i3++;
            }
            if (this.lineNumber != null) {
                i3++;
            }
            if (this.stackMap != null) {
                i3++;
            }
            Attribute attribute3 = this.cattrs;
            if (attribute3 != null) {
                i3 += attribute3.getCount();
            }
            byteVector.putShort(i3);
            if (this.localVar != null) {
                byteVector.putShort(this.cw.newUTF8("LocalVariableTable"));
                byteVector.putInt(this.localVar.length + 2).putShort(this.localVarCount);
                byteVector.putByteArray(this.localVar.data, 0, this.localVar.length);
            }
            if (this.localVarType != null) {
                byteVector.putShort(this.cw.newUTF8("LocalVariableTypeTable"));
                byteVector.putInt(this.localVarType.length + 2).putShort(this.localVarTypeCount);
                byteVector.putByteArray(this.localVarType.data, 0, this.localVarType.length);
            }
            if (this.lineNumber != null) {
                byteVector.putShort(this.cw.newUTF8("LineNumberTable"));
                byteVector.putInt(this.lineNumber.length + 2).putShort(this.lineNumberCount);
                byteVector.putByteArray(this.lineNumber.data, 0, this.lineNumber.length);
            }
            if (this.stackMap != null) {
                byteVector.putShort(this.cw.newUTF8((this.cw.version & Player.VOLUME_MAX) >= 50 ? "StackMapTable" : "StackMap"));
                byteVector.putInt(this.stackMap.length + 2).putShort(this.frameCount);
                byteVector.putByteArray(this.stackMap.data, 0, this.stackMap.length);
            }
            Attribute attribute4 = this.cattrs;
            if (attribute4 != null) {
                attribute4.put(this.cw, this.code.data, this.code.length, this.maxLocals, this.maxStack, byteVector);
            }
        }
        if (this.exceptionCount > 0) {
            byteVector.putShort(this.cw.newUTF8("Exceptions")).putInt((this.exceptionCount * 2) + 2);
            byteVector.putShort(this.exceptionCount);
            for (int i4 = 0; i4 < this.exceptionCount; i4++) {
                byteVector.putShort(this.exceptions[i4]);
            }
        }
        if ((this.access & 4096) != 0 && (this.cw.version & Player.VOLUME_MAX) < 49) {
            byteVector.putShort(this.cw.newUTF8("Synthetic")).putInt(0);
        }
        if ((this.access & 131072) != 0) {
            byteVector.putShort(this.cw.newUTF8("Deprecated")).putInt(0);
        }
        if (this.signature != null) {
            byteVector.putShort(this.cw.newUTF8("Signature")).putInt(2).putShort(this.cw.newUTF8(this.signature));
        }
        if (this.annd != null) {
            byteVector.putShort(this.cw.newUTF8("AnnotationDefault"));
            byteVector.putInt(this.annd.length);
            byteVector.putByteArray(this.annd.data, 0, this.annd.length);
        }
        if (this.anns != null) {
            byteVector.putShort(this.cw.newUTF8("RuntimeVisibleAnnotations"));
            this.anns.put(byteVector);
        }
        if (this.ianns != null) {
            byteVector.putShort(this.cw.newUTF8("RuntimeInvisibleAnnotations"));
            this.ianns.put(byteVector);
        }
        if (this.panns != null) {
            byteVector.putShort(this.cw.newUTF8("RuntimeVisibleParameterAnnotations"));
            AnnotationWriter.put(this.panns, this.synthetics, byteVector);
        }
        if (this.ipanns != null) {
            byteVector.putShort(this.cw.newUTF8("RuntimeInvisibleParameterAnnotations"));
            AnnotationWriter.put(this.ipanns, this.synthetics, byteVector);
        }
        Attribute attribute5 = this.attrs;
        if (attribute5 != null) {
            attribute5.put(this.cw, null, 0, -1, -1, byteVector);
        }
    }

    private void resizeInstructions() {
        int i;
        char c;
        int readShort;
        int readShort2;
        int i2;
        int i3;
        byte[] bArr = this.code.data;
        int[] iArr = new int[0];
        int[] iArr2 = new int[0];
        boolean[] zArr = new boolean[this.code.length];
        int i4 = 3;
        do {
            if (i4 == 3) {
                i4 = 2;
            }
            int i5 = 0;
            while (true) {
                i = 218;
                c = 132;
                if (i5 < bArr.length) {
                    int i6 = bArr[i5] & 255;
                    switch (ClassWriter.TYPE[i6]) {
                        case 0:
                        case 4:
                            i5++;
                            i2 = 0;
                            break;
                        case 1:
                        case 3:
                        case 10:
                            i5 += 2;
                            i2 = 0;
                            break;
                        case 2:
                        case 5:
                        case 6:
                        case 11:
                        case 12:
                            i5 += 3;
                            i2 = 0;
                            break;
                        case 7:
                        case 9:
                            i5 += 5;
                            i2 = 0;
                            break;
                        case 8:
                            if (i6 > 201) {
                                i6 = i6 < 218 ? i6 - 49 : i6 - 20;
                                readShort2 = readUnsignedShort(bArr, i5 + 1);
                            } else {
                                readShort2 = readShort(bArr, i5 + 1);
                            }
                            int newOffset = getNewOffset(iArr, iArr2, i5, readShort2 + i5);
                            if ((newOffset < -32768 || newOffset > 32767) && !zArr[i5]) {
                                int i7 = (i6 == 167 || i6 == 168) ? 2 : 5;
                                zArr[i5] = true;
                                i2 = i7;
                            } else {
                                i2 = 0;
                            }
                            i5 += 3;
                            break;
                        case 13:
                            if (i4 == 1) {
                                i3 = -(getNewOffset(iArr, iArr2, 0, i5) & 3);
                            } else if (!zArr[i5]) {
                                i3 = i5 & 3;
                                zArr[i5] = true;
                            } else {
                                i2 = 0;
                                int i8 = (i5 + 4) - (i5 & 3);
                                i5 = i8 + (((readInt(bArr, i8 + 8) - readInt(bArr, i8 + 4)) + 1) * 4) + 12;
                                break;
                            }
                            i2 = i3;
                            int i82 = (i5 + 4) - (i5 & 3);
                            i5 = i82 + (((readInt(bArr, i82 + 8) - readInt(bArr, i82 + 4)) + 1) * 4) + 12;
                        case 14:
                            if (i4 == 1) {
                                i2 = -(getNewOffset(iArr, iArr2, 0, i5) & 3);
                            } else if (zArr[i5]) {
                                i2 = 0;
                            } else {
                                i2 = i5 & 3;
                                zArr[i5] = true;
                            }
                            int i9 = (i5 + 4) - (i5 & 3);
                            i5 = i9 + (readInt(bArr, i9 + 4) * 8) + 8;
                            break;
                        case 16:
                            if ((bArr[i5 + 1] & 255) == 132) {
                                i5 += 6;
                                i2 = 0;
                                break;
                            }
                        case 15:
                        default:
                            i5 += 4;
                            i2 = 0;
                            break;
                    }
                    if (i2 != 0) {
                        int[] iArr3 = new int[iArr.length + 1];
                        int[] iArr4 = new int[iArr2.length + 1];
                        System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                        System.arraycopy(iArr2, 0, iArr4, 0, iArr2.length);
                        iArr3[iArr.length] = i5;
                        iArr4[iArr2.length] = i2;
                        iArr = iArr3;
                        iArr2 = iArr4;
                        if (i2 > 0) {
                            i4 = 3;
                        }
                    }
                } else if (i4 < 3) {
                    i4--;
                    continue;
                }
            }
        } while (i4 != 0);
        ByteVector byteVector = new ByteVector(this.code.length);
        int i10 = 0;
        while (i10 < this.code.length) {
            int i11 = bArr[i10] & 255;
            switch (ClassWriter.TYPE[i11]) {
                case 0:
                case 4:
                    byteVector.putByte(i11);
                    i10++;
                    continue;
                    i = 218;
                    c = 132;
                case 1:
                case 3:
                case 10:
                    byteVector.putByteArray(bArr, i10, 2);
                    i10 += 2;
                    continue;
                    i = 218;
                    c = 132;
                case 2:
                case 5:
                case 6:
                case 11:
                case 12:
                    byteVector.putByteArray(bArr, i10, 3);
                    i10 += 3;
                    continue;
                    i = 218;
                    c = 132;
                case 7:
                    byteVector.putByteArray(bArr, i10, 5);
                    i10 += 5;
                    continue;
                    i = 218;
                    c = 132;
                case 8:
                    if (i11 > 201) {
                        i11 = i11 < i ? i11 - 49 : i11 - 20;
                        readShort = readUnsignedShort(bArr, i10 + 1);
                    } else {
                        readShort = readShort(bArr, i10 + 1);
                    }
                    int newOffset2 = getNewOffset(iArr, iArr2, i10, readShort + i10);
                    if (zArr[i10]) {
                        if (i11 == 167) {
                            byteVector.putByte(200);
                        } else if (i11 == 168) {
                            byteVector.putByte(201);
                        } else {
                            byteVector.putByte(i11 <= 166 ? ((i11 + 1) ^ 1) - 1 : i11 ^ 1);
                            byteVector.putShort(8);
                            byteVector.putByte(200);
                            newOffset2 -= 3;
                        }
                        byteVector.putInt(newOffset2);
                    } else {
                        byteVector.putByte(i11);
                        byteVector.putShort(newOffset2);
                    }
                    i10 += 3;
                    break;
                case 9:
                    int newOffset3 = getNewOffset(iArr, iArr2, i10, readInt(bArr, i10 + 1) + i10);
                    byteVector.putByte(i11);
                    byteVector.putInt(newOffset3);
                    i10 += 5;
                    break;
                case 13:
                    int i12 = (i10 + 4) - (i10 & 3);
                    byteVector.putByte(170);
                    byteVector.length += (4 - (byteVector.length % 4)) % 4;
                    int i13 = i12 + 4;
                    byteVector.putInt(getNewOffset(iArr, iArr2, i10, readInt(bArr, i12) + i10));
                    int readInt = readInt(bArr, i13);
                    int i14 = i13 + 4;
                    byteVector.putInt(readInt);
                    int i15 = i14 + 4;
                    byteVector.putInt(readInt(bArr, i15 - 4));
                    for (int readInt2 = (readInt(bArr, i14) - readInt) + 1; readInt2 > 0; readInt2--) {
                        i15 += 4;
                        byteVector.putInt(getNewOffset(iArr, iArr2, i10, readInt(bArr, i15) + i10));
                    }
                    i10 = i15;
                    break;
                case 14:
                    int i16 = (i10 + 4) - (i10 & 3);
                    byteVector.putByte(171);
                    byteVector.length += (4 - (byteVector.length % 4)) % 4;
                    int i17 = i16 + 4;
                    byteVector.putInt(getNewOffset(iArr, iArr2, i10, readInt(bArr, i16) + i10));
                    int readInt3 = readInt(bArr, i17);
                    int i18 = i17 + 4;
                    byteVector.putInt(readInt3);
                    while (readInt3 > 0) {
                        byteVector.putInt(readInt(bArr, i18));
                        int i19 = i18 + 4;
                        i18 = i19 + 4;
                        byteVector.putInt(getNewOffset(iArr, iArr2, i10, readInt(bArr, i19) + i10));
                        readInt3--;
                    }
                    i10 = i18;
                    break;
                case 15:
                default:
                    byteVector.putByteArray(bArr, i10, 4);
                    i10 += 4;
                    continue;
                    i = 218;
                    c = 132;
                case 16:
                    if ((bArr[i10 + 1] & 255) == c) {
                        byteVector.putByteArray(bArr, i10, 6);
                        i10 += 6;
                        break;
                    } else {
                        byteVector.putByteArray(bArr, i10, 4);
                        i10 += 4;
                        break;
                    }
            }
            i = 218;
            c = 132;
        }
        if (this.frameCount > 0) {
            if (this.compute == 0) {
                this.frameCount = 0;
                this.stackMap = null;
                this.previousFrame = null;
                this.frame = null;
                Frame frame = new Frame();
                frame.owner = this.labels;
                frame.initInputFrame(this.cw, this.access, Type.getArgumentTypes(this.descriptor), this.maxLocals);
                visitFrame(frame);
                for (Label label = this.labels; label != null; label = label.successor) {
                    int i20 = label.position - 3;
                    if ((label.status & 32) != 0 || (i20 >= 0 && zArr[i20])) {
                        getNewOffset(iArr, iArr2, label);
                        visitFrame(label.frame);
                    }
                }
            } else {
                this.cw.invalidFrames = true;
            }
        }
        for (Handler handler = this.firstHandler; handler != null; handler = handler.next) {
            getNewOffset(iArr, iArr2, handler.start);
            getNewOffset(iArr, iArr2, handler.end);
            getNewOffset(iArr, iArr2, handler.handler);
        }
        int i21 = 0;
        while (i21 < 2) {
            ByteVector byteVector2 = i21 == 0 ? this.localVar : this.localVarType;
            if (byteVector2 != null) {
                byte[] bArr2 = byteVector2.data;
                for (int i22 = 0; i22 < byteVector2.length; i22 += 10) {
                    int readUnsignedShort = readUnsignedShort(bArr2, i22);
                    int newOffset4 = getNewOffset(iArr, iArr2, 0, readUnsignedShort);
                    writeShort(bArr2, i22, newOffset4);
                    int i23 = i22 + 2;
                    writeShort(bArr2, i23, getNewOffset(iArr, iArr2, 0, readUnsignedShort + readUnsignedShort(bArr2, i23)) - newOffset4);
                }
            }
            i21++;
        }
        ByteVector byteVector3 = this.lineNumber;
        if (byteVector3 != null) {
            byte[] bArr3 = byteVector3.data;
            for (int i24 = 0; i24 < this.lineNumber.length; i24 += 4) {
                writeShort(bArr3, i24, getNewOffset(iArr, iArr2, 0, readUnsignedShort(bArr3, i24)));
            }
        }
        for (Attribute attribute = this.cattrs; attribute != null; attribute = attribute.next) {
            Label[] labels = attribute.getLabels();
            if (labels != null) {
                for (int length = labels.length - 1; length >= 0; length--) {
                    getNewOffset(iArr, iArr2, labels[length]);
                }
            }
        }
        this.code = byteVector;
    }

    static int readUnsignedShort(byte[] bArr, int i) {
        return (bArr[i + 1] & 255) | ((bArr[i] & 255) << 8);
    }

    static short readShort(byte[] bArr, int i) {
        return (short) ((bArr[i + 1] & 255) | ((bArr[i] & 255) << 8));
    }

    static int readInt(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    static void writeShort(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >>> 8);
        bArr[i + 1] = (byte) i2;
    }

    static int getNewOffset(int[] iArr, int[] iArr2, int i, int i2) {
        int i3 = i2 - i;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            if (i < iArr[i4] && iArr[i4] <= i2) {
                i3 += iArr2[i4];
            } else if (i2 < iArr[i4] && iArr[i4] <= i) {
                i3 -= iArr2[i4];
            }
        }
        return i3;
    }

    static void getNewOffset(int[] iArr, int[] iArr2, Label label) {
        if ((label.status & 4) == 0) {
            label.position = getNewOffset(iArr, iArr2, 0, label.position);
            label.status |= 4;
        }
    }
}