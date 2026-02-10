package com.hp.hpl.sparta.xpath;

import com.hyphenate.util.HanziToPinyin;
import java.io.IOException;

public class XPathException extends Exception {
    private Throwable cause_;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public XPathException(XPath xPath, Exception exc) {
        super(r0.toString());
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(xPath);
        stringBuffer.append(HanziToPinyin.Token.SEPARATOR);
        stringBuffer.append(exc);
        this.cause_ = exc;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public XPathException(XPath xPath, String str) {
        super(r0.toString());
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(xPath);
        stringBuffer.append(HanziToPinyin.Token.SEPARATOR);
        stringBuffer.append(str);
        this.cause_ = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public XPathException(XPath xPath, String str, SimpleStreamTokenizer simpleStreamTokenizer, String str2) {
        this(xPath, r0.toString());
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(" got \"");
        stringBuffer.append(toString(simpleStreamTokenizer));
        stringBuffer.append("\" instead of expected ");
        stringBuffer.append(str2);
    }

    private static String toString(SimpleStreamTokenizer simpleStreamTokenizer) {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(tokenToString(simpleStreamTokenizer));
            if (simpleStreamTokenizer.ttype != -1) {
                simpleStreamTokenizer.nextToken();
                stringBuffer.append(tokenToString(simpleStreamTokenizer));
                simpleStreamTokenizer.pushBack();
            }
            return stringBuffer.toString();
        } catch (IOException e) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("(cannot get  info: ");
            stringBuffer2.append(e);
            stringBuffer2.append(")");
            return stringBuffer2.toString();
        }
    }

    private static String tokenToString(SimpleStreamTokenizer simpleStreamTokenizer) {
        StringBuffer stringBuffer;
        int i = simpleStreamTokenizer.ttype;
        if (i != -3) {
            if (i == -2) {
                stringBuffer = new StringBuffer();
                stringBuffer.append(simpleStreamTokenizer.nval);
            } else if (i == -1) {
                return "<end of expression>";
            } else {
                stringBuffer = new StringBuffer();
                stringBuffer.append((char) simpleStreamTokenizer.ttype);
            }
            stringBuffer.append("");
            return stringBuffer.toString();
        }
        return simpleStreamTokenizer.sval;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause_;
    }
}