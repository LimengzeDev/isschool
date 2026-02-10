package org.mockito.internal.configuration.injection.filter;

import java.lang.reflect.Field;
import java.util.Collection;
import org.mockito.exceptions.Reporter;
import org.mockito.internal.util.reflection.BeanPropertySetter;
import org.mockito.internal.util.reflection.FieldSetter;

public class FinalMockCandidateFilter implements MockCandidateFilter {
    @Override // org.mockito.internal.configuration.injection.filter.MockCandidateFilter
    public OngoingInjecter filterCandidate(Collection<Object> collection, final Field field, final Object obj) {
        if (collection.size() == 1) {
            final Object next = collection.iterator().next();
            return new OngoingInjecter() { // from class: org.mockito.internal.configuration.injection.filter.FinalMockCandidateFilter.1
                @Override // org.mockito.internal.configuration.injection.filter.OngoingInjecter
                public Object thenInject() {
                    try {
                        if (!new BeanPropertySetter(obj, field).set(next)) {
                            new FieldSetter(obj, field).set(next);
                        }
                    } catch (RuntimeException e) {
                        new Reporter().cannotInjectDependency(field, next, e);
                    }
                    return next;
                }
            };
        }
        return new OngoingInjecter() { // from class: org.mockito.internal.configuration.injection.filter.FinalMockCandidateFilter.2
            @Override // org.mockito.internal.configuration.injection.filter.OngoingInjecter
            public Object thenInject() {
                return null;
            }
        };
    }
}