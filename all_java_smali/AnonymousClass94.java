package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.94, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class AnonymousClass94 {
    public static byte[] A05;
    public AnonymousClass95 A01;

    @Nullable
    public String A02;

    @Nullable
    public String A03;
    public int A00 = 0;
    public List<AnonymousClass92> A04 = new ArrayList();

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 109);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{79, 88};
    }

    public AnonymousClass94(AnonymousClass95 anonymousClass95, @Nullable String str, @Nullable String str2) {
        this.A01 = anonymousClass95;
        this.A03 = str;
        this.A02 = str2;
    }

    public final int A02() {
        return this.A04.size();
    }

    public final long A03() {
        AnonymousClass95 anonymousClass95 = this.A01;
        if (anonymousClass95 != null) {
            return anonymousClass95.A0C() + ((long) this.A01.A03());
        }
        return -1L;
    }

    public final AnonymousClass92 A04() {
        if (this.A00 < this.A04.size()) {
            this.A00++;
            return this.A04.get(this.A00 - 1);
        }
        return null;
    }

    public final AnonymousClass95 A05() {
        return this.A01;
    }

    @Nullable
    public final String A06() {
        return this.A02;
    }

    @Nullable
    public final String A07() {
        int i = this.A00;
        if (i > 0 && i <= this.A04.size()) {
            return this.A04.get(this.A00 - 1).A04().optString(A00(0, 2, 65));
        }
        return null;
    }

    @Nullable
    public final String A08() {
        return this.A03;
    }

    public final void A09(AnonymousClass92 anonymousClass92) {
        this.A04.add(anonymousClass92);
    }

    public final boolean A0A() {
        return this.A01 == null || C0749Ly.A00() > this.A01.A0C() + ((long) this.A01.A03());
    }
}
