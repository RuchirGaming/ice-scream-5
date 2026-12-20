package com.google.android.exoplayer2.upstream;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public interface Allocator {
    Allocation allocate();

    int getIndividualAllocationLength();

    int getTotalBytesAllocated();

    void release(Allocation allocation);

    void release(Allocation[] allocationArr);

    void trim();
}
