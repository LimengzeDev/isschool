package com.loc;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.amap.api.location.AMapLocationClientOption;
import com.google.android.exoplayer2.C;
import com.google.common.primitives.UnsignedBytes;
import com.hyphenate.util.HanziToPinyin;
import java.nio.ByteBuffer;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Parser.java */
public final class fg {
    private StringBuilder a = new StringBuilder();
    private AMapLocationClientOption b = new AMapLocationClientOption();

    private void a(eo eoVar, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            sb.append(HanziToPinyin.Token.SEPARATOR);
        }
        if (!TextUtils.isEmpty(str2)) {
            a(str, str2, sb);
        }
        if (!TextUtils.isEmpty(str3)) {
            sb.append(str3);
            sb.append(HanziToPinyin.Token.SEPARATOR);
        }
        if (!TextUtils.isEmpty(str4)) {
            sb.append(str4);
            sb.append(HanziToPinyin.Token.SEPARATOR);
        }
        if (!TextUtils.isEmpty(str5)) {
            sb.append(str5);
            sb.append(HanziToPinyin.Token.SEPARATOR);
        }
        if (!TextUtils.isEmpty(str6)) {
            a(str7, str6, sb, eoVar);
        }
        Bundle bundle = new Bundle();
        bundle.putString("citycode", eoVar.getCityCode());
        bundle.putString("desc", sb.toString());
        bundle.putString("adcode", eoVar.getAdCode());
        eoVar.setExtras(bundle);
        eoVar.g(sb.toString());
        String adCode = eoVar.getAdCode();
        eoVar.setAddress((adCode == null || adCode.trim().length() <= 0 || this.b.getGeoLanguage() == AMapLocationClientOption.GeoLanguage.EN) ? sb.toString() : sb.toString().replace(HanziToPinyin.Token.SEPARATOR, ""));
    }

    private static void a(eo eoVar, short s) {
        if ("-1".equals(eoVar.d())) {
            if (s == 101) {
                s = 100;
            }
            eoVar.setConScenario(s);
            return;
        }
        if (s == -1) {
            s = 0;
        } else if (s == 0) {
            s = -1;
        }
        eoVar.setConScenario(s);
    }

    private void a(String str, String str2, StringBuilder sb) {
        if (this.b.getGeoLanguage() == AMapLocationClientOption.GeoLanguage.EN) {
            if (str2.equals(str)) {
                return;
            }
            sb.append(str2);
            sb.append(HanziToPinyin.Token.SEPARATOR);
        } else if (str.contains("市") && str.equals(str2)) {
        } else {
            sb.append(str2);
            sb.append(HanziToPinyin.Token.SEPARATOR);
        }
    }

    private void a(String str, String str2, StringBuilder sb, eo eoVar) {
        String concat;
        if (TextUtils.isEmpty(str) || this.b.getGeoLanguage() == AMapLocationClientOption.GeoLanguage.EN) {
            sb.append("Near ".concat(String.valueOf(str2)));
            concat = "Near ".concat(String.valueOf(str2));
        } else {
            sb.append("靠近");
            sb.append(str2);
            sb.append(HanziToPinyin.Token.SEPARATOR);
            concat = "在" + str2 + "附近";
        }
        eoVar.setDescription(concat);
    }

    private static String b(String str) {
        return "[]".equals(str) ? "" : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x029b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eo a(eo eoVar, byte[] bArr, ei eiVar) {
        String str;
        ByteBuffer byteBuffer;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        byte b;
        ByteBuffer byteBuffer2;
        ByteBuffer byteBuffer3;
        eo eoVar2 = eoVar;
        try {
        } catch (Throwable th) {
            th = th;
            str = "";
            byteBuffer = null;
        }
        if (bArr == null) {
            eoVar2.setErrorCode(5);
            eiVar.f("#0504");
            this.a.append("binaryResult is null#0504");
            eoVar2.setLocationDetail(this.a.toString());
            StringBuilder sb = this.a;
            sb.delete(0, sb.length());
            return eoVar2;
        }
        byteBuffer = ByteBuffer.wrap(bArr);
        try {
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            if (byteBuffer.get() != 0) {
                eoVar2.setLongitude(fq.a(byteBuffer.getInt() / 1000000.0d));
                eoVar2.setLatitude(fq.a(byteBuffer.getInt() / 1000000.0d));
                eoVar2.setAccuracy(byteBuffer.getShort());
                eoVar2.c(String.valueOf((int) byteBuffer.get()));
                eoVar2.d(String.valueOf((int) byteBuffer.get()));
                if (byteBuffer.get() == 1) {
                    try {
                        byte[] bArr2 = new byte[byteBuffer.get() & UnsignedBytes.MAX_VALUE];
                        byteBuffer.get(bArr2);
                        try {
                            eoVar2.setCountry(new String(bArr2, C.UTF8_NAME));
                        } catch (Throwable unused) {
                        }
                        byte[] bArr3 = new byte[byteBuffer.get() & UnsignedBytes.MAX_VALUE];
                        byteBuffer.get(bArr3);
                        try {
                            str2 = new String(bArr3, C.UTF8_NAME);
                            try {
                                eoVar2.setProvince(str2);
                            } catch (Throwable unused2) {
                            }
                        } catch (Throwable unused3) {
                            str2 = "";
                        }
                        String str10 = str2;
                        byte[] bArr4 = new byte[byteBuffer.get() & UnsignedBytes.MAX_VALUE];
                        byteBuffer.get(bArr4);
                        try {
                            str3 = new String(bArr4, C.UTF8_NAME);
                            try {
                                eoVar2.setCity(str3);
                            } catch (Throwable unused4) {
                            }
                        } catch (Throwable unused5) {
                            str3 = "";
                        }
                        String str11 = str3;
                        byte[] bArr5 = new byte[byteBuffer.get() & UnsignedBytes.MAX_VALUE];
                        byteBuffer.get(bArr5);
                        try {
                            str4 = new String(bArr5, C.UTF8_NAME);
                            try {
                                eoVar2.setDistrict(str4);
                            } catch (Throwable unused6) {
                            }
                        } catch (Throwable unused7) {
                            str4 = "";
                        }
                        String str12 = str4;
                        byte[] bArr6 = new byte[byteBuffer.get() & UnsignedBytes.MAX_VALUE];
                        byteBuffer.get(bArr6);
                        try {
                            str5 = new String(bArr6, C.UTF8_NAME);
                            try {
                                eoVar2.setStreet(str5);
                                eoVar2.setRoad(str5);
                            } catch (Throwable unused8) {
                            }
                        } catch (Throwable unused9) {
                            str5 = "";
                        }
                        String str13 = str5;
                        byte[] bArr7 = new byte[byteBuffer.get() & UnsignedBytes.MAX_VALUE];
                        byteBuffer.get(bArr7);
                        try {
                            str6 = new String(bArr7, C.UTF8_NAME);
                            try {
                                eoVar2.setNumber(str6);
                            } catch (Throwable unused10) {
                            }
                        } catch (Throwable unused11) {
                            str6 = "";
                        }
                        String str14 = str6;
                        byte[] bArr8 = new byte[byteBuffer.get() & UnsignedBytes.MAX_VALUE];
                        byteBuffer.get(bArr8);
                        try {
                            str7 = new String(bArr8, C.UTF8_NAME);
                            try {
                                eoVar2.setPoiName(str7);
                            } catch (Throwable unused12) {
                            }
                        } catch (Throwable unused13) {
                            str7 = "";
                        }
                        String str15 = str7;
                        byte[] bArr9 = new byte[byteBuffer.get() & UnsignedBytes.MAX_VALUE];
                        byteBuffer.get(bArr9);
                        try {
                            eoVar2.setAoiName(new String(bArr9, C.UTF8_NAME));
                        } catch (Throwable unused14) {
                        }
                        byte[] bArr10 = new byte[byteBuffer.get() & UnsignedBytes.MAX_VALUE];
                        byteBuffer.get(bArr10);
                        try {
                            str8 = new String(bArr10, C.UTF8_NAME);
                            try {
                                eoVar2.setAdCode(str8);
                            } catch (Throwable unused15) {
                            }
                        } catch (Throwable unused16) {
                            str8 = "";
                        }
                        String str16 = str8;
                        byte[] bArr11 = new byte[byteBuffer.get() & UnsignedBytes.MAX_VALUE];
                        byteBuffer.get(bArr11);
                        try {
                            eoVar2.setCityCode(new String(bArr11, C.UTF8_NAME));
                        } catch (Throwable unused17) {
                        }
                        str9 = C.UTF8_NAME;
                        b = 1;
                        byteBuffer2 = byteBuffer;
                        str = "";
                        try {
                            a(eoVar, str10, str11, str12, str13, str14, str15, str16);
                        } catch (Throwable th3) {
                            th = th3;
                            byteBuffer = byteBuffer2;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } else {
                    str9 = C.UTF8_NAME;
                    byteBuffer2 = byteBuffer;
                    str = "";
                    b = 1;
                }
                try {
                    byteBuffer3 = byteBuffer2;
                    try {
                        byteBuffer3.get(new byte[byteBuffer2.get() & UnsignedBytes.MAX_VALUE]);
                        if (byteBuffer3.get() == b) {
                            byteBuffer3.getInt();
                            byteBuffer3.getInt();
                            byteBuffer3.getShort();
                        }
                        if (byteBuffer3.get() == b) {
                            byte[] bArr12 = new byte[byteBuffer3.get() & UnsignedBytes.MAX_VALUE];
                            byteBuffer3.get(bArr12);
                            try {
                                eoVar2.setBuildingId(new String(bArr12, str9));
                            } catch (Throwable unused18) {
                            }
                            byte[] bArr13 = new byte[byteBuffer3.get() & UnsignedBytes.MAX_VALUE];
                            byteBuffer3.get(bArr13);
                            try {
                                eoVar2.setFloor(new String(bArr13, str9));
                            } catch (Throwable unused19) {
                            }
                        }
                        if (byteBuffer3.get() == b) {
                            byteBuffer3.get();
                            byteBuffer3.getInt();
                            byteBuffer3.get();
                        }
                        if (byteBuffer3.get() == b) {
                            eoVar2.setTime(byteBuffer3.getLong());
                        }
                        int i = byteBuffer3.getShort();
                        if (i > 0) {
                            byte[] bArr14 = new byte[i];
                            byteBuffer3.get(bArr14);
                            if (i > 0) {
                                try {
                                    eoVar2.a(new String(Base64.decode(bArr14, 0), str9));
                                } catch (Throwable unused20) {
                                }
                            }
                        }
                        int i2 = byteBuffer3.getShort();
                        if (i2 > 0) {
                            byteBuffer3.get(new byte[i2]);
                        }
                        if (Double.valueOf(fj.a).doubleValue() >= 5.1d) {
                            a(eoVar2, byteBuffer3.getShort());
                            eoVar2.a(byteBuffer3.get());
                        }
                        if (byteBuffer3 != null) {
                            byteBuffer3.clear();
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        byteBuffer = byteBuffer3;
                        eo eoVar3 = new eo(str);
                        eoVar3.setErrorCode(5);
                        eiVar.f("#0505");
                        StringBuilder sb2 = this.a;
                        sb2.append("parser data error:" + th.getMessage() + "#0505");
                        fo.a((String) null, 2054);
                        eoVar3.setLocationDetail(this.a.toString());
                        if (byteBuffer != null) {
                        }
                        eoVar2 = eoVar3;
                        if (this.a.length() > 0) {
                        }
                        return eoVar2;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    byteBuffer3 = byteBuffer2;
                }
                if (this.a.length() > 0) {
                    StringBuilder sb3 = this.a;
                    sb3.delete(0, sb3.length());
                }
                return eoVar2;
            }
            try {
                eoVar2.b(String.valueOf((int) byteBuffer.getShort()));
                byteBuffer.clear();
                return eoVar2;
            } catch (Throwable th7) {
                th = th7;
            }
            eo eoVar32 = new eo(str);
            eoVar32.setErrorCode(5);
            eiVar.f("#0505");
            StringBuilder sb22 = this.a;
            sb22.append("parser data error:" + th.getMessage() + "#0505");
            fo.a((String) null, 2054);
            eoVar32.setLocationDetail(this.a.toString());
            if (byteBuffer != null) {
                byteBuffer.clear();
            }
            eoVar2 = eoVar32;
            if (this.a.length() > 0) {
            }
            return eoVar2;
        } finally {
            if (byteBuffer != null) {
                byteBuffer.clear();
            }
        }
        str = "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0075, code lost:
        if (r3.length() <= 0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0077, code lost:
        r10.setCity(r3);
        r4 = r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0081 A[Catch: all -> 0x0105, TryCatch #0 {all -> 0x0105, blocks: (B:3:0x0001, B:5:0x004e, B:7:0x0056, B:9:0x005e, B:12:0x0067, B:17:0x007b, B:19:0x0081, B:20:0x0085, B:23:0x00d1, B:25:0x00e3, B:27:0x00ef, B:28:0x00fe, B:14:0x0071, B:16:0x0077), top: B:31:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d1 A[Catch: all -> 0x0105, TRY_ENTER, TryCatch #0 {all -> 0x0105, blocks: (B:3:0x0001, B:5:0x004e, B:7:0x0056, B:9:0x005e, B:12:0x0067, B:17:0x007b, B:19:0x0081, B:20:0x0085, B:23:0x00d1, B:25:0x00e3, B:27:0x00ef, B:28:0x00fe, B:14:0x0071, B:16:0x0077), top: B:31:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ef A[Catch: all -> 0x0105, TryCatch #0 {all -> 0x0105, blocks: (B:3:0x0001, B:5:0x004e, B:7:0x0056, B:9:0x005e, B:12:0x0067, B:17:0x007b, B:19:0x0081, B:20:0x0085, B:23:0x00d1, B:25:0x00e3, B:27:0x00ef, B:28:0x00fe, B:14:0x0071, B:16:0x0077), top: B:31:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eo a(String str) {
        JSONArray optJSONArray;
        String str2;
        JSONArray optJSONArray2;
        try {
            eo eoVar = new eo("");
            JSONObject optJSONObject = new JSONObject(str).optJSONObject("regeocode");
            JSONObject optJSONObject2 = optJSONObject.optJSONObject("addressComponent");
            eoVar.setCountry(b(optJSONObject2.optString("country")));
            String b = b(optJSONObject2.optString("province"));
            eoVar.setProvince(b);
            String b2 = b(optJSONObject2.optString("citycode"));
            eoVar.setCityCode(b2);
            String optString = optJSONObject2.optString("city");
            if (!b2.endsWith("010") && !b2.endsWith("021") && !b2.endsWith("022") && !b2.endsWith("023")) {
                optString = b(optString);
                eoVar.setCity(optString);
                if (TextUtils.isEmpty(optString)) {
                    eoVar.setCity(b);
                    optString = b;
                }
                String b3 = b(optJSONObject2.optString("district"));
                eoVar.setDistrict(b3);
                String b4 = b(optJSONObject2.optString("adcode"));
                eoVar.setAdCode(b4);
                JSONObject optJSONObject3 = optJSONObject2.optJSONObject("streetNumber");
                String b5 = b(optJSONObject3.optString("street"));
                eoVar.setStreet(b5);
                eoVar.setRoad(b5);
                String b6 = b(optJSONObject3.optString("number"));
                eoVar.setNumber(b6);
                optJSONArray = optJSONObject.optJSONArray("pois");
                if (optJSONArray.length() <= 0) {
                    String b7 = b(optJSONArray.getJSONObject(0).optString("name"));
                    eoVar.setPoiName(b7);
                    str2 = b7;
                } else {
                    str2 = null;
                }
                optJSONArray2 = optJSONObject.optJSONArray("aois");
                if (optJSONArray2.length() > 0) {
                    eoVar.setAoiName(b(optJSONArray2.getJSONObject(0).optString("name")));
                }
                a(eoVar, b, optString, b3, b5, b6, str2, b4);
                return eoVar;
            }
            if (TextUtils.isEmpty(optString)) {
            }
            String b32 = b(optJSONObject2.optString("district"));
            eoVar.setDistrict(b32);
            String b42 = b(optJSONObject2.optString("adcode"));
            eoVar.setAdCode(b42);
            JSONObject optJSONObject32 = optJSONObject2.optJSONObject("streetNumber");
            String b52 = b(optJSONObject32.optString("street"));
            eoVar.setStreet(b52);
            eoVar.setRoad(b52);
            String b62 = b(optJSONObject32.optString("number"));
            eoVar.setNumber(b62);
            optJSONArray = optJSONObject.optJSONArray("pois");
            if (optJSONArray.length() <= 0) {
            }
            optJSONArray2 = optJSONObject.optJSONArray("aois");
            if (optJSONArray2.length() > 0) {
            }
            a(eoVar, b, optString, b32, b52, b62, str2, b42);
            return eoVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final eo a(String str, Context context, bm bmVar, ei eiVar) {
        eo eoVar = new eo("");
        eoVar.setErrorCode(7);
        StringBuffer stringBuffer = new StringBuffer();
        try {
            stringBuffer.append("#SHA1AndPackage#");
            stringBuffer.append(l.e(context));
            String str2 = bmVar.b.get("gsid").get(0);
            if (!TextUtils.isEmpty(str2)) {
                stringBuffer.append("#gsid#");
                stringBuffer.append(str2);
            }
            String str3 = bmVar.c;
            if (!TextUtils.isEmpty(str3)) {
                stringBuffer.append("#csid#".concat(String.valueOf(str3)));
            }
        } catch (Throwable unused) {
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("status") || !jSONObject.has("info")) {
                eiVar.f("#0702");
                StringBuilder sb = this.a;
                sb.append("json is error:");
                sb.append(str);
                sb.append(stringBuffer);
                sb.append("#0702");
            }
            String string = jSONObject.getString("status");
            String string2 = jSONObject.getString("info");
            String string3 = jSONObject.getString("infocode");
            if ("0".equals(string)) {
                eiVar.f("#0701");
                StringBuilder sb2 = this.a;
                sb2.append("auth fail:");
                sb2.append(string2);
                sb2.append(stringBuffer);
                sb2.append("#0701");
                fo.a(bmVar.d, string3, string2);
            }
        } catch (Throwable th) {
            eiVar.f("#0703");
            StringBuilder sb3 = this.a;
            sb3.append("json exception error:");
            sb3.append(th.getMessage());
            sb3.append(stringBuffer);
            sb3.append("#0703");
            fj.a(th, "parser", "paseAuthFailurJson");
        }
        eoVar.setLocationDetail(this.a.toString());
        if (this.a.length() > 0) {
            StringBuilder sb4 = this.a;
            sb4.delete(0, sb4.length());
        }
        return eoVar;
    }

    public final void a(AMapLocationClientOption aMapLocationClientOption) {
        if (aMapLocationClientOption == null) {
            this.b = new AMapLocationClientOption();
        } else {
            this.b = aMapLocationClientOption;
        }
    }
}