package org.mockito.cglib.proxy;

public interface ProxyRefDispatcher extends Callback {
    Object loadObject(Object obj) throws Exception;
}