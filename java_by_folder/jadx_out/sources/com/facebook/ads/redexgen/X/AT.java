package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.facebook.ads.internal.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class AT {
    public final int A00;
    public final long A01;
    public final long A02;
    public final AbstractC0474Ao A03;
    public final FL A04;
    public final TrackGroupArray A05;
    public final HH A06;

    @Nullable
    public final Object A07;
    public final boolean A08;
    public volatile long A09;
    public volatile long A0A;

    public AT(AbstractC0474Ao abstractC0474Ao, long j, TrackGroupArray trackGroupArray, HH hh) {
        this(abstractC0474Ao, null, new FL(0), j, C.TIME_UNSET, 1, false, trackGroupArray, hh);
    }

    public AT(AbstractC0474Ao abstractC0474Ao, @Nullable Object obj, FL fl, long j, long j2, int i, boolean z, TrackGroupArray trackGroupArray, HH hh) {
        this.A03 = abstractC0474Ao;
        this.A07 = obj;
        this.A04 = fl;
        this.A02 = j;
        this.A01 = j2;
        this.A0A = j;
        this.A09 = j;
        this.A00 = i;
        this.A08 = z;
        this.A05 = trackGroupArray;
        this.A06 = hh;
    }

    public static void A00(AT at, AT at2) {
        at2.A0A = at.A0A;
        at2.A09 = at.A09;
    }

    public final AT A01(int i) {
        AT at = new AT(this.A03, this.A07, this.A04.A00(i), this.A02, this.A01, this.A00, this.A08, this.A05, this.A06);
        A00(this, at);
        return at;
    }

    public final AT A02(int i) {
        AT at = new AT(this.A03, this.A07, this.A04, this.A02, this.A01, i, this.A08, this.A05, this.A06);
        A00(this, at);
        return at;
    }

    public final AT A03(AbstractC0474Ao abstractC0474Ao, Object obj) {
        AT at = new AT(abstractC0474Ao, obj, this.A04, this.A02, this.A01, this.A00, this.A08, this.A05, this.A06);
        A00(this, at);
        return at;
    }

    public final AT A04(FL fl, long j, long j2) {
        long j3 = j2;
        AbstractC0474Ao abstractC0474Ao = this.A03;
        Object obj = this.A07;
        if (!fl.A01()) {
            j3 = C.TIME_UNSET;
        }
        return new AT(abstractC0474Ao, obj, fl, j, j3, this.A00, this.A08, this.A05, this.A06);
    }

    public final AT A05(TrackGroupArray trackGroupArray, HH hh) {
        AT at = new AT(this.A03, this.A07, this.A04, this.A02, this.A01, this.A00, this.A08, trackGroupArray, hh);
        A00(this, at);
        return at;
    }

    public final AT A06(boolean z) {
        AT at = new AT(this.A03, this.A07, this.A04, this.A02, this.A01, this.A00, z, this.A05, this.A06);
        A00(this, at);
        return at;
    }
}
