package com.facebook.ads.redexgen.X;

import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public abstract class BQ implements InterfaceC0981Uz {
    public static String[] A06 = {"xrToQ1M30eypgaiDt2KcbeXQSJmH4zEy", "FOMm0GJvPogulFgRKU73d9QQGInBRxBZ", "DAifx7fz7Oznb", "tEspMkbIuGZVzgapMfnbK02RMeMH6P5b", "hnmT", "jbKY175w2AZdEkpyONR9SNFucMTvW6Vd", "vt70xpgsPpIXmuxmiV", "wsDuhCL"};
    public long A00;
    public long A01;
    public C02822t A02;
    public final ArrayDeque<C02822t> A03 = new ArrayDeque<>();
    public final ArrayDeque<BX> A04;
    public final PriorityQueue<C02822t> A05;

    public abstract GL A0L();

    public abstract void A0P(C0486Ba c0486Ba);

    public abstract boolean A0R();

    public BQ() {
        for (int i = 0; i < 10; i++) {
            this.A03.add(new C02822t());
        }
        this.A04 = new ArrayDeque<>();
        for (int i2 = 0; i2 < 2; i2++) {
            this.A04.add(new C02812s(this));
        }
        this.A05 = new PriorityQueue<>();
    }

    private void A0K(C02822t c02822t) {
        c02822t.A07();
        this.A03.add(c02822t);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0494Bi
    /* JADX INFO: renamed from: A0M, reason: merged with bridge method [inline-methods] */
    public C0486Ba A4i() throws GM {
        I6.A04(this.A02 == null);
        if (this.A03.isEmpty()) {
            return null;
        }
        this.A02 = this.A03.pollFirst();
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0494Bi
    /* JADX INFO: renamed from: A0N, reason: merged with bridge method [inline-methods] */
    public BX A4j() throws GM {
        if (this.A04.isEmpty()) {
            return null;
        }
        while (!this.A05.isEmpty() && ((WZ) this.A05.peek()).A00 <= this.A00) {
            C02822t c02822tPoll = this.A05.poll();
            if (c02822tPoll.A04()) {
                BX bxPollFirst = this.A04.pollFirst();
                bxPollFirst.A00(4);
                if (A06[6].length() != 18) {
                    throw new RuntimeException();
                }
                A06[4] = "hAEA";
                A0K(c02822tPoll);
                return bxPollFirst;
            }
            A0P(c02822tPoll);
            if (A0R()) {
                GL glA0L = A0L();
                if (!c02822tPoll.A03()) {
                    BX bxPollFirst2 = this.A04.pollFirst();
                    bxPollFirst2.A09(((WZ) c02822tPoll).A00, glA0L, Long.MAX_VALUE);
                    A0K(c02822tPoll);
                    return bxPollFirst2;
                }
            }
            A0K(c02822tPoll);
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0494Bi
    /* JADX INFO: renamed from: A0O, reason: merged with bridge method [inline-methods] */
    public void ADC(C0486Ba c0486Ba) throws GM {
        I6.A03(c0486Ba == this.A02);
        if (c0486Ba.A03()) {
            C02822t c02822t = this.A02;
            String[] strArr = A06;
            if (strArr[5].charAt(10) != strArr[3].charAt(10)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A06;
            strArr2[5] = "0mhI93daunZi59PwiuGO0KbLyKVCPwQH";
            strArr2[3] = "r2E3xZENv7Zr1SQt92aJBQoSxSc5nrbU";
            A0K(c02822t);
        } else {
            C02822t c02822t2 = this.A02;
            long j = this.A01;
            this.A01 = 1 + j;
            c02822t2.A00 = j;
            this.A05.add(this.A02);
        }
        this.A02 = null;
    }

    public final void A0Q(BX bx) {
        bx.A07();
        this.A04.add(bx);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0494Bi
    public void ADS() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0981Uz
    public void AEU(long j) {
        this.A00 = j;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0494Bi
    public void flush() {
        this.A01 = 0L;
        this.A00 = 0L;
        while (!this.A05.isEmpty()) {
            A0K(this.A05.poll());
        }
        C02822t c02822t = this.A02;
        if (c02822t != null) {
            A0K(c02822t);
            this.A02 = null;
        }
    }
}
