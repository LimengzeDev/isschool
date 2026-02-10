package org.mockito.internal.verification.checkers;

import java.util.List;
import org.mockito.exceptions.Reporter;
import org.mockito.internal.invocation.InvocationMatcher;
import org.mockito.internal.invocation.InvocationsFinder;
import org.mockito.internal.reporting.SmartPrinter;
import org.mockito.internal.verification.argumentmatching.ArgumentMatchingTool;
import org.mockito.invocation.Invocation;

public class MissingInvocationChecker {
    private final InvocationsFinder finder;
    private final Reporter reporter;

    public MissingInvocationChecker() {
        this(new InvocationsFinder(), new Reporter());
    }

    MissingInvocationChecker(InvocationsFinder invocationsFinder, Reporter reporter) {
        this.finder = invocationsFinder;
        this.reporter = reporter;
    }

    public void check(List<Invocation> list, InvocationMatcher invocationMatcher) {
        if (this.finder.findInvocations(list, invocationMatcher).isEmpty()) {
            Invocation findSimilarInvocation = this.finder.findSimilarInvocation(list, invocationMatcher);
            if (findSimilarInvocation != null) {
                SmartPrinter smartPrinter = new SmartPrinter(invocationMatcher, findSimilarInvocation, new ArgumentMatchingTool().getSuspiciouslyNotMatchingArgsIndexes(invocationMatcher.getMatchers(), findSimilarInvocation.getArguments()));
                this.reporter.argumentsAreDifferent(smartPrinter.getWanted(), smartPrinter.getActual(), findSimilarInvocation.getLocation());
                return;
            }
            this.reporter.wantedButNotInvoked(invocationMatcher, list);
        }
    }
}