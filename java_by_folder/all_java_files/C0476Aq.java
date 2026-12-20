package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Aq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0476Aq {
    public static String[] A06 = {"KiEP2P9b6TLdkEYwaN5ndNVtk9NQ5Y9p", "yrQkoPMIPCp0FUw5bDslSTdDJuyK", "OV0qCkDU4pR0s48LAW0LoXOWDo4ZunO9", "CNzCLbPvty9jTQMUswZxpqZWQtb7JEv9", "Vf", "ol3MR5ayifXszMqJK7WjfrE4Lr8bJhi8", "Hh8EscwfVF04VFT3j4sJSJqD2SmetI3K", "DN3PdRai96zSFxDytd4qNigxYecPuw8S"};
    public C0477Ar A01;
    public C0477Ar A02;
    public boolean A03;
    public final ArrayList<C0477Ar> A05 = new ArrayList<>();
    public final C0472Am A04 = new C0472Am();
    public AbstractC0474Ao A00 = AbstractC0474Ao.A01;

    private C0477Ar A00(C0477Ar c0477Ar, AbstractC0474Ao abstractC0474Ao) {
        int iA04;
        if (abstractC0474Ao.A0E() || this.A00.A0E() || (iA04 = abstractC0474Ao.A04(this.A00.A0A(c0477Ar.A01.A02, this.A04, true).A03)) == -1) {
            return c0477Ar;
        }
        return new C0477Ar(abstractC0474Ao.A09(iA04, this.A04).A00, c0477Ar.A01.A00(iA04));
    }

    private void A02() {
        if (!this.A05.isEmpty()) {
            this.A01 = this.A05.get(0);
        }
    }

    @Nullable
    public final C0477Ar A03() {
        return this.A01;
    }

    @Nullable
    public final C0477Ar A04() {
        if (this.A05.isEmpty()) {
            return null;
        }
        ArrayList<C0477Ar> arrayList = this.A05;
        return arrayList.get(arrayList.size() - 1);
    }

    @Nullable
    public final C0477Ar A05() {
        if (this.A05.isEmpty() || this.A00.A0E() || this.A03) {
            return null;
        }
        return this.A05.get(0);
    }

    @Nullable
    public final C0477Ar A06() {
        return this.A02;
    }

    @Nullable
    public final FL A07(int timelinePeriodCount) {
        FL fl = null;
        AbstractC0474Ao abstractC0474Ao = this.A00;
        if (abstractC0474Ao != null) {
            int periodIndex = abstractC0474Ao.A00();
            for (int i = 0; i < this.A05.size(); i++) {
                C0477Ar c0477Ar = this.A05.get(i);
                int i2 = c0477Ar.A01.A02;
                if (i2 < periodIndex && this.A00.A09(i2, this.A04).A00 == timelinePeriodCount) {
                    if (fl != null) {
                        return null;
                    }
                    fl = c0477Ar.A01;
                }
            }
        }
        return fl;
    }

    public final void A08() {
        this.A03 = false;
        A02();
    }

    public final void A09() {
        this.A03 = true;
    }

    public final void A0A(int i) {
        A02();
    }

    public final void A0B(int i, FL fl) {
        this.A05.add(new C0477Ar(i, fl));
        if (this.A05.size() == 1) {
            boolean zA0E = this.A00.A0E();
            if (A06[0].charAt(21) == 'U') {
                throw new RuntimeException();
            }
            A06[0] = "SFS5Xb2c2LrmqtbhPrHYALinOi1MehvJ";
            if (!zA0E) {
                A02();
            }
        }
    }

    public final void A0C(int i, FL fl) {
        C0477Ar c0477Ar = new C0477Ar(i, fl);
        this.A05.remove(c0477Ar);
        if (!c0477Ar.equals(this.A02)) {
            return;
        }
        this.A02 = this.A05.isEmpty() ? null : this.A05.get(0);
    }

    public final void A0D(int i, FL fl) {
        this.A02 = new C0477Ar(i, fl);
    }

    public final void A0E(AbstractC0474Ao abstractC0474Ao) {
        for (int i = 0; i < this.A05.size(); i++) {
            ArrayList<C0477Ar> arrayList = this.A05;
            arrayList.set(i, A00(arrayList.get(i), abstractC0474Ao));
        }
        C0477Ar c0477Ar = this.A02;
        if (A06[0].charAt(21) == 'U') {
            throw new RuntimeException();
        }
        A06[1] = "OE27bQwCbSc4SHZoCTNTYydrCDTv";
        if (c0477Ar != null) {
            this.A02 = A00(c0477Ar, abstractC0474Ao);
        }
        this.A00 = abstractC0474Ao;
        A02();
    }

    public final boolean A0F() {
        return this.A03;
    }
}
