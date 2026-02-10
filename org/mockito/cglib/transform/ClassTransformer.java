package org.mockito.cglib.transform;

import org.mockito.asm.ClassVisitor;

public interface ClassTransformer extends ClassVisitor {
    void setTarget(ClassVisitor classVisitor);
}