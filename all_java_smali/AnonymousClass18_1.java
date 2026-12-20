package com.facebook.ads.redexgen.X;

import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.18, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class AnonymousClass18 extends ViewOnTouchListenerC02431f implements PB {
    public static byte[] A07;
    public static String[] A08 = {"T7MK6mm4Fzbg8PTMnM4kcHpb21LLpIaw", "PTQtUxKdjysMmbj8hCZsGKEwd1IRWqqZ", "Zw8mt4VncD", "79VYCrnrWW", "2MnAMBnkkiKtyd2cP7mHhabJycDYuMiE", "jaMauIT7sdi", "OgIH7ZaBRtH9hoDgrnw", "xZmsCngT77DU5lblEiekqTVKPqNdsast"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public MZ A04;
    public boolean A05;
    public final C0461Aa A06;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 28);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A07 = new byte[]{-6, -7, -37, -20, -14, -16, -50, -13, -20, -7, -14, -16, -17};
    }

    static {
        A03();
    }

    public AnonymousClass18(XT xt) {
        super(xt);
        this.A03 = -1;
        this.A02 = -1;
        this.A01 = 0;
        this.A00 = 0;
        this.A05 = false;
        this.A06 = new C0461Aa(xt, new P8(), new P7());
        A02();
    }

    public AnonymousClass18(XT xt, AttributeSet attributeSet) {
        super(xt, attributeSet);
        this.A03 = -1;
        this.A02 = -1;
        this.A01 = 0;
        this.A00 = 0;
        this.A05 = false;
        this.A06 = new C0461Aa(xt, new P8(), new P7());
        A02();
    }

    public AnonymousClass18(XT xt, AttributeSet attributeSet, int i) {
        super(xt, attributeSet, i);
        this.A03 = -1;
        this.A02 = -1;
        this.A01 = 0;
        this.A00 = 0;
        this.A05 = false;
        this.A06 = new C0461Aa(xt, new P8(), new P7());
        A02();
    }

    private int A00(int availableWidth) {
        int numFullItems = this.A00 * 2;
        int itemSize = (getMeasuredWidth() - getPaddingLeft()) - numFullItems;
        int iA0D = getAdapter().A0D();
        int i = 0;
        int numItems = Integer.MAX_VALUE;
        while (numItems > availableWidth) {
            i++;
            if (i >= iA0D) {
                return availableWidth;
            }
            int numItems2 = i * numFullItems;
            numItems = (int) ((itemSize - numItems2) / (i + 0.333f));
        }
        return numItems;
    }

    private void A02() {
        this.A06.A2E(0);
        setLayoutManager(this.A06);
        setSaveEnabled(false);
        setSnapDelegate(this);
        M5.A0K(this);
    }

    private void A04(int i, int i2) {
        if (i == this.A03 && i2 == this.A02) {
            return;
        }
        this.A03 = i;
        if (A08[1].charAt(11) == 'q') {
            throw new RuntimeException();
        }
        A08[6] = "hNBaptvkpj";
        this.A02 = i2;
        if (this.A04 != null) {
            throw new NullPointerException(A01(0, 13, 111));
        }
    }

    @Override // com.facebook.ads.redexgen.X.ViewOnTouchListenerC02431f
    public final void A22(int i, boolean z) {
        super.A22(i, z);
        A04(i, 0);
    }

    @Override // com.facebook.ads.redexgen.X.PB
    public final int A7A(int i) {
        int iAbs = Math.abs(i);
        if (iAbs <= ((ViewOnTouchListenerC02431f) this).A06) {
            return 0;
        }
        int i2 = this.A01;
        if (i2 == 0) {
            return 1;
        }
        return 1 + (iAbs / i2);
    }

    public int getChildSpacing() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.C0569Eq, android.view.View
    public final void onMeasure(int i, int itemSize) {
        int iRound;
        int iA00;
        super.onMeasure(i, itemSize);
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.A05) {
            iRound = (((int) LY.A00) * JD.A0C(getContext())) + paddingTop;
        } else {
            iRound = Math.round(getMeasuredWidth() / 1.91f);
        }
        int mode = View.MeasureSpec.getMode(itemSize);
        if (mode == Integer.MIN_VALUE) {
            iRound = Math.min(View.MeasureSpec.getSize(itemSize), iRound);
        } else if (mode == 1073741824) {
            iRound = View.MeasureSpec.getSize(itemSize);
        }
        int i2 = iRound - paddingTop;
        if (this.A05) {
            iA00 = Math.min(MW.A09, i2);
        } else {
            iA00 = A00(i2);
        }
        setMeasuredDimension(getMeasuredWidth(), iA00 + paddingTop);
        if (!this.A05) {
            setChildWidth((this.A00 * 2) + iA00);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C0569Eq
    public void setAdapter(@Nullable C4A c4a) {
        this.A06.A2L(c4a == null ? -1 : c4a.hashCode());
        super.setAdapter(c4a);
    }

    public void setChildSpacing(int i) {
        this.A00 = i;
    }

    public void setChildWidth(int i) {
        this.A01 = i;
        int measuredWidth = getMeasuredWidth();
        this.A06.A2M((((measuredWidth - getPaddingLeft()) - getPaddingRight()) - this.A01) / 2);
        this.A06.A2K(((double) this.A01) / ((double) measuredWidth));
    }

    public void setCurrentPosition(int i) {
        A22(i, false);
    }

    public void setOnPageChangedListener(MZ mz) {
        this.A04 = mz;
    }

    public void setShowTextInCarousel(boolean z) {
        this.A05 = z;
    }
}
