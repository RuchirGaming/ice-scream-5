package com.facebook.ads.redexgen.X;

import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.by, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1228by<K, V> extends C2W<K, V> {
    public final /* synthetic */ C1227bx A00;

    public C1228by(C1227bx c1227bx) {
        this.A00 = c1227bx;
    }

    @Override // com.facebook.ads.redexgen.X.C2W
    public final int A04() {
        return ((C2Z) this.A00).A00;
    }

    @Override // com.facebook.ads.redexgen.X.C2W
    public final int A05(Object obj) {
        return this.A00.A08(obj);
    }

    @Override // com.facebook.ads.redexgen.X.C2W
    public final int A06(Object obj) {
        return this.A00.A07(obj);
    }

    @Override // com.facebook.ads.redexgen.X.C2W
    public final Object A07(int i, int i2) {
        return this.A00.A02[(i << 1) + i2];
    }

    @Override // com.facebook.ads.redexgen.X.C2W
    public final V A08(int i, V v) {
        V value = this.A00.A0C(i, v);
        return value;
    }

    @Override // com.facebook.ads.redexgen.X.C2W
    public final Map<K, V> A0A() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.C2W
    public final void A0D() {
        this.A00.clear();
    }

    @Override // com.facebook.ads.redexgen.X.C2W
    public final void A0E(int i) {
        this.A00.A0A(i);
    }

    @Override // com.facebook.ads.redexgen.X.C2W
    public final void A0F(K k, V v) {
        this.A00.put(k, v);
    }
}
