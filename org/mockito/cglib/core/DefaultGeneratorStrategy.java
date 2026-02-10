package org.mockito.cglib.core;

import org.mockito.asm.ClassWriter;

public class DefaultGeneratorStrategy implements GeneratorStrategy {
    public static final DefaultGeneratorStrategy INSTANCE = new DefaultGeneratorStrategy();

    protected ClassGenerator transform(ClassGenerator classGenerator) throws Exception {
        return classGenerator;
    }

    protected byte[] transform(byte[] bArr) throws Exception {
        return bArr;
    }

    @Override // org.mockito.cglib.core.GeneratorStrategy
    public byte[] generate(ClassGenerator classGenerator) throws Exception {
        ClassWriter classWriter = getClassWriter();
        transform(classGenerator).generateClass(classWriter);
        return transform(classWriter.toByteArray());
    }

    protected ClassWriter getClassWriter() throws Exception {
        return new DebuggingClassWriter(1);
    }
}