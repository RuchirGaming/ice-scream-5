package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.facebook.proguard.annotations.DoNotStrip;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class RT extends AbstractC03194e {
    public static String[] A0A = {"av2tITPhYKbVn20ukUfJR25ELbcgjHbj", "MLeLe181lhP7dC21QqjxU1VDKV9lNkzJ", "XUmY4VBJ2tlJWKlPJ7YkBdCsKtcC", "bK6oHsXedskfaWsjnVeS6YyvP0sRA20b", "BhCeFQN4dHt9z3MLE3p7bnIzhrf86Cw8", "mLW9T0fP2Q5Hob07hRXsv0QUH1fN4", "pNzPXZ5fcby2PvmlRsfUzns43oHDF5Mi", "3YktW7BrcDIc4Xw2f2zdWv5xFETbHIAE"};

    @DoNotStrip
    public QY A00;
    public QZ A01;

    @Nullable
    public QZ A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final SparseBooleanArray A07;
    public final XT A08;
    public final AbstractC04479m A09;

    public RT(AbstractC04479m abstractC04479m, SparseBooleanArray sparseBooleanArray, QZ qz, int i, int i2, int i3, int i4, XT xt) {
        super(abstractC04479m);
        this.A08 = xt;
        this.A09 = abstractC04479m;
        this.A07 = sparseBooleanArray;
        this.A01 = qz;
        this.A03 = i;
        this.A04 = i2;
        this.A05 = i3;
        this.A06 = i4;
    }

    private void A08(JT jt, C0750Lz c0750Lz, String str, PE pe) {
        if (this.A07.get(pe.A02())) {
            return;
        }
        QZ qz = this.A02;
        if (qz != null) {
            qz.A0V();
            if (A0A[4].charAt(16) != 'E') {
                throw new RuntimeException();
            }
            A0A[4] = "iteeE4SnfkkyQnEAEqI0za4snrHpWaXy";
            this.A02 = null;
        }
        this.A00 = new RV(this, str, pe, jt, pe.A04(), c0750Lz);
        this.A02 = new QZ(this.A09, 10, new WeakReference(this.A00), this.A08);
        this.A02.A0Y(false);
        this.A02.A0W(100);
        this.A02.A0X(100);
        this.A09.setOnAssetsLoadedListener(new RU(this, pe));
    }

    public final void A0l(PE pe, JT jt, C7J c7j, C0750Lz c0750Lz, String videoUrl) {
        int iA02 = pe.A02();
        this.A09.setTag(-1593835536, Integer.valueOf(iA02));
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(this.A03, -2);
        marginLayoutParams.setMargins(iA02 == 0 ? this.A04 : this.A05, 0, iA02 >= this.A06 + (-1) ? this.A04 : this.A05, 0);
        String strA07 = pe.A03().A0D().A07();
        String strA08 = pe.A03().A0D().A08();
        this.A09.setIsVideo(!TextUtils.isEmpty(strA08));
        if (this.A09.A0i()) {
            this.A09.setVideoPlaceholderUrl(strA07);
            this.A09.setVideoUrl(c7j.A0Q(strA08));
        } else {
            this.A09.setImageUrl(strA07);
        }
        this.A09.setLayoutParams(marginLayoutParams);
        this.A09.setAdTitleAndDescription(pe.A03().A0E().A06(), pe.A03().A0E().A01());
        this.A09.setCTAInfo(pe.A03().A0F(), pe.A04());
        this.A09.A0k(pe.A04());
        A08(jt, c0750Lz, videoUrl, pe);
    }
}
