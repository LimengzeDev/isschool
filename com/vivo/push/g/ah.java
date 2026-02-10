package com.vivo.push.g;

import com.neutral.netsdk.HCNetSDK;

/* compiled from: PushClientTaskFactory.java */
public final class ah {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static com.vivo.push.s a(com.vivo.push.v vVar) {
        com.vivo.push.s agVar;
        int b = vVar.b();
        if (b == 20) {
            agVar = new ag(vVar);
        } else if (b == 100) {
            agVar = new b(vVar);
        } else if (b != 101) {
            switch (b) {
                case 0:
                    agVar = new ai(vVar);
                    break;
                case 1:
                    agVar = new ab(vVar);
                    break;
                case 2:
                    agVar = new l(vVar);
                    break;
                case 3:
                    agVar = new t(vVar);
                    break;
                case 4:
                    agVar = new u(vVar);
                    break;
                case 5:
                    agVar = new x(vVar);
                    break;
                case 6:
                    agVar = new y(vVar);
                    break;
                case 7:
                    agVar = new r(vVar);
                    break;
                case 8:
                    agVar = new p(vVar);
                    break;
                case 9:
                    agVar = new k(vVar);
                    break;
                case 10:
                    agVar = new h(vVar);
                    break;
                case 11:
                    agVar = new ae(vVar);
                    break;
                case 12:
                    agVar = new j(vVar);
                    break;
                default:
                    switch (b) {
                        case 2000:
                        case 2001:
                        case HCNetSDK.NET_DVR_SET_ALARMHOSTSUBSYSTEM_CFG /* 2002 */:
                        case 2003:
                        case 2004:
                        case 2005:
                        case 2008:
                        case 2009:
                        case 2010:
                        case 2011:
                        case 2012:
                        case 2013:
                        case 2014:
                        case 2015:
                            break;
                        case 2006:
                            agVar = new a(vVar);
                            break;
                        case 2007:
                            agVar = new aj(vVar);
                            break;
                        default:
                            return null;
                    }
            }
        } else {
            agVar = new c(vVar);
        }
        return agVar;
    }

    public static aa b(com.vivo.push.v vVar) {
        aa agVar;
        int b = vVar.b();
        if (b == 20) {
            agVar = new ag(vVar);
        } else if (b != 2016) {
            switch (b) {
                case 1:
                    agVar = new ab(vVar);
                    break;
                case 2:
                    agVar = new l(vVar);
                    break;
                case 3:
                    agVar = new t(vVar);
                    break;
                case 4:
                    agVar = new u(vVar);
                    break;
                case 5:
                    agVar = new x(vVar);
                    break;
                case 6:
                    agVar = new y(vVar);
                    break;
                case 7:
                    agVar = new r(vVar);
                    break;
                case 8:
                    agVar = new p(vVar);
                    break;
                case 9:
                    agVar = new k(vVar);
                    break;
                case 10:
                    agVar = new h(vVar);
                    break;
                case 11:
                    agVar = new ae(vVar);
                    break;
                default:
                    return null;
            }
        } else {
            agVar = new o(vVar);
        }
        return agVar;
    }
}