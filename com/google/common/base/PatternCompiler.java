package com.google.common.base;

/* JADX INFO: Access modifiers changed from: package-private */
public interface PatternCompiler {
    CommonPattern compile(String str);

    boolean isPcreLike();
}