package com.bytedance.sdk.openadsdk.k;

/* JADX INFO: compiled from: IncrementalTimeout.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class c {
    private final long a;
    private final long b;
    private final long c;

    public long a(int i) {
        if (i <= 0) {
            return this.a;
        }
        return Math.min(this.a + (this.b * ((long) i)), this.c);
    }
}
