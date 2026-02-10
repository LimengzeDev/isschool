package org.mockito.cglib.transform.impl;

import org.mockito.asm.Type;

public interface InterceptFieldFilter {
    boolean acceptRead(Type type, String str);

    boolean acceptWrite(Type type, String str);
}