package org.mockito.cglib.transform;

import org.mockito.asm.Attribute;
import org.mockito.asm.ClassReader;
import org.mockito.asm.ClassVisitor;
import org.mockito.cglib.core.ClassGenerator;

public class ClassReaderGenerator implements ClassGenerator {
    private final Attribute[] attrs;
    private final int flags;
    private final ClassReader r;

    public ClassReaderGenerator(ClassReader classReader, int i) {
        this(classReader, null, i);
    }

    public ClassReaderGenerator(ClassReader classReader, Attribute[] attributeArr, int i) {
        this.r = classReader;
        this.attrs = attributeArr == null ? new Attribute[0] : attributeArr;
        this.flags = i;
    }

    @Override // org.mockito.cglib.core.ClassGenerator
    public void generateClass(ClassVisitor classVisitor) {
        this.r.accept(classVisitor, this.attrs, this.flags);
    }
}