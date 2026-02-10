package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;

public class ct {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.ct$1  reason: invalid class name */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[gg.values().length];
            a = iArr;
            try {
                iArr[gg.Registration.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[gg.UnRegistration.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[gg.Subscription.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[gg.UnSubscription.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[gg.SendMessage.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[gg.AckMessage.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[gg.SetConfig.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[gg.ReportFeedback.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[gg.MultiConnectionBroadcast.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[gg.MultiConnectionResult.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[gg.Notification.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[gg.Command.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public static int a(hr hrVar, gg ggVar) {
        int a;
        switch (AnonymousClass1.a[ggVar.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                return dt.a(ggVar.a());
            case 11:
                a = dt.a(ggVar.a());
                if (hrVar != null) {
                    try {
                        if (hrVar instanceof gx) {
                            String str = ((gx) hrVar).f646d;
                            if (!TextUtils.isEmpty(str) && dt.a(dt.m322a(str)) != -1) {
                                a = dt.a(dt.m322a(str));
                                break;
                            }
                        } else if (hrVar instanceof hf) {
                            String str2 = ((hf) hrVar).f705d;
                            if (!TextUtils.isEmpty(str2)) {
                                if (dt.a(dt.m322a(str2)) != -1) {
                                    a = dt.a(dt.m322a(str2));
                                }
                                if (gq.UploadTinyData.equals(dt.m322a(str2))) {
                                    return -1;
                                }
                            }
                        }
                    } catch (Exception unused) {
                        com.xiaomi.channel.commonutils.logger.b.d("PERF_ERROR : parse Notification type error");
                        return a;
                    }
                }
                break;
            case 12:
                a = dt.a(ggVar.a());
                if (hrVar != null) {
                    try {
                        if (hrVar instanceof hb) {
                            String b = ((hb) hrVar).b();
                            if (!TextUtils.isEmpty(b) && ee.a(b) != -1) {
                                a = ee.a(b);
                                break;
                            }
                        } else if (hrVar instanceof ha) {
                            String a2 = ((ha) hrVar).a();
                            if (!TextUtils.isEmpty(a2) && ee.a(a2) != -1) {
                                return ee.a(a2);
                            }
                        }
                    } catch (Exception unused2) {
                        com.xiaomi.channel.commonutils.logger.b.d("PERF_ERROR : parse Command type error");
                        break;
                    }
                }
                break;
            default:
                return -1;
        }
        return a;
    }

    public static int a(Context context, int i) {
        int a = ga.a(context);
        if (-1 == a) {
            return -1;
        }
        return (i * (a == 0 ? 13 : 11)) / 10;
    }

    public static int a(gg ggVar) {
        return dt.a(ggVar.a());
    }

    public static void a(String str, Context context, byte[] bArr) {
        if (context == null || bArr == null || bArr.length <= 0) {
            return;
        }
        hc hcVar = new hc();
        try {
            hq.a(hcVar, bArr);
            a(str, context, hcVar, bArr.length);
        } catch (hv unused) {
            com.xiaomi.channel.commonutils.logger.b.m14a("fail to convert bytes to container");
        }
    }

    public static void a(String str, Context context, hc hcVar, int i) {
        gg a;
        if (context == null || hcVar == null || (a = hcVar.a()) == null) {
            return;
        }
        int a2 = a(a);
        if (i <= 0) {
            byte[] a3 = hq.a(hcVar);
            i = a3 != null ? a3.length : 0;
        }
        a(str, context, a2, i);
    }

    public static void a(String str, Context context, int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        int a = a(context, i2);
        if (i != dt.a(gq.UploadTinyData)) {
            du.a(context.getApplicationContext()).a(str, i, 1L, a);
        }
    }

    public static void a(String str, Context context, hr hrVar, gg ggVar, int i) {
        a(str, context, a(hrVar, ggVar), i);
    }
}