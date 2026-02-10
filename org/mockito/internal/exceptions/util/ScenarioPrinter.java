package org.mockito.internal.exceptions.util;

import java.util.List;
import org.mockito.internal.exceptions.VerificationAwareInvocation;

public class ScenarioPrinter {
    public String print(List<VerificationAwareInvocation> list) {
        if (list.size() == 1) {
            return "Actually, above is the only interaction with this mock.";
        }
        StringBuilder sb = new StringBuilder("***\nFor your reference, here is the list of all invocations ([?] - means unverified).\n");
        int i = 0;
        for (VerificationAwareInvocation verificationAwareInvocation : list) {
            StringBuilder sb2 = new StringBuilder();
            i++;
            sb2.append(i);
            sb2.append(". ");
            sb.append(sb2.toString());
            if (!verificationAwareInvocation.isVerified()) {
                sb.append("[?]");
            }
            sb.append(verificationAwareInvocation.getLocation() + "\n");
        }
        return sb.toString();
    }
}