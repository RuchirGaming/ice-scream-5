package com.facebook.ads.redexgen.X;

import android.util.SparseArray;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0604Gd {
    public GX A00;
    public GZ A01;
    public final int A02;
    public final int A03;
    public final SparseArray<C0602Gb> A08 = new SparseArray<>();
    public final SparseArray<GW> A06 = new SparseArray<>();
    public final SparseArray<GY> A07 = new SparseArray<>();
    public final SparseArray<GW> A04 = new SparseArray<>();
    public final SparseArray<GY> A05 = new SparseArray<>();

    public C0604Gd(int i, int i2) {
        this.A03 = i;
        this.A02 = i2;
    }

    public final void A00() {
        this.A08.clear();
        this.A06.clear();
        this.A07.clear();
        this.A04.clear();
        this.A05.clear();
        this.A00 = null;
        this.A01 = null;
    }
}
