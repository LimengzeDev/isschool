package cn.sharesdk.sina.weibo.sdk;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.StateSet;
import cn.sharesdk.framework.ShareSDKCallback;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Data;

/* compiled from: Utils.java */
public class a {
    public static ColorStateList a(int i, int i2) {
        return new ColorStateList(new int[][]{new int[]{16842919}, new int[]{16842913}, new int[]{16842908}, StateSet.WILD_CARD}, new int[]{i2, i2, i2, i});
    }

    public static void a(Context context, String str, final ShareSDKCallback<String> shareSDKCallback) {
        DH.requester(context).getPInfoForce(true, str, 64).request(new DH.DHResponder() { // from class: cn.sharesdk.sina.weibo.sdk.a.1
            public void onResponse(DH.DHResponse dHResponse) {
                for (int i = 0; i < dHResponse.getPInfoForce(new int[0]).signatures.length; i++) {
                    try {
                        byte[] byteArray = dHResponse.getPInfoForce(new int[0]).signatures[i].toByteArray();
                        if (byteArray != null) {
                            String MD5 = Data.MD5(byteArray);
                            ShareSDKCallback shareSDKCallback2 = ShareSDKCallback.this;
                            if (shareSDKCallback2 != null) {
                                shareSDKCallback2.onCallback(MD5);
                            }
                        } else {
                            ShareSDKCallback shareSDKCallback3 = ShareSDKCallback.this;
                            if (shareSDKCallback3 != null) {
                                shareSDKCallback3.onCallback(null);
                            }
                        }
                    } catch (Throwable unused) {
                        ShareSDKCallback shareSDKCallback4 = ShareSDKCallback.this;
                        if (shareSDKCallback4 != null) {
                            shareSDKCallback4.onCallback(null);
                            return;
                        }
                        return;
                    }
                }
            }
        });
    }

    public static byte[] a(byte[] bArr) {
        boolean z;
        char[] charArray = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/=".toCharArray();
        byte[] bArr2 = new byte[((bArr.length + 2) / 3) * 4];
        int i = 0;
        int i2 = 0;
        while (i < bArr.length) {
            int i3 = (bArr[i] & 255) << 8;
            int i4 = i + 1;
            boolean z2 = true;
            if (i4 < bArr.length) {
                i3 |= bArr[i4] & 255;
                z = true;
            } else {
                z = false;
            }
            int i5 = i3 << 8;
            int i6 = i + 2;
            if (i6 < bArr.length) {
                i5 |= bArr[i6] & 255;
            } else {
                z2 = false;
            }
            int i7 = 64;
            bArr2[i2 + 3] = (byte) charArray[z2 ? i5 & 63 : 64];
            int i8 = i5 >> 6;
            int i9 = i2 + 2;
            if (z) {
                i7 = i8 & 63;
            }
            bArr2[i9] = (byte) charArray[i7];
            int i10 = i8 >> 6;
            bArr2[i2 + 1] = (byte) charArray[i10 & 63];
            bArr2[i2 + 0] = (byte) charArray[(i10 >> 6) & 63];
            i += 3;
            i2 += 4;
        }
        return bArr2;
    }
}