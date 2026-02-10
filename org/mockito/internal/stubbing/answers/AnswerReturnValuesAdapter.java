package org.mockito.internal.stubbing.answers;

import java.io.Serializable;
import org.mockito.ReturnValues;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.stubbing.Answer;

public class AnswerReturnValuesAdapter implements Answer<Object>, Serializable {
    private static final long serialVersionUID = 1418158596876713469L;
    private final ReturnValues returnValues;

    public AnswerReturnValuesAdapter(ReturnValues returnValues) {
        this.returnValues = returnValues;
    }

    @Override // org.mockito.stubbing.Answer
    public Object answer(InvocationOnMock invocationOnMock) throws Throwable {
        return this.returnValues.valueFor(invocationOnMock);
    }
}