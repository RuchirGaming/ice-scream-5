package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;

/* JADX INFO: compiled from: AdFetchFailureException.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class bd extends RuntimeException {
    public final InMobiAdRequestStatus a;
    public final byte b;

    public bd(InMobiAdRequestStatus inMobiAdRequestStatus, byte b) {
        this.a = inMobiAdRequestStatus;
        this.b = b;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.a.getMessage();
    }
}
