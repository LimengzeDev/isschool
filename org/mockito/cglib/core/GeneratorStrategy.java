package org.mockito.cglib.core;

public interface GeneratorStrategy {
    boolean equals(Object obj);

    byte[] generate(ClassGenerator classGenerator) throws Exception;
}