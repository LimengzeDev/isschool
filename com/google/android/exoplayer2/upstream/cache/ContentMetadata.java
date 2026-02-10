package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;

public interface ContentMetadata {
    public static final String KEY_CONTENT_LENGTH = "exo_len";
    public static final String KEY_CUSTOM_PREFIX = "custom_";
    public static final String KEY_REDIRECTED_URI = "exo_redir";

    boolean contains(String key);

    long get(String key, long defaultValue);

    String get(String key, String defaultValue);

    byte[] get(String key, byte[] defaultValue);

    /* renamed from: com.google.android.exoplayer2.upstream.cache.ContentMetadata$-CC  reason: invalid class name */
    /* loaded from: /data/np/file-convert/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5/202602091032242e2aea39-bc2e-4d7c-b2a7-b22ef2aedfe5.dex */
    public final /* synthetic */ class CC {
        public static long getContentLength(ContentMetadata contentMetadata) {
            return contentMetadata.get(ContentMetadata.KEY_CONTENT_LENGTH, -1L);
        }

        public static Uri getRedirectedUri(ContentMetadata contentMetadata) {
            String str = contentMetadata.get(ContentMetadata.KEY_REDIRECTED_URI, (String) null);
            if (str == null) {
                return null;
            }
            return Uri.parse(str);
        }
    }
}