package org.mockito.asm.util;

import org.mockito.asm.signature.SignatureVisitor;

public class CheckSignatureAdapter implements SignatureVisitor {
    private static final int BOUND = 4;
    public static final int CLASS_SIGNATURE = 0;
    private static final int CLASS_TYPE = 128;
    private static final int EMPTY = 1;
    private static final int END = 256;
    private static final int FORMAL = 2;
    public static final int METHOD_SIGNATURE = 1;
    private static final int PARAM = 16;
    private static final int RETURN = 32;
    private static final int SIMPLE_TYPE = 64;
    private static final int SUPER = 8;
    public static final int TYPE_SIGNATURE = 2;
    private boolean canBeVoid;
    private int state = 1;
    private final SignatureVisitor sv;
    private final int type;

    public CheckSignatureAdapter(int i, SignatureVisitor signatureVisitor) {
        this.type = i;
        this.sv = signatureVisitor;
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public void visitFormalTypeParameter(String str) {
        int i;
        if (this.type == 2 || ((i = this.state) != 1 && i != 2 && i != 4)) {
            throw new IllegalStateException();
        }
        CheckMethodAdapter.checkIdentifier(str, "formal type parameter");
        this.state = 2;
        SignatureVisitor signatureVisitor = this.sv;
        if (signatureVisitor != null) {
            signatureVisitor.visitFormalTypeParameter(str);
        }
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public SignatureVisitor visitClassBound() {
        if (this.state != 2) {
            throw new IllegalStateException();
        }
        this.state = 4;
        SignatureVisitor signatureVisitor = this.sv;
        return new CheckSignatureAdapter(2, signatureVisitor == null ? null : signatureVisitor.visitClassBound());
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public SignatureVisitor visitInterfaceBound() {
        int i = this.state;
        if (i != 2 && i != 4) {
            throw new IllegalArgumentException();
        }
        SignatureVisitor signatureVisitor = this.sv;
        return new CheckSignatureAdapter(2, signatureVisitor == null ? null : signatureVisitor.visitInterfaceBound());
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public SignatureVisitor visitSuperclass() {
        if (this.type != 0 || (this.state & 7) == 0) {
            throw new IllegalArgumentException();
        }
        this.state = 8;
        SignatureVisitor signatureVisitor = this.sv;
        return new CheckSignatureAdapter(2, signatureVisitor == null ? null : signatureVisitor.visitSuperclass());
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public SignatureVisitor visitInterface() {
        if (this.state != 8) {
            throw new IllegalStateException();
        }
        SignatureVisitor signatureVisitor = this.sv;
        return new CheckSignatureAdapter(2, signatureVisitor == null ? null : signatureVisitor.visitInterface());
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public SignatureVisitor visitParameterType() {
        if (this.type != 1 || (this.state & 23) == 0) {
            throw new IllegalArgumentException();
        }
        this.state = 16;
        SignatureVisitor signatureVisitor = this.sv;
        return new CheckSignatureAdapter(2, signatureVisitor == null ? null : signatureVisitor.visitParameterType());
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public SignatureVisitor visitReturnType() {
        if (this.type != 1 || (this.state & 23) == 0) {
            throw new IllegalArgumentException();
        }
        this.state = 32;
        SignatureVisitor signatureVisitor = this.sv;
        CheckSignatureAdapter checkSignatureAdapter = new CheckSignatureAdapter(2, signatureVisitor == null ? null : signatureVisitor.visitReturnType());
        checkSignatureAdapter.canBeVoid = true;
        return checkSignatureAdapter;
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public SignatureVisitor visitExceptionType() {
        if (this.state != 32) {
            throw new IllegalStateException();
        }
        SignatureVisitor signatureVisitor = this.sv;
        return new CheckSignatureAdapter(2, signatureVisitor == null ? null : signatureVisitor.visitExceptionType());
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public void visitBaseType(char c) {
        if (this.type != 2 || this.state != 1) {
            throw new IllegalStateException();
        }
        if (c == 'V') {
            if (!this.canBeVoid) {
                throw new IllegalArgumentException();
            }
        } else if ("ZCBSIFJD".indexOf(c) == -1) {
            throw new IllegalArgumentException();
        }
        this.state = 64;
        SignatureVisitor signatureVisitor = this.sv;
        if (signatureVisitor != null) {
            signatureVisitor.visitBaseType(c);
        }
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public void visitTypeVariable(String str) {
        if (this.type != 2 || this.state != 1) {
            throw new IllegalStateException();
        }
        CheckMethodAdapter.checkIdentifier(str, "type variable");
        this.state = 64;
        SignatureVisitor signatureVisitor = this.sv;
        if (signatureVisitor != null) {
            signatureVisitor.visitTypeVariable(str);
        }
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public SignatureVisitor visitArrayType() {
        if (this.type != 2 || this.state != 1) {
            throw new IllegalStateException();
        }
        this.state = 64;
        SignatureVisitor signatureVisitor = this.sv;
        return new CheckSignatureAdapter(2, signatureVisitor == null ? null : signatureVisitor.visitArrayType());
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public void visitClassType(String str) {
        if (this.type != 2 || this.state != 1) {
            throw new IllegalStateException();
        }
        CheckMethodAdapter.checkInternalName(str, "class name");
        this.state = 128;
        SignatureVisitor signatureVisitor = this.sv;
        if (signatureVisitor != null) {
            signatureVisitor.visitClassType(str);
        }
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public void visitInnerClassType(String str) {
        if (this.state != 128) {
            throw new IllegalStateException();
        }
        CheckMethodAdapter.checkIdentifier(str, "inner class name");
        SignatureVisitor signatureVisitor = this.sv;
        if (signatureVisitor != null) {
            signatureVisitor.visitInnerClassType(str);
        }
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public void visitTypeArgument() {
        if (this.state != 128) {
            throw new IllegalStateException();
        }
        SignatureVisitor signatureVisitor = this.sv;
        if (signatureVisitor != null) {
            signatureVisitor.visitTypeArgument();
        }
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public SignatureVisitor visitTypeArgument(char c) {
        if (this.state != 128) {
            throw new IllegalStateException();
        }
        if ("+-=".indexOf(c) == -1) {
            throw new IllegalArgumentException();
        }
        SignatureVisitor signatureVisitor = this.sv;
        return new CheckSignatureAdapter(2, signatureVisitor == null ? null : signatureVisitor.visitTypeArgument(c));
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public void visitEnd() {
        if (this.state != 128) {
            throw new IllegalStateException();
        }
        this.state = 256;
        SignatureVisitor signatureVisitor = this.sv;
        if (signatureVisitor != null) {
            signatureVisitor.visitEnd();
        }
    }
}