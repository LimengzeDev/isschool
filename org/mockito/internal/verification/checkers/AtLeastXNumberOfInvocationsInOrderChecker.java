package org.mockito.internal.verification.checkers;

import java.util.List;
import org.mockito.exceptions.Reporter;
import org.mockito.internal.invocation.InvocationMarker;
import org.mockito.internal.invocation.InvocationMatcher;
import org.mockito.internal.invocation.InvocationsFinder;
import org.mockito.internal.verification.api.InOrderContext;
import org.mockito.invocation.Invocation;

public class AtLeastXNumberOfInvocationsInOrderChecker {
    private final InOrderContext orderingContext;
    private final Reporter reporter = new Reporter();
    private final InvocationsFinder finder = new InvocationsFinder();
    private final InvocationMarker invocationMarker = new InvocationMarker();

    public AtLeastXNumberOfInvocationsInOrderChecker(InOrderContext inOrderContext) {
        this.orderingContext = inOrderContext;
    }

    public void check(List<Invocation> list, InvocationMatcher invocationMatcher, int i) {
        List<Invocation> findAllMatchingUnverifiedChunks = this.finder.findAllMatchingUnverifiedChunks(list, invocationMatcher, this.orderingContext);
        int size = findAllMatchingUnverifiedChunks.size();
        if (i > size) {
            this.reporter.tooLittleActualInvocationsInOrder(new AtLeastDiscrepancy(i, size), invocationMatcher, this.finder.getLastLocation(findAllMatchingUnverifiedChunks));
        }
        this.invocationMarker.markVerifiedInOrder(findAllMatchingUnverifiedChunks, invocationMatcher, this.orderingContext);
    }
}