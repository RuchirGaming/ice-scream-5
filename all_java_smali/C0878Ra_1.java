package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.facebook.proguard.annotations.DoNotStrip;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ra, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0878Ra extends AbstractC03194e {

    @Nullable
    @DoNotStrip
    public QY A00;
    public QZ A01;

    @Nullable
    public QZ A02;
    public final int A03;
    public final SparseBooleanArray A04;
    public final XT A05;
    public final C04569v A06;

    public C0878Ra(C04569v c04569v, SparseBooleanArray sparseBooleanArray, QZ qz, int i, XT xt) {
        super(c04569v);
        this.A05 = xt;
        this.A06 = c04569v;
        this.A04 = sparseBooleanArray;
        this.A01 = qz;
        this.A03 = i;
    }

    private void A08(JT jt, C0750Lz c0750Lz, String str, PE pe) {
        if (this.A04.get(pe.A02())) {
            return;
        }
        QZ qz = this.A02;
        if (qz != null) {
            qz.A0V();
            this.A02 = null;
        }
        this.A00 = new C0880Rc(this, str, pe, jt, pe.A04(), c0750Lz);
        this.A02 = new QZ(this.A06, 10, new WeakReference(this.A00), this.A05);
        this.A02.A0Y(false);
        this.A02.A0W(100);
        this.A02.A0X(100);
        this.A06.setOnAssetsLoadedListener(new C0879Rb(this, pe));
    }

    public final void A0l(PE pe, JT jt, C7J c7j, C0750Lz c0750Lz, String str, int i, int i2, int i3) {
        int iA02 = pe.A02();
        this.A06.setTag(-1593835536, Integer.valueOf(iA02));
        this.A06.setupNativeCtaExtension(pe);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(i, -2);
        int i4 = iA02 == 0 ? i3 : i2;
        if (iA02 < this.A03 - 1) {
            i3 = i2;
        }
        marginLayoutParams.setMargins(i4, 0, i3, 0);
        String strA07 = pe.A03().A0D().A07();
        String strA08 = pe.A03().A0D().A08();
        this.A06.setIsVideo(!TextUtils.isEmpty(strA08));
        if (this.A06.A0i()) {
            this.A06.setVideoPlaceholderUrl(strA07);
            this.A06.setVideoUrl(c7j.A0Q(strA08));
        } else {
            this.A06.setImageUrl(strA07);
        }
        this.A06.setLayoutParams(marginLayoutParams);
        this.A06.A0j(pe.A04());
        A08(jt, c0750Lz, str, pe);
    }

    public final void A0m(QZ qz) {
        this.A01 = qz;
    }
}
