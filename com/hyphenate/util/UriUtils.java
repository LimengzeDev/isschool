package com.hyphenate.util;

import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class UriUtils {
    private static final String TAG = "UriUtils";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009a A[Catch: IOException -> 0x0096, TRY_LEAVE, TryCatch #1 {IOException -> 0x0096, blocks: (B:47:0x0092, B:51:0x009a), top: B:55:0x0092 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0092 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String copyFileProviderUri(Context context, Uri uri) {
        ?? r7;
        FileOutputStream fileOutputStream;
        IOException e;
        String fileNameByUri = getFileNameByUri(context, uri);
        if (TextUtils.isEmpty(fileNameByUri)) {
            return "";
        }
        String str = PathUtil.getInstance().getFilePath() + File.separator + fileNameByUri;
        if (new File(str).exists()) {
            return str;
        }
        InputStream inputStream = null;
        try {
        } catch (Throwable th) {
            th = th;
        }
        try {
            try {
                context = context.getContentResolver().openInputStream(uri);
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } catch (IOException e3) {
            fileOutputStream = null;
            e = e3;
            context = 0;
        } catch (Throwable th2) {
            th = th2;
            r7 = 0;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                    throw th;
                }
            }
            if (r7 != 0) {
                r7.close();
            }
            throw th;
        }
        try {
            fileOutputStream = new FileOutputStream(str);
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int read = context.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, read);
                }
                if (context != 0) {
                    context.close();
                }
                fileOutputStream.close();
            } catch (IOException e5) {
                e = e5;
                e.printStackTrace();
                if (context != 0) {
                    context.close();
                }
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
                if (!new File(str).exists()) {
                }
            }
        } catch (IOException e6) {
            e = e6;
            fileOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            uri = null;
            inputStream = context;
            r7 = uri;
            if (inputStream != null) {
            }
            if (r7 != 0) {
            }
            throw th;
        }
        return !new File(str).exists() ? str : "";
    }

    public static String getDataColumn(Context context, Uri uri, String str, String[] strArr) {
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

    private static DocumentFile getDocumentFile(Context context, Uri uri) {
        String str;
        String str2;
        if (uri == null) {
            str = TAG;
            str2 = "uri is null";
        } else {
            DocumentFile fromSingleUri = DocumentFile.fromSingleUri(context, uri);
            if (fromSingleUri != null) {
                return fromSingleUri;
            }
            str = TAG;
            str2 = "DocumentFile is null";
        }
        EMLog.e(str, str2);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0040, code lost:
        if (r7.name.equalsIgnoreCase(r2) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0044, code lost:
        r3 = androidx.core.content.FileProvider.class.getDeclaredMethod("getPathStrategy", android.content.Context.class, java.lang.String.class);
        r3.setAccessible(true);
        r3 = r3.invoke(null, r10, r11.getAuthority());
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0067, code lost:
        if (r3 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0069, code lost:
        r4 = java.lang.Class.forName(androidx.core.content.FileProvider.class.getName() + "$PathStrategy").getDeclaredMethod("getFileForUri", android.net.Uri.class);
        r4.setAccessible(true);
        r3 = r4.invoke(r3, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x009d, code lost:
        if ((r3 instanceof java.io.File) == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a5, code lost:
        return ((java.io.File) r3).getAbsolutePath();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a6, code lost:
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a7, code lost:
        r3.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00ac, code lost:
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ad, code lost:
        r3.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b2, code lost:
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b3, code lost:
        r3.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b8, code lost:
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b9, code lost:
        r3.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0017, code lost:
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0017, code lost:
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0017, code lost:
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0017, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String getFPUriToPath(Context context, Uri uri) {
        try {
            List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(8);
            if (installedPackages != null) {
                String name = FileProvider.class.getName();
                for (PackageInfo packageInfo : installedPackages) {
                    ProviderInfo[] providerInfoArr = packageInfo.providers;
                    if (providerInfoArr != null) {
                        int length = providerInfoArr.length;
                        int i = 0;
                        while (true) {
                            if (i < length) {
                                ProviderInfo providerInfo = providerInfoArr[i];
                                if (uri.getAuthority().equals(providerInfo.authority)) {
                                    break;
                                }
                                i++;
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static long getFileLength(Context context, Uri uri) {
        if (DocumentFile.isDocumentUri(context, uri)) {
            return DocumentFile.fromSingleUri(context, uri).length();
        }
        long j = 0;
        if (context.getContentResolver().getType(uri) != null || context == null) {
            Cursor query = context.getContentResolver().query(uri, null, null, null, null);
            if (query != null) {
                int columnIndex = query.getColumnIndex("_size");
                query.moveToFirst();
                j = query.getLong(columnIndex);
                query.close();
            }
        } else {
            String filePath = getFilePath(context, uri);
            if (!TextUtils.isEmpty(filePath)) {
                j = new File(filePath).length();
            }
        }
        String str = TAG;
        EMLog.d(str, "getFileLength fileSize: " + j);
        return j;
    }

    @Deprecated
    public static String getFileMimeType(Context context, Uri uri) {
        if (uri == null) {
            return null;
        }
        if (!VersionUtils.isTargetQ(context)) {
            String filePath = getFilePath(context, uri);
            if (TextUtils.isEmpty(filePath)) {
                return null;
            }
            return FileUtils.getMIMEType(new File(filePath));
        } else if (uriStartWithFile(uri)) {
            return FileUtils.getMIMEType(new File(uri.getPath()));
        } else {
            if (uriStartWithContent(uri)) {
                DocumentFile documentFile = getDocumentFile(context, uri);
                if (documentFile == null) {
                    return null;
                }
                return documentFile.getType();
            } else if (uri.toString().startsWith("/") && new File(uri.toString()).exists()) {
                return FileUtils.getMIMEType(new File(uri.toString()));
            } else {
                return null;
            }
        }
    }

    public static String getFileNameByUri(Context context, Uri uri) {
        if (context == null || uri == null) {
            return "";
        }
        String str = null;
        if (context.getContentResolver().getType(uri) == null) {
            String filePath = getFilePath(context, uri);
            str = TextUtils.isEmpty(filePath) ? getName(uri.toString()) : new File(filePath).getName();
        } else {
            Cursor query = context.getContentResolver().query(uri, null, null, null, null);
            if (query != null) {
                int columnIndex = query.getColumnIndex("_display_name");
                query.moveToFirst();
                str = query.getString(columnIndex);
                query.close();
            }
        }
        String str2 = TAG;
        EMLog.d(str2, "getFileNameByUri filename: " + str);
        return str;
    }

    public static String getFilePath(Context context, Uri uri) {
        String dataColumn;
        String dataColumn2;
        String dataColumn3;
        String dataColumn4;
        if (uri == null) {
            return "";
        }
        if (!VersionUtils.isTargetQ(context)) {
            Uri uri2 = null;
            if ((Build.VERSION.SDK_INT >= 19) && DocumentsContract.isDocumentUri(context, uri)) {
                if (isExternalStorageDocument(uri)) {
                    String[] split = DocumentsContract.getDocumentId(uri).split(":");
                    if ("primary".equalsIgnoreCase(split[0])) {
                        return Environment.getExternalStorageDirectory() + "/" + split[1];
                    }
                } else if (isDownloadsDocument(uri)) {
                    String documentId = DocumentsContract.getDocumentId(uri);
                    if (documentId.startsWith("raw:")) {
                        return documentId.replaceFirst("raw:", "");
                    }
                    String[] strArr = {"content://downloads/public_downloads", "content://downloads/my_downloads", "content://downloads/all_downloads"};
                    if (Build.VERSION.SDK_INT >= 26) {
                        try {
                            dataColumn3 = getDataColumn(context, uri, null, null);
                        } catch (Exception unused) {
                        }
                        return !TextUtils.isEmpty(dataColumn3) ? dataColumn3 : "";
                    }
                    for (int i = 0; i < 3; i++) {
                        try {
                            dataColumn4 = getDataColumn(context, ContentUris.withAppendedId(Uri.parse(strArr[i]), Long.valueOf(documentId).longValue()), null, null);
                        } catch (Exception unused2) {
                        }
                        if (!TextUtils.isEmpty(dataColumn4)) {
                            return dataColumn4;
                        }
                    }
                    return "";
                } else if (isMediaDocument(uri)) {
                    String[] split2 = DocumentsContract.getDocumentId(uri).split(":");
                    String str = split2[0];
                    if ("image".equals(str)) {
                        uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    } else if (MimeTypes.BASE_TYPE_VIDEO.equals(str)) {
                        uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    } else if (MimeTypes.BASE_TYPE_AUDIO.equals(str)) {
                        uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                    }
                    try {
                        dataColumn2 = getDataColumn(context, uri2, "_id=?", new String[]{split2[1]});
                    } catch (Exception unused3) {
                    }
                    return !TextUtils.isEmpty(dataColumn2) ? dataColumn2 : "";
                }
            } else if (isFileProvider(context, uri)) {
                return getFPUriToPath(context, uri);
            } else {
                if (isOtherFileProvider(context, uri)) {
                    return copyFileProviderUri(context, uri);
                }
                if (uriStartWithContent(uri)) {
                    try {
                        dataColumn = getDataColumn(context, uri, null, null);
                    } catch (Exception unused4) {
                    }
                    return !TextUtils.isEmpty(dataColumn) ? dataColumn : "";
                }
            }
        }
        return isFileProvider(context, uri) ? getFPUriToPath(context, uri) : isOtherFileProvider(context, uri) ? copyFileProviderUri(context, uri) : uriStartWithFile(uri) ? uri.getPath() : uri.toString().startsWith("/") ? uri.toString() : "";
    }

    public static String getFilePath(Context context, String str) {
        return TextUtils.isEmpty(str) ? str : getFilePath(context, Uri.parse(str));
    }

    @Deprecated
    public static String getFilenameByDocument(Context context, Uri uri) {
        DocumentFile documentFile = getDocumentFile(context, uri);
        return documentFile == null ? "" : documentFile.getName();
    }

    @Deprecated
    public static Uri getLocalUriFromString(String str) {
        File file;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith("content")) {
            return Uri.parse(str);
        }
        if (str.startsWith("file") && str.length() > 7) {
            file = new File(Uri.parse(str).getPath());
        } else if (!str.startsWith("/")) {
            return null;
        } else {
            file = new File(str);
        }
        return Uri.fromFile(file);
    }

    public static String getMimeType(Context context, Uri uri) {
        String type = context.getContentResolver().getType(uri);
        if (TextUtils.isEmpty(type)) {
            String filePath = getFilePath(context, uri);
            if (!TextUtils.isEmpty(filePath)) {
                type = getMimeType(new File(filePath));
            }
        }
        String str = TAG;
        EMLog.d(str, "getMimeType mimeType: " + type);
        return type;
    }

    public static String getMimeType(File file) {
        return FileUtils.getMIMEType(file);
    }

    public static String getMimeType(String str) {
        return (str.endsWith(".3gp") || str.endsWith(".amr")) ? "audio/3gp" : (str.endsWith(".jpe") || str.endsWith(".jpeg") || str.endsWith(".jpg")) ? MimeTypes.IMAGE_JPEG : str.endsWith(".amr") ? MimeTypes.AUDIO_AMR : str.endsWith(".mp4") ? MimeTypes.VIDEO_MP4 : str.endsWith(".mp3") ? MimeTypes.AUDIO_MPEG : "application/octet-stream";
    }

    private static String getName(String str) {
        if (str == null) {
            return null;
        }
        return str.substring(str.lastIndexOf(47) + 1);
    }

    public static String getUriString(Uri uri) {
        if (uri == null) {
            return null;
        }
        return uri.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x005f, code lost:
        if (r0 == null) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int getVideoOrAudioDuration(Context context, Uri uri) {
        long j;
        MediaMetadataRetriever mediaMetadataRetriever;
        Cursor query = context.getContentResolver().query(uri, new String[]{"duration"}, null, null, null);
        if (query == null || !query.moveToFirst()) {
            j = 0;
        } else {
            j = query.getLong(query.getColumnIndex("duration"));
            query.close();
        }
        if (j <= 0) {
            MediaMetadataRetriever mediaMetadataRetriever2 = null;
            try {
                try {
                    mediaMetadataRetriever = new MediaMetadataRetriever();
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IllegalArgumentException e) {
                e = e;
            } catch (SecurityException e2) {
                e = e2;
            }
            try {
                mediaMetadataRetriever.setDataSource(context, uri);
                j = Integer.valueOf(mediaMetadataRetriever.extractMetadata(9)).intValue();
                mediaMetadataRetriever.release();
            } catch (IllegalArgumentException e3) {
                e = e3;
                mediaMetadataRetriever2 = mediaMetadataRetriever;
                e.printStackTrace();
            } catch (SecurityException e4) {
                e = e4;
                mediaMetadataRetriever2 = mediaMetadataRetriever;
                e.printStackTrace();
                if (mediaMetadataRetriever2 != null) {
                    mediaMetadataRetriever2.release();
                }
                if (j > 0) {
                }
                EMLog.d(TAG, "duration:" + r2);
                return (int) r2;
            } catch (Throwable th2) {
                th = th2;
                mediaMetadataRetriever2 = mediaMetadataRetriever;
                if (mediaMetadataRetriever2 != null) {
                    mediaMetadataRetriever2.release();
                }
                throw th;
            }
        }
        long j2 = j > 0 ? j : 0L;
        EMLog.d(TAG, "duration:" + j2);
        return (int) j2;
    }

    public static boolean isDownloadsDocument(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    public static boolean isExternalStorageDocument(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    public static boolean isFileExistByUri(Context context, Uri uri) {
        if (uri == null) {
            return false;
        }
        if (DocumentFile.isDocumentUri(context, uri)) {
            return DocumentFile.fromSingleUri(context, uri).exists();
        }
        String filePath = getFilePath(context, uri);
        if (TextUtils.isEmpty(filePath)) {
            if (!uriStartWithFile(uri)) {
                if (!uriStartWithContent(uri)) {
                    return uri.toString().startsWith("/") && new File(uri.toString()).exists();
                }
                DocumentFile fromSingleUri = DocumentFile.fromSingleUri(context, uri);
                return fromSingleUri != null && fromSingleUri.exists();
            }
            String path = uri.getPath();
            boolean exists = new File(path).exists();
            long length = new File(path).length();
            String str = TAG;
            EMLog.d(str, "file uri exist = " + exists + " file length = " + length);
            return exists;
        }
        return new File(filePath).exists();
    }

    public static boolean isFileProvider(Context context, Uri uri) {
        return (context.getApplicationInfo().packageName + ".fileProvider").equalsIgnoreCase(uri.getAuthority());
    }

    public static boolean isMediaDocument(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    public static boolean isOtherFileProvider(Context context, Uri uri) {
        String scheme = uri.getScheme();
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(scheme) || TextUtils.isEmpty(authority)) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(context.getApplicationInfo().packageName);
        sb.append(".fileProvider");
        return !sb.toString().equalsIgnoreCase(uri.getAuthority()) && "content".equalsIgnoreCase(uri.getScheme()) && authority.contains(".fileProvider".toLowerCase());
    }

    public static boolean uriStartWithContent(Uri uri) {
        return "content".equalsIgnoreCase(uri.getScheme());
    }

    public static boolean uriStartWithFile(Uri uri) {
        return "file".equalsIgnoreCase(uri.getScheme()) && uri.toString().length() > 7;
    }
}