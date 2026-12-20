package com.google.android.play.core.assetpacks;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final /* synthetic */ class l implements ThreadFactory {
    static final ThreadFactory a = new l();

    private l() {
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, "AssetPackBackgroundExecutor");
    }
}
