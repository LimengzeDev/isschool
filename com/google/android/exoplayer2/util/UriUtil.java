package com.google.android.exoplayer2.util;

import android.net.Uri;
import android.text.TextUtils;

public final class UriUtil {
    private static final int FRAGMENT = 3;
    private static final int INDEX_COUNT = 4;
    private static final int PATH = 1;
    private static final int QUERY = 2;
    private static final int SCHEME_COLON = 0;

    private UriUtil() {
    }

    public static Uri resolveToUri(String baseUri, String referenceUri) {
        return Uri.parse(resolve(baseUri, referenceUri));
    }

    public static String resolve(String baseUri, String referenceUri) {
        StringBuilder sb = new StringBuilder();
        if (baseUri == null) {
            baseUri = "";
        }
        if (referenceUri == null) {
            referenceUri = "";
        }
        int[] uriIndices = getUriIndices(referenceUri);
        if (uriIndices[0] != -1) {
            sb.append(referenceUri);
            removeDotSegments(sb, uriIndices[1], uriIndices[2]);
            return sb.toString();
        }
        int[] uriIndices2 = getUriIndices(baseUri);
        if (uriIndices[3] == 0) {
            sb.append((CharSequence) baseUri, 0, uriIndices2[3]);
            sb.append(referenceUri);
            return sb.toString();
        } else if (uriIndices[2] == 0) {
            sb.append((CharSequence) baseUri, 0, uriIndices2[2]);
            sb.append(referenceUri);
            return sb.toString();
        } else if (uriIndices[1] != 0) {
            int i = uriIndices2[0] + 1;
            sb.append((CharSequence) baseUri, 0, i);
            sb.append(referenceUri);
            return removeDotSegments(sb, uriIndices[1] + i, i + uriIndices[2]);
        } else if (referenceUri.charAt(uriIndices[1]) == '/') {
            sb.append((CharSequence) baseUri, 0, uriIndices2[1]);
            sb.append(referenceUri);
            return removeDotSegments(sb, uriIndices2[1], uriIndices2[1] + uriIndices[2]);
        } else if (uriIndices2[0] + 2 < uriIndices2[1] && uriIndices2[1] == uriIndices2[2]) {
            sb.append((CharSequence) baseUri, 0, uriIndices2[1]);
            sb.append('/');
            sb.append(referenceUri);
            return removeDotSegments(sb, uriIndices2[1], uriIndices2[1] + uriIndices[2] + 1);
        } else {
            int lastIndexOf = baseUri.lastIndexOf(47, uriIndices2[2] - 1);
            int i2 = lastIndexOf == -1 ? uriIndices2[1] : lastIndexOf + 1;
            sb.append((CharSequence) baseUri, 0, i2);
            sb.append(referenceUri);
            return removeDotSegments(sb, uriIndices2[1], i2 + uriIndices[2]);
        }
    }

    public static boolean isAbsolute(String uri) {
        return (uri == null || getUriIndices(uri)[0] == -1) ? false : true;
    }

    public static Uri removeQueryParameter(Uri uri, String queryParameterName) {
        Uri.Builder buildUpon = uri.buildUpon();
        buildUpon.clearQuery();
        for (String str : uri.getQueryParameterNames()) {
            if (!str.equals(queryParameterName)) {
                for (String str2 : uri.getQueryParameters(str)) {
                    buildUpon.appendQueryParameter(str, str2);
                }
            }
        }
        return buildUpon.build();
    }

    private static String removeDotSegments(StringBuilder uri, int offset, int limit) {
        int i;
        int i2;
        if (offset >= limit) {
            return uri.toString();
        }
        if (uri.charAt(offset) == '/') {
            offset++;
        }
        int i3 = offset;
        int i4 = i3;
        while (i3 <= limit) {
            if (i3 == limit) {
                i = i3;
            } else if (uri.charAt(i3) == '/') {
                i = i3 + 1;
            } else {
                i3++;
            }
            int i5 = i4 + 1;
            if (i3 == i5 && uri.charAt(i4) == '.') {
                uri.delete(i4, i);
                limit -= i - i4;
            } else {
                if (i3 == i4 + 2 && uri.charAt(i4) == '.' && uri.charAt(i5) == '.') {
                    i2 = uri.lastIndexOf("/", i4 - 2) + 1;
                    int i6 = i2 > offset ? i2 : offset;
                    uri.delete(i6, i);
                    limit -= i - i6;
                } else {
                    i2 = i3 + 1;
                }
                i4 = i2;
            }
            i3 = i4;
        }
        return uri.toString();
    }

    private static int[] getUriIndices(String uriString) {
        int i;
        int[] iArr = new int[4];
        if (TextUtils.isEmpty(uriString)) {
            iArr[0] = -1;
            return iArr;
        }
        int length = uriString.length();
        int indexOf = uriString.indexOf(35);
        if (indexOf != -1) {
            length = indexOf;
        }
        int indexOf2 = uriString.indexOf(63);
        if (indexOf2 == -1 || indexOf2 > length) {
            indexOf2 = length;
        }
        int indexOf3 = uriString.indexOf(47);
        if (indexOf3 == -1 || indexOf3 > indexOf2) {
            indexOf3 = indexOf2;
        }
        int indexOf4 = uriString.indexOf(58);
        if (indexOf4 > indexOf3) {
            indexOf4 = -1;
        }
        int i2 = indexOf4 + 2;
        if (i2 < indexOf2 && uriString.charAt(indexOf4 + 1) == '/' && uriString.charAt(i2) == '/') {
            i = uriString.indexOf(47, indexOf4 + 3);
            if (i == -1 || i > indexOf2) {
                i = indexOf2;
            }
        } else {
            i = indexOf4 + 1;
        }
        iArr[0] = indexOf4;
        iArr[1] = i;
        iArr[2] = indexOf2;
        iArr[3] = length;
        return iArr;
    }
}