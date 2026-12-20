package com.google.common.base;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
interface PatternCompiler {
    CommonPattern compile(String str);

    boolean isPcreLike();
}
