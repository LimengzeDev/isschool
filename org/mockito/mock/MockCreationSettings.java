package org.mockito.mock;

import java.util.List;
import java.util.Set;
import org.mockito.Incubating;
import org.mockito.listeners.InvocationListener;
import org.mockito.stubbing.Answer;

@Incubating
public interface MockCreationSettings<T> {
    Answer getDefaultAnswer();

    Set<Class> getExtraInterfaces();

    List<InvocationListener> getInvocationListeners();

    MockName getMockName();

    Object getSpiedInstance();

    Class<T> getTypeToMock();

    boolean isSerializable();
}