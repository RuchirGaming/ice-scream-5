package com.facebook.ads.redexgen.X;

import android.util.AttributeSet;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public abstract class AbstractC0761Mk extends RelativeLayout implements InterfaceC0836Pk {

    @Nullable
    public C0840Po A00;

    public AbstractC0761Mk(XT xt) {
        super(xt);
    }

    public AbstractC0761Mk(XT xt, AttributeSet attributeSet, int i) {
        super(xt, attributeSet, i);
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
    }

    public void A07() {
    }

    public void A08() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0836Pk
    public final void A8f(C0840Po c0840Po) {
        this.A00 = c0840Po;
        A07();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0836Pk
    public final void AF4(C0840Po c0840Po) {
        A08();
        this.A00 = null;
    }

    @Nullable
    public C0840Po getVideoView() {
        return this.A00;
    }
}
