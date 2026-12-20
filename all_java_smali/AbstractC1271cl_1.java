package com.facebook.ads.redexgen.X;

import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.facebook.proguard.annotations.DoNotStrip;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public abstract class AbstractC1271cl extends C4A<TA> {
    public static final int A05 = (int) (LY.A00 * 4.0f);

    @Nullable
    public AnonymousClass15 A00;
    public final List<C0939Tj> A01;
    public final int A02;
    public final XT A03;

    @DoNotStrip
    public final QY A04 = new C1273cn(this);

    public AbstractC1271cl(AnonymousClass18 anonymousClass18, List<C0939Tj> list, XT xt) {
        this.A03 = xt;
        this.A02 = anonymousClass18.getChildSpacing();
        this.A01 = list;
    }

    private ViewGroup.MarginLayoutParams A04(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -1);
        int i2 = this.A02;
        if (i == 0) {
            i2 *= 2;
        }
        marginLayoutParams.setMargins(i2, 0, i >= this.A01.size() + (-1) ? this.A02 * 2 : this.A02, 0);
        return marginLayoutParams;
    }

    @Override // com.facebook.ads.redexgen.X.C4A
    public final int A0D() {
        return this.A01.size();
    }

    public final void A0F(ImageView imageView, int i) {
        C0939Tj c0939Tj = this.A01.get(i);
        C0694Jr adCoverImage = c0939Tj.getAdCoverImage();
        if (adCoverImage != null) {
            AsyncTaskC0905Sb asyncTaskC0905SbA04 = new AsyncTaskC0905Sb(imageView, this.A03).A04();
            asyncTaskC0905SbA04.A06(new C1272cm(this, i, c0939Tj));
            asyncTaskC0905SbA04.A07(adCoverImage.getUrl());
        }
    }

    public final void A0G(AnonymousClass15 anonymousClass15) {
        this.A00 = anonymousClass15;
    }

    @Override // com.facebook.ads.redexgen.X.C4A
    /* JADX INFO: renamed from: A0H, reason: merged with bridge method [inline-methods] */
    public void A0E(TA ta, int i) {
        ta.A0l().setLayoutParams(A04(i));
    }
}
