package org.mockito.asm.tree.analysis;

public class AnalyzerException extends Exception {
    public AnalyzerException(String str) {
        super(str);
    }

    public AnalyzerException(String str, Throwable th) {
        super(str, th);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AnalyzerException(String str, Object obj, Value value) {
        super(r0.toString());
        String str2;
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str2 = "Expected ";
        } else {
            str2 = str + ": expected ";
        }
        sb.append(str2);
        sb.append(obj);
        sb.append(", but found ");
        sb.append(value);
    }
}