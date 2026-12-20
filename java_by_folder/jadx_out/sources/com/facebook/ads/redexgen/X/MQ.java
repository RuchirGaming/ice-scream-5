package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class MQ implements View.OnClickListener {
    public final /* synthetic */ C1S A00;
    public final /* synthetic */ C0678Jb A01;
    public final /* synthetic */ MR A02;
    public final /* synthetic */ MU A03;
    public final /* synthetic */ String A04;

    public MQ(MR mr, C0678Jb c0678Jb, MU mu, String str, C1S c1s) {
        this.A02 = mr;
        this.A01 = c0678Jb;
        this.A03 = mu;
        this.A04 = str;
        this.A00 = c1s;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A01.A02(EnumC0677Ja.A0A, null);
            if (C2A.A0P(this.A02.A02.A00(), true)) {
                this.A03.A8a(this.A04, this.A00);
            } else if (!TextUtils.isEmpty(this.A00.A00())) {
                LI.A08(new LI(), this.A02.A02, Uri.parse(this.A00.A00()), this.A04);
            }
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
