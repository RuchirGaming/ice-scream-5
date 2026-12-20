package com.facebook.ads.redexgen.X;

import android.view.MotionEvent;
import android.webkit.WebChromeClient;
import android.webkit.WebViewClient;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class S4 extends AbstractC0786Nk {
    public final /* synthetic */ C0813On A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S4(C0813On c0813On, XT xt) {
        super(xt);
        this.A00 = c0813On;
        getSettings().setAllowFileAccess(true);
        setBackgroundColor(0);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0786Nk
    public final WebChromeClient A0D() {
        return new C0808Oi(this.A00, null);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0786Nk
    public final WebViewClient A0E() {
        return new C0809Oj(this.A00, null);
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.A00.A0B.A06(motionEvent, this, this);
        requestDisallowInterceptTouchEvent(true);
        return super.onTouchEvent(motionEvent);
    }
}
