package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0783Nh extends WebViewClient {
    public static byte[] A03;

    @Nullable
    public WeakReference<InterfaceC0781Nf> A00;
    public final WeakReference<XT> A01;
    public final WeakReference<InterfaceC0780Ne> A02;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 97);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{54, 55, 68, 74, 73, Ascii.SI, 55, 65, 54, 67, SignedBytes.MAX_POWER_OF_TWO, 39, 52, 42, 56, 53, 47, 42, -12, 47, 52, 58, 43, 52, 58, -12, 39, 41, 58, 47, 53, 52, -12, Ascii.FS, Ascii.SI, Ascii.VT, Ascii.GS, 51, SignedBytes.MAX_POWER_OF_TWO, 54, 68, 65, 59, 54, 0, 59, SignedBytes.MAX_POWER_OF_TWO, 70, 55, SignedBytes.MAX_POWER_OF_TWO, 70, 0, 53, 51, 70, 55, 57, 65, 68, 75, 0, Ascii.DC4, 36, 33, 41, 37, 19, Ascii.DC4, Ascii.RS, Ascii.ETB, 17, Ascii.SYN, Ascii.FS, Ascii.CR, Ascii.SYN, Ascii.FS, Ascii.FS, 10, 7, 4, Ascii.ESC, Ascii.SO, 10, Ascii.FS};
    }

    public C0783Nh(WeakReference<InterfaceC0780Ne> weakReference, WeakReference<XT> weakReference2) {
        this.A02 = weakReference;
        this.A01 = weakReference2;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0082 A[Catch: Exception -> 0x00b4, TryCatch #0 {Exception -> 0x00b4, blocks: (B:13:0x002f, B:15:0x0035, B:17:0x0044, B:19:0x0070, B:21:0x007e, B:23:0x0082, B:25:0x0088, B:29:0x0098, B:27:0x008e), top: B:34:0x002f }] */
    private boolean A02(WebView webView, String str) {
        if (this.A01.get() == null) {
            return false;
        }
        if (C0916Sm.A0A && (TextUtils.isEmpty(str) || A00(0, 11, 116).equals(str))) {
            return true;
        }
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        try {
            if (!C0916Sm.A0A) {
                if (!C0916Sm.A0A) {
                }
                return L9.A0B(this.A01.get(), new Intent(A00(11, 26, 101), uri));
            }
            String scheme2 = A00(70, 6, 71);
            if (scheme2.equalsIgnoreCase(scheme)) {
                Intent uri2 = Intent.parseUri(str, 1);
                uri2.addCategory(A00(37, 33, 113));
                uri2.setComponent(null);
                uri2.setSelector(null);
                ResolveInfo info = this.A01.get().getPackageManager().resolveActivity(uri2, 65536);
                if (info != null && L9.A0B(this.A01.get(), uri2)) {
                    webView.goBack();
                    return true;
                }
            } else if ((!C0916Sm.A0A && Lc.A04(str)) || !C0916Sm.A0D.contains(scheme)) {
                return L9.A0B(this.A01.get(), new Intent(A00(11, 26, 101), uri));
            }
        } catch (Exception e) {
            this.A01.get().A06().A8r(A00(76, 8, 68), C04218m.A2P, new C04228n(e));
            this.A01.get().A0D().A86(e.toString());
        }
        return false;
    }

    public final void A03(WeakReference<InterfaceC0781Nf> weakReference) {
        this.A00 = weakReference;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        if (this.A02.get() != null) {
            this.A02.get().ABR(str);
        }
        WeakReference<InterfaceC0781Nf> weakReference = this.A00;
        if (weakReference != null && weakReference.get() != null) {
            this.A00.get().A9y(webView.canGoBack());
            this.A00.get().AAc(webView.canGoForward());
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        if (this.A02.get() != null) {
            this.A02.get().ABT(str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        if (this.A01.get() != null) {
            StringBuilder sb = new StringBuilder();
            String strA00 = A00(0, 0, 27);
            sb.append(strA00);
            sb.append(str);
            this.A01.get().A0D().A83(Lc.A01(i, sb.toString(), strA00 + str2));
        }
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 23)
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        if (this.A01.get() != null) {
            int errorCode = webResourceError.getErrorCode();
            StringBuilder sb = new StringBuilder();
            String strA00 = A00(0, 0, 27);
            sb.append(strA00);
            sb.append((Object) webResourceError.getDescription());
            this.A01.get().A0D().A83(Lc.A01(errorCode, sb.toString(), strA00 + webResourceRequest.getUrl()));
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (this.A01.get() != null) {
            this.A01.get().A0D().A84();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        if (this.A01.get() != null) {
            this.A01.get().A0D().A85();
        }
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 26)
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        AbstractC0786Nk.A02(C04218m.A2Q);
        InterfaceC0780Ne interfaceC0780Ne = this.A02.get();
        if (interfaceC0780Ne != null) {
            interfaceC0780Ne.ABr();
            return true;
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 21)
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return A02(webView, webResourceRequest.getUrl().toString());
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return A02(webView, str);
    }
}
