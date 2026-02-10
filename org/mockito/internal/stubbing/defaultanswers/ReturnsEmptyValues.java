package org.mockito.internal.stubbing.defaultanswers;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import org.mockito.internal.creation.ClassNameFinder;
import org.mockito.internal.util.MockUtil;
import org.mockito.internal.util.ObjectMethodsGuru;
import org.mockito.internal.util.Primitives;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.mock.MockName;
import org.mockito.stubbing.Answer;

public class ReturnsEmptyValues implements Answer<Object>, Serializable {
    private static final long serialVersionUID = 1998191268711234347L;
    ObjectMethodsGuru methodsGuru = new ObjectMethodsGuru();

    @Override // org.mockito.stubbing.Answer
    public Object answer(InvocationOnMock invocationOnMock) {
        if (this.methodsGuru.isToString(invocationOnMock.getMethod())) {
            Object mock = invocationOnMock.getMock();
            MockName mockName = new MockUtil().getMockName(mock);
            if (mockName.isDefault()) {
                return "Mock for " + ClassNameFinder.classNameForMock(mock) + ", hashCode: " + mock.hashCode();
            }
            return mockName.toString();
        } else if (this.methodsGuru.isCompareToMethod(invocationOnMock.getMethod())) {
            return 1;
        } else {
            return returnValueFor(invocationOnMock.getMethod().getReturnType());
        }
    }

    Object returnValueFor(Class<?> cls) {
        if (Primitives.isPrimitiveOrWrapper(cls)) {
            return Primitives.defaultValueForPrimitiveOrWrapper(cls);
        }
        if (cls == Collection.class) {
            return new LinkedList();
        }
        if (cls == Set.class) {
            return new HashSet();
        }
        if (cls == HashSet.class) {
            return new HashSet();
        }
        if (cls == SortedSet.class) {
            return new TreeSet();
        }
        if (cls == TreeSet.class) {
            return new TreeSet();
        }
        if (cls == LinkedHashSet.class) {
            return new LinkedHashSet();
        }
        if (cls == List.class) {
            return new LinkedList();
        }
        if (cls == LinkedList.class) {
            return new LinkedList();
        }
        if (cls == ArrayList.class) {
            return new ArrayList();
        }
        if (cls == Map.class) {
            return new HashMap();
        }
        if (cls == HashMap.class) {
            return new HashMap();
        }
        if (cls == SortedMap.class) {
            return new TreeMap();
        }
        if (cls == TreeMap.class) {
            return new TreeMap();
        }
        if (cls == LinkedHashMap.class) {
            return new LinkedHashMap();
        }
        return null;
    }
}