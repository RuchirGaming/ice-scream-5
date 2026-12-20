package com.facebook.ads.redexgen.X;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Canvas;
import android.os.Build;
import android.webkit.ValueCallback;
import android.webkit.WebBackForwardList;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
@TargetApi(19)
public final class C0916Sm extends AbstractC0786Nk {

    @Nullable
    public static ValueCallback A08;
    public static boolean A09;
    public static boolean A0A;
    public static byte[] A0B;
    public static final String A0C;
    public static final Set<String> A0D;
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public C0777Nb A04;
    public InterfaceC0780Ne A05;
    public final XT A06;
    public final C0783Nh A07;

    public static String A05(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 93);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A09() {
        A0B = new byte[]{83, 79, 79, 75, 49, 45, 45, 41, 42};
    }

    static {
        A09();
        A0C = C0916Sm.class.getSimpleName();
        A0D = new HashSet(2);
        A09 = false;
        A0A = false;
        A0D.add(A05(0, 4, 102));
        A0D.add(A05(4, 5, 4));
    }

    public C0916Sm(XT xt, Activity activity, InterfaceC0780Ne interfaceC0780Ne) {
        super(activity, xt);
        this.A02 = -1L;
        this.A00 = -1L;
        this.A03 = -1L;
        this.A01 = -1L;
        this.A05 = interfaceC0780Ne;
        this.A06 = xt;
        setWebChromeClient(A0D());
        this.A07 = A0E();
        setWebViewClient(this.A07);
        A08();
    }

    public C0916Sm(XT xt, InterfaceC0780Ne interfaceC0780Ne) {
        super(xt);
        this.A02 = -1L;
        this.A00 = -1L;
        this.A03 = -1L;
        this.A01 = -1L;
        this.A05 = interfaceC0780Ne;
        this.A06 = xt;
        setWebChromeClient(A0D());
        this.A07 = A0E();
        setWebViewClient(this.A07);
        A08();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.AbstractC0786Nk
    /* JADX INFO: renamed from: A04, reason: merged with bridge method [inline-methods] */
    public final C0783Nh A0E() {
        return new C0783Nh(new WeakReference(this.A05), new WeakReference(this.A06));
    }

    private void A07() {
        if (this.A00 > -1 && this.A03 > -1 && this.A01 > -1) {
            this.A04.A05(false);
        }
    }

    private void A08() {
        A09 = JE.A03(this.A06);
        A0A = JE.A04(this.A06);
        WebSettings settings = getSettings();
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setAllowContentAccess(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setAllowFileAccess(false);
        this.A04 = new C0777Nb(this);
    }

    public static void A0A(int i, int i2, Intent intent) {
        if (A08 != null && i == 1001) {
            if (Build.VERSION.SDK_INT >= 21) {
                A08.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(i2, intent));
            } else {
                A08.onReceiveValue(intent.getData());
            }
            A08 = null;
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0786Nk
    public final WebChromeClient A0D() {
        return new C0782Ng(new WeakReference(this.A06), new WeakReference(this.A05), new WeakReference(this.A04));
    }

    public final void A0F(long j) {
        if (this.A00 < 0) {
            this.A00 = j;
        }
        A07();
    }

    public final void A0G(long j) {
        if (this.A01 < 0) {
            this.A01 = j;
        }
        A07();
    }

    public final void A0H(long j) {
        if (this.A02 < 0) {
            this.A02 = j;
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0786Nk, android.webkit.WebView
    public final void destroy() {
        this.A05 = null;
        C0792Nq.A03(this);
        super.destroy();
    }

    public long getDomContentLoadedMs() {
        return this.A00;
    }

    public String getFirstUrl() {
        WebBackForwardList webBackForwardListCopyBackForwardList = copyBackForwardList();
        if (webBackForwardListCopyBackForwardList.getSize() > 0) {
            return webBackForwardListCopyBackForwardList.getItemAtIndex(0).getUrl();
        }
        return getUrl();
    }

    public long getLoadFinishMs() {
        return this.A01;
    }

    public long getResponseEndMs() {
        return this.A02;
    }

    public long getScrollReadyMs() {
        return this.A03;
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.A03 < 0 && computeVerticalScrollRange() > getHeight()) {
            this.A03 = System.currentTimeMillis();
            A07();
        }
    }

    public void setBrowserNavigationListener(InterfaceC0781Nf interfaceC0781Nf) {
        this.A07.A03(new WeakReference<>(interfaceC0781Nf));
    }
}
