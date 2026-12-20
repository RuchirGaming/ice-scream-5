package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.webkit.JavascriptInterface;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0788Nm {
    public static String[] A07 = {"FOFLIt4izaDLaQDOMIXk8qYNT283z5pM", "oiToeohcscvINDKXEsytRf9HFldaqPXB", "4ipPd9h88IiL3d99rWL92oIsRR1k6HBA", "hPx", "0GhefH5NzI2ypbPnqUG75Cq8VmhNX1", "2b6", "snO0JYp8WiAdMwbOevXppfTs6iFhTSIS", "awSLBYFe7Md8cHgboMT9P3Pgh1wlsZGE"};
    public final String A00 = C0788Nm.class.getSimpleName();
    public final WeakReference<AtomicBoolean> A01;
    public final WeakReference<AtomicBoolean> A02;
    public final WeakReference<C0R> A03;
    public final WeakReference<InterfaceC0789Nn> A04;
    public final WeakReference<QZ> A05;
    public final WeakReference<C0907Sd> A06;

    public C0788Nm(C0907Sd c0907Sd, InterfaceC0789Nn interfaceC0789Nn, QZ qz, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, XT xt) {
        this.A06 = new WeakReference<>(c0907Sd);
        this.A04 = new WeakReference<>(interfaceC0789Nn);
        this.A05 = new WeakReference<>(qz);
        this.A01 = new WeakReference<>(atomicBoolean);
        this.A02 = new WeakReference<>(atomicBoolean2);
        this.A03 = new WeakReference<>(xt.A0D());
    }

    private C0R A00() {
        C0R c0r = this.A03.get();
        if (c0r == null) {
            return new C1296dA();
        }
        return c0r;
    }

    @JavascriptInterface
    public void alert(String str) {
        Log.e(this.A00, str);
    }

    @JavascriptInterface
    public String getAnalogInfo() {
        return C0729Le.A01(C04308v.A02());
    }

    @JavascriptInterface
    public void logFunnel(int i, String str) {
        A00().AFG(i, str);
    }

    @JavascriptInterface
    public void onMainAssetLoaded() {
        A00().AFH();
        if (this.A06.get() == null || this.A01.get() == null || this.A02.get() == null) {
            return;
        }
        boolean z = this.A02.get().get();
        String[] strArr = A07;
        if (strArr[4].length() == strArr[5].length()) {
            throw new RuntimeException();
        }
        A07[1] = "xXjDpbk5Vvc7CvrBd08NYXaJ46SIZN7q";
        if (z) {
            this.A01.get().set(true);
            A00().AFI();
            if (this.A06.get().isShown()) {
                A00().AFJ();
                new Handler(Looper.getMainLooper()).post(new C0909Sf(this.A05));
            }
            InterfaceC0789Nn interfaceC0789Nn = this.A04.get();
            if (interfaceC0789Nn != null) {
                new Handler(Looper.getMainLooper()).post(new RunnableC0787Nl(this, interfaceC0789Nn));
            }
        }
    }

    @JavascriptInterface
    public void onPageInitialized() {
        C0907Sd c0907Sd = this.A06.get();
        if (c0907Sd == null || c0907Sd.A06()) {
            A00().AFK(true);
            return;
        }
        InterfaceC0789Nn interfaceC0789Nn = this.A04.get();
        if (interfaceC0789Nn == null) {
            A00().AFK(true);
        } else {
            A00().AFK(false);
            interfaceC0789Nn.ABS();
        }
    }
}
