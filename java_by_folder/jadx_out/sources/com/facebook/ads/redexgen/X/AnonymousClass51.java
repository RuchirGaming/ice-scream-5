package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.51, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class AnonymousClass51 implements View.OnLongClickListener {
    public final /* synthetic */ AnonymousClass52 A00;

    public AnonymousClass51(AnonymousClass52 anonymousClass52) {
        this.A00 = anonymousClass52;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (this.A00.A0B != null && this.A00.A06 != null) {
            this.A00.A0B.setBounds(0, 0, this.A00.A06.getWidth(), this.A00.A06.getHeight());
            this.A00.A0B.A0D(!this.A00.A0B.A0E());
        }
        return true;
    }
}
