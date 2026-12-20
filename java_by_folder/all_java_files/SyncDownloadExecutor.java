package com.yodo1.nohttp.download;

import com.yodo1.nohttp.NoHttp;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public enum SyncDownloadExecutor {
    INSTANCE,
    AsyncRequestExecutor;

    private Downloader mDownloader = new Downloader(NoHttp.getInitializeConfig().getNetworkExecutor());

    SyncDownloadExecutor() {
    }

    public void execute(int i, DownloadRequest downloadRequest, DownloadListener downloadListener) {
        this.mDownloader.download(i, downloadRequest, downloadListener);
    }
}
