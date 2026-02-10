package org.mockito.asm.util;

import org.mockito.asm.signature.SignatureVisitor;

public class TraceSignatureVisitor implements SignatureVisitor {
    private int argumentStack;
    private int arrayStack;
    private final StringBuffer declaration;
    private StringBuffer exceptions;
    private boolean isInterface;
    private StringBuffer returnType;
    private boolean seenFormalParameter;
    private boolean seenInterface;
    private boolean seenInterfaceBound;
    private boolean seenParameter;
    private String separator = "";

    public TraceSignatureVisitor(int i) {
        this.isInterface = (i & 512) != 0;
        this.declaration = new StringBuffer();
    }

    private TraceSignatureVisitor(StringBuffer stringBuffer) {
        this.declaration = stringBuffer;
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public void visitFormalTypeParameter(String str) {
        StringBuffer stringBuffer = this.declaration;
        stringBuffer.append(this.seenFormalParameter ? ", " : "<");
        stringBuffer.append(str);
        this.seenFormalParameter = true;
        this.seenInterfaceBound = false;
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public SignatureVisitor visitClassBound() {
        this.separator = " extends ";
        startType();
        return this;
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public SignatureVisitor visitInterfaceBound() {
        this.separator = this.seenInterfaceBound ? ", " : " extends ";
        this.seenInterfaceBound = true;
        startType();
        return this;
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public SignatureVisitor visitSuperclass() {
        endFormals();
        this.separator = " extends ";
        startType();
        return this;
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public SignatureVisitor visitInterface() {
        this.separator = this.seenInterface ? ", " : this.isInterface ? " extends " : " implements ";
        this.seenInterface = true;
        startType();
        return this;
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public SignatureVisitor visitParameterType() {
        endFormals();
        if (this.seenParameter) {
            this.declaration.append(", ");
        } else {
            this.seenParameter = true;
            this.declaration.append('(');
        }
        startType();
        return this;
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public SignatureVisitor visitReturnType() {
        endFormals();
        if (this.seenParameter) {
            this.seenParameter = false;
        } else {
            this.declaration.append('(');
        }
        this.declaration.append(')');
        StringBuffer stringBuffer = new StringBuffer();
        this.returnType = stringBuffer;
        return new TraceSignatureVisitor(stringBuffer);
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public SignatureVisitor visitExceptionType() {
        StringBuffer stringBuffer = this.exceptions;
        if (stringBuffer == null) {
            this.exceptions = new StringBuffer();
        } else {
            stringBuffer.append(", ");
        }
        return new TraceSignatureVisitor(this.exceptions);
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public void visitBaseType(char c) {
        if (c == 'B') {
            this.declaration.append("byte");
        } else if (c == 'C') {
            this.declaration.append("char");
        } else if (c == 'F') {
            this.declaration.append("float");
        } else if (c == 'S') {
            this.declaration.append("short");
        } else if (c == 'V') {
            this.declaration.append("void");
        } else if (c == 'Z') {
            this.declaration.append("boolean");
        } else if (c == 'I') {
            this.declaration.append("int");
        } else if (c == 'J') {
            this.declaration.append("long");
        } else {
            this.declaration.append("double");
        }
        endType();
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public void visitTypeVariable(String str) {
        this.declaration.append(str);
        endType();
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public SignatureVisitor visitArrayType() {
        startType();
        this.arrayStack |= 1;
        return this;
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public void visitClassType(String str) {
        if ("java/lang/Object".equals(str)) {
            if (this.argumentStack % 2 != 0 || this.seenParameter) {
                StringBuffer stringBuffer = this.declaration;
                stringBuffer.append(this.separator);
                stringBuffer.append(str.replace('/', '.'));
            }
        } else {
            StringBuffer stringBuffer2 = this.declaration;
            stringBuffer2.append(this.separator);
            stringBuffer2.append(str.replace('/', '.'));
        }
        this.separator = "";
        this.argumentStack *= 2;
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public void visitInnerClassType(String str) {
        if (this.argumentStack % 2 != 0) {
            this.declaration.append('>');
        }
        this.argumentStack /= 2;
        this.declaration.append('.');
        StringBuffer stringBuffer = this.declaration;
        stringBuffer.append(this.separator);
        stringBuffer.append(str.replace('/', '.'));
        this.separator = "";
        this.argumentStack *= 2;
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public void visitTypeArgument() {
        int i = this.argumentStack;
        if (i % 2 == 0) {
            this.argumentStack = i + 1;
            this.declaration.append('<');
        } else {
            this.declaration.append(", ");
        }
        this.declaration.append('?');
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public SignatureVisitor visitTypeArgument(char c) {
        int i = this.argumentStack;
        if (i % 2 == 0) {
            this.argumentStack = i + 1;
            this.declaration.append('<');
        } else {
            this.declaration.append(", ");
        }
        if (c == '+') {
            this.declaration.append("? extends ");
        } else if (c == '-') {
            this.declaration.append("? super ");
        }
        startType();
        return this;
    }

    @Override // org.mockito.asm.signature.SignatureVisitor
    public void visitEnd() {
        if (this.argumentStack % 2 != 0) {
            this.declaration.append('>');
        }
        this.argumentStack /= 2;
        endType();
    }

    public String getDeclaration() {
        return this.declaration.toString();
    }

    public String getReturnType() {
        StringBuffer stringBuffer = this.returnType;
        if (stringBuffer == null) {
            return null;
        }
        return stringBuffer.toString();
    }

    public String getExceptions() {
        StringBuffer stringBuffer = this.exceptions;
        if (stringBuffer == null) {
            return null;
        }
        return stringBuffer.toString();
    }

    private void endFormals() {
        if (this.seenFormalParameter) {
            this.declaration.append('>');
            this.seenFormalParameter = false;
        }
    }

    private void startType() {
        this.arrayStack *= 2;
    }

    private void endType() {
        int i = this.arrayStack;
        if (i % 2 == 0) {
            this.arrayStack = i / 2;
            return;
        }
        while (true) {
            int i2 = this.arrayStack;
            if (i2 % 2 == 0) {
                return;
            }
            this.arrayStack = i2 / 2;
            this.declaration.append("[]");
        }
    }
}