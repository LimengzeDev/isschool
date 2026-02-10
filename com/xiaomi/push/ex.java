package com.xiaomi.push;

import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

public class ex {
    private XmlPullParser a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ex() {
        try {
            XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
            this.a = newPullParser;
            newPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
        } catch (XmlPullParserException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public fp a(byte[] bArr, fb fbVar) {
        this.a.setInput(new InputStreamReader(new ByteArrayInputStream(bArr)));
        this.a.next();
        int eventType = this.a.getEventType();
        String name = this.a.getName();
        if (eventType == 2) {
            if (name.equals("message")) {
                return fx.a(this.a);
            }
            if (name.equals("iq")) {
                return fx.a(this.a, fbVar);
            }
            if (name.equals("presence")) {
                return fx.m406a(this.a);
            }
            if (this.a.getName().equals("stream")) {
                return null;
            }
            if (this.a.getName().equals("error")) {
                throw new fj(fx.m407a(this.a));
            }
            if (this.a.getName().equals("warning")) {
                this.a.next();
                this.a.getName().equals("multi-login");
                return null;
            }
            this.a.getName().equals("bind");
            return null;
        }
        return null;
    }
}