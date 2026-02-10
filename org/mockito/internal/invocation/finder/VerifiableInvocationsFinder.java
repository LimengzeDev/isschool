package org.mockito.internal.invocation.finder;

import java.util.List;
import org.mockito.internal.util.collections.ListUtil;
import org.mockito.invocation.Invocation;

public class VerifiableInvocationsFinder {
    public List<Invocation> find(List<?> list) {
        return ListUtil.filter(new AllInvocationsFinder().find(list), new RemoveIgnoredForVerification());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static class RemoveIgnoredForVerification implements ListUtil.Filter<Invocation> {
        RemoveIgnoredForVerification() {
        }

        @Override // org.mockito.internal.util.collections.ListUtil.Filter
        public boolean isOut(Invocation invocation) {
            return invocation.isIgnoredForVerification();
        }
    }
}