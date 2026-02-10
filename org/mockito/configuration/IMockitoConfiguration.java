package org.mockito.configuration;

import org.mockito.ReturnValues;
import org.mockito.stubbing.Answer;

public interface IMockitoConfiguration {
    boolean cleansStackTrace();

    boolean enableClassCache();

    AnnotationEngine getAnnotationEngine();

    Answer<Object> getDefaultAnswer();

    @Deprecated
    ReturnValues getReturnValues();
}