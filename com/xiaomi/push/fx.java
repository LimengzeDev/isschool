package com.xiaomi.push;

import android.text.TextUtils;
import com.meizu.cloud.pushsdk.notification.model.NotifyType;
import com.xckj.base.Constant.ISKeyConstant;
import com.xckj.httplibrary.ErrorCodeUtil;
import com.xiaomi.push.fn;
import com.xiaomi.push.fr;
import com.xiaomi.push.ft;
import com.xiaomi.push.service.am;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

public class fx {
    private static XmlPullParser a;

    public static fp a(XmlPullParser xmlPullParser) {
        String str;
        boolean z = false;
        String str2 = null;
        if ("1".equals(xmlPullParser.getAttributeValue("", NotifyType.SOUND))) {
            String attributeValue = xmlPullParser.getAttributeValue("", "chid");
            String attributeValue2 = xmlPullParser.getAttributeValue("", "id");
            String attributeValue3 = xmlPullParser.getAttributeValue("", "from");
            String attributeValue4 = xmlPullParser.getAttributeValue("", "to");
            String attributeValue5 = xmlPullParser.getAttributeValue("", ISKeyConstant.KEY_HTTP_BLOCK_MESSAGE_TYPE);
            am.b a2 = com.xiaomi.push.service.am.a().a(attributeValue, attributeValue4);
            if (a2 == null) {
                a2 = com.xiaomi.push.service.am.a().a(attributeValue, attributeValue3);
            }
            if (a2 != null) {
                fp fpVar = null;
                while (!z) {
                    int next = xmlPullParser.next();
                    if (next == 2) {
                        if (!NotifyType.SOUND.equals(xmlPullParser.getName())) {
                            throw new fj("error while receiving a encrypted message with wrong format");
                        }
                        if (xmlPullParser.next() != 4) {
                            throw new fj("error while receiving a encrypted message with wrong format");
                        }
                        String text = xmlPullParser.getText();
                        if ("5".equals(attributeValue) || "6".equals(attributeValue)) {
                            fo foVar = new fo();
                            foVar.l(attributeValue);
                            foVar.b(true);
                            foVar.n(attributeValue3);
                            foVar.m(attributeValue4);
                            foVar.k(attributeValue2);
                            foVar.f(attributeValue5);
                            fm fmVar = new fm(NotifyType.SOUND, null, null, null);
                            fmVar.m395a(text);
                            foVar.a(fmVar);
                            return foVar;
                        }
                        a(com.xiaomi.push.service.ar.a(com.xiaomi.push.service.ar.a(a2.h, attributeValue2), text));
                        a.next();
                        fpVar = a(a);
                    } else if (next == 3 && xmlPullParser.getName().equals("message")) {
                        z = true;
                    }
                }
                if (fpVar != null) {
                    return fpVar;
                }
                throw new fj("error while receiving a encrypted message with wrong format");
            }
            throw new fj("the channel id is wrong while receiving a encrypted message");
        }
        fo foVar2 = new fo();
        String attributeValue6 = xmlPullParser.getAttributeValue("", "id");
        if (attributeValue6 == null) {
            attributeValue6 = "ID_NOT_AVAILABLE";
        }
        foVar2.k(attributeValue6);
        foVar2.m(xmlPullParser.getAttributeValue("", "to"));
        foVar2.n(xmlPullParser.getAttributeValue("", "from"));
        foVar2.l(xmlPullParser.getAttributeValue("", "chid"));
        foVar2.a(xmlPullParser.getAttributeValue("", "appid"));
        try {
            str = xmlPullParser.getAttributeValue("", "transient");
        } catch (Exception unused) {
            str = null;
        }
        try {
            String attributeValue7 = xmlPullParser.getAttributeValue("", "seq");
            if (!TextUtils.isEmpty(attributeValue7)) {
                foVar2.b(attributeValue7);
            }
        } catch (Exception unused2) {
        }
        try {
            String attributeValue8 = xmlPullParser.getAttributeValue("", "mseq");
            if (!TextUtils.isEmpty(attributeValue8)) {
                foVar2.c(attributeValue8);
            }
        } catch (Exception unused3) {
        }
        try {
            String attributeValue9 = xmlPullParser.getAttributeValue("", "fseq");
            if (!TextUtils.isEmpty(attributeValue9)) {
                foVar2.d(attributeValue9);
            }
        } catch (Exception unused4) {
        }
        try {
            String attributeValue10 = xmlPullParser.getAttributeValue("", "status");
            if (!TextUtils.isEmpty(attributeValue10)) {
                foVar2.e(attributeValue10);
            }
        } catch (Exception unused5) {
        }
        foVar2.a(!TextUtils.isEmpty(str) && str.equalsIgnoreCase("true"));
        foVar2.f(xmlPullParser.getAttributeValue("", ISKeyConstant.KEY_HTTP_BLOCK_MESSAGE_TYPE));
        String b = b(xmlPullParser);
        if (b != null && !"".equals(b.trim())) {
            foVar2.j(b);
        } else {
            fp.q();
        }
        while (!z) {
            int next2 = xmlPullParser.next();
            if (next2 == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (TextUtils.isEmpty(namespace)) {
                    namespace = "xm";
                }
                if (name.equals(ISKeyConstant.HTTP_KEY_SUBJECT)) {
                    b(xmlPullParser);
                    foVar2.g(m409a(xmlPullParser));
                } else if (name.equals("body")) {
                    String attributeValue11 = xmlPullParser.getAttributeValue("", "encode");
                    String m409a = m409a(xmlPullParser);
                    if (!TextUtils.isEmpty(attributeValue11)) {
                        foVar2.a(m409a, attributeValue11);
                    } else {
                        foVar2.h(m409a);
                    }
                } else if (name.equals("thread")) {
                    if (str2 == null) {
                        str2 = xmlPullParser.nextText();
                    }
                } else if (name.equals("error")) {
                    foVar2.a(m408a(xmlPullParser));
                } else {
                    foVar2.a(a(name, namespace, xmlPullParser));
                }
            } else if (next2 == 3 && xmlPullParser.getName().equals("message")) {
                z = true;
            }
        }
        foVar2.i(str2);
        return foVar2;
    }

    private static void a(byte[] bArr) {
        if (a == null) {
            try {
                XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
                a = newPullParser;
                newPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
            } catch (XmlPullParserException e) {
                e.printStackTrace();
            }
        }
        a.setInput(new InputStreamReader(new ByteArrayInputStream(bArr)));
    }

    /* renamed from: a  reason: collision with other method in class */
    private static String m409a(XmlPullParser xmlPullParser) {
        int depth = xmlPullParser.getDepth();
        String str = "";
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getDepth() == depth) {
                return str;
            }
            str = str + xmlPullParser.getText();
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public static fr m406a(XmlPullParser xmlPullParser) {
        fr.b bVar = fr.b.available;
        String attributeValue = xmlPullParser.getAttributeValue("", ISKeyConstant.KEY_HTTP_BLOCK_MESSAGE_TYPE);
        if (attributeValue != null && !attributeValue.equals("")) {
            try {
                bVar = fr.b.valueOf(attributeValue);
            } catch (IllegalArgumentException unused) {
                PrintStream printStream = System.err;
                printStream.println("Found invalid presence type " + attributeValue);
            }
        }
        fr frVar = new fr(bVar);
        frVar.m(xmlPullParser.getAttributeValue("", "to"));
        frVar.n(xmlPullParser.getAttributeValue("", "from"));
        frVar.l(xmlPullParser.getAttributeValue("", "chid"));
        String attributeValue2 = xmlPullParser.getAttributeValue("", "id");
        if (attributeValue2 == null) {
            attributeValue2 = "ID_NOT_AVAILABLE";
        }
        frVar.k(attributeValue2);
        boolean z = false;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (name.equals("status")) {
                    frVar.a(xmlPullParser.nextText());
                } else if (name.equals("priority")) {
                    try {
                        frVar.a(Integer.parseInt(xmlPullParser.nextText()));
                    } catch (NumberFormatException unused2) {
                    } catch (IllegalArgumentException unused3) {
                        frVar.a(0);
                    }
                } else if (name.equals("show")) {
                    String nextText = xmlPullParser.nextText();
                    try {
                        frVar.a(fr.a.valueOf(nextText));
                    } catch (IllegalArgumentException unused4) {
                        PrintStream printStream2 = System.err;
                        printStream2.println("Found invalid presence mode " + nextText);
                    }
                } else if (name.equals("error")) {
                    frVar.a(m408a(xmlPullParser));
                } else {
                    frVar.a(a(name, namespace, xmlPullParser));
                }
            } else if (next == 3 && xmlPullParser.getName().equals("presence")) {
                z = true;
            }
        }
        return frVar;
    }

    public static fn a(XmlPullParser xmlPullParser, fb fbVar) {
        String attributeValue = xmlPullParser.getAttributeValue("", "id");
        String attributeValue2 = xmlPullParser.getAttributeValue("", "to");
        String attributeValue3 = xmlPullParser.getAttributeValue("", "from");
        String attributeValue4 = xmlPullParser.getAttributeValue("", "chid");
        fn.a a2 = fn.a.a(xmlPullParser.getAttributeValue("", ISKeyConstant.KEY_HTTP_BLOCK_MESSAGE_TYPE));
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            hashMap.put(attributeName, xmlPullParser.getAttributeValue("", attributeName));
        }
        fn fnVar = null;
        ft ftVar = null;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (name.equals("error")) {
                    ftVar = m408a(xmlPullParser);
                } else {
                    fnVar = new fn();
                    fnVar.a(a(name, namespace, xmlPullParser));
                }
            } else if (next == 3 && xmlPullParser.getName().equals("iq")) {
                z = true;
            }
        }
        if (fnVar == null) {
            if (fn.a.a == a2 || fn.a.b == a2) {
                fn fnVar2 = new fn() { // from class: com.xiaomi.push.fx.1
                    @Override // com.xiaomi.push.fn
                    public String b() {
                        return null;
                    }
                };
                fnVar2.k(attributeValue);
                fnVar2.m(attributeValue3);
                fnVar2.n(attributeValue2);
                fnVar2.a(fn.a.d);
                fnVar2.l(attributeValue4);
                fnVar2.a(new ft(ft.a.e));
                fbVar.a(fnVar2);
                com.xiaomi.channel.commonutils.logger.b.d("iq usage error. send packet in packet parser.");
                return null;
            }
            fnVar = new fn() { // from class: com.xiaomi.push.fx.2
                @Override // com.xiaomi.push.fn
                public String b() {
                    return null;
                }
            };
        }
        fnVar.k(attributeValue);
        fnVar.m(attributeValue2);
        fnVar.l(attributeValue4);
        fnVar.n(attributeValue3);
        fnVar.a(a2);
        fnVar.a(ftVar);
        fnVar.a(hashMap);
        return fnVar;
    }

    /* renamed from: a  reason: collision with other method in class */
    public static fs m407a(XmlPullParser xmlPullParser) {
        fs fsVar = null;
        boolean z = false;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                fsVar = new fs(xmlPullParser.getName());
            } else if (next == 3 && xmlPullParser.getName().equals("error")) {
                z = true;
            }
        }
        return fsVar;
    }

    /* renamed from: a  reason: collision with other method in class */
    public static ft m408a(XmlPullParser xmlPullParser) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        String str = ErrorCodeUtil.ERROR_UNKNOWN;
        String str2 = null;
        String str3 = null;
        for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
            if (xmlPullParser.getAttributeName(i).equals("code")) {
                str = xmlPullParser.getAttributeValue("", "code");
            }
            if (xmlPullParser.getAttributeName(i).equals(ISKeyConstant.KEY_HTTP_BLOCK_MESSAGE_TYPE)) {
                str3 = xmlPullParser.getAttributeValue("", ISKeyConstant.KEY_HTTP_BLOCK_MESSAGE_TYPE);
            }
            if (xmlPullParser.getAttributeName(i).equals("reason")) {
                str2 = xmlPullParser.getAttributeValue("", "reason");
            }
        }
        String str4 = null;
        String str5 = null;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                if (xmlPullParser.getName().equals(ISKeyConstant.KEY_HTTP_SEND_MESSAGE_TO_IS_CONTEXT)) {
                    str5 = xmlPullParser.nextText();
                } else {
                    String name = xmlPullParser.getName();
                    String namespace = xmlPullParser.getNamespace();
                    if ("urn:ietf:params:xml:ns:xmpp-stanzas".equals(namespace)) {
                        str4 = name;
                    } else {
                        arrayList.add(a(name, namespace, xmlPullParser));
                    }
                }
            } else if (next == 3) {
                if (xmlPullParser.getName().equals("error")) {
                    z = true;
                }
            } else if (next == 4) {
                str5 = xmlPullParser.getText();
            }
        }
        return new ft(Integer.parseInt(str), str3 == null ? "cancel" : str3, str2, str4, str5, arrayList);
    }

    public static fm a(String str, String str2, XmlPullParser xmlPullParser) {
        Object m404a = fw.a().m404a("all", "xm:chat");
        if (m404a == null || !(m404a instanceof com.xiaomi.push.service.i)) {
            return null;
        }
        return ((com.xiaomi.push.service.i) m404a).b(xmlPullParser);
    }

    private static String b(XmlPullParser xmlPullParser) {
        for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            if ("xml:lang".equals(attributeName) || ("lang".equals(attributeName) && "xml".equals(xmlPullParser.getAttributePrefix(i)))) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }
}