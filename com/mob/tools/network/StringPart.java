package com.mob.tools.network;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

public class StringPart extends HTTPPart {
    private StringBuilder a = new StringBuilder();

    public StringPart append(String str) {
        this.a.append(str);
        return this;
    }

    @Override // com.mob.tools.network.HTTPPart
    protected InputStream a() throws Throwable {
        return new ByteArrayInputStream(this.a.toString().getBytes("utf-8"));
    }

    public String toString() {
        return this.a.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.mob.tools.network.HTTPPart
    public long b() throws Throwable {
        return this.a.toString().getBytes("utf-8").length;
    }
}