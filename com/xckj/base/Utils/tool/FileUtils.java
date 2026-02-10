package com.xckj.base.Utils.tool;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.util.Base64;
import android.util.Log;
import androidx.core.content.FileProvider;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.xckj.base.Constant.ISConstant;
import com.xckj.base.Constant.ISKeyConstant;
import com.xckj.fileselectorlibrary.utils.FileSelectorUtil;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

public class FileUtils {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String EXTERNAL = "external";
    public static final String FILE_NAME_WITHOUT = "[(/)|(\\\\)|(:)|(\\*)|(\\?)|(\")|(<)|(>)]";
    private static final int MAX_HEIGHT = 1920;
    private static final int MAX_UPLOAD_PHOTO_SIZE = 307200;
    private static final int MAX_WIDTH = 1080;
    private static final String TIME_STRING = "yyyyMMdd_HHmmss";
    private static final String VOLUME = "volume";
    public static final String[] CURRENT_SUPPORT = {".jpg", ".jpeg", ".gif", ".bmp", ".png", ".flv", ".mpg", ".mp4", ".m4v", ".3gp", ".mov", ".rmvb", ".doc", ".docx", ".xls", ".xlsx", ".ppt", ".pptx", ".pdf", ".txt"};
    private static Map<String, String> MIME_MapTable = new HashMap();

    private FileUtils() {
    }

    public static boolean isSDCardExist() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    public static String getUploadPhotoFile(Context context) {
        File file = new File(ISConstant.ISPT_PATH + ISConstant.FILE_SAVE_DIR_USER + ISConstant.FILE_SAVE_PATH_IMAGE);
        if (!file.exists()) {
            file.mkdirs();
        }
        return ISConstant.ISPT_PATH + ISConstant.FILE_SAVE_DIR_USER + ISConstant.FILE_SAVE_PATH_IMAGE + getTimeString() + ".jpg";
    }

    public static String getUploadVideoFile(Context context) {
        File file = new File(ISConstant.ISPT_PATH + ISConstant.FILE_SAVE_DIR_USER + ISConstant.FILE_SAVE_PATH_VIDEO);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath() + getTimeString() + ".mp4";
    }

    public static boolean savePhoto(String str, byte[] bArr, boolean z) {
        byte[] compressBitmapToBytes;
        FileOutputStream fileOutputStream;
        if (str == null || bArr == null) {
            return false;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                Bitmap compressBitmap = compressBitmap(bArr, MAX_WIDTH, MAX_HEIGHT);
                if (z) {
                    Matrix matrix = new Matrix();
                    if (compressBitmap.getWidth() > compressBitmap.getHeight()) {
                        matrix.postScale(-1.0f, 1.0f);
                    } else {
                        matrix.postScale(1.0f, -1.0f);
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(compressBitmap, 0, 0, compressBitmap.getWidth(), compressBitmap.getHeight(), matrix, true);
                    compressBitmap.recycle();
                    compressBitmap = createBitmap;
                }
                if (compressBitmap.getHeight() < compressBitmap.getWidth()) {
                    Matrix matrix2 = new Matrix();
                    matrix2.postRotate(90.0f);
                    Bitmap createBitmap2 = Bitmap.createBitmap(compressBitmap, 0, 0, compressBitmap.getWidth(), compressBitmap.getHeight(), matrix2, true);
                    compressBitmap.recycle();
                    compressBitmap = createBitmap2;
                }
                compressBitmapToBytes = compressBitmapToBytes(compressBitmap, MAX_UPLOAD_PHOTO_SIZE);
                fileOutputStream = new FileOutputStream(str);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            fileOutputStream.write(compressBitmapToBytes);
            closeCloseable(fileOutputStream);
            return true;
        } catch (Exception e2) {
            e = e2;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            closeCloseable(fileOutputStream2);
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            closeCloseable(fileOutputStream2);
            throw th;
        }
    }

    public static Bitmap compressBitmap(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            if (options.outWidth == 0 || options.outHeight == 0) {
                return null;
            }
            int i3 = options.outWidth / i;
            int i4 = options.outHeight / i2;
            int i5 = (i3 < i4 || i3 < 1) ? 1 : i3;
            if (i3 >= i4 || i4 < 1) {
                i4 = i5;
            }
            options.inJustDecodeBounds = false;
            options.inSampleSize = i4;
            return BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        }
        return null;
    }

    public static byte[] compressBitmapToBytes(Bitmap bitmap, int i) {
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        int length = byteArray.length;
        for (int i2 = 80; length > i && i2 > 0; i2 -= 20) {
            byteArrayOutputStream.reset();
            bitmap.compress(Bitmap.CompressFormat.JPEG, i2, byteArrayOutputStream);
            byteArray = byteArrayOutputStream.toByteArray();
            length = byteArray.length;
        }
        return byteArray;
    }

    public static long getFileSize(File file) {
        long j = 0;
        if (file == null || !file.exists()) {
            return 0L;
        }
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                j += getFileSize(file2);
            }
            return j;
        }
        return file.length();
    }

    public static void delteFiles(File file) {
        File[] listFiles;
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                if (!file2.isDirectory()) {
                    file2.delete();
                }
            }
            return;
        }
        file.delete();
    }

    public static void closeCloseable(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static String formetFileSize(long j) {
        if (j <= 0) {
            return "0B";
        }
        if (j < ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS) {
            return new DecimalFormat("#.00").format(j) + "B";
        } else if (j < Config.DEFAULT_MAX_FILE_LENGTH) {
            return new DecimalFormat("#.00").format(j / 1024.0d) + "KB";
        } else if (j < 1073741824) {
            return new DecimalFormat("#.00").format(j / 1048576.0d) + "MB";
        } else {
            return new DecimalFormat("#.00").format(j / 1.073741824E9d) + "GB";
        }
    }

    public static String getTimeString() {
        return new SimpleDateFormat(TIME_STRING).format(new Date());
    }

    public static boolean writeFile(String str, File file, boolean z) {
        FileWriter fileWriter;
        if (IsStringUtil.isEmpty(str) || file == null) {
            return false;
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        FileWriter fileWriter2 = null;
        try {
            try {
                fileWriter = new FileWriter(file, z);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            fileWriter.write(str);
            fileWriter.flush();
            closeCloseable(fileWriter);
            return true;
        } catch (Exception e2) {
            e = e2;
            fileWriter2 = fileWriter;
            e.printStackTrace();
            closeCloseable(fileWriter2);
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileWriter2 = fileWriter;
            closeCloseable(fileWriter2);
            throw th;
        }
    }

    public static int CopySdcardFile(String str, String str2) {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            FileOutputStream fileOutputStream = new FileOutputStream(str2);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read > 0) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    fileInputStream.close();
                    fileOutputStream.close();
                    return 0;
                }
            }
        } catch (Exception unused) {
            return -1;
        }
    }

    public static boolean isSupportFile(String str) {
        String lowerCase = str.toLowerCase();
        for (String str2 : CURRENT_SUPPORT) {
            if (lowerCase.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isBitmapFile(String str) {
        String[] strArr = {".jpg", ".jpeg", ".JPG", ".JPEG", ".gif", ".GIF", ".bmp", ".BMP", ".png", ".PNG", "webp", "heic"};
        for (int i = 0; i < 12; i++) {
            if (str.toLowerCase().endsWith(strArr[i])) {
                return true;
            }
        }
        return false;
    }

    public static boolean isMP4VideoFile(String str) {
        String lowerCase = str.toLowerCase();
        String[] strArr = {".mp4"};
        for (int i = 0; i < 1; i++) {
            if (lowerCase.toLowerCase().endsWith(strArr[i])) {
                return true;
            }
        }
        return false;
    }

    public static boolean isVideoFile(String str) {
        String lowerCase = str.toLowerCase();
        String[] strArr = {".avi", ".flv", ".mpg", ".mpeg", ".mpe", ".m1v", ".m2v", ".mpv2", ".mp2v", ".pva", ".mp4", ".m4v", ".m4p", ".m4b", ".3gp", ".3gpp", ".3g2", ".3gp2", ".mov", ".rm", ".ram", ".rmvb", ".wmv", "mkv"};
        for (int i = 0; i < 24; i++) {
            if (lowerCase.toLowerCase().endsWith(strArr[i])) {
                return true;
            }
        }
        return false;
    }

    public static boolean isAudioFile(String str) {
        String[] strArr = {".wav", ".aif", ".aiff", ".au", ".mp1", ".mp2", ".mp3", ".ra", ".rm", ".ram", ".mid", ".rmi", ".amr", ".m4a", ".aac", ".flac", ".mid"};
        for (int i = 0; i < 17; i++) {
            if (str.toLowerCase().endsWith(strArr[i])) {
                return true;
            }
        }
        return false;
    }

    public static boolean isDocumentFile(String str) {
        String lowerCase = str.toLowerCase();
        String[] strArr = {".doc", ".docx", ".xls", ".xlsx", ".ppt", ".pptx", ".pdf", ".txt"};
        for (int i = 0; i < 8; i++) {
            if (lowerCase.endsWith(strArr[i])) {
                return true;
            }
        }
        return false;
    }

    public static boolean isZIPFile(String str) {
        String lowerCase = str.toLowerCase();
        String[] strArr = {"zip", "rar", "7z", ".tar", ".gz"};
        for (int i = 0; i < 5; i++) {
            if (lowerCase.endsWith(strArr[i])) {
                return true;
            }
        }
        return false;
    }

    public static long getFileSize(String str) {
        File file = new File(str);
        if (file.exists()) {
            try {
                return new FileInputStream(file).available();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String readFileText(String str) {
        String str2;
        File file = new File(str);
        if (file.isDirectory()) {
            Log.d("TestFile", "The File doesn't not exist.");
            str2 = "";
        } else {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                str2 = "";
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        str2 = str2 + readLine + "\n";
                    } catch (FileNotFoundException unused) {
                        Log.d("TestFile", "The File doesn't not exist.");
                        return str2 != null ? "" : "";
                    } catch (IOException e) {
                        e = e;
                        Log.d("TestFile", e.getMessage());
                        if (str2 != null) {
                        }
                    }
                }
                str2 = String.valueOf(str2.subSequence(0, str2.length() - 1));
                fileInputStream.close();
            } catch (FileNotFoundException unused2) {
                str2 = "";
            } catch (IOException e2) {
                e = e2;
                str2 = "";
            }
        }
        if (str2 != null && !str2.toLowerCase().equals("null")) {
            return str2;
        }
    }

    public static boolean saveFileText(String str, String str2, String str3) {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                File file = new File(str);
                if (!file.exists()) {
                    file.mkdirs();
                }
                fileOutputStream = new FileOutputStream(new File(str + str2));
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            fileOutputStream.write(str3.getBytes());
            fileOutputStream.flush();
            try {
                fileOutputStream.close();
                return true;
            } catch (IOException e2) {
                e2.printStackTrace();
                return true;
            }
        } catch (Exception e3) {
            fileOutputStream2 = fileOutputStream;
            e = e3;
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
            return false;
        } catch (Throwable th2) {
            fileOutputStream2 = fileOutputStream;
            th = th2;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
            throw th;
        }
    }

    public static String file2Base64(String str) {
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(str);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            fileInputStream = null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            try {
                int read = fileInputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
        return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
    }

    public static String uriToPath(Context context, Uri uri) {
        Uri uri2 = null;
        if ((Build.VERSION.SDK_INT >= 19) && DocumentsContract.isDocumentUri(context, uri)) {
            if (isExternalStorageDocument(uri)) {
                String[] split = DocumentsContract.getDocumentId(uri).split(Constants.COLON_SEPARATOR);
                if ("primary".equalsIgnoreCase(split[0])) {
                    return Environment.getExternalStorageDirectory() + "/" + split[1];
                }
            } else if (isDownloadsDocument(uri)) {
                return getDataColumn(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(DocumentsContract.getDocumentId(uri)).longValue()), null, null);
            } else {
                if (isMediaDocument(uri)) {
                    String[] split2 = DocumentsContract.getDocumentId(uri).split(Constants.COLON_SEPARATOR);
                    String str = split2[0];
                    if ("image".equals(str)) {
                        uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    } else if ("video".equals(str)) {
                        uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    } else if (FileSelectorUtil.FILE_SELECT_TYPE_AUDIO.equals(str)) {
                        uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                    }
                    return getDataColumn(context, uri2, "_id=?", new String[]{split2[1]});
                }
            }
        } else if ("content".equalsIgnoreCase(uri.getScheme())) {
            if (isGooglePhotosUri(uri)) {
                return uri.getLastPathSegment();
            }
            return getDataColumn(context, uri, null, null);
        } else if (ISKeyConstant.IMG_UPLOAD_KEY_FILE.equalsIgnoreCase(uri.getScheme())) {
            return uri.getPath();
        }
        return null;
    }

    private static String getDataColumn(Context context, Uri uri, String str, String[] strArr) {
        Cursor cursor = null;
        try {
            Cursor query = context.getContentResolver().query(uri, new String[]{"_data"}, str, strArr, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        String string = query.getString(query.getColumnIndexOrThrow("_data"));
                        if (query != null) {
                            query.close();
                        }
                        return string;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = query;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (query != null) {
                query.close();
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static boolean isExternalStorageDocument(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    private static boolean isDownloadsDocument(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    private static boolean isMediaDocument(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    public static boolean isGooglePhotosUri(Uri uri) {
        return "com.google.android.apps.photos.content".equals(uri.getAuthority());
    }

    public static void doMediaScan(Context context) {
        Bundle bundle = new Bundle();
        bundle.putString(VOLUME, EXTERNAL);
        Intent intent = new Intent();
        intent.putExtras(bundle);
        intent.setComponent(new ComponentName("com.android.providers.media", "com.android.providers.media.MediaScannerService"));
        ServiceUtil.startService(context, intent);
    }

    public static Uri getFileUri(Context context, File file) {
        if (Build.VERSION.SDK_INT >= 24) {
            return FileProvider.getUriForFile(context, context.getPackageName() + ".FileProvider", file);
        }
        return Uri.fromFile(file);
    }

    public static String getWeiChartFileUri(Context context, File file) {
        if (file == null || !file.exists()) {
            return null;
        }
        Uri uriForFile = FileProvider.getUriForFile(context, context.getPackageName() + ".FileProvider", file);
        context.grantUriPermission("com.tencent.mm", uriForFile, 1);
        return uriForFile.toString();
    }

    public static String getFileNameWithotIllegal(String str) {
        return Pattern.compile(FILE_NAME_WITHOUT).matcher(str).replaceAll("").trim();
    }

    public static String geiFileMineType(String str) {
        if (MIME_MapTable.size() <= 0) {
            MIME_MapTable.put(".3gp", "video/3gpp");
            MIME_MapTable.put(".apk", "application/vnd.android.package-archive");
            MIME_MapTable.put(".asf", "video/x-ms-asf");
            MIME_MapTable.put(".avi", "video/x-msvideo");
            MIME_MapTable.put(".bin", "application/octet-stream");
            MIME_MapTable.put(".bmp", "image/bmp");
            MIME_MapTable.put(".c", "text/plain");
            MIME_MapTable.put(".class", "application/octet-stream");
            MIME_MapTable.put(".conf", "text/plain");
            MIME_MapTable.put(".cpp", "text/plain");
            MIME_MapTable.put(".doc", "application/msword");
            MIME_MapTable.put(".docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document");
            MIME_MapTable.put(".xls", "application/vnd.ms-excel");
            MIME_MapTable.put(".xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            MIME_MapTable.put(".exe", "application/octet-stream");
            MIME_MapTable.put(".gif", "image/gif");
            MIME_MapTable.put(".gtar", "application/x-gtar");
            MIME_MapTable.put(".gz", "application/x-gzip");
            MIME_MapTable.put(".h", "text/plain");
            MIME_MapTable.put(".htm", "text/html");
            MIME_MapTable.put(".html", "text/html");
            MIME_MapTable.put(".jar", "application/java-archive");
            MIME_MapTable.put(".java", "text/plain");
            MIME_MapTable.put(".jpeg", "image/jpeg");
            MIME_MapTable.put(".jpg", "image/jpeg");
            MIME_MapTable.put(".js", "application/x-javascript");
            MIME_MapTable.put(".log", "text/plain");
            MIME_MapTable.put(".m3u", "audio/x-mpegurl");
            MIME_MapTable.put(".m4b", "audio/mp4a-latm");
            MIME_MapTable.put(".m4p", "audio/mp4a-latm");
            MIME_MapTable.put(".m4u", "video/vnd.mpegurl");
            MIME_MapTable.put(".m4v", "video/x-m4v");
            MIME_MapTable.put(".mov", "video/quicktime");
            MIME_MapTable.put(".mp2", "audio/x-mpeg");
            MIME_MapTable.put(".mp4", "video/mp4");
            MIME_MapTable.put(".mpc", "application/vnd.mpohun.certificate");
            MIME_MapTable.put(".mpe", "video/mpeg");
            MIME_MapTable.put(".mpeg", "video/mpeg");
            MIME_MapTable.put(".mpg", "video/mpeg");
            MIME_MapTable.put(".mpg4", "video/mp4");
            MIME_MapTable.put(".mpga", "audio/mpeg");
            MIME_MapTable.put(".msg", "application/vnd.ms-outlook");
            MIME_MapTable.put(".ogg", "audio/ogg");
            MIME_MapTable.put(".pdf", "application/pdf");
            MIME_MapTable.put(".png", "image/png");
            MIME_MapTable.put(".pps", "application/vnd.ms-powerpoint");
            MIME_MapTable.put(".ppt", "application/vnd.ms-powerpoint");
            MIME_MapTable.put(".pptx", "application/vnd.openxmlformats-officedocument.presentationml.presentation");
            MIME_MapTable.put(".prop", "text/plain");
            MIME_MapTable.put(".rc", "text/plain");
            MIME_MapTable.put(".rmvb", "audio/x-pn-realaudio");
            MIME_MapTable.put(".rtf", "application/rtf");
            MIME_MapTable.put(".sh", "text/plain");
            MIME_MapTable.put(".tar", "application/x-tar");
            MIME_MapTable.put(".tgz", "application/x-compressed");
            MIME_MapTable.put(".txt", "text/plain");
            MIME_MapTable.put(".wma", "audio/x-ms-wma");
            MIME_MapTable.put(".wmv", "audio/x-ms-wmv");
            MIME_MapTable.put(".wps", "application/vnd.ms-works");
            MIME_MapTable.put(".xml", "text/plain");
            MIME_MapTable.put(".z", "application/x-compress");
            MIME_MapTable.put(".zip", "application/x-zip-compressed");
            MIME_MapTable.put("", "*/*");
        }
        String[] split = str.split("\\.");
        Map<String, String> map = MIME_MapTable;
        String str2 = map.get("." + split[split.length - 1]);
        return IsStringUtil.isEmpty(str2) ? "*/*" : str2;
    }

    public static String getFormatSize(double d) {
        double d2 = d / 1024.0d;
        if (d2 < 1.0d) {
            return d + "Byte";
        }
        double d3 = d2 / 1024.0d;
        if (d3 < 1.0d) {
            BigDecimal bigDecimal = new BigDecimal(Double.toString(d2));
            return bigDecimal.setScale(2, 4).toPlainString() + "KB";
        }
        double d4 = d3 / 1024.0d;
        if (d4 < 1.0d) {
            BigDecimal bigDecimal2 = new BigDecimal(Double.toString(d3));
            return bigDecimal2.setScale(2, 4).toPlainString() + "MB";
        }
        double d5 = d4 / 1024.0d;
        if (d5 < 1.0d) {
            BigDecimal bigDecimal3 = new BigDecimal(Double.toString(d4));
            return bigDecimal3.setScale(2, 4).toPlainString() + "GB";
        }
        BigDecimal bigDecimal4 = new BigDecimal(d5);
        return bigDecimal4.setScale(2, 4).toPlainString() + "TB";
    }

    public static double getFormatSize(String str) {
        try {
            String upperCase = str.toUpperCase();
            if (upperCase.endsWith("TB")) {
                return Double.parseDouble(upperCase.replace("TB", "")) * 1024.0d * 1024.0d * 1024.0d * 1024.0d;
            }
            if (upperCase.endsWith("GB")) {
                return Double.parseDouble(upperCase.replace("GB", "")) * 1024.0d * 1024.0d * 1024.0d;
            }
            if (upperCase.endsWith("MB")) {
                return Double.parseDouble(upperCase.replace("MB", "")) * 1024.0d * 1024.0d;
            }
            if (upperCase.endsWith("KB")) {
                return Double.parseDouble(upperCase.replace("KB", "")) * 1024.0d;
            }
            return Double.parseDouble(upperCase.replace("[a-zA-Z]", ""));
        } catch (Exception e) {
            e.printStackTrace();
            return 0.0d;
        }
    }

    public static byte[] bmpToByteArray(Bitmap bitmap, boolean z) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        if (z) {
            bitmap.recycle();
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return byteArray;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x008b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void saveImageToGallery2(Context context, Bitmap bitmap, String str) {
        OutputStream outputStream;
        long currentTimeMillis = System.currentTimeMillis();
        ContentValues contentValues = new ContentValues();
        if (Build.VERSION.SDK_INT >= 30) {
            contentValues.put("relative_path", Environment.DIRECTORY_DCIM + File.separator + "plvlive");
        }
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", "image/png");
        long j = currentTimeMillis / 1000;
        contentValues.put("date_added", Long.valueOf(j));
        contentValues.put("date_modified", Long.valueOf(j));
        ContentResolver contentResolver = context.getContentResolver();
        Uri insert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        OutputStream outputStream2 = null;
        try {
            try {
                outputStream = contentResolver.openOutputStream(insert);
                try {
                    try {
                        bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStream);
                    } catch (IOException e) {
                        e = e;
                        e.printStackTrace();
                        if (Build.VERSION.SDK_INT >= 30) {
                            contentResolver.delete(insert, "", null);
                        }
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        return;
                    }
                } catch (Throwable th) {
                    th = th;
                    outputStream2 = outputStream;
                    if (outputStream2 != null) {
                        try {
                            outputStream2.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (IOException e3) {
                e3.printStackTrace();
                return;
            }
        } catch (IOException e4) {
            e = e4;
            outputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (outputStream2 != null) {
            }
            throw th;
        }
        if (outputStream != null) {
            outputStream.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [byte[]] */
    public static byte[] readFile2byte(File file) {
        byte[] bArr;
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = 0;
        byte[] bArr2 = null;
        RandomAccessFile randomAccessFile3 = null;
        try {
            try {
                randomAccessFile = new RandomAccessFile(file, "r");
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
            bArr = null;
        }
        try {
            bArr2 = new byte[(int) randomAccessFile.length()];
            randomAccessFile.readFully(bArr2);
            try {
                randomAccessFile.close();
                return bArr2;
            } catch (Exception e2) {
                e2.printStackTrace();
                return bArr2;
            }
        } catch (Exception e3) {
            e = e3;
            bArr = bArr2;
            randomAccessFile3 = randomAccessFile;
            e.printStackTrace();
            if (randomAccessFile3 != null) {
                try {
                    randomAccessFile3.close();
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
            randomAccessFile2 = bArr;
            return randomAccessFile2;
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile2 = randomAccessFile;
            if (randomAccessFile2 != 0) {
                try {
                    randomAccessFile2.close();
                } catch (Exception e5) {
                    e5.printStackTrace();
                }
            }
            throw th;
        }
    }
}