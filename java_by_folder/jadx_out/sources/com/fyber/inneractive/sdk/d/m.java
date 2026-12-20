package com.fyber.inneractive.sdk.d;

import com.fyber.inneractive.sdk.config.u;
import com.fyber.inneractive.sdk.ui.IAmraidWebViewController;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class m extends g<com.fyber.inneractive.sdk.j.f> {
    public IAmraidWebViewController a;

    @Override // com.fyber.inneractive.sdk.d.g
    public final boolean isVideoAd() {
        return false;
    }

    public m(u uVar, com.fyber.inneractive.sdk.config.a.s sVar) {
        super(uVar, sVar);
    }

    @Override // com.fyber.inneractive.sdk.d.g
    public final void a() {
        IAmraidWebViewController iAmraidWebViewController = this.a;
        if (iAmraidWebViewController != null) {
            iAmraidWebViewController.c();
            this.a = null;
        }
    }

    @Override // com.fyber.inneractive.sdk.d.g
    public final boolean c() {
        IAmraidWebViewController iAmraidWebViewController = this.a;
        return iAmraidWebViewController != null && iAmraidWebViewController.d();
    }

    @Override // com.fyber.inneractive.sdk.d.g
    public final boolean f() {
        if (this.i.h() == null) {
            return false;
        }
        return this.i.h().a().isFullscreenUnit();
    }
}
