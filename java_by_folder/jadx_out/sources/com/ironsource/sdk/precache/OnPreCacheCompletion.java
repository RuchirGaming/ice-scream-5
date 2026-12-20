package com.ironsource.sdk.precache;

import com.ironsource.sdk.data.SSAFile;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface OnPreCacheCompletion {
    void onFileDownloadFail(SSAFile sSAFile);

    void onFileDownloadSuccess(SSAFile sSAFile);
}
