package com.inmobi.media;

/* JADX INFO: compiled from: NetworkType.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class fl {
    public a others;
    public a wifi;

    public final boolean a(int i) {
        return this.wifi.a(i) && this.others.a(i);
    }

    /* JADX INFO: compiled from: NetworkType.java */
    public static final class a {
        public int maxBatchSize;
        public int minBatchSize;
        public long retryInterval;

        public final boolean a(int i) {
            int i2;
            int i3 = this.maxBatchSize;
            return i3 <= i && this.retryInterval > 0 && i3 > 0 && (i2 = this.minBatchSize) > 0 && i2 <= i3;
        }
    }
}
