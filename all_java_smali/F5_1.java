package com.facebook.ads.redexgen.X;

import com.google.android.exoplayer2.DefaultRenderersFactory;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class F5 extends TI<C1246cM> {
    public static String[] A00 = {"ByMq6MLqhjUJsdWB3RBIp", "zuOr3", "msyHKBX3wHVeYE5obxbctQprcgEzI02t", "I3sOgeRwcNYGF4oixOV5Q17", "dcB", "ibtCqc8qysdz0E5AMIDmPhuL1XZA", "mNtKCg4kzaH6sXUtb2oDuqx2", "ObFvkEusatMYzjWaq72f4FkWXHrQjerH"};

    public F5(C1246cM c1246cM) {
        super(c1246cM);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0722Kv
    public final void A06() {
        C1246cM c1246cMA07 = A07();
        if (c1246cMA07 == null) {
            return;
        }
        XT xt = c1246cMA07.A08;
        String[] strArr = A00;
        if (strArr[3].length() == strArr[4].length()) {
            throw new RuntimeException();
        }
        A00[5] = "SiVLKh";
        if (MM.A02(xt)) {
            c1246cMA07.A07();
        } else {
            c1246cMA07.A05.postDelayed(c1246cMA07.A0C, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
    }
}
