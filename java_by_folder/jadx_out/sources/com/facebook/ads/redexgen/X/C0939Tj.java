package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.facebook.ads.AdSettings;
import com.facebook.ads.ExtraHints;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.NativeAdListener;
import com.facebook.ads.NativeBannerAd;
import com.facebook.ads.internal.api.AdNativeComponentView;
import com.facebook.ads.internal.api.NativeAdBaseApi;
import com.facebook.ads.internal.api.NativeAdImageApi;
import com.facebook.ads.internal.context.Repairable;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.proguard.annotations.DoNotStrip;
import com.google.common.base.Ascii;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.lang.ref.WeakReference;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0939Tj implements com.facebook.ads.Ad, NativeAdBaseApi, Repairable, InterfaceC0702Jz {
    public static C7J A0j;
    public static byte[] A0k;
    public static String[] A0l = {"Bl7Z7O36thNMsAQG86cT5hXAswukL2TU", "w0l3kgVUfrf8f1EzcfbBJ9JqF1JIQyF1", "3FYeVZ4P9Hva0brxRfDXnSutu97odoaf", "TkemScCQ72wM3yeu7V5OcaIZTlgQuG0T", "aV5nfdXEnoj7uvLi", "brDFWAS69jf159nGVdOYVvf", "WGIwYSb5Wjcv", "W7skGFSknqdZoaqu210O1mF"};
    public static final String A0m;
    public static final WeakHashMap<View, WeakReference<C0939Tj>> A0n;
    public long A00;

    @Nullable
    public Drawable A01;
    public View.OnTouchListener A02;

    @Nullable
    public View A03;

    @Nullable
    public View A04;
    public View A05;

    @Nullable
    public View A06;

    @Nullable
    public NativeAdLayout A07;
    public EnumC02370z A08;

    @Nullable
    public C1275cp A09;
    public F6 A0A;

    @Nullable
    public C1246cM A0B;

    @Nullable
    public C7O A0C;
    public XT A0D;

    @Nullable
    public AnonymousClass95 A0E;
    public EnumC0688Jl A0F;
    public ViewOnClickListenerC0941Tl A0G;

    @Nullable
    public InterfaceC0938Ti A0H;
    public C0696Jt A0I;
    public EnumC0697Ju A0J;
    public K9 A0K;
    public C0771Mv A0L;

    @Nullable
    public C0794Ns A0M;

    @Nullable
    public PM A0N;

    @Nullable
    @DoNotStrip
    public QY A0O;

    @Nullable
    @DoNotStrip
    public QY A0P;

    @Nullable
    public QZ A0Q;
    public QZ A0R;
    public String A0S;

    @Nullable
    public String A0T;
    public WeakReference<C1193bM> A0U;
    public WeakReference<QY> A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;

    @Nullable
    public C1284cy A0a;
    public final C7J A0b;
    public final InterfaceC0693Jq A0c;
    public final K1 A0d;
    public final C0750Lz A0e;
    public final String A0f;
    public final String A0g;
    public final List<View> A0h;
    public volatile boolean A0i;

    public static String A0T(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0k, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 40);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0a() {
        A0k = new byte[]{92, 97, 97, 93, 91, 91, 96, 89, -87, -87, -85, -86, -86, -87, -42, -90, -72, -75, -79, -26, -27, -77, -77, -79, -25, 10, -58, Ascii.DC4, Ascii.NAK, Ascii.SUB, -58, Ascii.DC2, Ascii.NAK, 7, 10, Ascii.VT, 10, 125, -96, -112, -95, -87, -84, -88, -99, -80, -95, 92, 99, 97, -81, 99, 92, -91, -81, 92, -86, -85, -80, 92, -99, 92, -86, -99, -80, -91, -78, -95, 92, -99, -96, -62, -66, -67, -15, -32, -27, -31, -22, -33, -31, -54, -31, -16, -13, -21, -18, -25, -105, -78, -70, -67, -74, -75, 113, -59, -64, 113, -67, -64, -78, -75, 113, -98, -74, -75, -70, -78, 127, -83, -56, -48, -45, -52, -53, -121, -37, -42, -121, -42, -55, -37, -56, -48, -43, -121, -37, -52, -44, -41, -45, -56, -37, -52, -121, -80, -85, -121, -51, -39, -42, -44, -121, -55, -48, -53, -121, -41, -56, -32, -45, -42, -56, -53, -121, -114, -116, -38, -114, -93, -56, -50, -65, -52, -56, -69, -58, 122, -65, -52, -52, -55, -52, -120, 100, -79, -42, -34, -55, -44, -47, -52, -120, -37, -51, -36, -120, -41, -50, -120, -53, -44, -47, -53, -45, -55, -54, -44, -51, -120, -34, -47, -51, -33, -37, -43, -19, -20, -15, -23, -34, -15, -19, -1, -88, -18, -9, -6, -88, -15, -21, -9, -10, -88, -15, -5, -88, -15, -5, -88, -11, -15, -5, -5, -15, -10, -17, -74, -73, -49, -50, -45, -53, -64, -45, -49, -31, -118, -45, -35, -118, -41, -45, -35, -35, -45, -40, -47, -104, -71, -31, -33, -32, -116, -36, -34, -37, -30, -43, -48, -47, -116, -51, -116, -62, -43, -47, -29, -116, -97, -78, -89, -76, -93, 94, 127, -94, 94, -75, -97, -79, 94, -97, -86, -80, -93, -97, -94, -73, 94, -80, -93, -91, -89, -79, -78, -93, -80, -93, -94, 94, -75, -89, -78, -90, 94, -97, 94, -108, -89, -93, -75, 108, 94, 127, -77, -78, -83, 94, -77, -84, -80, -93, -91, -89, -79, -78, -93, -80, -89, -84, -91, 94, -97, -84, -94, 94, -82, -80, -83, -95, -93, -93, -94, -89, -84, -91, 108, -49, -30, -11, -22, -9, -26, -95, -30, -27, -95, -27, -26, -12, -11, -13, -16, -6, -26, -27, -115, -96, -77, -88, -75, -92, 95, -96, -93, 95, -85, -82, -96, -93, 95, -79, -92, -80, -76, -92, -78, -77, -92, -93, -32, -13, -17, 1, -86, -21, -10, -4, -17, -21, -18, 3, -86, -4, -17, -15, -13, -3, -2, -17, -4, -17, -18, -86, 1, -13, -2, -14, -86, -21, -86, -40, -21, -2, -13, 0, -17, -53, -18, -72, -86, -53, -1, -2, -7, -86, -1, -8, -4, -17, -15, -13, -3, -2, -17, -4, -13, -8, -15, -86, -21, -8, -18, -86, -6, -4, -7, -19, -17, -17, -18, -13, -8, -15, -72, -115, -96, -100, -82, 87, -91, -90, -85, 87, -87, -100, -98, -96, -86, -85, -100, -87, -100, -101, 87, -82, -96, -85, -97, 87, -85, -97, -96, -86, 87, -123, -104, -85, -96, -83, -100, 120, -101, -47, -44, -112, -35, -43, -44, -39, -47, -112, -28, -23, -32, -43, -112, -39, -29, -112, -34, -33, -28, -112, -29, -27, -32, -32, -33, -30, -28, -43, -44, -98, -104, -101, -106, -85, -87, -104, -91, -86, -93, -104, -85, -96, -90, -91, -116, -113, -95, -112, -99, -97, -108, -98, -112, -99, -118, -103, -116, -104, -112, -112, -97, -104, -104, -91, -102, -81, -2, -4, 7, 7, -6, Ascii.SI, 10, -6, -4, -2, Ascii.SI, 4, 10, 9, -27, -26, -12, -11, -13, -16, -6, -63, -66, -70, -67, -59, -62, -57, -66, -63, -66, -61, -64, -76, -71, -70, -56, -72, -57, -66, -59, -55, -66, -60, -61, 4, 7, -7, -4, -39, -4, -86, -83, -97, -94, 127, -94, 102, 103, 94, -95, -97, -86, -86, -93, -94, 94, -85, -83, -80, -93, 94, -78, -90, -97, -84, 94, -83, -84, -95, -93, -52, -65, -46, -57, -44, -61, -71, -86, -66, -68, -82, -88, -67, -69, -86, -73, -68, -75, -86, -67, -78, -72, -73, -87, -91, -102, -78, -104, -83, -85, -102, -89, -84, -91, -102, -83, -94, -88, -89, -90, -88, -91, -93, -91, -86, -101, -102, -107, -86, -88, -105, -92, -87, -94, -105, -86, -97, -91, -92, -23, -27, -39, -33, -41, -30, -43, -39, -27, -28, -22, -37, -18, -22, -41, -44, -45, -46, -41, -45, -42, -55, -56, -61, -40, -42, -59, -46, -41, -48, -59, -40, -51, -45, -46};
    }

    static {
        A0a();
        A0m = C0939Tj.class.getSimpleName();
        A0n = new WeakHashMap<>();
    }

    public C0939Tj(Context context, String str, InterfaceC0693Jq interfaceC0693Jq, boolean z) {
        this.A0g = UUID.randomUUID().toString();
        this.A0K = K9.A05;
        this.A0U = new WeakReference<>(null);
        this.A0h = new ArrayList();
        this.A0e = new C0750Lz();
        this.A0Z = false;
        this.A0Y = false;
        this.A0F = EnumC0688Jl.A04;
        this.A08 = EnumC02370z.A03;
        this.A00 = -1L;
        if (!z) {
            this.A0D = AnonymousClass59.A04(context);
        } else {
            this.A0D = AnonymousClass59.A02(context);
        }
        this.A0D.A0G(this);
        this.A0f = str;
        this.A0c = interfaceC0693Jq;
        C7J c7j = A0j;
        if (c7j != null) {
            this.A0b = c7j;
        } else {
            this.A0b = new C7J(this.A0D);
        }
        this.A05 = new View(context);
        this.A0d = new K1(this.A0D, this);
    }

    public C0939Tj(C0939Tj c0939Tj) {
        this((Context) c0939Tj.A0D, (String) null, c0939Tj.A0c, true);
        this.A0E = c0939Tj.A0E;
        this.A0a = c0939Tj.A0a;
        this.A0B = c0939Tj.A0B;
        this.A0i = true;
        this.A05 = new View(this.A0D);
    }

    public C0939Tj(XT xt, C1284cy c1284cy, @Nullable AnonymousClass95 anonymousClass95, InterfaceC0693Jq interfaceC0693Jq) {
        this((Context) xt, (String) null, interfaceC0693Jq, true);
        this.A0a = c1284cy;
        this.A0E = anonymousClass95;
        this.A0i = true;
        this.A05 = new View(xt);
    }

    public C0939Tj(XT xt, C1284cy c1284cy, @Nullable AnonymousClass95 anonymousClass95, InterfaceC0693Jq interfaceC0693Jq, @Nullable C1246cM c1246cM) {
        this(xt, c1284cy, anonymousClass95, interfaceC0693Jq);
        this.A0B = c1246cM;
    }

    private int A00() {
        AnonymousClass95 anonymousClass95 = this.A0E;
        if (anonymousClass95 != null) {
            return anonymousClass95.A04();
        }
        F6 f6 = this.A0A;
        if (f6 == null || f6.A0D() == null) {
            return 1;
        }
        return this.A0A.A0D().A04();
    }

    private int A01() {
        AnonymousClass95 anonymousClass95 = this.A0E;
        if (anonymousClass95 != null) {
            return anonymousClass95.A07();
        }
        C1284cy c1284cy = this.A0a;
        if (c1284cy != null) {
            int iA0G = c1284cy.A0G();
            String[] strArr = A0l;
            if (strArr[1].charAt(16) == strArr[3].charAt(16)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0l;
            strArr2[7] = "EUscbuPuA5cZxxPx7y6ncGc";
            strArr2[5] = "07NrZ6juCFttxvE5hiFlF8c";
            return iA0G;
        }
        F6 f6 = this.A0A;
        if (f6 != null && f6.A0D() != null) {
            return this.A0A.A0D().A07();
        }
        return 0;
    }

    private int A02() {
        AnonymousClass95 anonymousClass95 = this.A0E;
        if (anonymousClass95 != null) {
            return anonymousClass95.A08();
        }
        C1284cy c1284cy = this.A0a;
        if (c1284cy != null) {
            int iA0H = c1284cy.A0H();
            String[] strArr = A0l;
            if (strArr[0].charAt(5) == strArr[2].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0l;
            strArr2[1] = "wlXrbCoONy6aNPfJSLZ4JGG9g8lWOQWJ";
            strArr2[3] = "zMDzXw8vWIk5v34E7N5RdIcOKoPIh5je";
            return iA0H;
        }
        F6 f6 = this.A0A;
        String[] strArr3 = A0l;
        if (strArr3[4].length() != strArr3[6].length()) {
            String[] strArr4 = A0l;
            strArr4[7] = "IJhE7OuQr9AUmHg0gZAU0NE";
            strArr4[5] = "Tpbr9nnLmrgR8Cas3OKWnYo";
            if (f6 == null) {
                return 1000;
            }
        } else {
            String[] strArr5 = A0l;
            strArr5[0] = "x7i9CQzVOJPdqJX1dHOWNRL80PPtBuUS";
            strArr5[2] = "xh5QtfSCbDAINUU48h4MV8p0ljd4aaCa";
            if (f6 == null) {
                return 1000;
            }
        }
        if (f6.A0D() != null) {
            return this.A0A.A0D().A08();
        }
        return 1000;
    }

    private int A03() {
        AnonymousClass95 anonymousClass95 = this.A0E;
        if (anonymousClass95 != null) {
            return anonymousClass95.A09();
        }
        F6 f6 = this.A0A;
        if (f6 == null || f6.A0D() == null) {
            return 0;
        }
        return this.A0A.A0D().A09();
    }

    public static Drawable A05(XT xt, Bitmap bitmap, boolean z, @Nullable String str) {
        BitmapDrawable bitmapDrawableA00;
        BitmapDrawable bitmapDrawable = new BitmapDrawable(xt.getResources(), bitmap);
        return (!z || (bitmapDrawableA00 = PL.A00(xt, str)) == null) ? bitmapDrawable : new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawableA00});
    }

    public static NativeAdBase A0A(Context context, String str, String str2) throws K4 {
        K9 k9A00 = KE.A00(str2);
        if (k9A00 != null) {
            K9 k9 = K9.A04;
            String[] strArr = A0l;
            if (strArr[7].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0l;
            strArr2[0] = "9sjWaS9CbZxjWOFrlYfgckD2h0ahWze6";
            strArr2[2] = "CgLfFBC4KJYZcdRIWMiGUMQeYT9XpqO1";
            if (k9A00 == k9) {
                return new NativeBannerAd(context, str);
            }
            if (k9A00 == K9.A05) {
                return new NativeAd(context, str);
            }
            throw new K4(AdErrorType.BID_PAYLOAD_ERROR, String.format(Locale.US, A0T(37, 34, 20), k9A00));
        }
        throw new K4(AdErrorType.BID_PAYLOAD_ERROR, String.format(Locale.US, A0T(109, 50, 63), str2));
    }

    @Nullable
    private final C1284cy A0C() {
        C1284cy c1284cy = this.A0a;
        if (c1284cy != null && c1284cy.A0h()) {
            return c1284cy;
        }
        return null;
    }

    public static InterfaceC0693Jq A0I() {
        return new C0942Tm();
    }

    public static C0939Tj A0J(NativeAdBaseApi nativeAdBaseApi) {
        if (nativeAdBaseApi instanceof Proxy) {
            return (C0939Tj) ((C03344t) Proxy.getInvocationHandler(nativeAdBaseApi)).A04();
        }
        return (C0939Tj) nativeAdBaseApi;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    /* JADX INFO: renamed from: A0K, reason: merged with bridge method [inline-methods] */
    public final C0694Jr getAdChoicesIcon() {
        if (!isAdLoaded()) {
            return null;
        }
        return this.A0a.A0J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    /* JADX INFO: renamed from: A0M, reason: merged with bridge method [inline-methods] */
    public final C0695Js getAdStarRating() {
        if (!isAdLoaded()) {
            return null;
        }
        return this.A0a.A0M();
    }

    private AdPlacementType A0P() {
        if (this.A0K == K9.A05) {
            return AdPlacementType.NATIVE;
        }
        return AdPlacementType.NATIVE_BANNER;
    }

    private void A0W() {
        for (View view : this.A0h) {
            view.setOnClickListener(null);
            view.setOnTouchListener(null);
            view.setOnLongClickListener(null);
        }
        this.A0h.clear();
    }

    private void A0X() {
        if (!TextUtils.isEmpty(getAdChoicesLinkUrl())) {
            LI.A08(new LI(), this.A0D, Uri.parse(getAdChoicesLinkUrl()), A19());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0Y() {
        this.A0e.A05();
        this.A0d.A05();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0Z() {
        QZ qz = this.A0Q;
        if (qz != null) {
            qz.A0V();
            this.A0D.A0D().A9U();
            this.A0Q = null;
        }
    }

    public static void A0b(@Nullable Drawable drawable, ImageView imageView) {
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            imageView.setBackground(null);
        } else {
            imageView.setBackgroundDrawable(null);
        }
    }

    private void A0c(View view, View view2, List<View> list, boolean z) {
        InterfaceC0938Ti interfaceC0938Ti;
        if (!A0p()) {
            this.A0D.A0D().ADR();
        }
        if (view == null) {
            String strA0T = A0T(259, 19, 68);
            if (!A0p()) {
                this.A0D.A0D().ADQ(strA0T);
            }
            throw new IllegalArgumentException(strA0T);
        }
        if (list == null || list.size() == 0) {
            String strA0T2 = A0T(175, 30, 64);
            if (!A0p()) {
                this.A0D.A0D().ADQ(strA0T2);
            }
            throw new IllegalArgumentException(strA0T2);
        }
        C1284cy c1284cyA0C = A0C();
        if (c1284cyA0C == null) {
            String strA0T3 = A0T(24, 13, 126);
            if (!A0p()) {
                this.A0D.A0D().ADQ(strA0T3);
            }
            Log.e(A0m, strA0T3);
            K3 k3 = new K3(AdErrorType.NATIVE_AD_IS_NOT_LOADED, strA0T3);
            A10().A0D().A2a(C0749Ly.A01(this.A00), k3.A03().getErrorCode(), k3.A04());
            if (JD.A1n(this.A0D) && (interfaceC0938Ti = this.A0H) != null) {
                interfaceC0938Ti.AAW(k3);
                return;
            }
            return;
        }
        String str = this.A0T;
        boolean z2 = view instanceof FrameLayout;
        String[] strArr = A0l;
        if (strArr[7].length() != strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0l;
        strArr2[0] = "EctJGKY0XxsuqG0UQd3u1zsk6i1LiKEB";
        strArr2[2] = "xfmrtxxFdZMJNwdY4ICwqytBKlocc6OO";
        if (z2 && str != null) {
            A0d((FrameLayout) view, str);
        }
        NativeAdLayout nativeAdLayout = this.A07;
        if (nativeAdLayout != null) {
            ((C1178b7) nativeAdLayout.getNativeAdLayoutApi()).A02();
        }
        C1193bM c1193bM = this.A0U.get();
        if (c1193bM != null && c1284cyA0C.A0A() == 1) {
            c1193bM.A03(MD.AN_INFO_ICON);
        }
        if (view2 == null) {
            if (this.A0K == K9.A05) {
                AdErrorType adErrorType = AdErrorType.NO_MEDIAVIEW_IN_NATIVEAD;
                String strA0T4 = A0T(238, 21, 66);
                K3 k4 = new K3(adErrorType, strA0T4);
                A10().A0D().A2a(C0749Ly.A01(this.A00), k4.A03().getErrorCode(), k4.A04());
                InterfaceC0938Ti interfaceC0938Ti2 = this.A0H;
                if (interfaceC0938Ti2 != null) {
                    interfaceC0938Ti2.AAW(k4);
                }
                if (AdInternalSettings.isDebugBuild()) {
                    Log.e(A0m, strA0T4);
                    return;
                }
                return;
            }
            AdErrorType adErrorType2 = AdErrorType.NO_MEDIAVIEW_IN_NATIVEBANNERAD;
            String strA0T5 = A0T(205, 33, 96);
            K3 k5 = new K3(adErrorType2, strA0T5);
            A10().A0D().A2a(C0749Ly.A01(this.A00), k5.A03().getErrorCode(), k5.A04());
            InterfaceC0938Ti interfaceC0938Ti3 = this.A0H;
            if (interfaceC0938Ti3 != null) {
                interfaceC0938Ti3.AAW(k5);
            }
            if (!AdInternalSettings.isDebugBuild()) {
                return;
            }
            Log.e(A0m, strA0T5);
            return;
        }
        boolean z3 = (view2 instanceof AdNativeComponentView) && ((AdNativeComponentView) view2).getAdContentsView() != null;
        boolean z4 = z && (view2 instanceof ImageView);
        if (!z3 && !z4) {
            if (this.A0H != null) {
                K3 k6 = new K3(AdErrorType.UNSUPPORTED_AD_ASSET_NATIVEAD, A0T(IronSourceConstants.INIT_COMPLETE, 31, 72));
                A10().A0D().A2a(C0749Ly.A01(this.A00), k6.A03().getErrorCode(), k6.A04());
                this.A0H.AAW(k6);
                return;
            }
            return;
        }
        if (this.A04 != null) {
            Log.w(A0m, A0T(278, 80, 22));
            String[] strArr3 = A0l;
            if (strArr3[7].length() != strArr3[5].length()) {
                throw new RuntimeException();
            }
            String[] strArr4 = A0l;
            strArr4[7] = "Yitqb4l5O5wHhToyiUZG328";
            strArr4[5] = "n4uNZUYEyoiQJdMJgH58rRy";
            unregisterView();
        }
        boolean nativeAdBannerViewIsImageView = A0n.containsKey(view);
        if (nativeAdBannerViewIsImageView && A0n.get(view).get() != null) {
            Log.w(A0m, A0T(401, 75, 98));
            A0n.get(view).get().unregisterView();
        }
        this.A0G = new ViewOnClickListenerC0941Tl(this, this.A0D, null);
        this.A04 = view;
        this.A06 = view2;
        boolean nativeAdBannerViewIsImageView2 = view instanceof ViewGroup;
        if (nativeAdBannerViewIsImageView2) {
            this.A0L = new C0771Mv(this.A0D, new C0945Tp(this));
            ((ViewGroup) view).addView(this.A0L);
        }
        boolean nativeAdBannerViewIsImageView3 = c1284cyA0C.A0i();
        if (nativeAdBannerViewIsImageView3) {
            this.A0O = new C0944To(this);
            this.A0Q = new QZ(view, 1, new WeakReference(this.A0O), this.A0D);
            this.A0Q.A0Y(false);
            this.A0Q.A0X(c1284cyA0C.A0D());
            this.A0Q.A0U();
            this.A0D.A0D().A9T();
        }
        ArrayList arrayList = new ArrayList(list);
        View view3 = this.A05;
        if (view3 != null) {
            arrayList.add(view3);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            A1J((View) it.next());
        }
        int iA00 = A00();
        this.A0P = new C0943Tn(this, view2, z4, c1284cyA0C);
        if (view2 instanceof AdNativeComponentView) {
            this.A03 = ((AdNativeComponentView) view2).getAdContentsView();
        } else {
            this.A03 = view2;
        }
        if (JD.A1E(this.A0D)) {
            String clientToken = A19();
            InterfaceC0682Jf interfaceC0682JfA09 = A10().A09();
            View view4 = this.A03;
            if (clientToken == null) {
                clientToken = A0T(0, 0, 21);
            }
            interfaceC0682JfA09.AFD(view4, clientToken, this.A03 instanceof C0833Ph, true);
        }
        this.A0R = new QZ(this.A03, iA00, A03(), true, new WeakReference(this.A0P), this.A0D);
        this.A0R.A0Y(!A0p());
        QZ qz = this.A0R;
        int viewabilityThreshold = A01();
        qz.A0W(viewabilityThreshold);
        QZ qz2 = this.A0R;
        int viewabilityThreshold2 = A02();
        qz2.A0X(viewabilityThreshold2);
        View view5 = this.A03;
        if (view5 instanceof C0784Ni) {
            ((C0784Ni) view5).A06(this.A0R);
        }
        this.A09 = new C1275cp(this.A0D, new C0940Tk(this, null), this.A0R, this.A0a);
        this.A09.A0D(arrayList);
        A0n.put(view, new WeakReference<>(this));
        if (Build.VERSION.SDK_INT >= 18 && JD.A0u(this.A0D)) {
            this.A0M = new C0794Ns();
            this.A0M.A0C(this.A0f);
            this.A0M.A0B(this.A0D.getPackageName());
            this.A0M.A0A(this.A0R);
            int viewabilityThreshold3 = this.A0a.A0B();
            if (viewabilityThreshold3 > 0) {
                C0794Ns c0794Ns = this.A0M;
                int iA0B = this.A0a.A0B();
                int viewabilityThreshold4 = this.A0a.A0C();
                c0794Ns.A08(iA0B, viewabilityThreshold4);
            }
            AnonymousClass95 anonymousClass95 = this.A0E;
            if (anonymousClass95 != null) {
                this.A0M.A09(anonymousClass95.A0C());
            } else {
                F6 f6 = this.A0A;
                if (f6 != null && f6.A0D() != null) {
                    this.A0M.A09(this.A0A.A0D().A0C());
                }
            }
            this.A04.getOverlay().add(this.A0M);
        }
    }

    private void A0d(FrameLayout frameLayout, String str) {
        PM pm = this.A0N;
        if (pm != null) {
            frameLayout.removeView(pm);
        }
        this.A0N = PL.A01(AnonymousClass59.A02(this.A0D), str);
        PM pm2 = this.A0N;
        if (pm2 != null) {
            frameLayout.addView(pm2, new FrameLayout.LayoutParams(-1, -1));
            frameLayout.bringChildToFront(this.A0N);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0e(@Nullable C1284cy c1284cy, boolean z) {
        if (c1284cy == null) {
            return;
        }
        if (this.A0F.equals(EnumC0688Jl.A04)) {
            String strA61 = c1284cy.A61();
            if (!TextUtils.isEmpty(strA61)) {
                this.A0b.A0b(new C0678Jb(strA61, this.A0D.A08()));
            }
            if (c1284cy.A0L() != null) {
                C7G c7g = new C7G(c1284cy.A0L().getUrl(), c1284cy.A0L().getHeight(), c1284cy.A0L().getWidth(), c1284cy.A0S(), A0T(662, 6, 54));
                c7g.A00 = this.A0C;
                this.A0b.A0T();
                this.A0b.A0V(c7g);
            }
            if (!this.A0K.equals(K9.A04)) {
                if (c1284cy.A0K() != null) {
                    this.A0b.A0V(new C7G(c1284cy.A0K().getUrl(), c1284cy.A0K().getHeight(), c1284cy.A0K().getWidth(), c1284cy.A0S(), A0T(662, 6, 54)));
                }
                List<C0939Tj> listA0W = c1284cy.A0W();
                String[] strArr = A0l;
                if (strArr[1].charAt(16) == strArr[3].charAt(16)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0l;
                strArr2[1] = "BiVeVWtUTguxpSjeMqAkCwQXeKWOVTz4";
                strArr2[3] = "8sdR9nWPZ664Gt9BvBocaDJi5It1hBkX";
                if (listA0W != null) {
                    for (C0939Tj c0939Tj : c1284cy.A0W()) {
                        if (c0939Tj.getAdCoverImage() != null) {
                            this.A0b.A0V(new C7G(c0939Tj.getAdCoverImage().getUrl(), c0939Tj.getAdCoverImage().getHeight(), c0939Tj.getAdCoverImage().getWidth(), c1284cy.A0S(), A0T(662, 6, 54)));
                        }
                    }
                }
                String strA0U = c1284cy.A0U();
                if (!TextUtils.isEmpty(strA0U)) {
                    this.A0b.A0a(new C7I(strA0U, c1284cy.A0S(), A0T(662, 6, 54), c1284cy.A0O().longValue()));
                }
            }
        }
        this.A0b.A0U(new C0946Tq(this, c1284cy, z), new C7C(c1284cy.A0S(), A0T(662, 6, 54)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0f(AnonymousClass11 anonymousClass11) {
        C1284cy c1284cy = this.A0a;
        if (c1284cy == null) {
            return;
        }
        c1284cy.A0Y(anonymousClass11);
    }

    public static void A0g(NativeAdImageApi nativeAdImageApi, ImageView imageView, XT xt) {
        if (nativeAdImageApi != null && imageView != null) {
            new AsyncTaskC0905Sb(imageView, xt).A05(nativeAdImageApi.getHeight(), nativeAdImageApi.getWidth()).A07(nativeAdImageApi.getUrl());
        }
    }

    private final void A0l(InterfaceC0938Ti interfaceC0938Ti) {
        this.A0H = interfaceC0938Ti;
    }

    private final void A0m(String str) {
        this.A0S = str;
    }

    private void A0n(List<View> list, View view) {
        InterfaceC0693Jq interfaceC0693Jq = this.A0c;
        if (interfaceC0693Jq != null && interfaceC0693Jq.AEb(view)) {
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                String[] strArr = A0l;
                if (strArr[7].length() != strArr[5].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0l;
                strArr2[1] = "SQxDsveS3BVeMl0nUnJayKxDlwKiSRwM";
                strArr2[3] = "CPUPH8uU8pe6dd8URnD7AGDEQ4lKFlLs";
                A0n(list, childAt);
            }
            return;
        }
        list.add(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0o() {
        return A16() == EnumC0699Jw.A05 || A16() == EnumC0699Jw.A03;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0p() {
        C1284cy c1284cy = this.A0a;
        return c1284cy != null && c1284cy.A0j();
    }

    public final long A0w() {
        return this.A00;
    }

    @Nullable
    public final C1284cy A0x() {
        return this.A0a;
    }

    public final AnonymousClass16 A0y() {
        return A0x().A0I();
    }

    public final C7J A0z() {
        return this.A0b;
    }

    public final XT A10() {
        return this.A0D;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    /* JADX INFO: renamed from: A11, reason: merged with bridge method [inline-methods] */
    public final C0694Jr getAdCoverImage() {
        if (!isAdLoaded()) {
            return null;
        }
        return this.A0a.A0K();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    /* JADX INFO: renamed from: A12, reason: merged with bridge method [inline-methods] */
    public final C0694Jr getAdIcon() {
        if (!isAdLoaded()) {
            return null;
        }
        return this.A0a.A0L();
    }

    @Nullable
    public final InterfaceC0938Ti A13() {
        return this.A0H;
    }

    public final C0696Jt A14() {
        return this.A0I;
    }

    public final EnumC0697Ju A15() {
        return this.A0J;
    }

    public final EnumC0699Jw A16() {
        if (!isAdLoaded()) {
            return EnumC0699Jw.A03;
        }
        return this.A0a.A0N();
    }

    public final C0750Lz A17() {
        return this.A0e;
    }

    public final QZ A18() {
        return this.A0R;
    }

    @Nullable
    public final String A19() {
        if (!isAdLoaded()) {
            return null;
        }
        return this.A0a.A61();
    }

    @Nullable
    public final String A1A() {
        return this.A0T;
    }

    @Nullable
    public final String A1B() {
        return A1F(A0T(668, 17, 33));
    }

    @Nullable
    public final String A1C() {
        return A1F(A0T(685, 16, 17));
    }

    @Nullable
    public final String A1D() {
        if (!isAdLoaded()) {
            return null;
        }
        return this.A0a.A0T();
    }

    @Nullable
    public final String A1E() {
        if (!isAdLoaded() || TextUtils.isEmpty(this.A0a.A0U())) {
            return null;
        }
        return this.A0b.A0Q(this.A0a.A0U());
    }

    @Nullable
    public final String A1F(String str) {
        if (!isAdLoaded()) {
            return null;
        }
        return this.A0a.A0V(str);
    }

    @Nullable
    public final List<C0939Tj> A1G() {
        if (!isAdLoaded()) {
            return null;
        }
        return this.A0a.A0W();
    }

    public final void A1H() {
        if (!C2A.A0P(this.A0D.A00(), false)) {
            A0X();
            return;
        }
        XT xt = this.A0D;
        N1 n1A01 = N2.A01(xt, xt.A08(), A19(), this.A07);
        if (n1A01 == null) {
            A0X();
        } else {
            ((C1178b7) this.A07.getNativeAdLayoutApi()).A03(n1A01);
            n1A01.A0J();
        }
    }

    public final void A1I(@Nullable Drawable drawable) {
        this.A01 = drawable;
        A1a(drawable != null, true);
        String[] strArr = A0l;
        if (strArr[4].length() == strArr[6].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0l;
        strArr2[4] = "Q96JEqttX0oIb74l";
        strArr2[6] = "mqYIcYUMJzEb";
    }

    public final void A1J(View view) {
        this.A0h.add(view);
        view.setOnClickListener(this.A0G);
        view.setOnTouchListener(this.A0G);
        if (Build.VERSION.SDK_INT >= 18) {
            boolean zA0u = JD.A0u(view.getContext());
            String[] strArr = A0l;
            if (strArr[1].charAt(16) == strArr[3].charAt(16)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0l;
            strArr2[4] = "GeTsVetQiODT9yUx";
            strArr2[6] = "UPeG8QvAHkrx";
            if (zA0u) {
                view.setOnLongClickListener(this.A0G);
            }
        }
    }

    public final void A1K(View view, ImageView imageView) {
        ArrayList arrayList = new ArrayList();
        A0n(arrayList, view);
        A0c(view, imageView, arrayList, true);
    }

    public final void A1L(View view, ImageView imageView, List<View> list) {
        A0c(view, imageView, list, true);
    }

    public final void A1M(View view, AdNativeComponentView adNativeComponentView) {
        ArrayList arrayList = new ArrayList();
        A0n(arrayList, view);
        A0c(view, adNativeComponentView, arrayList, false);
    }

    public final void A1N(View view, AdNativeComponentView adNativeComponentView, List<View> list) {
        A0c(view, adNativeComponentView, list, false);
    }

    public final void A1O(MediaView mediaView) {
        if (mediaView != null) {
            this.A0Y = true;
        }
    }

    public final void A1P(MediaView mediaView) {
        if (mediaView != null) {
            this.A0Z = true;
        }
    }

    public final void A1Q(@Nullable NativeAdLayout nativeAdLayout) {
        this.A07 = nativeAdLayout;
    }

    public final void A1R(NativeAdListener nativeAdListener, NativeAdBase nativeAdBase) {
        if (nativeAdListener == null) {
            return;
        }
        A0l(new C0481Av(nativeAdListener, nativeAdBase));
    }

    public final void A1S(@Nullable C1193bM c1193bM) {
        this.A0U = new WeakReference<>(c1193bM);
    }

    public final void A1T(EnumC0688Jl enumC0688Jl, @Nullable String str, C7O c7o) {
        if (str == null) {
            this.A0D.A0D().A2d();
        } else {
            this.A0D.A0D().A2c();
        }
        this.A00 = System.currentTimeMillis();
        if (this.A0i) {
            AdSettings.IntegrationErrorMode integrationErrorModeA00 = C02541q.A00(this.A0D);
            String strA0T = A0T(632, 30, 22);
            if (!AdSettings.IntegrationErrorMode.INTEGRATION_ERROR_CRASH_DEBUG_MODE.equals(integrationErrorModeA00)) {
                K3 k3 = new K3(AdErrorType.LOAD_AD_CALLED_MORE_THAN_ONCE, A0T(632, 30, 22));
                A10().A0D().A2a(C0749Ly.A01(this.A00), k3.A03().getErrorCode(), k3.A04());
                InterfaceC0938Ti interfaceC0938Ti = this.A0H;
                if (interfaceC0938Ti != null) {
                    interfaceC0938Ti.AAW(k3);
                } else {
                    Log.e(A0T(71, 17, 84), strA0T);
                }
                C04228n c04228n = new C04228n(strA0T);
                A10().A06().A8q(A0T(574, 3, 7), C04218m.A0U, c04228n);
            } else {
                throw new C02591v(strA0T);
            }
        }
        this.A0i = true;
        this.A0F = enumC0688Jl;
        if (enumC0688Jl.equals(EnumC0688Jl.A05)) {
            this.A08 = EnumC02370z.A05;
        }
        this.A0C = c7o;
        C02521o c02521o = new C02521o(this.A0f, this.A0K, A0P(), null, 1);
        c02521o.A04(enumC0688Jl);
        c02521o.A05(this.A0S);
        c02521o.A06(this.A0T);
        this.A0A = new F6(this.A0D, c02521o);
        this.A0A.A0M(new C0947Tr(this));
        this.A0A.A0P(str);
    }

    public final void A1U(C0696Jt c0696Jt) {
        this.A0I = c0696Jt;
    }

    public final void A1V(EnumC0697Ju enumC0697Ju) {
        this.A0J = enumC0697Ju;
    }

    public final void A1W(K9 k9) {
        if (!A0p()) {
            if (K9.A04.equals(k9)) {
                XT xt = this.A0D;
                String[] strArr = A0l;
                if (strArr[7].length() != strArr[5].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0l;
                strArr2[7] = "er71GFUENUkH6mVEmd80tsw";
                strArr2[5] = "eRFgtOOg0hnVr16Te1PNaNs";
                xt.A0D().A2g(AdPlacementType.NATIVE_BANNER.toString(), this.A0f);
            } else {
                this.A0D.A0D().A2g(AdPlacementType.NATIVE.toString(), this.A0f);
            }
        }
        this.A0K = k9;
    }

    public final void A1X(QY qy) {
        this.A0V = new WeakReference<>(qy);
    }

    public final void A1Y(boolean z) {
        this.A0W = z;
    }

    public final void A1Z(boolean z) {
        this.A0X = z;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006d  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e7  */
    public final void A1a(boolean z, boolean z2) {
        String strA0T;
        InterfaceC0938Ti interfaceC0938Ti;
        if (z) {
            boolean zEquals = this.A0F.equals(EnumC0688Jl.A05);
            String[] strArr = A0l;
            if (strArr[0].charAt(5) == strArr[2].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0l;
            strArr2[7] = "JLY2qeoxINM9b6rKgxvdoo5";
            strArr2[5] = "SO3TgjdXtMDnoN5cYw5MldE";
            if (zEquals && !A0p() && (interfaceC0938Ti = this.A0H) != null) {
                interfaceC0938Ti.ABE();
            }
            QZ qz = this.A0R;
            if (qz != null) {
                qz.A0U();
                this.A0d.A09();
                return;
            }
            return;
        }
        if (this.A0R != null) {
            C1284cy c1284cyA0x = A0x();
            String[] strArr3 = A0l;
            if (strArr3[7].length() != strArr3[5].length()) {
                String[] strArr4 = A0l;
                strArr4[7] = "USSBWMStI3ylD2K7nffeYBb";
                strArr4[5] = "raKwme25MGMDEpiUbEFBbTJ";
                if (c1284cyA0x != null) {
                    strA0T = c1284cyA0x.A0S();
                } else {
                    strA0T = A0T(0, 0, 21);
                }
            } else {
                String[] strArr5 = A0l;
                strArr5[0] = "bG4PdUDVMluUNyK8pZyXt2dq2VQBZyfQ";
                strArr5[2] = "sHMyAJzOe9OYyidAIXRm3TyTiII6Suie";
                if (c1284cyA0x != null) {
                    strA0T = c1284cyA0x.A0S();
                } else {
                    strA0T = A0T(0, 0, 21);
                }
            }
            this.A0d.A0C(this.A0D, strA0T);
            this.A0R.A0V();
        }
        InterfaceC0938Ti interfaceC0938Ti2 = this.A0H;
        String[] strArr6 = A0l;
        if (strArr6[4].length() != strArr6[6].length()) {
            String[] strArr7 = A0l;
            strArr7[0] = "FypWWsEn8bqXdPqUiIsc7hG8qhiMqauF";
            strArr7[2] = "IXlSBRmtDoTZUwhzIwgkgymkT50eT72S";
            if (interfaceC0938Ti2 == null) {
                return;
            }
        } else if (interfaceC0938Ti2 == null) {
            return;
        }
        if (!z2) {
            return;
        }
        K3 k3A01 = K3.A01(AdErrorType.BROKEN_MEDIA_ERROR, A0T(88, 21, 41));
        A10().A0D().A2a(C0749Ly.A01(this.A00), k3A01.A03().getErrorCode(), k3A01.A04());
        this.A0H.AAW(k3A01);
    }

    public final boolean A1b() {
        return this.A07 == null;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0702Jz
    public final int A6A() {
        View view = this.A06;
        if (view instanceof AdNativeComponentView) {
            View videoView = ((AdNativeComponentView) view).getAdContentsView();
            if (videoView instanceof C0833Ph) {
                return ((C0833Ph) videoView).getCurrentPosition();
            }
            return -1;
        }
        return -1;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final NativeAdBase.NativeAdLoadConfigBuilder buildLoadAdConfig(NativeAdBase nativeAdBase) {
        return new C0700Jx(this, nativeAdBase);
    }

    @Override // com.facebook.ads.Ad
    public final void destroy() {
        KI.A05(A0T(595, 7, 89), A0T(358, 19, 89), A0T(0, 8, 0));
        if (JD.A1E(this.A0D)) {
            A10().A09().AF3(this.A03);
        }
        if (!A0p()) {
            this.A0D.A0D().A2h();
        }
        F6 f6 = this.A0A;
        if (f6 != null) {
            f6.A0R(true);
            this.A0A = null;
        }
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final void downloadMedia() {
        if (this.A0F.equals(EnumC0688Jl.A05)) {
            this.A08 = EnumC02370z.A04;
        }
        this.A0F = EnumC0688Jl.A04;
        A0e(this.A0a, false);
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdBodyText() {
        if (isAdLoaded()) {
            return this.A0a.A0P();
        }
        String[] strArr = A0l;
        if (strArr[0].charAt(5) == strArr[2].charAt(5)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0l;
        strArr2[0] = "hTgZwGr1QjZPArcNv2XISvdh6HkvBsNu";
        strArr2[2] = "WdfIathAKVLlC1caO5TsuRke00xxoQup";
        return null;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdCallToAction() {
        return A1F(A0T(581, 14, 115));
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdChoicesImageUrl() {
        if (getAdChoicesIcon() == null) {
            return null;
        }
        C0694Jr adChoicesIcon = getAdChoicesIcon();
        String[] strArr = A0l;
        if (strArr[0].charAt(5) == strArr[2].charAt(5)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0l;
        strArr2[7] = "MRTmAh7YnfwjJHGdoro5GGF";
        strArr2[5] = "5NAjexdbITBZf7E7VHPXfXw";
        return adChoicesIcon.getUrl();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdChoicesLinkUrl() {
        if (!isAdLoaded()) {
            return null;
        }
        return this.A0a.A0Q();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdChoicesText() {
        if (!isAdLoaded()) {
            return null;
        }
        return this.A0a.A0R();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdHeadline() {
        return A1F(A0T(602, 8, 49));
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdLinkDescription() {
        return A1F(A0T(610, 16, 45));
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdSocialContext() {
        return A1F(A0T(721, 14, 78));
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdTranslation() {
        return A1F(A0T(545, 14, 15));
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdUntrimmedBodyText() {
        return A1F(A0T(577, 4, 14));
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getAdvertiserName() {
        return A1F(A0T(559, 15, 3));
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final float getAspectRatio() {
        C1284cy c1284cy = this.A0a;
        if (c1284cy == null) {
            return 0.0f;
        }
        C0694Jr c0694JrA0K = c1284cy.A0K();
        int width = c0694JrA0K.getWidth();
        String[] strArr = A0l;
        if (strArr[7].length() != strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0l;
        strArr2[1] = "Gk0JtmCCXYpL8dPDyrRdSPBqQO7pSw2M";
        strArr2[3] = "hZFl2ZrFl9W40ZKmdwMt57qcTxbjzHrP";
        int height = c0694JrA0K.getHeight();
        if (height > 0) {
            return width / height;
        }
        return 0.0f;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getId() {
        if (!isAdLoaded()) {
            return null;
        }
        String str = this.A0g;
        String[] strArr = A0l;
        if (strArr[4].length() == strArr[6].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0l;
        strArr2[7] = "iawtn5ImZtHDfKUJHK1ePg9";
        strArr2[5] = "61vZsTsWUXSHOR043CjOsZn";
        return str;
    }

    @Override // com.facebook.ads.Ad
    public final String getPlacementId() {
        return this.A0f;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final Drawable getPreloadedIconViewDrawable() {
        C0694Jr adIcon;
        Bitmap bitmapA0K;
        C1284cy c1284cy = this.A0a;
        if (c1284cy != null && (adIcon = c1284cy.A0L()) != null && (bitmapA0K = this.A0b.A0K(adIcon.getUrl())) != null) {
            XT xtA10 = A10();
            boolean zA1b = A1b();
            String[] strArr = A0l;
            if (strArr[0].charAt(5) == strArr[2].charAt(5)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0l;
            strArr2[4] = "5rXv1LFjMRKkpcU7";
            strArr2[6] = "SFgDKFOuseBk";
            return A05(xtA10, bitmapA0K, zA1b, A1A());
        }
        return null;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getPromotedTranslation() {
        return A1F(A0T(701, 20, 14));
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    @Nullable
    public final String getSponsoredTranslation() {
        return A1F(A0T(735, 21, 60));
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final boolean hasCallToAction() {
        C1284cy c1284cy = this.A0a;
        return c1284cy != null && c1284cy.A0g();
    }

    @Override // com.facebook.ads.Ad
    public final boolean isAdInvalidated() {
        boolean zA0A = true;
        F6 f6 = this.A0A;
        if (f6 != null) {
            zA0A = f6.A0S();
        } else {
            C1246cM c1246cM = this.A0B;
            String[] strArr = A0l;
            if (strArr[1].charAt(16) == strArr[3].charAt(16)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0l;
            strArr2[7] = "v5uFzvuQ32LyebguaenlI2Y";
            strArr2[5] = "nsJGpwd0QPZOfVeZMyNRGWR";
            if (c1246cM != null) {
                zA0A = c1246cM.A0A();
            }
        }
        this.A0D.A0D().A4W(zA0A);
        return zA0A;
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final boolean isAdLoaded() {
        C1284cy c1284cy = this.A0a;
        return c1284cy != null && c1284cy.A0h();
    }

    @Override // com.facebook.ads.Ad
    public final void loadAd() {
        KI.A05(A0T(626, 6, 112), A0T(377, 24, 23), A0T(8, 8, 76));
        A1T(EnumC0688Jl.A00(NativeAdBase.MediaCacheFlag.ALL), null, new C7O(false, -1, -1));
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final void loadAd(NativeAdBase.NativeLoadAdConfig nativeLoadAdConfig) {
        KI.A05(A0T(626, 6, 112), A0T(377, 24, 23), A0T(16, 8, 89));
        ((C0700Jx) nativeLoadAdConfig).A00();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final void onCtaBroadcast() {
        this.A05.performClick();
    }

    @Override // com.facebook.ads.internal.context.Repairable
    public final void repair(Throwable th) {
        View view = this.A04;
        if (view != null) {
            view.post(new C0949Tt(this));
        }
        String str = A0T(159, 16, 50) + C0740Lp.A03(this.A0D, th);
        A10().A0D().A2a(C0749Ly.A01(this.A00), 2001, str);
        InterfaceC0938Ti interfaceC0938Ti = this.A0H;
        if (interfaceC0938Ti != null) {
            interfaceC0938Ti.AAW(new K3(2001, str));
        }
    }

    @Override // com.facebook.ads.Ad
    public final void setExtraHints(ExtraHints extraHints) {
        if (extraHints == null) {
            return;
        }
        A0m(extraHints.getHints());
        this.A0T = extraHints.getMediationData();
    }

    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.A02 = onTouchListener;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c1  */
    @Override // com.facebook.ads.internal.api.NativeAdBaseApi
    public final void unregisterView() {
        C0771Mv c0771Mv;
        PM pm = this.A0N;
        if (pm != null) {
            ViewParent parent = pm.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(pm);
            }
            this.A0N = null;
        }
        if (this.A04 == null || this.A06 == null) {
            return;
        }
        if (!A0p()) {
            C0R c0rA0D = this.A0D.A0D();
            String[] strArr = A0l;
            if (strArr[4].length() == strArr[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0l;
            strArr2[1] = "cYEHlIHF7Qe4IYNxEGisZavvdYqfT1NQ";
            strArr2[3] = "IvkWoeS5LcA5RnG3xI5yLmU1spuVl7qW";
            c0rA0D.unregisterView();
        }
        XT xt = this.A0D;
        String[] strArr3 = A0l;
        if (strArr3[1].charAt(16) != strArr3[3].charAt(16)) {
            String[] strArr4 = A0l;
            strArr4[0] = "MOnirYFFQGBOpDM1usFuy9dITQXNjsmg";
            strArr4[2] = "BENjy9ISBGpLCtRbprsy2gYEceZw0rIm";
            if (JD.A1E(xt)) {
                A10().A09().AF3(this.A03);
            }
        } else if (JD.A1E(xt)) {
            A10().A09().AF3(this.A03);
        }
        if (A0n.containsKey(this.A04) && A0n.get(this.A04).get() == this) {
            View view = this.A04;
            boolean z = view instanceof ViewGroup;
            String[] strArr5 = A0l;
            if (strArr5[4].length() != strArr5[6].length()) {
                String[] strArr6 = A0l;
                strArr6[0] = "lVWmVGygxw0UbRbggHe19cSptvLLteak";
                strArr6[2] = "yD1YSLWVotW9RM3Ng5RpEu8J61bKeSm7";
                if (z) {
                    c0771Mv = this.A0L;
                    if (c0771Mv != null) {
                        ((ViewGroup) view).removeView(c0771Mv);
                        this.A0L = null;
                    }
                }
            } else if (z) {
                c0771Mv = this.A0L;
                if (c0771Mv != null) {
                    ((ViewGroup) view).removeView(c0771Mv);
                    this.A0L = null;
                }
            }
            C1284cy c1284cy = this.A0a;
            if (c1284cy != null) {
                c1284cy.A0X();
            }
            if (Build.VERSION.SDK_INT >= 18 && this.A0M != null && JD.A0u(this.A0D)) {
                this.A0M.A07();
                this.A04.getOverlay().remove(this.A0M);
            }
            A0n.remove(this.A04);
            A0W();
            this.A04 = null;
            this.A06 = null;
            QZ qz = this.A0R;
            if (qz != null) {
                qz.A0V();
                this.A0R = null;
            }
            A0Z();
            this.A09 = null;
            return;
        }
        throw new IllegalStateException(A0T(476, 38, 15));
    }
}
