package com.facebook.ads.redexgen.X;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.facebook.ads.internal.api.AdNativeComponentView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0943Tn extends QY {
    public static String[] A04 = {"oIkrHn4xYgACG98mudVump3sfyxK5ddV", "YFjKaJHcUlqTZUCuvViCLkc0DiVUGWHa", "SJXa56PpW3wX5cacZdRzDwGkBBUKSz1I", "ckV9cVhgNLsBh0DLAq3Qoeikc521Bhs9", "5hqMSu4yQZZoRLncoc9FwnveLVEwrx", "CzQXOYkU59GlqnhcU7DFTywN9jdxtP", "Yo0Mb", "Nr5gBmQWcCkTfFNncD5Vfty4J6ngq0ol"};
    public final /* synthetic */ View A00;
    public final /* synthetic */ C1284cy A01;
    public final /* synthetic */ C0939Tj A02;
    public final /* synthetic */ boolean A03;

    public C0943Tn(C0939Tj c0939Tj, View view, boolean z, C1284cy c1284cy) {
        this.A02 = c0939Tj;
        this.A00 = view;
        this.A03 = z;
        this.A01 = c1284cy;
    }

    @Override // com.facebook.ads.redexgen.X.QY
    public final void A00() {
        this.A02.A0d.A06();
    }

    @Override // com.facebook.ads.redexgen.X.QY
    public final void A02() {
        this.A02.A0d.A0A();
    }

    @Override // com.facebook.ads.redexgen.X.QY
    public final void A03() {
        this.A02.A0d.A0B();
        if (JD.A1P(this.A02.A10())) {
            View view = this.A00;
            if (view instanceof AdNativeComponentView) {
                View adContentsView = ((AdNativeComponentView) view).getAdContentsView();
                if ((adContentsView instanceof C0833Ph) && !((C0833Ph) adContentsView).A02()) {
                    this.A02.A0R.A0T();
                    K1 k1 = this.A02.A0d;
                    if (A04[3].length() == 15) {
                        throw new RuntimeException();
                    }
                    A04[6] = "bPUaT";
                    k1.A08();
                    return;
                }
            }
        }
        if (this.A03) {
            ImageView imageView = (ImageView) this.A00;
            Drawable loadedNativeBannerIconDrawable = this.A02.A01;
            if (loadedNativeBannerIconDrawable == null) {
                this.A02.A0R.A0T();
                this.A02.A0d.A07();
                return;
            }
            C0939Tj.A0b(loadedNativeBannerIconDrawable, imageView);
        }
        this.A02.A0d.A0C(this.A02.A0D, this.A01.A0S());
        if (this.A02.A0R != null) {
            this.A02.A0R.A0V();
        }
        if (this.A02.A0V != null && this.A02.A0V.get() != null) {
            Object obj = this.A02.A0V.get();
            if (A04[3].length() == 15) {
                throw new RuntimeException();
            }
            String[] strArr = A04;
            strArr[1] = "dyFUEwQM9ShUYKkvN3qEb2SbXKXS00dK";
            strArr[7] = "y0DTmfKl0x4QH3u36UxcPvWnIaHTJFbo";
            ((QY) obj).A03();
        }
        if (this.A02.A0e.A07()) {
            this.A02.A0d.A04();
            return;
        }
        this.A02.A0Y();
        if (this.A02.A09 != null && this.A02.A04 != null && this.A02.A06 != null) {
            this.A02.A09.A08(this.A02.A04);
            this.A02.A09.A07(this.A02.A06);
            this.A02.A09.A0B(this.A02.A0J);
            this.A02.A09.A0E(this.A02.A0W);
            this.A02.A09.A0I(this.A02.A0Z);
            this.A02.A09.A0H(this.A02.A0Y);
            this.A02.A09.A0F(this.A02.A0o());
            this.A02.A09.A09(this.A02.A08);
            this.A02.A09.A0G(this.A02.A0X);
            this.A02.A09.A0A(N2.A00(this.A02.A07));
            this.A02.A09.A0C(this.A02.A0S);
            this.A02.A09.A0J(this.A03);
            this.A02.A09.A02();
        }
    }
}
