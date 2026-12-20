package com.facebook.ads.redexgen.X;

import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ni, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0784Ni extends RelativeLayout {
    public static MU A05;
    public static byte[] A06;
    public static String[] A07 = {"CT308ms2RTF49ixw7iITcI5DvAIGWMXZ", "UVauKq3DlAHpB1vMyeeSD4Us6AaVXCYd", "G3Ivv2DNtSsvdOlvNnw6jHI40eb4uyYL", "qur6nZLrhU9XJET37yOODnXWYcrj37IJ", "OCLfHPrXkMpm02uq88EYR3Uw1JpI2kE3", "KopKmjllEHptdGx3", "mL4xXMXopKoNgp", "1VwEGJcTQNgN7iTbFc9O"};
    public static final int A08;
    public static final int A09;
    public AbstractC1195bO A00;
    public XT A01;
    public C02340w A02;

    @Nullable
    public C0914Sk A03;

    @Nullable
    public O9 A04;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A07[6].length() == 9) {
                throw new RuntimeException();
            }
            String[] strArr = A07;
            strArr[2] = "hwjeWCnyrgrPOyFOaJyYR4Ki88uO9bQs";
            strArr[0] = "4m7NTkn57B9pIqsgccGzW0RoTzQfESBy";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 119);
            i4++;
        }
    }

    public static void A02() {
        A06 = new byte[]{-25, 5, Ascii.SYN, 19, Ascii.EM, Ascii.ETB, 9, Ascii.DLE, -60, -14, 5, Ascii.CAN, Ascii.CR, Ascii.SUB, 9, -60, Ascii.SUB, Ascii.CR, 9, Ascii.ESC, -60, 5, 8, 9, Ascii.DC4, Ascii.CAN, 9, Ascii.SYN, -60, Ascii.CR, Ascii.ETB, Ascii.DC2, -53, Ascii.CAN, -60, 7, Ascii.SYN, 9, 5, Ascii.CAN, 9, 8, -60, Ascii.DC4, Ascii.SYN, 19, Ascii.DC4, 9, Ascii.SYN, Ascii.DLE, Ascii.GS, -5, -7, 2, -7, 6, -3, -9};
    }

    static {
        A02();
        A08 = (int) (LY.A00 * 8.0f);
        A09 = (int) (LY.A00 * 15.0f);
        A05 = new C0913Sj();
    }

    public C0784Ni(XT xt) {
        super(xt);
        this.A01 = xt;
        this.A02 = new C02340w(xt);
        M5.A0K(this.A02);
        this.A00 = new C0572Et();
        this.A00.A0G(this.A02);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        addView(this.A02, layoutParams);
    }

    private ArrayList<PE> A01(AnonymousClass16 anonymousClass16) {
        if (anonymousClass16 == null) {
            return new ArrayList<>();
        }
        List<AnonymousClass19> listA0X = anonymousClass16.A0X();
        ArrayList<PE> arrayList = new ArrayList<>(listA0X.size());
        for (int i = 0; i < i; i++) {
            arrayList.add(new PE(i, listA0X.size(), listA0X.get(i)));
        }
        return arrayList;
    }

    public final void A04() {
        this.A02.setAdapter(null);
    }

    public final void A05(C0939Tj c0939Tj, int i) {
        ArrayList<PE> arrayListA01 = A01(c0939Tj.A0y());
        this.A02.setCardsInfo(arrayListA01);
        this.A03 = new C0914Sk(this.A01, arrayListA01, c0939Tj.A0y(), this.A01.A00().A08(), c0939Tj, A05, c0939Tj.A0y().A0Q(), this.A02.getCarouselCardBehaviorHelper(), null);
        this.A02.setAdapter(this.A03);
        int childSpacing = i - (A08 * 10);
        this.A03.A0F(childSpacing, 16, 0);
        this.A03.A06();
        setupDotsLayout(c0939Tj, arrayListA01);
    }

    public final void A06(QZ qz) {
        C0914Sk c0914Sk = this.A03;
        if (c0914Sk != null) {
            c0914Sk.A0G(qz);
        } else {
            this.A01.A06().A8q(A00(51, 7, 29), C04218m.A1j, new C04228n(A00(0, 51, 45)));
        }
        this.A02.A22(qz);
    }

    public static MU getDummyListener() {
        return A05;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUpLayoutForCardAtIndex(int i) {
        O9 o9 = this.A04;
        if (o9 != null) {
            o9.A00(i);
        }
    }

    private void setupDotsLayout(C0939Tj c0939Tj, ArrayList<PE> arrayList) {
        this.A02.getCarouselCardBehaviorHelper().A0Z(new C0912Si(this));
        this.A04 = new O9(this.A01, c0939Tj.A0y().A0J().A01(), arrayList.size());
        M5.A0K(this.A04);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(3, this.A02.getId());
        layoutParams.setMargins(0, A09, 0, 0);
        addView(this.A04, layoutParams);
    }
}
