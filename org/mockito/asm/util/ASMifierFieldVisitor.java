package org.mockito.asm.util;

import org.mockito.asm.FieldVisitor;

public class ASMifierFieldVisitor extends ASMifierAbstractVisitor implements FieldVisitor {
    public ASMifierFieldVisitor() {
        super("fv");
    }
}