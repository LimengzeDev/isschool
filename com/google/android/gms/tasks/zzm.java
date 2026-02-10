package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

final class zzm implements Executor {
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}