package com.tencent.tbs.logger;

public enum e {
    VERBOSE(2),
    DEBUG(3),
    INFO(4),
    WARN(5),
    ERROR(6),
    ALL(Integer.MIN_VALUE),
    NONE(Integer.MAX_VALUE);
    
    private int a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /data/np/file-convert/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90/2026020910360450058cc1-5ebe-4902-b7c2-4d68beb41c90.dex */
    public static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[e.values().length];
            a = iArr;
            try {
                iArr[e.VERBOSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[e.DEBUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[e.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[e.WARN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[e.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    e(int i2) {
        this.a = i2;
    }

    public static e a(int i2) {
        return i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? i2 != 6 ? NONE : ERROR : WARN : INFO : DEBUG : VERBOSE;
    }

    public static String a(e eVar) {
        StringBuilder sb;
        int i2 = a.a[eVar.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            int a2 = eVar.a();
                            e eVar2 = VERBOSE;
                            if (a2 < eVar2.a()) {
                                sb = new StringBuilder();
                                sb.append("VERBOSE-");
                                sb.append(eVar2.a() - eVar.a());
                            } else {
                                sb = new StringBuilder();
                                sb.append("ERROR+");
                                sb.append(eVar.a() - ERROR.a());
                            }
                            return sb.toString();
                        }
                        return "ERROR";
                    }
                    return "WARN";
                }
                return "INFO";
            }
            return "DEBUG";
        }
        return "VERBOSE";
    }

    public static String b(e eVar) {
        StringBuilder sb;
        int i2 = a.a[eVar.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            int a2 = eVar.a();
                            e eVar2 = VERBOSE;
                            if (a2 < eVar2.a()) {
                                sb = new StringBuilder();
                                sb.append("V-");
                                sb.append(eVar2.a() - eVar.a());
                            } else {
                                sb = new StringBuilder();
                                sb.append("E+");
                                sb.append(eVar.a() - ERROR.a());
                            }
                            return sb.toString();
                        }
                        return "E";
                    }
                    return "W";
                }
                return "I";
            }
            return "D";
        }
        return "V";
    }

    public int a() {
        return this.a;
    }
}