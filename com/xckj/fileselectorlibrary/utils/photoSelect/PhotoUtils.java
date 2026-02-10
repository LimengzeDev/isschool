package com.xckj.fileselectorlibrary.utils.photoSelect;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Random;

public class PhotoUtils {
    public static String getFileName(String str) {
        int lastIndexOf = str.lastIndexOf("/");
        int lastIndexOf2 = str.lastIndexOf(".");
        if (lastIndexOf == -1 || lastIndexOf2 == -1) {
            return null;
        }
        return str.substring(lastIndexOf + 1, lastIndexOf2);
    }

    public static void saveBitmap(Bitmap bitmap, Bitmap.CompressFormat compressFormat, File file) {
        if (file.exists()) {
            file.delete();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(compressFormat, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004a A[Catch: Exception -> 0x009a, TryCatch #0 {Exception -> 0x009a, blocks: (B:3:0x0009, B:8:0x001d, B:14:0x002c, B:21:0x0059, B:22:0x0074, B:26:0x0082, B:16:0x0032, B:18:0x004a, B:19:0x0052, B:9:0x0022), top: B:30:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0059 A[Catch: Exception -> 0x009a, TryCatch #0 {Exception -> 0x009a, blocks: (B:3:0x0009, B:8:0x001d, B:14:0x002c, B:21:0x0059, B:22:0x0074, B:26:0x0082, B:16:0x0032, B:18:0x004a, B:19:0x0052, B:9:0x0022), top: B:30:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007e A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap rotateBitmap(String str, int i, int i2, int i3) {
        BitmapFactory.Options options;
        int i4;
        int i5;
        Bitmap decodeFile;
        int width;
        int height;
        int i6 = i2 / 2;
        int i7 = i3 / 2;
        Bitmap bitmap = null;
        try {
            options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
        } catch (Exception unused) {
        }
        if (i != 90 && i != 270) {
            i4 = options.outWidth;
            i5 = options.outHeight;
            boolean z = false;
            if (i4 <= i6 && i5 <= i7) {
                decodeFile = BitmapFactory.decodeFile(str);
                bitmap = decodeFile;
                if (i > 0) {
                    Matrix matrix = new Matrix();
                    matrix.postRotate(i);
                    bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                }
                width = bitmap.getWidth();
                height = bitmap.getHeight();
                if ((width <= i6 || height > i7) && z) {
                    float f = width;
                    float f2 = height;
                    float max = Math.max(f / i6, f2 / i7);
                    Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) (f / max), (int) (f2 / max), true);
                    bitmap.recycle();
                    return createScaledBitmap;
                }
                return bitmap;
            }
            float f3 = i4 / i6;
            float f4 = i5 / i7;
            options.inJustDecodeBounds = false;
            if (new File(str).length() > 512000) {
                options.inSampleSize = (int) Math.max(f3, f4);
                z = true;
            }
            decodeFile = BitmapFactory.decodeFile(str, options);
            bitmap = decodeFile;
            if (i > 0) {
            }
            width = bitmap.getWidth();
            height = bitmap.getHeight();
            if (width <= i6) {
            }
            float f5 = width;
            float f22 = height;
            float max2 = Math.max(f5 / i6, f22 / i7);
            Bitmap createScaledBitmap2 = Bitmap.createScaledBitmap(bitmap, (int) (f5 / max2), (int) (f22 / max2), true);
            bitmap.recycle();
            return createScaledBitmap2;
        }
        i4 = options.outHeight;
        i5 = options.outWidth;
        boolean z2 = false;
        if (i4 <= i6) {
            decodeFile = BitmapFactory.decodeFile(str);
            bitmap = decodeFile;
            if (i > 0) {
            }
            width = bitmap.getWidth();
            height = bitmap.getHeight();
            if (width <= i6) {
            }
            float f52 = width;
            float f222 = height;
            float max22 = Math.max(f52 / i6, f222 / i7);
            Bitmap createScaledBitmap22 = Bitmap.createScaledBitmap(bitmap, (int) (f52 / max22), (int) (f222 / max22), true);
            bitmap.recycle();
            return createScaledBitmap22;
        }
        float f32 = i4 / i6;
        float f42 = i5 / i7;
        options.inJustDecodeBounds = false;
        if (new File(str).length() > 512000) {
        }
        decodeFile = BitmapFactory.decodeFile(str, options);
        bitmap = decodeFile;
        if (i > 0) {
        }
        width = bitmap.getWidth();
        height = bitmap.getHeight();
        if (width <= i6) {
        }
        float f522 = width;
        float f2222 = height;
        float max222 = Math.max(f522 / i6, f2222 / i7);
        Bitmap createScaledBitmap222 = Bitmap.createScaledBitmap(bitmap, (int) (f522 / max222), (int) (f2222 / max222), true);
        bitmap.recycle();
        return createScaledBitmap222;
    }

    public static int getRandom(int i, int i2) {
        return (new Random().nextInt(i2) % ((i2 - i) + 1)) + i;
    }
}