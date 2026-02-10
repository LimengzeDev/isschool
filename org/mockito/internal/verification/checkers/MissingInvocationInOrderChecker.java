package org.mockito.internal.verification.checkers;

import java.util.List;
import org.mockito.exceptions.Reporter;
import org.mockito.internal.invocation.InvocationMatcher;
import org.mockito.internal.invocation.InvocationsFinder;
import org.mockito.internal.reporting.SmartPrinter;
import org.mockito.internal.verification.api.InOrderContext;
import org.mockito.internal.verification.argumentmatching.ArgumentMatchingTool;
import org.mockito.invocation.Invocation;
import org.mockito.verification.VerificationMode;

public class MissingInvocationInOrderChecker {
    private final InvocationsFinder finder;
    private final Reporter reporter;

    public MissingInvocationInOrderChecker() {
        this(new InvocationsFinder(), new Reporter());
    }

    MissingInvocationInOrderChecker(InvocationsFinder invocationsFinder, Reporter reporter) {
        this.finder = invocationsFinder;
        this.reporter = reporter;
    }

    public void check(List<Invocation> list, InvocationMatcher invocationMatcher, VerificationMode verificationMode, InOrderContext inOrderContext) {
        if (this.finder.findAllMatchingUnverifiedChunks(list, invocationMatcher, inOrderContext).isEmpty()) {
            Invocation findPreviousVerifiedInOrder = this.finder.findPreviousVerifiedInOrder(list, inOrderContext);
            if (findPreviousVerifiedInOrder == null) {
                List<Invocation> findInvocations = this.finder.findInvocations(list, invocationMatcher);
                if (findInvocations == null || findInvocations.isEmpty()) {
                    Invocation findSimilarInvocation = this.finder.findSimilarInvocation(list, invocationMatcher);
                    if (findSimilarInvocation != null) {
                        SmartPrinter smartPrinter = new SmartPrinter(invocationMatcher, findSimilarInvocation, new ArgumentMatchingTool().getSuspiciouslyNotMatchingArgsIndexes(invocationMatcher.getMatchers(), findSimilarInvocation.getArguments()));
                        this.reporter.argumentsAreDifferent(smartPrinter.getWanted(), smartPrinter.getActual(), findSimilarInvocation.getLocation());
                        return;
                    }
                    this.reporter.wantedButNotInvoked(invocationMatcher);
                    return;
                }
                return;
            }
            this.reporter.wantedButNotInvokedInOrder(invocationMatcher, findPreviousVerifiedInOrder);
        }
    }
}