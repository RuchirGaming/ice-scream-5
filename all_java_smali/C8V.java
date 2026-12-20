package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8V, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
@VisibleForTesting
public abstract class C8V<T> {
    public C8U A00;

    @Nullable
    public abstract T A03();

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.8V != com.facebook.ads.internal.database.AdDatabaseQuery<T> */
    public final C8U A00() {
        return this.A00;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.8V != com.facebook.ads.internal.database.AdDatabaseQuery<T> */
    public final void A01(C8U c8u) {
        this.A00 = c8u;
    }
}
