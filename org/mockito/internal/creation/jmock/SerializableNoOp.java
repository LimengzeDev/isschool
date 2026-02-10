package org.mockito.internal.creation.jmock;

import java.io.Serializable;
import org.mockito.cglib.proxy.Callback;
import org.mockito.cglib.proxy.NoOp;

public class SerializableNoOp implements NoOp, Serializable {
    public static final Callback SERIALIZABLE_INSTANCE = new SerializableNoOp();
    private static final long serialVersionUID = 7434976328690189159L;
}