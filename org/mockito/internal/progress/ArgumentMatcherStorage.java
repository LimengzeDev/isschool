package org.mockito.internal.progress;

import java.util.List;
import org.hamcrest.Matcher;
import org.mockito.internal.matchers.LocalizedMatcher;

public interface ArgumentMatcherStorage {
    List<LocalizedMatcher> pullLocalizedMatchers();

    HandyReturnValues reportAnd();

    HandyReturnValues reportMatcher(Matcher matcher);

    HandyReturnValues reportNot();

    HandyReturnValues reportOr();

    void reset();

    void validateState();
}