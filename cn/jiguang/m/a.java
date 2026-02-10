package cn.jiguang.m;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import cn.jiguang.ah.d;
import java.security.MessageDigest;

public class a implements IInterface {
    private IBinder a;
    private String b;
    private String c = d.f("bFWKQsRzI9d+ktdqxw44MA==");
    private String d = d.f("vWw3rdN6/HN94yy83HO8Lw==");
    private String e = d.f("Ha7IUc4OlbRIQFpw3FJeZw==");
    private String f = d.f("qFFOesfckPwVmbfqzGl5oBCLe9WD17E04n+Ic7C9fCw=");

    public a(IBinder iBinder) {
        this.a = iBinder;
    }

    private String a(String str, String str2, String str3) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(this.f);
            obtain.writeString(str);
            obtain.writeString(str2);
            obtain.writeString(str3);
            this.a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readString();
        } catch (Throwable th) {
            try {
                cn.jiguang.w.a.f("OppoAdvertisingInterface", "getIdByType error: " + th.getMessage());
                obtain2.recycle();
                obtain.recycle();
                return "";
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }
    }

    private String b(Context context) {
        if (TextUtils.isEmpty(this.b)) {
            PackageInfo a = cn.jiguang.ag.a.a(context, 64);
            if (a == null) {
                cn.jiguang.w.a.f("OppoAdvertisingInterface", "package get sign failed");
                return this.b;
            }
            Signature[] signatureArr = a.signatures;
            if (signatureArr != null && signatureArr.length > 0) {
                byte[] byteArray = signatureArr[0].toByteArray();
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance(cn.jiguang.ap.b.b);
                    if (messageDigest != null) {
                        byte[] digest = messageDigest.digest(byteArray);
                        StringBuilder sb = new StringBuilder();
                        for (byte b : digest) {
                            sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3));
                        }
                        this.b = sb.toString();
                    }
                } catch (Throwable th) {
                    cn.jiguang.w.a.f("OppoAdvertisingInterface", "package sign error: " + th.getMessage());
                }
            }
        }
        return this.b;
    }

    public String a(Context context) {
        return context == null ? "" : a(context.getPackageName(), b(context), this.c);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return null;
    }
}