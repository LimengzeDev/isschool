package org.mockito.internal.invocation;

import java.util.LinkedList;
import java.util.List;
import org.mockito.internal.util.collections.ListUtil;
import org.mockito.internal.verification.api.InOrderContext;
import org.mockito.invocation.Invocation;
import org.mockito.invocation.Location;

public class InvocationsFinder {
    public List<Invocation> findInvocations(List<Invocation> list, InvocationMatcher invocationMatcher) {
        return ListUtil.filter(list, new RemoveNotMatching(invocationMatcher));
    }

    public List<Invocation> findAllMatchingUnverifiedChunks(List<Invocation> list, InvocationMatcher invocationMatcher, InOrderContext inOrderContext) {
        return ListUtil.filter(removeVerifiedInOrder(list, inOrderContext), new RemoveNotMatching(invocationMatcher));
    }

    public List<Invocation> findMatchingChunk(List<Invocation> list, InvocationMatcher invocationMatcher, int i, InOrderContext inOrderContext) {
        List<Invocation> firstMatchingChunk = getFirstMatchingChunk(invocationMatcher, removeVerifiedInOrder(list, inOrderContext));
        return i != firstMatchingChunk.size() ? findAllMatchingUnverifiedChunks(list, invocationMatcher, inOrderContext) : firstMatchingChunk;
    }

    private List<Invocation> getFirstMatchingChunk(InvocationMatcher invocationMatcher, List<Invocation> list) {
        LinkedList linkedList = new LinkedList();
        for (Invocation invocation : list) {
            if (invocationMatcher.matches(invocation)) {
                linkedList.add(invocation);
            } else if (!linkedList.isEmpty()) {
                break;
            }
        }
        return linkedList;
    }

    public Invocation findFirstMatchingUnverifiedInvocation(List<Invocation> list, InvocationMatcher invocationMatcher, InOrderContext inOrderContext) {
        for (Invocation invocation : removeVerifiedInOrder(list, inOrderContext)) {
            if (invocationMatcher.matches(invocation)) {
                return invocation;
            }
        }
        return null;
    }

    public Invocation findSimilarInvocation(List<Invocation> list, InvocationMatcher invocationMatcher) {
        Invocation invocation = null;
        for (Invocation invocation2 : list) {
            if (invocationMatcher.hasSimilarMethod(invocation2)) {
                if (invocation == null) {
                    invocation = invocation2;
                }
                if (invocationMatcher.hasSameMethod(invocation2)) {
                    return invocation2;
                }
            }
        }
        return invocation;
    }

    public Invocation findFirstUnverified(List<Invocation> list) {
        return findFirstUnverified(list, null);
    }

    Invocation findFirstUnverified(List<Invocation> list, Object obj) {
        for (Invocation invocation : list) {
            boolean z = obj == null || obj == invocation.getMock();
            if (!invocation.isVerified() && z) {
                return invocation;
            }
        }
        return null;
    }

    public Location getLastLocation(List<Invocation> list) {
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1).getLocation();
    }

    public Invocation findPreviousVerifiedInOrder(List<Invocation> list, InOrderContext inOrderContext) {
        LinkedList filter = ListUtil.filter(list, new RemoveUnverifiedInOrder(inOrderContext));
        if (filter.isEmpty()) {
            return null;
        }
        return (Invocation) filter.getLast();
    }

    private List<Invocation> removeVerifiedInOrder(List<Invocation> list, InOrderContext inOrderContext) {
        LinkedList linkedList = new LinkedList();
        for (Invocation invocation : list) {
            if (inOrderContext.isVerified(invocation)) {
                linkedList.clear();
            } else {
                linkedList.add(invocation);
            }
        }
        return linkedList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public class RemoveNotMatching implements ListUtil.Filter<Invocation> {
        private final InvocationMatcher wanted;

        private RemoveNotMatching(InvocationMatcher invocationMatcher) {
            this.wanted = invocationMatcher;
        }

        @Override // org.mockito.internal.util.collections.ListUtil.Filter
        public boolean isOut(Invocation invocation) {
            return !this.wanted.matches(invocation);
        }
    }

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    private class RemoveUnverifiedInOrder implements ListUtil.Filter<Invocation> {
        private final InOrderContext orderingContext;

        public RemoveUnverifiedInOrder(InOrderContext inOrderContext) {
            this.orderingContext = inOrderContext;
        }

        @Override // org.mockito.internal.util.collections.ListUtil.Filter
        public boolean isOut(Invocation invocation) {
            return !this.orderingContext.isVerified(invocation);
        }
    }

    public Invocation findFirstUnverifiedInOrder(InOrderContext inOrderContext, List<Invocation> list) {
        while (true) {
            Invocation invocation = null;
            for (Invocation invocation2 : list) {
                if (!inOrderContext.isVerified(invocation2)) {
                    if (invocation == null) {
                        invocation = invocation2;
                    }
                }
            }
            return invocation;
        }
    }
}