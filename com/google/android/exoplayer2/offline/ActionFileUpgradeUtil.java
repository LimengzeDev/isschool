package com.google.android.exoplayer2.offline;

import java.io.File;
import java.io.IOException;

public final class ActionFileUpgradeUtil {

    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public interface DownloadIdProvider {
        String getId(DownloadRequest downloadRequest);
    }

    private ActionFileUpgradeUtil() {
    }

    public static void upgradeAndDelete(File actionFilePath, DownloadIdProvider downloadIdProvider, DefaultDownloadIndex downloadIndex, boolean deleteOnFailure, boolean addNewDownloadsAsCompleted) throws IOException {
        DownloadRequest[] load;
        ActionFile actionFile = new ActionFile(actionFilePath);
        if (actionFile.exists()) {
            try {
                long currentTimeMillis = System.currentTimeMillis();
                for (DownloadRequest downloadRequest : actionFile.load()) {
                    if (downloadIdProvider != null) {
                        downloadRequest = downloadRequest.copyWithId(downloadIdProvider.getId(downloadRequest));
                    }
                    mergeRequest(downloadRequest, downloadIndex, addNewDownloadsAsCompleted, currentTimeMillis);
                }
                actionFile.delete();
            } catch (Throwable th) {
                if (deleteOnFailure) {
                    actionFile.delete();
                }
                throw th;
            }
        }
    }

    static void mergeRequest(DownloadRequest request, DefaultDownloadIndex downloadIndex, boolean addNewDownloadAsCompleted, long nowMs) throws IOException {
        Download download;
        Download download2 = downloadIndex.getDownload(request.id);
        if (download2 != null) {
            download = DownloadManager.mergeRequest(download2, request, download2.stopReason, nowMs);
        } else {
            download = new Download(request, addNewDownloadAsCompleted ? 3 : 0, nowMs, nowMs, -1L, 0, 0);
        }
        downloadIndex.putDownload(download);
    }
}