package org.mockito.internal.configuration.injection;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import org.mockito.exceptions.Reporter;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.configuration.injection.filter.FinalMockCandidateFilter;
import org.mockito.internal.configuration.injection.filter.MockCandidateFilter;
import org.mockito.internal.configuration.injection.filter.NameBasedCandidateFilter;
import org.mockito.internal.configuration.injection.filter.TypeBasedCandidateFilter;
import org.mockito.internal.util.collections.ListUtil;
import org.mockito.internal.util.collections.Sets;
import org.mockito.internal.util.reflection.FieldInitializationReport;
import org.mockito.internal.util.reflection.FieldInitializer;

public class PropertyAndSetterInjection extends MockInjectionStrategy {
    private final MockCandidateFilter mockCandidateFilter = new TypeBasedCandidateFilter(new NameBasedCandidateFilter(new FinalMockCandidateFilter()));
    private Comparator<Field> superTypesLast = new FieldTypeAndNameComparator();
    private ListUtil.Filter<Field> notFinalOrStatic = new ListUtil.Filter<Field>() { // from class: org.mockito.internal.configuration.injection.PropertyAndSetterInjection.1
        @Override // org.mockito.internal.util.collections.ListUtil.Filter
        public boolean isOut(Field field) {
            return Modifier.isFinal(field.getModifiers()) || Modifier.isStatic(field.getModifiers());
        }
    };

    @Override // org.mockito.internal.configuration.injection.MockInjectionStrategy
    public boolean processInjection(Field field, Object obj, Set<Object> set) {
        FieldInitializationReport initializeInjectMocksField = initializeInjectMocksField(field, obj);
        Object fieldInstance = initializeInjectMocksField.fieldInstance();
        boolean z = false;
        for (Class<?> fieldClass = initializeInjectMocksField.fieldClass(); fieldClass != Object.class; fieldClass = fieldClass.getSuperclass()) {
            z |= injectMockCandidates(fieldClass, Sets.newMockSafeHashSet(set), fieldInstance);
        }
        return z;
    }

    private FieldInitializationReport initializeInjectMocksField(Field field, Object obj) {
        try {
            return new FieldInitializer(obj, field).initialize();
        } catch (MockitoException e) {
            if (e.getCause() instanceof InvocationTargetException) {
                new Reporter().fieldInitialisationThrewException(field, e.getCause().getCause());
            }
            new Reporter().cannotInitializeForInjectMocksAnnotation(field.getName(), e);
            return null;
        }
    }

    private boolean injectMockCandidates(Class<?> cls, Set<Object> set, Object obj) {
        List<Field> orderedInstanceFieldsFrom = orderedInstanceFieldsFrom(cls);
        boolean injectMockCandidatesOnFields = false | injectMockCandidatesOnFields(set, obj, false, orderedInstanceFieldsFrom);
        return injectMockCandidatesOnFields(set, obj, injectMockCandidatesOnFields, orderedInstanceFieldsFrom) | injectMockCandidatesOnFields;
    }

    private boolean injectMockCandidatesOnFields(Set<Object> set, Object obj, boolean z, List<Field> list) {
        Iterator<Field> it = list.iterator();
        while (it.hasNext()) {
            Object thenInject = this.mockCandidateFilter.filterCandidate(set, it.next(), obj).thenInject();
            if (thenInject != null) {
                z |= true;
                set.remove(thenInject);
                it.remove();
            }
        }
        return z;
    }

    private List<Field> orderedInstanceFieldsFrom(Class<?> cls) {
        LinkedList filter = ListUtil.filter(Arrays.asList(cls.getDeclaredFields()), this.notFinalOrStatic);
        Collections.sort(filter, this.superTypesLast);
        return filter;
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    static class FieldTypeAndNameComparator implements Comparator<Field> {
        FieldTypeAndNameComparator() {
        }

        @Override // java.util.Comparator
        public int compare(Field field, Field field2) {
            Class<?> type = field.getType();
            Class<?> type2 = field2.getType();
            if (type == type2) {
                return field.getName().compareTo(field2.getName());
            }
            if (type.isAssignableFrom(type2)) {
                return 1;
            }
            return type2.isAssignableFrom(type) ? -1 : 0;
        }
    }
}