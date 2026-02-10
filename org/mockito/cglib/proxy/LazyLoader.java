package org.mockito.cglib.proxy;

public interface LazyLoader extends Callback {
    Object loadObject() throws Exception;
}