package com.yodo1.nohttp;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public interface OnUploadListener {
    void onCancel(int i);

    void onError(int i, Exception exc);

    void onFinish(int i);

    void onProgress(int i, int i2);

    void onStart(int i);
}
