package org.mockito.cglib.core;

import org.mockito.asm.ClassVisitor;

public interface ClassGenerator {
    void generateClass(ClassVisitor classVisitor) throws Exception;
}