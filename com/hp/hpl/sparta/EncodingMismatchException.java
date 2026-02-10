package com.hp.hpl.sparta;

public class EncodingMismatchException extends ParseException {
    private String declaredEncoding_;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EncodingMismatchException(String str, String str2, String str3) {
        super(str, 0, r4, str2, r0.toString());
        char charAt = str2.charAt(str2.length() - 1);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("encoding '");
        stringBuffer.append(str2);
        stringBuffer.append("' declared instead of of ");
        stringBuffer.append(str3);
        stringBuffer.append(" as expected");
        this.declaredEncoding_ = str2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getDeclaredEncoding() {
        return this.declaredEncoding_;
    }
}