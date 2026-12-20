package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.66, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class AnonymousClass66<T> {
    public static String[] A02 = {"dOZKS2ZI7II", "H1g7gqR2EKn", "HfxVquxaUjpYbjJdoITajwkesDv6b5OP", "LKGrDWI4UhzaVgtHDOFVkFmAOkdfM3kS", "eoAuUQbCqIbnVyiqi6nAqoKpMgu8SE72", "BREsl3NjjeIkGT8YX46XMxY6QnBlFPku", "r0N9JiiALcRfLFwgFUe0Fbolf1MfiQ1h", "O05UPhpRrjuDMd"};
    public final int A00;
    public final LinkedBlockingDeque<T> A01;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.66 != com.facebook.ads.internal.botdetection.interval.buffer.CircularBuffer<T> */
    public AnonymousClass66(int i) {
        this.A01 = new LinkedBlockingDeque<>(i);
        this.A00 = i;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.66 != com.facebook.ads.internal.botdetection.interval.buffer.CircularBuffer<T> */
    public final synchronized int A00() {
        int iRemainingCapacity;
        iRemainingCapacity = this.A01.remainingCapacity();
        if (A02[4].charAt(17) == 't') {
            throw new RuntimeException();
        }
        A02[4] = "R8iXUhs6Ry9t7OlTnDSaYaqPOUvaVcmE";
        return iRemainingCapacity;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.66 != com.facebook.ads.internal.botdetection.interval.buffer.CircularBuffer<T> */
    @Nullable
    public final synchronized T A01() {
        if (!this.A01.isEmpty()) {
            return this.A01.peekFirst();
        }
        return null;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.66 != com.facebook.ads.internal.botdetection.interval.buffer.CircularBuffer<T> */
    @Nullable
    public final synchronized T A02() {
        if (!this.A01.isEmpty()) {
            return this.A01.peekLast();
        }
        return null;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.66 != com.facebook.ads.internal.botdetection.interval.buffer.CircularBuffer<T> */
    public final synchronized List<T> A03() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (T dataObject : this.A01) {
            arrayList.add(dataObject);
        }
        return arrayList;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.66 != com.facebook.ads.internal.botdetection.interval.buffer.CircularBuffer<T> */
    public final synchronized void A04(T t) {
        if (this.A00 <= 0) {
            return;
        }
        if (!this.A01.isEmpty() && A00() == 0) {
            this.A01.removeFirst();
        }
        this.A01.offer(t);
    }
}
