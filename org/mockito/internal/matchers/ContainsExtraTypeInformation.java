package org.mockito.internal.matchers;

import java.io.Serializable;
import org.hamcrest.SelfDescribing;

public interface ContainsExtraTypeInformation extends Serializable {
    boolean typeMatches(Object obj);

    SelfDescribing withExtraTypeInfo();
}