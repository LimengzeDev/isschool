package com.google.android.gms.internal;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum zznfe uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:444)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:391)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:320)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:258)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
public class zzegr {
    public static final zzegr zznew;
    public static final zzegr zznex;
    public static final zzegr zzney;
    public static final zzegr zznez;
    public static final zzegr zznfa;
    public static final zzegr zznfb;
    public static final zzegr zznfc;
    public static final zzegr zznfd;
    public static final zzegr zznfe;
    public static final zzegr zznff;
    public static final zzegr zznfg;
    public static final zzegr zznfh;
    public static final zzegr zznfi;
    public static final zzegr zznfj;
    public static final zzegr zznfk;
    public static final zzegr zznfl;
    public static final zzegr zznfm;
    public static final zzegr zznfn;
    private static final /* synthetic */ zzegr[] zznfq;
    private final zzegw zznfo;
    private final int zznfp;

    static {
        zzegr zzegrVar = new zzegr("DOUBLE", 0, zzegw.DOUBLE, 1);
        zznew = zzegrVar;
        zzegr zzegrVar2 = new zzegr("FLOAT", 1, zzegw.FLOAT, 5);
        zznex = zzegrVar2;
        zzegr zzegrVar3 = new zzegr("INT64", 2, zzegw.LONG, 0);
        zzney = zzegrVar3;
        zzegr zzegrVar4 = new zzegr("UINT64", 3, zzegw.LONG, 0);
        zznez = zzegrVar4;
        zzegr zzegrVar5 = new zzegr("INT32", 4, zzegw.INT, 0);
        zznfa = zzegrVar5;
        zzegr zzegrVar6 = new zzegr("FIXED64", 5, zzegw.LONG, 1);
        zznfb = zzegrVar6;
        zzegr zzegrVar7 = new zzegr("FIXED32", 6, zzegw.INT, 5);
        zznfc = zzegrVar7;
        zzegr zzegrVar8 = new zzegr("BOOL", 7, zzegw.BOOLEAN, 0);
        zznfd = zzegrVar8;
        final zzegw zzegwVar = zzegw.STRING;
        zzegr zzegrVar9 = new zzegr("STRING", 8, zzegwVar, 2) { // from class: com.google.android.gms.internal.zzegs
        };
        zznfe = zzegrVar9;
        final zzegw zzegwVar2 = zzegw.MESSAGE;
        zzegr zzegrVar10 = new zzegr("GROUP", 9, zzegwVar2, 3) { // from class: com.google.android.gms.internal.zzegt
        };
        zznff = zzegrVar10;
        final zzegw zzegwVar3 = zzegw.MESSAGE;
        zzegr zzegrVar11 = new zzegr("MESSAGE", 10, zzegwVar3, 2) { // from class: com.google.android.gms.internal.zzegu
        };
        zznfg = zzegrVar11;
        final zzegw zzegwVar4 = zzegw.BYTE_STRING;
        zzegr zzegrVar12 = new zzegr("BYTES", 11, zzegwVar4, 2) { // from class: com.google.android.gms.internal.zzegv
        };
        zznfh = zzegrVar12;
        zzegr zzegrVar13 = new zzegr("UINT32", 12, zzegw.INT, 0);
        zznfi = zzegrVar13;
        zzegr zzegrVar14 = new zzegr("ENUM", 13, zzegw.ENUM, 0);
        zznfj = zzegrVar14;
        zzegr zzegrVar15 = new zzegr("SFIXED32", 14, zzegw.INT, 5);
        zznfk = zzegrVar15;
        zzegr zzegrVar16 = new zzegr("SFIXED64", 15, zzegw.LONG, 1);
        zznfl = zzegrVar16;
        zzegr zzegrVar17 = new zzegr("SINT32", 16, zzegw.INT, 0);
        zznfm = zzegrVar17;
        zzegr zzegrVar18 = new zzegr("SINT64", 17, zzegw.LONG, 0);
        zznfn = zzegrVar18;
        zznfq = new zzegr[]{zzegrVar, zzegrVar2, zzegrVar3, zzegrVar4, zzegrVar5, zzegrVar6, zzegrVar7, zzegrVar8, zzegrVar9, zzegrVar10, zzegrVar11, zzegrVar12, zzegrVar13, zzegrVar14, zzegrVar15, zzegrVar16, zzegrVar17, zzegrVar18};
    }

    private zzegr(String str, int i, zzegw zzegwVar, int i2) {
        this.zznfo = zzegwVar;
        this.zznfp = i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzegr(String str, int i, zzegw zzegwVar, int i2, zzegq zzegqVar) {
        this(str, i, zzegwVar, i2);
    }

    public static zzegr[] values() {
        return (zzegr[]) zznfq.clone();
    }

    public final zzegw zzcdy() {
        return this.zznfo;
    }
}