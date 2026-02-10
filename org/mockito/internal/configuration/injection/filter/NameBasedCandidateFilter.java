package org.mockito.internal.configuration.injection.filter;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import org.mockito.internal.util.MockUtil;

public class NameBasedCandidateFilter implements MockCandidateFilter {
    private final MockUtil mockUtil = new MockUtil();
    private final MockCandidateFilter next;

    public NameBasedCandidateFilter(MockCandidateFilter mockCandidateFilter) {
        this.next = mockCandidateFilter;
    }

    @Override // org.mockito.internal.configuration.injection.filter.MockCandidateFilter
    public OngoingInjecter filterCandidate(Collection<Object> collection, Field field, Object obj) {
        ArrayList arrayList = new ArrayList();
        if (collection.size() > 1) {
            for (Object obj2 : collection) {
                if (field.getName().equals(this.mockUtil.getMockName(obj2).toString())) {
                    arrayList.add(obj2);
                }
            }
            return this.next.filterCandidate(arrayList, field, obj);
        }
        return this.next.filterCandidate(collection, field, obj);
    }
}