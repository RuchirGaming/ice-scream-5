package com.facebook.ads.redexgen.X;

import android.os.Build;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2F, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C2F extends C0569Eq {
    public C2F(XT xt) {
        super(xt);
        setCarouselLayoutManager(xt);
    }

    @Nullable
    public C0884Rg getFullscreenCarouselRecyclerViewAdapter() {
        if (getAdapter() instanceof C0884Rg) {
            return (C0884Rg) getAdapter();
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.C0569Eq
    public C1210be getLayoutManager() {
        return (C1210be) super.getLayoutManager();
    }

    private void setCarouselLayoutManager(XT xt) {
        C1210be c1210be = new C1210be(xt, 0, false);
        if (Build.VERSION.SDK_INT >= 24) {
            c1210be.A1V(true);
        }
        super.setLayoutManager(c1210be);
    }

    @Override // com.facebook.ads.redexgen.X.C0569Eq
    public void setLayoutManager(C4M c4m) {
    }
}
