package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7x, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C7x extends C0768Ms {
    public int A00;
    public boolean A01;
    public final C9P<C04097v> A02;
    public final C9P<C04087u> A03;
    public final C9P<C0718Kr> A04;
    public final C9P<C04077t> A05;
    public final C9P<C0707Ke> A06;
    public final C9P<KR> A07;
    public final C9P<KQ> A08;
    public final C9P<KL> A09;
    public final C9P<KK> A0A;
    public final C0840Po A0B;
    public final AbstractC0712Kk A0C;
    public final KM A0D;

    public C7x(XT xt, JT jt, C0840Po c0840Po, String str) {
        this(xt, jt, c0840Po, new ArrayList(), str);
    }

    public C7x(XT xt, JT jt, C0840Po c0840Po, String str, @Nullable Bundle bundle) {
        this(xt, jt, c0840Po, new ArrayList(), str, bundle, null);
    }

    public C7x(XT xt, JT jt, C0840Po c0840Po, String str, @Nullable Map<String, String> extraParams) {
        this(xt, jt, c0840Po, new ArrayList(), str, null, extraParams);
    }

    public C7x(XT xt, JT jt, C0840Po c0840Po, List<AnonymousClass27> list, String str) {
        super(xt, jt, c0840Po, list, str, !c0840Po.A0h());
        this.A0D = new KM() { // from class: com.facebook.ads.redexgen.X.7y
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.C9P
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(KN kn) {
                this.A00.A0Z();
            }
        };
        this.A07 = new PY(this);
        this.A03 = new PA(this);
        this.A04 = new P9(this);
        this.A05 = new OT(this);
        this.A02 = new OF(this);
        this.A06 = new OE(this);
        this.A09 = new C0798Nw(this);
        this.A0A = new C0779Nd(this);
        this.A08 = new C0839Pn(this);
        this.A0C = new AbstractC0712Kk() { // from class: com.facebook.ads.redexgen.X.81
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.C9P
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C0716Ko c0716Ko) {
                C7x c7x = this.A00;
                c7x.A00 = c7x.A0B.getDuration();
            }
        };
        this.A01 = false;
        this.A0B = c0840Po;
        this.A0B.getEventBus().A03(this.A0D, this.A05, this.A07, this.A04, this.A03, this.A02, this.A06, this.A09, this.A0A, this.A0C, this.A08);
    }

    public C7x(XT xt, JT jt, C0840Po c0840Po, List<AnonymousClass27> list, String str, @Nullable Bundle bundle, @Nullable Map<String, String> map) {
        super(xt, jt, c0840Po, list, str, !c0840Po.A0h(), bundle, map);
        this.A0D = new KM() { // from class: com.facebook.ads.redexgen.X.7y
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.C9P
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(KN kn) {
                this.A00.A0Z();
            }
        };
        this.A07 = new PY(this);
        this.A03 = new PA(this);
        this.A04 = new P9(this);
        this.A05 = new OT(this);
        this.A02 = new OF(this);
        this.A06 = new OE(this);
        this.A09 = new C0798Nw(this);
        this.A0A = new C0779Nd(this);
        this.A08 = new C0839Pn(this);
        this.A0C = new AbstractC0712Kk() { // from class: com.facebook.ads.redexgen.X.81
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.facebook.ads.redexgen.X.C9P
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final void A03(C0716Ko c0716Ko) {
                C7x c7x = this.A00;
                c7x.A00 = c7x.A0B.getDuration();
            }
        };
        this.A01 = false;
        this.A0B = c0840Po;
        this.A0B.getEventBus().A03(this.A0D, this.A05, this.A07, this.A04, this.A03, this.A02, this.A06, this.A09, this.A0A, this.A08);
    }

    public final void A0g() {
        this.A0B.getStateHandler().post(new C0828Pc(this));
    }
}
