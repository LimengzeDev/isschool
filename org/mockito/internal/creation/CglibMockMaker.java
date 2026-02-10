package org.mockito.internal.creation;

import org.mockito.cglib.proxy.Callback;
import org.mockito.cglib.proxy.Factory;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.InternalMockHandler;
import org.mockito.internal.creation.jmock.ClassImposterizer;
import org.mockito.invocation.MockHandler;
import org.mockito.mock.MockCreationSettings;
import org.mockito.plugins.MockMaker;

public final class CglibMockMaker implements MockMaker {
    @Override // org.mockito.plugins.MockMaker
    public <T> T createMock(MockCreationSettings<T> mockCreationSettings, MockHandler mockHandler) {
        return (T) ClassImposterizer.INSTANCE.imposterise(new MethodInterceptorFilter(cast(mockHandler), mockCreationSettings), mockCreationSettings.getTypeToMock(), mockCreationSettings.getExtraInterfaces());
    }

    private InternalMockHandler cast(MockHandler mockHandler) {
        if (!(mockHandler instanceof InternalMockHandler)) {
            throw new MockitoException("At the moment you cannot provide own implementations of MockHandler.\nPlease see the javadocs for the MockMaker interface.");
        }
        return (InternalMockHandler) mockHandler;
    }

    @Override // org.mockito.plugins.MockMaker
    public void resetMock(Object obj, MockHandler mockHandler, MockCreationSettings mockCreationSettings) {
        ((Factory) obj).setCallback(0, new MethodInterceptorFilter(cast(mockHandler), mockCreationSettings));
    }

    @Override // org.mockito.plugins.MockMaker
    public MockHandler getHandler(Object obj) {
        if (obj instanceof Factory) {
            Callback callback = ((Factory) obj).getCallback(0);
            if (callback instanceof MethodInterceptorFilter) {
                return ((MethodInterceptorFilter) callback).getHandler();
            }
            return null;
        }
        return null;
    }
}