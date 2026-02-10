package com.google.android.exoplayer2.decoder;

public class DecoderException extends Exception {
    public DecoderException(String message) {
        super(message);
    }

    public DecoderException(Throwable cause) {
        super(cause);
    }

    public DecoderException(String message, Throwable cause) {
        super(message, cause);
    }
}