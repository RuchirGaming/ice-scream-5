package com.facebook.ads.redexgen.X;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.RequiresApi;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0785Nj extends WebViewClient {
    public final /* synthetic */ AbstractC0786Nk A00;

    public C0785Nj(AbstractC0786Nk abstractC0786Nk) {
        this.A00 = abstractC0786Nk;
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 26)
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        AbstractC0786Nk.A02(C04218m.A2T);
        return true;
    }
}
