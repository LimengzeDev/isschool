package com.hyphenate.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ExifInterface;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

public class ImageUtils {
    public static final int SCALE_IMAGE_HEIGHT = 960;
    public static final int SCALE_IMAGE_WIDTH = 640;

    public static int calculateInSampleSize(BitmapFactory.Options options, int i, int i2) {
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        if (i3 > i2 || i4 > i) {
            int round = Math.round(i3 / i2);
            int round2 = Math.round(i4 / i);
            return round > round2 ? round : round2;
        }
        return 1;
    }

    private static void checkBitmapOrientation(int i, BitmapFactory.Options options) {
        if (i == 90 || i == 270) {
            int i2 = options.outHeight;
            options.outHeight = options.outWidth;
            options.outWidth = i2;
        }
    }

    public static Bitmap decodeScaleImage(Context context, int i, int i2, int i3) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(context.getResources(), i, options);
        options.inSampleSize = calculateInSampleSize(options, i2, i3);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeResource(context.getResources(), i, options);
    }

    public static Bitmap decodeScaleImage(Context context, Uri uri, int i, int i2) throws IOException {
        BitmapFactory.Options bitmapOptions = getBitmapOptions(context, uri);
        int calculateInSampleSize = calculateInSampleSize(bitmapOptions, i, i2);
        EMLog.d("img", "original wid" + bitmapOptions.outWidth + " original height:" + bitmapOptions.outHeight + " sample:" + calculateInSampleSize);
        bitmapOptions.inSampleSize = calculateInSampleSize;
        bitmapOptions.inJustDecodeBounds = false;
        Bitmap bitmapByUri = getBitmapByUri(context, uri, bitmapOptions);
        int readPictureDegree = readPictureDegree(context, uri);
        if (bitmapByUri == null || readPictureDegree == 0) {
            return bitmapByUri;
        }
        Bitmap rotateImageView = rotateImageView(readPictureDegree, bitmapByUri);
        bitmapByUri.recycle();
        return rotateImageView;
    }

    public static Bitmap decodeScaleImage(String str, int i, int i2) {
        BitmapFactory.Options bitmapOptions = getBitmapOptions(str);
        int calculateInSampleSize = calculateInSampleSize(bitmapOptions, i, i2);
        EMLog.d("img", "original wid" + bitmapOptions.outWidth + " original height:" + bitmapOptions.outHeight + " sample:" + calculateInSampleSize);
        bitmapOptions.inSampleSize = calculateInSampleSize;
        bitmapOptions.inJustDecodeBounds = false;
        Bitmap decodeFile = BitmapFactory.decodeFile(str, bitmapOptions);
        int readPictureDegree = readPictureDegree(str);
        if (decodeFile == null || readPictureDegree == 0) {
            return decodeFile;
        }
        Bitmap rotateImageView = rotateImageView(readPictureDegree, decodeFile);
        decodeFile.recycle();
        return rotateImageView;
    }

    public static Bitmap getBitmapByUri(Context context, Uri uri, BitmapFactory.Options options) throws IOException {
        ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
        Bitmap decodeFileDescriptor = BitmapFactory.decodeFileDescriptor(openFileDescriptor.getFileDescriptor(), null, options);
        openFileDescriptor.close();
        return decodeFileDescriptor;
    }

    public static BitmapFactory.Options getBitmapOptions(Context context, Uri uri) throws IOException {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
        BitmapFactory.decodeFileDescriptor(openFileDescriptor.getFileDescriptor(), null, options);
        openFileDescriptor.close();
        if (Build.VERSION.SDK_INT >= 24) {
            checkBitmapOrientation(readPictureDegree(context, uri), options);
        }
        return options;
    }

    public static BitmapFactory.Options getBitmapOptions(Context context, String str) {
        if (!TextUtils.isEmpty(str) && EMFileHelper.getInstance().isFileExist(context, str)) {
            String filePath = EMFileHelper.getInstance().getFilePath(context, str);
            if (TextUtils.isEmpty(filePath)) {
                try {
                    return getBitmapOptions(context, Uri.parse(str));
                } catch (IOException e) {
                    EMLog.e("img", "get bitmap options fail by " + e.getMessage());
                    return null;
                }
            }
            return getBitmapOptions(filePath);
        }
        return null;
    }

    public static BitmapFactory.Options getBitmapOptions(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        checkBitmapOrientation(readPictureDegree(str), options);
        return options;
    }

    public static long getFileLength(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        return EMFileHelper.getInstance().getFileLength(str);
    }

    public static String getFilename(Context context, String str) {
        return (!TextUtils.isEmpty(str) && EMFileHelper.getInstance().isFileExist(context, Uri.parse(str))) ? EMFileHelper.getInstance().getFilename(str) : "";
    }

    public static Bitmap getRoundedCornerBitmap(Bitmap bitmap) {
        return getRoundedCornerBitmap(bitmap, 6.0f);
    }

    public static Bitmap getRoundedCornerBitmap(Bitmap bitmap, float f) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return createBitmap;
    }

    public static Uri getScaledImage(Context context, Uri uri) {
        if (uri == null) {
            return uri;
        }
        try {
            if (EMFileHelper.getInstance().getFileLength(uri) <= 102400) {
                EMLog.d("img", "use original small image");
                return uri;
            }
            Bitmap decodeScaleImage = decodeScaleImage(context, uri, 640, (int) SCALE_IMAGE_HEIGHT);
            File createTempFile = File.createTempFile("image", ".jpg", context.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            if (decodeScaleImage != null) {
                decodeScaleImage.compress(Bitmap.CompressFormat.JPEG, 70, fileOutputStream);
            }
            fileOutputStream.close();
            EMLog.d("img", "compared to small fle" + createTempFile.getAbsolutePath() + " size:" + createTempFile.length());
            return Uri.fromFile(createTempFile);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String getScaledImage(Context context, String str) {
        File file = new File(str);
        if (file.exists()) {
            long length = file.length();
            EMLog.d("img", "original img size:" + length);
            if (length <= 102400) {
                EMLog.d("img", "use original small image");
                return str;
            }
            Bitmap decodeScaleImage = decodeScaleImage(str, 640, SCALE_IMAGE_HEIGHT);
            try {
                File createTempFile = File.createTempFile("image", ".jpg", context.getFilesDir());
                FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
                if (decodeScaleImage != null) {
                    decodeScaleImage.compress(Bitmap.CompressFormat.JPEG, 70, fileOutputStream);
                }
                fileOutputStream.close();
                EMLog.d("img", "compared to small fle" + createTempFile.getAbsolutePath() + " size:" + createTempFile.length());
                return createTempFile.getAbsolutePath();
            } catch (Exception e) {
                e.printStackTrace();
                return str;
            }
        }
        return str;
    }

    public static String getScaledImage(Context context, String str, int i) {
        File file = new File(str);
        if (file.exists()) {
            long length = file.length();
            EMLog.d("img", "original img size:" + length);
            if (length > 102400) {
                Bitmap decodeScaleImage = decodeScaleImage(str, 640, SCALE_IMAGE_HEIGHT);
                try {
                    File externalCacheDir = context.getExternalCacheDir();
                    File file2 = new File(externalCacheDir, "eaemobTemp" + i + ".jpg");
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    if (decodeScaleImage != null) {
                        decodeScaleImage.compress(Bitmap.CompressFormat.JPEG, 60, fileOutputStream);
                    }
                    fileOutputStream.close();
                    EMLog.d("img", "compared to small fle" + file2.getAbsolutePath() + " size:" + file2.length());
                    return file2.getAbsolutePath();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return str;
    }

    public static String getScaledImageByUri(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        EMLog.d("img", "original localPath: " + str);
        Uri parse = Uri.parse(str);
        if (EMFileHelper.getInstance().isFileExist(context, str)) {
            String filePath = EMFileHelper.getInstance().getFilePath(context, parse);
            if (TextUtils.isEmpty(filePath)) {
                Uri scaledImage = Build.VERSION.SDK_INT >= 24 ? getScaledImage(context, parse) : null;
                return scaledImage == null ? str : scaledImage.toString();
            }
            return getScaledImage(context, filePath);
        }
        return str;
    }

    public static String getThumbnailImage(String str, int i) {
        Bitmap decodeScaleImage = decodeScaleImage(str, i, i);
        try {
            File createTempFile = File.createTempFile("image", ".jpg");
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            if (decodeScaleImage != null) {
                decodeScaleImage.compress(Bitmap.CompressFormat.JPEG, 60, fileOutputStream);
            }
            fileOutputStream.close();
            EMLog.d("img", "generate thumbnail image at:" + createTempFile.getAbsolutePath() + " size:" + createTempFile.length());
            return createTempFile.getAbsolutePath();
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    public static Bitmap getVideoThumbnail(String str, int i, int i2, int i3) {
        Bitmap createVideoThumbnail = ThumbnailUtils.createVideoThumbnail(str, i3);
        EMLog.d("getVideoThumbnail", "video thumb width:" + createVideoThumbnail.getWidth());
        EMLog.d("getVideoThumbnail", "video thumb height:" + createVideoThumbnail.getHeight());
        return ThumbnailUtils.extractThumbnail(createVideoThumbnail, i, i2, 2);
    }

    public static Bitmap mergeImages(int i, int i2, List<Bitmap> list) {
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawColor(-3355444);
        EMLog.d("img", "merge images to size:" + i + "*" + i2 + " with images:" + list.size());
        int i3 = list.size() <= 4 ? 2 : 3;
        int i4 = (i - 4) / i3;
        int i5 = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            for (int i7 = 0; i7 < i3; i7++) {
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(list.get(i5), i4, i4, true);
                Bitmap roundedCornerBitmap = getRoundedCornerBitmap(createScaledBitmap, 2.0f);
                createScaledBitmap.recycle();
                canvas.drawBitmap(roundedCornerBitmap, (i7 * i4) + i7 + 2, (i6 * i4) + i6 + 2, (Paint) null);
                roundedCornerBitmap.recycle();
                i5++;
                if (i5 == list.size()) {
                    return createBitmap;
                }
            }
        }
        return createBitmap;
    }

    public static int readPictureDegree(Context context, Uri uri) {
        int i = 0;
        try {
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            int attributeInt = new ExifInterface(openFileDescriptor.getFileDescriptor()).getAttributeInt("Orientation", 1);
            if (attributeInt == 3) {
                i = 180;
            } else if (attributeInt == 6) {
                i = 90;
            } else if (attributeInt == 8) {
                i = 270;
            }
            openFileDescriptor.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return i;
    }

    public static int readPictureDegree(String str) {
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt("Orientation", 1);
            if (attributeInt != 3) {
                if (attributeInt != 6) {
                    return attributeInt != 8 ? 0 : 270;
                }
                return 90;
            }
            return 180;
        } catch (IOException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static Bitmap rotateImageView(int i, Bitmap bitmap) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public static String saveVideoThumb(File file, int i, int i2, int i3) {
        Bitmap videoThumbnail = getVideoThumbnail(file.getAbsolutePath(), i, i2, i3);
        File videoPath = PathUtil.getInstance().getVideoPath();
        File file2 = new File(videoPath, "th" + file.getName());
        try {
            file2.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
        FileOutputStream fileOutputStream = null;
        try {
            fileOutputStream = new FileOutputStream(file2);
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
        }
        videoThumbnail.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
        if (fileOutputStream != null) {
            try {
                fileOutputStream.flush();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        }
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
        }
        return file2.getAbsolutePath();
    }
}