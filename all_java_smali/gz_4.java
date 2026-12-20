package com.inmobi.media;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: InMobiThreadFactory.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class gz implements ThreadFactory {
    private String a;

    public gz(String str) {
        this.a = "TIM-".concat(String.valueOf(str));
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, this.a);
    }
}
