package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6m, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C03786m {
    public final Map<Integer, AnonymousClass66<AbstractC03916z>> A00;

    @Nullable
    public static C03786m A02 = null;
    public static long A01 = 0;

    public C03786m(Map<Integer, AnonymousClass66<AbstractC03916z>> map) {
        this.A00 = map;
    }

    public static synchronized long A00() {
        return A01;
    }

    @SuppressLint({"UseSparseArrays"})
    public static C03786m A01() {
        if (A02 == null) {
            A02 = new C03786m(Collections.synchronizedMap(new HashMap()));
        }
        return A02;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.66 != com.facebook.ads.internal.botdetection.interval.buffer.CircularBuffer<com.facebook.ads.internal.botdetection.signals.model.signal_value.SignalValueTypeDef> */
    private synchronized void A02(AnonymousClass66<AbstractC03916z> anonymousClass66, int i) {
        int iA05 = 0;
        boolean z = false;
        if (anonymousClass66.A00() == 0) {
            z = true;
            iA05 = anonymousClass66.A01().A05();
        }
        int updatedSize = i - iA05;
        A01 += (long) ((z ? 0 : 4) + updatedSize);
    }

    @SuppressLint({"PublicMethodReturnMutableCollection"})
    public final Map<Integer, AnonymousClass66<AbstractC03916z>> A03() {
        return this.A00;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.66 != com.facebook.ads.internal.botdetection.interval.buffer.CircularBuffer<com.facebook.ads.internal.botdetection.signals.model.signal_value.SignalValueTypeDef> */
    public final synchronized void A04(int i, AnonymousClass66<AbstractC03916z> anonymousClass66, int i2) {
        this.A00.put(Integer.valueOf(i), anonymousClass66);
        A02(anonymousClass66, i2);
    }
}
