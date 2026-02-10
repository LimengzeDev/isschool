package org.mockito.asm;

/* JADX INFO: Access modifiers changed from: package-private */
public class Edge {
    static final int EXCEPTION = Integer.MAX_VALUE;
    static final int NORMAL = 0;
    int info;
    Edge next;
    Label successor;
}