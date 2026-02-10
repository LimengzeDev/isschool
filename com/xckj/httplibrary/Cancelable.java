package com.xckj.httplibrary;

public interface Cancelable {
    void cancel();

    boolean isCancelled();
}