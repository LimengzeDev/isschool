package com.hp.hpl.sparta.xpath;

import java.io.IOException;
import java.io.Reader;

public class SimpleStreamTokenizer {
    private static final int QUOTE = -6;
    public static final int TT_EOF = -1;
    public static final int TT_NUMBER = -2;
    public static final int TT_WORD = -3;
    private static final int WHITESPACE = -5;
    private int nextType_;
    private final Reader reader_;
    public int ttype = Integer.MIN_VALUE;
    public int nval = Integer.MIN_VALUE;
    public String sval = "";
    private final StringBuffer buf_ = new StringBuffer();
    private final int[] charType_ = new int[256];
    private boolean pushedBack_ = false;
    private char inQuote_ = 0;

    public SimpleStreamTokenizer(Reader reader) throws IOException {
        char c = 0;
        this.reader_ = reader;
        while (true) {
            int[] iArr = this.charType_;
            if (c >= iArr.length) {
                nextToken();
                return;
            }
            if (('A' <= c && c <= 'Z') || (('a' <= c && c <= 'z') || c == '-')) {
                iArr[c] = -3;
            } else if ('0' <= c && c <= '9') {
                iArr[c] = -2;
            } else if (c < 0 || c > ' ') {
                iArr[c] = c;
            } else {
                iArr[c] = -5;
            }
            c = (char) (c + 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int nextToken() throws IOException {
        int read;
        char c;
        char c2;
        boolean z;
        boolean z2;
        String stringBuffer;
        int i;
        if (this.pushedBack_) {
            this.pushedBack_ = false;
            return this.ttype;
        }
        this.ttype = this.nextType_;
        do {
            boolean z3 = false;
            do {
                read = this.reader_.read();
                if (read != -1) {
                    c = this.charType_[read];
                } else if (this.inQuote_ != 0) {
                    throw new IOException("Unterminated quote");
                } else {
                    c = -1;
                }
                c2 = this.inQuote_;
                z = c2 == 0 && c == -5;
                if (z3 || z) {
                    z3 = true;
                    continue;
                } else {
                    z3 = false;
                    continue;
                }
            } while (z);
            if (c == 39 || c == 34) {
                if (c2 == 0) {
                    this.inQuote_ = (char) c;
                } else if (c2 == c) {
                    this.inQuote_ = (char) 0;
                }
            }
            char c3 = this.inQuote_;
            if (c3 != 0) {
                c = c3;
            }
            z2 = z3 || !(((i = this.ttype) < -1 || i == 39 || i == 34) && i == c);
            if (z2) {
                int i2 = this.ttype;
                if (i2 == -3) {
                    stringBuffer = this.buf_.toString();
                } else if (i2 != -2) {
                    if (i2 == 34 || i2 == 39) {
                        stringBuffer = this.buf_.toString().substring(1, this.buf_.length() - 1);
                    }
                    if (c != -5) {
                        this.nextType_ = c == -6 ? read : c;
                    }
                } else {
                    this.nval = Integer.parseInt(this.buf_.toString());
                    this.buf_.setLength(0);
                    if (c != -5) {
                    }
                }
                this.sval = stringBuffer;
                this.buf_.setLength(0);
                if (c != -5) {
                }
            }
            if (c == -3 || c == -2 || c == 34 || c == 39) {
                this.buf_.append((char) read);
                continue;
            }
        } while (!z2);
        return this.ttype;
    }

    public void ordinaryChar(char c) {
        this.charType_[c] = c;
    }

    public void pushBack() {
        this.pushedBack_ = true;
    }

    public String toString() {
        int i = this.ttype;
        if (i != -3) {
            if (i == -2) {
                return Integer.toString(this.nval);
            }
            if (i == -1) {
                return "(EOF)";
            }
            if (i != 34) {
                if (i != 39) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("'");
                    stringBuffer.append((char) this.ttype);
                    stringBuffer.append("'");
                    return stringBuffer.toString();
                }
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("'");
                stringBuffer2.append(this.sval);
                stringBuffer2.append("'");
                return stringBuffer2.toString();
            }
        }
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append("\"");
        stringBuffer3.append(this.sval);
        stringBuffer3.append("\"");
        return stringBuffer3.toString();
    }

    public void wordChars(char c, char c2) {
        while (c <= c2) {
            this.charType_[c] = -3;
            c = (char) (c + 1);
        }
    }
}