package org.objenesis.instantiator;

public class NullInstantiator implements ObjectInstantiator {
    @Override // org.objenesis.instantiator.ObjectInstantiator
    public Object newInstance() {
        return null;
    }
}