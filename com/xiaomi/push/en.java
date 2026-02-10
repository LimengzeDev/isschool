package com.xiaomi.push;

import com.xiaomi.mipush.sdk.Constants;
import java.net.UnknownHostException;
import java.util.Objects;

final class en {

    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    static class a {
        ej a;

        /* renamed from: a  reason: collision with other field name */
        String f413a;

        a() {
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    private static void m346a(Exception exc) {
        Objects.requireNonNull(exc);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a a(Exception exc) {
        m346a(exc);
        boolean z = exc instanceof fj;
        Exception exc2 = exc;
        if (z) {
            fj fjVar = (fj) exc;
            exc2 = exc;
            if (fjVar.a() != null) {
                exc2 = fjVar.a();
            }
        }
        a aVar = new a();
        String message = exc2.getMessage();
        if (exc2.getCause() != null) {
            message = exc2.getCause().getMessage();
        }
        String str = exc2.getClass().getSimpleName() + Constants.COLON_SEPARATOR + message;
        int a2 = fd.a(exc2);
        if (a2 != 0) {
            aVar.a = ej.a(ej.GSLB_REQUEST_SUCCESS.a() + a2);
        }
        if (aVar.a == null) {
            aVar.a = ej.GSLB_TCP_ERR_OTHER;
        }
        if (aVar.a == ej.GSLB_TCP_ERR_OTHER) {
            aVar.f413a = str;
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a b(Exception exc) {
        Throwable cause;
        m346a(exc);
        boolean z = exc instanceof fj;
        Exception exc2 = exc;
        if (z) {
            fj fjVar = (fj) exc;
            exc2 = exc;
            if (fjVar.a() != null) {
                exc2 = fjVar.a();
            }
        }
        a aVar = new a();
        String message = exc2.getMessage();
        if (exc2.getCause() != null) {
            message = exc2.getCause().getMessage();
        }
        int a2 = fd.a(exc2);
        String str = exc2.getClass().getSimpleName() + Constants.COLON_SEPARATOR + message;
        if (a2 != 0) {
            aVar.a = ej.a(ej.CONN_SUCCESS.a() + a2);
            if (aVar.a == ej.CONN_BOSH_ERR && (cause = exc2.getCause()) != null && (cause instanceof UnknownHostException)) {
                aVar.a = ej.CONN_BOSH_UNKNOWNHOST;
            }
        } else {
            aVar.a = ej.CONN_XMPP_ERR;
        }
        if (aVar.a == ej.CONN_TCP_ERR_OTHER || aVar.a == ej.CONN_XMPP_ERR || aVar.a == ej.CONN_BOSH_ERR) {
            aVar.f413a = str;
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a c(Exception exc) {
        m346a(exc);
        boolean z = exc instanceof fj;
        Exception exc2 = exc;
        if (z) {
            fj fjVar = (fj) exc;
            exc2 = exc;
            if (fjVar.a() != null) {
                exc2 = fjVar.a();
            }
        }
        a aVar = new a();
        String message = exc2.getMessage();
        if (exc2.getCause() != null) {
            message = exc2.getCause().getMessage();
        }
        int a2 = fd.a(exc2);
        String str = exc2.getClass().getSimpleName() + Constants.COLON_SEPARATOR + message;
        if (a2 == 105) {
            aVar.a = ej.BIND_TCP_READ_TIMEOUT;
        } else if (a2 == 199) {
            aVar.a = ej.BIND_TCP_ERR;
        } else if (a2 == 499) {
            aVar.a = ej.BIND_BOSH_ERR;
            if (message.startsWith("Terminal binding condition encountered: item-not-found")) {
                aVar.a = ej.BIND_BOSH_ITEM_NOT_FOUND;
            }
        } else if (a2 == 109) {
            aVar.a = ej.BIND_TCP_CONNRESET;
        } else if (a2 == 110) {
            aVar.a = ej.BIND_TCP_BROKEN_PIPE;
        } else {
            aVar.a = ej.BIND_XMPP_ERR;
        }
        if (aVar.a == ej.BIND_TCP_ERR || aVar.a == ej.BIND_XMPP_ERR || aVar.a == ej.BIND_BOSH_ERR) {
            aVar.f413a = str;
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a d(Exception exc) {
        m346a(exc);
        boolean z = exc instanceof fj;
        Exception exc2 = exc;
        if (z) {
            fj fjVar = (fj) exc;
            exc2 = exc;
            if (fjVar.a() != null) {
                exc2 = fjVar.a();
            }
        }
        a aVar = new a();
        String message = exc2.getMessage();
        int a2 = fd.a(exc2);
        String str = exc2.getClass().getSimpleName() + Constants.COLON_SEPARATOR + message;
        if (a2 == 105) {
            aVar.a = ej.CHANNEL_TCP_READTIMEOUT;
        } else if (a2 == 199) {
            aVar.a = ej.CHANNEL_TCP_ERR;
        } else if (a2 == 499) {
            aVar.a = ej.CHANNEL_BOSH_EXCEPTION;
            if (message.startsWith("Terminal binding condition encountered: item-not-found")) {
                aVar.a = ej.CHANNEL_BOSH_ITEMNOTFIND;
            }
        } else if (a2 == 109) {
            aVar.a = ej.CHANNEL_TCP_CONNRESET;
        } else if (a2 == 110) {
            aVar.a = ej.CHANNEL_TCP_BROKEN_PIPE;
        } else {
            aVar.a = ej.CHANNEL_XMPPEXCEPTION;
        }
        if (aVar.a == ej.CHANNEL_TCP_ERR || aVar.a == ej.CHANNEL_XMPPEXCEPTION || aVar.a == ej.CHANNEL_BOSH_EXCEPTION) {
            aVar.f413a = str;
        }
        return aVar;
    }
}