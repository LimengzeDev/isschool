package com.google.android.exoplayer2.upstream.crypto;

final class CryptoUtil {
    private CryptoUtil() {
    }

    public static long getFNV64Hash(String input) {
        long j = 0;
        if (input == null) {
            return 0L;
        }
        for (int i = 0; i < input.length(); i++) {
            long charAt = j ^ input.charAt(i);
            j = charAt + (charAt << 1) + (charAt << 4) + (charAt << 5) + (charAt << 7) + (charAt << 8) + (charAt << 40);
        }
        return j;
    }
}