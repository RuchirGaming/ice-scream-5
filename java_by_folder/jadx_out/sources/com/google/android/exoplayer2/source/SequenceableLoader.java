package com.google.android.exoplayer2.source;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public interface SequenceableLoader {

    /* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
    public interface Callback<T extends SequenceableLoader> {
        void onContinueLoadingRequested(T t);
    }

    boolean continueLoading(long j);

    long getBufferedPositionUs();

    long getNextLoadPositionUs();

    boolean isLoading();

    void reevaluateBuffer(long j);
}
