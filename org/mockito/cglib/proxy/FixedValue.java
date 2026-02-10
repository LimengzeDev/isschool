package org.mockito.cglib.proxy;

public interface FixedValue extends Callback {
    Object loadObject() throws Exception;
}