package com.facebook.ads.redexgen.X;

import android.annotation.TargetApi;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.exoplayer2.Format;
import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
@TargetApi(16)
public final class DA implements InterfaceC1019Wo, InterfaceC0462Ab, AZ {
    public static byte[] A0O;
    public static String[] A0P = {"p1p2g9mbI7jG28uS1AIjZaN2DuNLisT4", "5M6TC2sONh3rGys5YKd78dMRKX2wOUqH", "h92WNkWPJTM", "jYXxaa6xf7axcTjhEWPmUH7zZsfwsjgI", "vYDSW5DyAu5jQwnIRgw24Ezub5gSEfu7", "VyMVayVAQGyPc0QthTR0tkMwCD52dsyF", "LU4FXKZXpKPxotYf", "puFnwNxTYtdaaLd9gUGAlTVzIEShK4ZY"};
    public float A00;
    public int A01;
    public int A02;

    @Nullable
    public Surface A03;

    @Nullable
    public SurfaceHolder A04;

    @Nullable
    public TextureView A05;
    public Format A06;
    public Format A07;
    public B0 A08;
    public C0495Bj A09;
    public C0495Bj A0A;
    public FN A0B;
    public List<GK> A0C;
    public boolean A0D;
    public final Handler A0E;
    public final InterfaceC1019Wo A0F;
    public final SurfaceHolderCallbackC1017Wm A0G;
    public final C1015Wk A0H;
    public final CopyOnWriteArraySet<BG> A0I;
    public final CopyOnWriteArraySet<E6> A0J;
    public final CopyOnWriteArraySet<GO> A0K;
    public final CopyOnWriteArraySet<J9> A0L;
    public final CopyOnWriteArraySet<J0> A0M;
    public final InterfaceC1018Wn[] A0N;

    public static String A07(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0O, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 58);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0F() {
        A0O = new byte[]{45, Ascii.ETB, 19, Ascii.SO, Ascii.DC2, Ascii.ESC, 59, 6, 17, 46, Ascii.DC2, Ascii.US, 7, Ascii.ESC, Ascii.FF, 9, 47, 40, 60, 59, 57, 63, Ascii.SO, 63, 34, 46, 47, 40, 63, Ascii.SYN, 51, 41, 46, 63, 52, 63, 40, 122, 59, 54, 40, 63, 59, 62, 35, 122, 47, 52, 41, 63, 46, 122, 53, 40, 122, 40, 63, 42, 54, 59, 57, 63, 62, 116};
    }

    static {
        A0F();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.C9 != com.facebook.ads.internal.exoplayer2.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.drm.FrameworkMediaCrypto> */
    public DA(InterfaceC0470Aj interfaceC0470Aj, HG hg, AO ao, @Nullable C9<WT> c9) {
        this(interfaceC0470Aj, hg, ao, c9, new C0475Ap());
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.C9 != com.facebook.ads.internal.exoplayer2.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.drm.FrameworkMediaCrypto> */
    public DA(InterfaceC0470Aj interfaceC0470Aj, HG hg, AO ao, @Nullable C9<WT> c9, C0475Ap c0475Ap) {
        this(interfaceC0470Aj, hg, ao, c9, c0475Ap, I9.A00);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.C9 != com.facebook.ads.internal.exoplayer2.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.drm.FrameworkMediaCrypto> */
    public DA(InterfaceC0470Aj interfaceC0470Aj, HG hg, AO ao, @Nullable C9<WT> c9, C0475Ap c0475Ap, I9 i9) {
        this.A0G = new SurfaceHolderCallbackC1017Wm(this);
        this.A0M = new CopyOnWriteArraySet<>();
        this.A0K = new CopyOnWriteArraySet<>();
        this.A0J = new CopyOnWriteArraySet<>();
        this.A0L = new CopyOnWriteArraySet<>();
        this.A0I = new CopyOnWriteArraySet<>();
        this.A0E = new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper());
        Handler handler = this.A0E;
        SurfaceHolderCallbackC1017Wm surfaceHolderCallbackC1017Wm = this.A0G;
        this.A0N = interfaceC0470Aj.A4P(handler, surfaceHolderCallbackC1017Wm, surfaceHolderCallbackC1017Wm, surfaceHolderCallbackC1017Wm, surfaceHolderCallbackC1017Wm, c9);
        this.A00 = 1.0f;
        this.A01 = 0;
        this.A08 = B0.A04;
        this.A02 = 1;
        this.A0C = Collections.emptyList();
        this.A0F = A02(this.A0N, hg, ao, i9);
        this.A0H = c0475Ap.A00(this.A0F, i9);
        A3D(this.A0H);
        this.A0L.add(this.A0H);
        this.A0I.add(this.A0H);
        A0I(this.A0H);
        if (c9 instanceof WV) {
            ((WV) c9).A04(this.A0E, this.A0H);
        }
    }

    private final InterfaceC1019Wo A02(InterfaceC1018Wn[] interfaceC1018WnArr, HG hg, AO ao, I9 i9) {
        return new DU(interfaceC1018WnArr, hg, ao, i9);
    }

    private void A0E() {
        TextureView textureView = this.A05;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.A0G) {
                Log.w(A07(0, 15, 68), A07(15, 49, 96));
            } else {
                this.A05.setSurfaceTextureListener(null);
            }
            this.A05 = null;
        }
        SurfaceHolder surfaceHolder = this.A04;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.A0G);
            this.A04 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0G(@Nullable Surface surface, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (InterfaceC1018Wn interfaceC1018Wn : this.A0N) {
            int iA7b = interfaceC1018Wn.A7b();
            String[] strArr = A0P;
            if (strArr[5].charAt(24) == strArr[4].charAt(24)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0P;
            strArr2[6] = "VrJ3McZcw7cn2zeT";
            strArr2[0] = "MNepmlV8OvsHi61EfIBswCx5NcPOIPrl";
            if (iA7b == 2) {
                arrayList.add(this.A0F.A4J(interfaceC1018Wn).A06(1).A07(surface).A05());
            }
        }
        Surface surface2 = this.A03;
        if (surface2 != null && surface2 != surface) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((C0466Af) it.next()).A0C();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            if (this.A0D) {
                this.A03.release();
            }
        }
        this.A03 = surface;
        if (A0P[7].charAt(22) != 'V') {
            throw new RuntimeException();
        }
        String[] strArr3 = A0P;
        strArr3[5] = "BcNzrhvciYYCifYD3J0kGNpt4Q56t2ws";
        strArr3[4] = "LBzJc3KMaCoazXjGhEegCXyOf3paMmXp";
        this.A0D = z;
    }

    private final void A0I(E6 e6) {
        this.A0J.add(e6);
    }

    public final int A0J() {
        return this.A01;
    }

    public final Format A0K() {
        return this.A06;
    }

    @Nullable
    public final Format A0L() {
        return this.A07;
    }

    public final void A0M() {
        AEs(false);
    }

    public final void A0N(float f) {
        this.A00 = f;
        for (InterfaceC1018Wn interfaceC1018Wn : this.A0N) {
            String[] strArr = A0P;
            if (strArr[5].charAt(24) == strArr[4].charAt(24)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0P;
            strArr2[6] = "TZ1OBcEbhXggSiRE";
            strArr2[0] = "o47SCfAcsD46THYYRPii4HELThPbmwG8";
            if (interfaceC1018Wn.A7b() == 1) {
                this.A0F.A4J(interfaceC1018Wn).A06(2).A07(Float.valueOf(f)).A05();
            }
        }
    }

    public final void A0O(@Nullable Surface surface) {
        A0E();
        A0G(surface, false);
    }

    public final void A0P(FN fn) {
        ACz(fn, true, true);
    }

    public final void A0Q(J0 j0) {
        this.A0M.add(j0);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final void A3D(AX ax) {
        this.A0F.A3D(ax);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1019Wo
    public final C0466Af A4J(InterfaceC0465Ae interfaceC0465Ae) {
        return this.A0F.A4J(interfaceC0465Ae);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final int A5o() {
        return this.A0F.A5o();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final long A5p() {
        return this.A0F.A5p();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final long A66() {
        return this.A0F.A66();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final int A68() {
        return this.A0F.A68();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final int A69() {
        return this.A0F.A69();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final long A6B() {
        return this.A0F.A6B();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final AbstractC0474Ao A6D() {
        return this.A0F.A6D();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final int A6E() {
        return this.A0F.A6E();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final long A6N() {
        return this.A0F.A6N();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final boolean A77() {
        return this.A0F.A77();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1019Wo
    public final void ACz(FN fn, boolean z, boolean z2) {
        FN fn2 = this.A0B;
        if (fn2 != fn) {
            if (fn2 != null) {
                fn2.ADb(this.A0H);
                this.A0H.A07();
            }
            fn.A3B(this.A0E, this.A0H);
            this.A0B = fn;
        }
        this.A0F.ACz(fn, z, z2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final void ADS() {
        this.A0F.ADS();
        A0E();
        Surface surface = this.A03;
        if (surface != null) {
            if (this.A0D) {
                surface.release();
            }
            this.A03 = null;
        }
        FN fn = this.A0B;
        if (fn != null) {
            fn.ADb(this.A0H);
        }
        this.A0C = Collections.emptyList();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final void AEB(long j) {
        this.A0H.A06();
        this.A0F.AEB(j);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final void AEC() {
        this.A0H.A06();
        this.A0F.AEC();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final void AES(boolean z) {
        this.A0F.AES(z);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final void AEs(boolean z) {
        this.A0F.AEs(z);
        FN fn = this.A0B;
        if (fn != null) {
            fn.ADb(this.A0H);
            this.A0B = null;
            this.A0H.A07();
        }
        this.A0C = Collections.emptyList();
        String[] strArr = A0P;
        if (strArr[6].length() == strArr[0].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0P;
        strArr2[5] = "8NqoZsSfBCZ1v43okD4Pix8d8oY1Moxp";
        strArr2[4] = "VfYOa1CKuZhM9jsFhHY6jw4UB0OoLmrV";
    }
}
