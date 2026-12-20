package com.facebook.ads.redexgen.X;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import androidx.core.view.InputDeviceCompat;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class VY implements CP {
    public static String[] A08 = {"", "mExdGVP0maPlz", "mtU4GW9lJGPRgwi7WTtJ47xTDMOD9Jvz", "mnVK2jaR5CYO63Y95SEKprVffrLm5k0s", "WHnhbYArFQVibafDHBFVvoYN0aOa9WUH", "bzekXst0bt0AdcZvIiwJXkkJcIHRgIjU", "gyTL2jV1VgKAzlNybmW", "q"};
    public static final CS A09 = new VZ();
    public long A00;
    public CR A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final SparseArray<C0529Dc> A05;
    public final IV A06;
    public final C0660Ih A07;

    public VY() {
        this(new C0660Ih(0L));
    }

    public VY(C0660Ih c0660Ih) {
        this.A07 = c0660Ih;
        this.A06 = new IV(4096);
        this.A05 = new SparseArray<>();
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final void A8A(CR cr) {
        this.A01 = cr;
        cr.AEA(new WN(C.TIME_UNSET));
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0135  */
    /* JADX WARN: Code duplicated, block: B:54:0x013c  */
    /* JADX WARN: Code duplicated, block: B:55:0x015d  */
    @Override // com.facebook.ads.redexgen.X.CP
    public final int ADD(CQ cq, CW cw) throws InterruptedException, IOException {
        long j;
        if (!cq.ACq(this.A06.A00, 0, 4, true)) {
            return -1;
        }
        this.A06.A0Y(0);
        int iA08 = this.A06.A08();
        if (iA08 == 441) {
            return -1;
        }
        if (iA08 == 442) {
            cq.ACp(this.A06.A00, 0, 10);
            this.A06.A0Y(9);
            cq.AEh((this.A06.A0E() & 7) + 14);
            return 0;
        }
        if (iA08 == 443) {
            cq.ACp(this.A06.A00, 0, 2);
            this.A06.A0Y(0);
            cq.AEh(this.A06.A0I() + 6);
            return 0;
        }
        if (((iA08 & InputDeviceCompat.SOURCE_ANY) >> 8) != 1) {
            cq.AEh(1);
            return 0;
        }
        int i = iA08 & 255;
        C0529Dc c0529Dc = this.A05.get(i);
        if (!this.A02) {
            if (c0529Dc == null) {
                DV vg = null;
                if (i == 189) {
                    vg = new C0992Vn();
                    this.A03 = true;
                    this.A00 = cq.A79();
                } else if ((i & 224) == 192) {
                    vg = new C0983Vb();
                    this.A03 = true;
                    this.A00 = cq.A79();
                } else if ((i & PsExtractor.VIDEO_STREAM_MASK) == 224) {
                    vg = new Vg();
                    this.A04 = true;
                    this.A00 = cq.A79();
                }
                if (vg != null) {
                    vg.A4T(this.A01, new C0536Dj(i, 256));
                    c0529Dc = new C0529Dc(vg, this.A07);
                    this.A05.put(i, c0529Dc);
                }
            }
            if (this.A03) {
                boolean z = this.A04;
                if (A08[4].charAt(23) != 'N') {
                    throw new RuntimeException();
                }
                String[] strArr = A08;
                strArr[5] = "GuNYv8iGB9fWJbOt3uu3Za7wMxPGJegg";
                strArr[3] = "GUiTHbar7DdTUGk0lHWf4lwKJeXDLMXK";
                if (z) {
                    j = this.A00 + PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                } else {
                    j = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
                }
            } else {
                j = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            }
            if (cq.A79() > j) {
                this.A02 = true;
                this.A01.A5A();
            }
        }
        cq.ACp(this.A06.A00, 0, 2);
        this.A06.A0Y(0);
        int iA0I = this.A06.A0I() + 6;
        if (A08[2].charAt(13) != 'B') {
            A08[2] = "LU8WC4TuN3WXFvWf57u6WvD8Lscdw8Rq";
            if (c0529Dc == null) {
                cq.AEh(iA0I);
            } else {
                this.A06.A0W(iA0I);
                cq.readFully(this.A06.A00, 0, iA0I);
                this.A06.A0Y(6);
                c0529Dc.A03(this.A06);
                IV iv = this.A06;
                iv.A0X(iv.A05());
            }
        } else if (c0529Dc == null) {
            cq.AEh(iA0I);
        } else {
            this.A06.A0W(iA0I);
            cq.readFully(this.A06.A00, 0, iA0I);
            this.A06.A0Y(6);
            c0529Dc.A03(this.A06);
            IV iv2 = this.A06;
            iv2.A0X(iv2.A05());
        }
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final void AE9(long j, long j2) {
        this.A07.A08();
        for (int i = 0; i < this.A05.size(); i++) {
            this.A05.valueAt(i).A02();
        }
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final boolean AEj(CQ cq) throws InterruptedException, IOException {
        byte[] bArr = new byte[14];
        cq.ACp(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        if (A08[7].length() == 3) {
            throw new RuntimeException();
        }
        A08[4] = "dWjhqjXulz1hd3AtKzuGBSPNQhOMyT1H";
        cq.A3J(bArr[13] & 7);
        cq.ACp(bArr, 0, 3);
        return 1 == ((bArr[2] & 255) | (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)));
    }
}
