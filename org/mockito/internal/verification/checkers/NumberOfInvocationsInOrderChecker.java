package org.mockito.internal.verification.checkers;

import java.util.List;
import org.mockito.exceptions.Reporter;
import org.mockito.internal.invocation.InvocationMarker;
import org.mockito.internal.invocation.InvocationMatcher;
import org.mockito.internal.invocation.InvocationsFinder;
import org.mockito.internal.reporting.Discrepancy;
import org.mockito.internal.verification.api.InOrderContext;
import org.mockito.invocation.Invocation;

public class NumberOfInvocationsInOrderChecker {
    private final InvocationsFinder finder;
    private final InvocationMarker invocationMarker;
    private final Reporter reporter;

    public NumberOfInvocationsInOrderChecker() {
        this(new InvocationsFinder(), new Reporter());
    }

    NumberOfInvocationsInOrderChecker(InvocationsFinder invocationsFinder, Reporter reporter) {
        this.invocationMarker = new InvocationMarker();
        this.finder = invocationsFinder;
        this.reporter = reporter;
    }

    public void check(List<Invocation> list, InvocationMatcher invocationMatcher, int i, InOrderContext inOrderContext) {
        List<Invocation> findMatchingChunk = this.finder.findMatchingChunk(list, invocationMatcher, i, inOrderContext);
        int size = findMatchingChunk.size();
        if (i > size) {
            this.reporter.tooLittleActualInvocationsInOrder(new Discrepancy(i, size), invocationMatcher, this.finder.getLastLocation(findMatchingChunk));
        } else if (i < size) {
            this.reporter.tooManyActualInvocationsInOrder(i, size, invocationMatcher, findMatchingChunk.get(i).getLocation());
        }
        this.invocationMarker.markVerifiedInOrder(findMatchingChunk, invocationMatcher, inOrderContext);
    }
}