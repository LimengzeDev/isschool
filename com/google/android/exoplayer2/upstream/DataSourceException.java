package com.google.android.exoplayer2.upstream;

import java.io.IOException;

public class DataSourceException extends IOException {
    @Deprecated
    public static final int POSITION_OUT_OF_RANGE = 2008;
    public final int reason;

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r2 = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean isCausedByPositionOutOfRange(IOException e) {
        for (IOException iOException = e; iOException != null; iOException = iOException.getCause()) {
            if ((iOException instanceof DataSourceException) && ((DataSourceException) iOException).reason == 2008) {
                return true;
            }
        }
        return false;
    }

    public DataSourceException(int reason) {
        this.reason = reason;
    }

    public DataSourceException(Throwable cause, int reason) {
        super(cause);
        this.reason = reason;
    }

    public DataSourceException(String message, int reason) {
        super(message);
        this.reason = reason;
    }

    public DataSourceException(String message, Throwable cause, int reason) {
        super(message, cause);
        this.reason = reason;
    }
}