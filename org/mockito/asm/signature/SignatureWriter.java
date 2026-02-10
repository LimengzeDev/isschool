package org.mockito.asm.signature;

public class SignatureWriter implements SignatureVisitor {
    private int argumentStack;
    private final StringBuffer buf = new StringBuffer();
    private boolean hasFormals;
    private boolean hasParameters;

    @Override // org.mockito.asm.signature.SignatureVisitor
    public SignatureVisitor visitClassBound() {
        return this;
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public SignatureVisitor visitInterface() {
        return this;
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public void visitFormalTypeParameter(String str) {
        if (!this.hasFormals) {
            this.hasFormals = true;
            this.buf.append('<');
        }
        this.buf.append(str);
        this.buf.append(':');
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public SignatureVisitor visitInterfaceBound() {
        this.buf.append(':');
        return this;
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public SignatureVisitor visitSuperclass() {
        endFormals();
        return this;
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public SignatureVisitor visitParameterType() {
        endFormals();
        if (!this.hasParameters) {
            this.hasParameters = true;
            this.buf.append('(');
        }
        return this;
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public SignatureVisitor visitReturnType() {
        endFormals();
        if (!this.hasParameters) {
            this.buf.append('(');
        }
        this.buf.append(')');
        return this;
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public SignatureVisitor visitExceptionType() {
        this.buf.append('^');
        return this;
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public void visitBaseType(char c) {
        this.buf.append(c);
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public void visitTypeVariable(String str) {
        this.buf.append('T');
        this.buf.append(str);
        this.buf.append(';');
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public SignatureVisitor visitArrayType() {
        this.buf.append('[');
        return this;
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public void visitClassType(String str) {
        this.buf.append('L');
        this.buf.append(str);
        this.argumentStack *= 2;
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public void visitInnerClassType(String str) {
        endArguments();
        this.buf.append('.');
        this.buf.append(str);
        this.argumentStack *= 2;
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public void visitTypeArgument() {
        int i = this.argumentStack;
        if (i % 2 == 0) {
            this.argumentStack = i + 1;
            this.buf.append('<');
        }
        this.buf.append('*');
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public SignatureVisitor visitTypeArgument(char c) {
        int i = this.argumentStack;
        if (i % 2 == 0) {
            this.argumentStack = i + 1;
            this.buf.append('<');
        }
        if (c != '=') {
            this.buf.append(c);
        }
        return this;
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public void visitEnd() {
        endArguments();
        this.buf.append(';');
    }

    public String toString() {
        return this.buf.toString();
    }

    private void endFormals() {
        if (this.hasFormals) {
            this.hasFormals = false;
            this.buf.append('>');
        }
    }

    private void endArguments() {
        if (this.argumentStack % 2 != 0) {
            this.buf.append('>');
        }
        this.argumentStack /= 2;
    }
}