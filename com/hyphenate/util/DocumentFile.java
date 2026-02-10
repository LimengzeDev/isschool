package com.hyphenate.util;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.DocumentsContract;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.MimeTypeMap;
import java.io.File;

/* JADX INFO: Access modifiers changed from: package-private */
public abstract class DocumentFile {
    static final String TAG = "DocumentFile";
    private final DocumentFile mParent;

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    static class DocumentsContractApi19 {
        private static final int FLAG_VIRTUAL_DOCUMENT = 512;
        private static final String TAG = "DocumentFile";

        private DocumentsContractApi19() {
        }

        public static boolean canRead(Context context, Uri uri) {
            return context.checkCallingOrSelfUriPermission(uri, 1) == 0 && !TextUtils.isEmpty(getRawType(context, uri));
        }

        public static boolean canWrite(Context context, Uri uri) {
            if (context.checkCallingOrSelfUriPermission(uri, 2) != 0) {
                return false;
            }
            String rawType = getRawType(context, uri);
            int queryForInt = queryForInt(context, uri, "flags", 0);
            if (TextUtils.isEmpty(rawType)) {
                return false;
            }
            if ((queryForInt & 4) != 0) {
                return true;
            }
            if (!"vnd.android.document/directory".equals(rawType) || (queryForInt & 8) == 0) {
                return (TextUtils.isEmpty(rawType) || (queryForInt & 2) == 0) ? false : true;
            }
            return true;
        }

        private static void closeQuietly(AutoCloseable autoCloseable) {
            if (autoCloseable != null) {
                try {
                    autoCloseable.close();
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception unused) {
                }
            }
        }

        public static boolean exists(Context context, Uri uri) {
            Cursor cursor = null;
            try {
                cursor = context.getContentResolver().query(uri, new String[]{"document_id"}, null, null, null);
                return cursor.getCount() > 0;
            } catch (Exception e) {
                Log.w(TAG, "Failed query: " + e);
                return false;
            } finally {
                closeQuietly(cursor);
            }
        }

        public static long getFlags(Context context, Uri uri) {
            return queryForLong(context, uri, "flags", 0L);
        }

        public static String getName(Context context, Uri uri) {
            return queryForString(context, uri, "_display_name", null);
        }

        private static String getRawType(Context context, Uri uri) {
            return queryForString(context, uri, "mime_type", null);
        }

        public static String getType(Context context, Uri uri) {
            String rawType = getRawType(context, uri);
            if ("vnd.android.document/directory".equals(rawType)) {
                return null;
            }
            return rawType;
        }

        public static boolean isDirectory(Context context, Uri uri) {
            return "vnd.android.document/directory".equals(getRawType(context, uri));
        }

        public static boolean isFile(Context context, Uri uri) {
            String rawType = getRawType(context, uri);
            return ("vnd.android.document/directory".equals(rawType) || TextUtils.isEmpty(rawType)) ? false : true;
        }

        public static boolean isVirtual(Context context, Uri uri) {
            return DocumentsContract.isDocumentUri(context, uri) && (getFlags(context, uri) & 512) != 0;
        }

        public static long lastModified(Context context, Uri uri) {
            return queryForLong(context, uri, "last_modified", 0L);
        }

        public static long length(Context context, Uri uri) {
            return queryForLong(context, uri, "_size", 0L);
        }

        private static int queryForInt(Context context, Uri uri, String str, int i) {
            return (int) queryForLong(context, uri, str, i);
        }

        private static long queryForLong(Context context, Uri uri, String str, long j) {
            Cursor cursor = null;
            try {
                cursor = context.getContentResolver().query(uri, new String[]{str}, null, null, null);
                return (!cursor.moveToFirst() || cursor.isNull(0)) ? j : cursor.getLong(0);
            } catch (Exception e) {
                Log.w(TAG, "Failed query: " + e);
                return j;
            } finally {
                closeQuietly(cursor);
            }
        }

        private static String queryForString(Context context, Uri uri, String str, String str2) {
            Cursor cursor = null;
            try {
                cursor = context.getContentResolver().query(uri, new String[]{str}, null, null, null);
                return (!cursor.moveToFirst() || cursor.isNull(0)) ? str2 : cursor.getString(0);
            } catch (Exception e) {
                Log.w(TAG, "Failed query: " + e);
                return str2;
            } finally {
                closeQuietly(cursor);
            }
        }
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    static class RawDocumentFile extends DocumentFile {
        private File mFile;

        RawDocumentFile(DocumentFile documentFile, File file) {
            super(documentFile);
            this.mFile = file;
        }

        private static boolean deleteContents(File file) {
            File[] listFiles = file.listFiles();
            boolean z = true;
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    if (file2.isDirectory()) {
                        z &= deleteContents(file2);
                    }
                    if (!file2.delete()) {
                        Log.w(DocumentFile.TAG, "Failed to delete " + file2);
                        z = false;
                    }
                }
            }
            return z;
        }

        private static String getTypeForName(String str) {
            int lastIndexOf = str.lastIndexOf(46);
            if (lastIndexOf >= 0) {
                String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(str.substring(lastIndexOf + 1).toLowerCase());
                return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
            }
            return "application/octet-stream";
        }

        @Override // com.hyphenate.util.DocumentFile
        public boolean canRead() {
            return this.mFile.canRead();
        }

        @Override // com.hyphenate.util.DocumentFile
        public boolean canWrite() {
            return this.mFile.canWrite();
        }

        @Override // com.hyphenate.util.DocumentFile
        public boolean delete() {
            deleteContents(this.mFile);
            return this.mFile.delete();
        }

        @Override // com.hyphenate.util.DocumentFile
        public boolean exists() {
            return this.mFile.exists();
        }

        @Override // com.hyphenate.util.DocumentFile
        public String getName() {
            return this.mFile.getName();
        }

        @Override // com.hyphenate.util.DocumentFile
        public String getType() {
            if (this.mFile.isDirectory()) {
                return null;
            }
            return getTypeForName(this.mFile.getName());
        }

        @Override // com.hyphenate.util.DocumentFile
        public Uri getUri() {
            return Uri.fromFile(this.mFile);
        }

        @Override // com.hyphenate.util.DocumentFile
        public boolean isDirectory() {
            return this.mFile.isDirectory();
        }

        @Override // com.hyphenate.util.DocumentFile
        public boolean isFile() {
            return this.mFile.isFile();
        }

        @Override // com.hyphenate.util.DocumentFile
        public boolean isVirtual() {
            return false;
        }

        @Override // com.hyphenate.util.DocumentFile
        public long lastModified() {
            return this.mFile.lastModified();
        }

        @Override // com.hyphenate.util.DocumentFile
        public long length() {
            return this.mFile.length();
        }
    }

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    static class SingleDocumentFile extends DocumentFile {
        private Context mContext;
        private Uri mUri;

        SingleDocumentFile(DocumentFile documentFile, Context context, Uri uri) {
            super(documentFile);
            this.mContext = context;
            this.mUri = uri;
        }

        @Override // com.hyphenate.util.DocumentFile
        public boolean canRead() {
            return DocumentsContractApi19.canRead(this.mContext, this.mUri);
        }

        @Override // com.hyphenate.util.DocumentFile
        public boolean canWrite() {
            return DocumentsContractApi19.canWrite(this.mContext, this.mUri);
        }

        @Override // com.hyphenate.util.DocumentFile
        public boolean delete() {
            try {
                return DocumentsContract.deleteDocument(this.mContext.getContentResolver(), this.mUri);
            } catch (Exception unused) {
                return false;
            }
        }

        @Override // com.hyphenate.util.DocumentFile
        public boolean exists() {
            return DocumentsContractApi19.exists(this.mContext, this.mUri);
        }

        @Override // com.hyphenate.util.DocumentFile
        public String getName() {
            return DocumentsContractApi19.getName(this.mContext, this.mUri);
        }

        @Override // com.hyphenate.util.DocumentFile
        public String getType() {
            return DocumentsContractApi19.getType(this.mContext, this.mUri);
        }

        @Override // com.hyphenate.util.DocumentFile
        public Uri getUri() {
            return this.mUri;
        }

        @Override // com.hyphenate.util.DocumentFile
        public boolean isDirectory() {
            return DocumentsContractApi19.isDirectory(this.mContext, this.mUri);
        }

        @Override // com.hyphenate.util.DocumentFile
        public boolean isFile() {
            return DocumentsContractApi19.isFile(this.mContext, this.mUri);
        }

        @Override // com.hyphenate.util.DocumentFile
        public boolean isVirtual() {
            return DocumentsContractApi19.isVirtual(this.mContext, this.mUri);
        }

        @Override // com.hyphenate.util.DocumentFile
        public long lastModified() {
            return DocumentsContractApi19.lastModified(this.mContext, this.mUri);
        }

        @Override // com.hyphenate.util.DocumentFile
        public long length() {
            return DocumentsContractApi19.length(this.mContext, this.mUri);
        }
    }

    DocumentFile(DocumentFile documentFile) {
        this.mParent = documentFile;
    }

    public static DocumentFile fromFile(File file) {
        if (file == null) {
            return null;
        }
        return new RawDocumentFile(null, file);
    }

    public static DocumentFile fromSingleUri(Context context, Uri uri) {
        if (Build.VERSION.SDK_INT >= 19) {
            return new SingleDocumentFile(null, context, uri);
        }
        return null;
    }

    public static boolean isDocumentUri(Context context, Uri uri) {
        if (Build.VERSION.SDK_INT >= 19) {
            return DocumentsContract.isDocumentUri(context, uri);
        }
        return false;
    }

    public abstract boolean canRead();

    public abstract boolean canWrite();

    public abstract boolean delete();

    public abstract boolean exists();

    public abstract String getName();

    public DocumentFile getParentFile() {
        return this.mParent;
    }

    public abstract String getType();

    public abstract Uri getUri();

    public abstract boolean isDirectory();

    public abstract boolean isFile();

    public abstract boolean isVirtual();

    public abstract long lastModified();

    public abstract long length();
}