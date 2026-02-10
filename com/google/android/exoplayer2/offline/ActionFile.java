package com.google.android.exoplayer2.offline;

import android.net.Uri;
import com.google.android.exoplayer2.offline.DownloadRequest;
import com.google.android.exoplayer2.util.AtomicFile;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

@Deprecated
final class ActionFile {
    private static final String DOWNLOAD_TYPE_DASH = "dash";
    private static final String DOWNLOAD_TYPE_HLS = "hls";
    private static final String DOWNLOAD_TYPE_PROGRESSIVE = "progressive";
    private static final String DOWNLOAD_TYPE_SS = "ss";
    private static final int VERSION = 0;
    private final AtomicFile atomicFile;

    public ActionFile(File actionFile) {
        this.atomicFile = new AtomicFile(actionFile);
    }

    public boolean exists() {
        return this.atomicFile.exists();
    }

    public void delete() {
        this.atomicFile.delete();
    }

    public DownloadRequest[] load() throws IOException {
        if (exists()) {
            try {
                InputStream openRead = this.atomicFile.openRead();
                DataInputStream dataInputStream = new DataInputStream(openRead);
                int readInt = dataInputStream.readInt();
                if (readInt > 0) {
                    StringBuilder sb = new StringBuilder(44);
                    sb.append("Unsupported action file version: ");
                    sb.append(readInt);
                    throw new IOException(sb.toString());
                }
                int readInt2 = dataInputStream.readInt();
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < readInt2; i++) {
                    try {
                        arrayList.add(readDownloadRequest(dataInputStream));
                    } catch (DownloadRequest.UnsupportedRequestException unused) {
                    }
                }
                DownloadRequest[] downloadRequestArr = (DownloadRequest[]) arrayList.toArray(new DownloadRequest[0]);
                Util.closeQuietly(openRead);
                return downloadRequestArr;
            } catch (Throwable th) {
                Util.closeQuietly((Closeable) null);
                throw th;
            }
        }
        return new DownloadRequest[0];
    }

    private static DownloadRequest readDownloadRequest(DataInputStream input) throws IOException {
        byte[] bArr;
        String readUTF = input.readUTF();
        int readInt = input.readInt();
        Uri parse = Uri.parse(input.readUTF());
        boolean readBoolean = input.readBoolean();
        int readInt2 = input.readInt();
        String str = null;
        if (readInt2 != 0) {
            bArr = new byte[readInt2];
            input.readFully(bArr);
        } else {
            bArr = null;
        }
        boolean z = true;
        boolean z2 = readInt == 0 && DOWNLOAD_TYPE_PROGRESSIVE.equals(readUTF);
        ArrayList arrayList = new ArrayList();
        if (!z2) {
            int readInt3 = input.readInt();
            for (int i = 0; i < readInt3; i++) {
                arrayList.add(readKey(readUTF, readInt, input));
            }
        }
        if (readInt >= 2 || (!DOWNLOAD_TYPE_DASH.equals(readUTF) && !DOWNLOAD_TYPE_HLS.equals(readUTF) && !DOWNLOAD_TYPE_SS.equals(readUTF))) {
            z = false;
        }
        if (!z && input.readBoolean()) {
            str = input.readUTF();
        }
        String generateDownloadId = readInt < 3 ? generateDownloadId(parse, str) : input.readUTF();
        if (readBoolean) {
            throw new DownloadRequest.UnsupportedRequestException();
        }
        return new DownloadRequest.Builder(generateDownloadId, parse).setMimeType(inferMimeType(readUTF)).setStreamKeys(arrayList).setCustomCacheKey(str).setData(bArr).build();
    }

    private static StreamKey readKey(String type, int version, DataInputStream input) throws IOException {
        int i;
        int readInt;
        int readInt2;
        if ((DOWNLOAD_TYPE_HLS.equals(type) || DOWNLOAD_TYPE_SS.equals(type)) && version == 0) {
            i = 0;
            readInt = input.readInt();
            readInt2 = input.readInt();
        } else {
            i = input.readInt();
            readInt = input.readInt();
            readInt2 = input.readInt();
        }
        return new StreamKey(i, readInt, readInt2);
    }

    private static String inferMimeType(String downloadType) {
        char c;
        int hashCode = downloadType.hashCode();
        if (hashCode == 3680) {
            if (downloadType.equals(DOWNLOAD_TYPE_SS)) {
                c = 2;
            }
            c = 65535;
        } else if (hashCode == 103407) {
            if (downloadType.equals(DOWNLOAD_TYPE_HLS)) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode != 3075986) {
            if (hashCode == 1131547531 && downloadType.equals(DOWNLOAD_TYPE_PROGRESSIVE)) {
                c = 3;
            }
            c = 65535;
        } else {
            if (downloadType.equals(DOWNLOAD_TYPE_DASH)) {
                c = 0;
            }
            c = 65535;
        }
        return c != 0 ? c != 1 ? c != 2 ? MimeTypes.VIDEO_UNKNOWN : MimeTypes.APPLICATION_SS : MimeTypes.APPLICATION_M3U8 : MimeTypes.APPLICATION_MPD;
    }

    private static String generateDownloadId(Uri uri, String customCacheKey) {
        return customCacheKey != null ? customCacheKey : uri.toString();
    }
}