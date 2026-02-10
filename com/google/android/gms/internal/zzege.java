package com.google.android.gms.internal;

/* JADX INFO: Access modifiers changed from: package-private */
public final class zzege {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static String zzac(zzeec zzeecVar) {
        String str;
        zzegf zzegfVar = new zzegf(zzeecVar);
        StringBuilder sb = new StringBuilder(zzegfVar.size());
        for (int i = 0; i < zzegfVar.size(); i++) {
            int zzgk = zzegfVar.zzgk(i);
            if (zzgk == 34) {
                str = "\\\"";
            } else if (zzgk == 39) {
                str = "\\'";
            } else if (zzgk != 92) {
                switch (zzgk) {
                    case 7:
                        str = "\\a";
                        break;
                    case 8:
                        str = "\\b";
                        break;
                    case 9:
                        str = "\\t";
                        break;
                    case 10:
                        str = "\\n";
                        break;
                    case 11:
                        str = "\\v";
                        break;
                    case 12:
                        str = "\\f";
                        break;
                    case 13:
                        str = "\\r";
                        break;
                    default:
                        if (zzgk < 32 || zzgk > 126) {
                            sb.append('\\');
                            sb.append((char) (((zzgk >>> 6) & 3) + 48));
                            sb.append((char) (((zzgk >>> 3) & 7) + 48));
                            zzgk = (zzgk & 7) + 48;
                        }
                        sb.append((char) zzgk);
                        continue;
                        break;
                }
            } else {
                str = "\\\\";
            }
            sb.append(str);
        }
        return sb.toString();
    }
}