package com.google.android.exoplayer2.upstream;

import android.text.TextUtils;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class HttpUtil {
    private static final String TAG = "HttpUtil";
    private static final Pattern CONTENT_RANGE_WITH_START_AND_END = Pattern.compile("bytes (\\d+)-(\\d+)/(?:\\d+|\\*)");
    private static final Pattern CONTENT_RANGE_WITH_SIZE = Pattern.compile("bytes (?:(?:\\d+-\\d+)|\\*)/(\\d+)");

    private HttpUtil() {
    }

    public static String buildRangeRequestHeader(long position, long length) {
        if (position == 0 && length == -1) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("bytes=");
        sb.append(position);
        sb.append("-");
        if (length != -1) {
            sb.append((position + length) - 1);
        }
        return sb.toString();
    }

    public static long getDocumentSize(String contentRangeHeader) {
        if (TextUtils.isEmpty(contentRangeHeader)) {
            return -1L;
        }
        Matcher matcher = CONTENT_RANGE_WITH_SIZE.matcher(contentRangeHeader);
        if (matcher.matches()) {
            return Long.parseLong((String) Assertions.checkNotNull(matcher.group(1)));
        }
        return -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long getContentLength(String contentLengthHeader, String contentRangeHeader) {
        long parseLong;
        if (!TextUtils.isEmpty(contentLengthHeader)) {
            try {
                parseLong = Long.parseLong(contentLengthHeader);
            } catch (NumberFormatException unused) {
                StringBuilder sb = new StringBuilder(String.valueOf(contentLengthHeader).length() + 28);
                sb.append("Unexpected Content-Length [");
                sb.append(contentLengthHeader);
                sb.append("]");
                Log.e(TAG, sb.toString());
            }
            if (TextUtils.isEmpty(contentRangeHeader)) {
                Matcher matcher = CONTENT_RANGE_WITH_START_AND_END.matcher(contentRangeHeader);
                if (matcher.matches()) {
                    try {
                        long parseLong2 = (Long.parseLong((String) Assertions.checkNotNull(matcher.group(2))) - Long.parseLong((String) Assertions.checkNotNull(matcher.group(1)))) + 1;
                        if (parseLong < 0) {
                            return parseLong2;
                        }
                        if (parseLong != parseLong2) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(contentLengthHeader).length() + 26 + String.valueOf(contentRangeHeader).length());
                            sb2.append("Inconsistent headers [");
                            sb2.append(contentLengthHeader);
                            sb2.append("] [");
                            sb2.append(contentRangeHeader);
                            sb2.append("]");
                            Log.w(TAG, sb2.toString());
                            return Math.max(parseLong, parseLong2);
                        }
                        return parseLong;
                    } catch (NumberFormatException unused2) {
                        StringBuilder sb3 = new StringBuilder(String.valueOf(contentRangeHeader).length() + 27);
                        sb3.append("Unexpected Content-Range [");
                        sb3.append(contentRangeHeader);
                        sb3.append("]");
                        Log.e(TAG, sb3.toString());
                        return parseLong;
                    }
                }
                return parseLong;
            }
            return parseLong;
        }
        parseLong = -1;
        if (TextUtils.isEmpty(contentRangeHeader)) {
        }
    }
}