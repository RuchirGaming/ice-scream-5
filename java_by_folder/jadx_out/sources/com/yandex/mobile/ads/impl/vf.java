package com.yandex.mobile.ads.impl;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.C;
import com.google.common.base.Ascii;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class vf extends tz {
    private final yk a;
    private boolean b;
    private int c;
    private int d;
    private String e;
    private float f;
    private int g;

    public vf(List<byte[]> list) {
        super("Tx3gDecoder");
        this.a = new yk();
        String str = C.SANS_SERIF_NAME;
        if (list != null && list.size() == 1 && (list.get(0).length == 48 || list.get(0).length == 53)) {
            byte[] bArr = list.get(0);
            this.c = bArr[24];
            this.d = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
            this.e = "Serif".equals(yw.a(bArr, 43, bArr.length - 43)) ? C.SERIF_NAME : str;
            this.g = bArr[25] * Ascii.DC4;
            boolean z = (bArr[0] & 32) != 0;
            this.b = z;
            if (z) {
                float f = ((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / this.g;
                this.f = f;
                this.f = yw.a(f, 0.0f, 0.95f);
                return;
            }
            this.f = 0.85f;
            return;
        }
        this.c = 0;
        this.d = -1;
        this.e = C.SANS_SERIF_NAME;
        this.b = false;
        this.f = 0.85f;
    }

    @Override // com.yandex.mobile.ads.impl.tz
    protected final ub a(byte[] bArr, int i, boolean z) throws ud {
        String strA;
        char cF;
        this.a.a(bArr, i);
        yk ykVar = this.a;
        a(ykVar.b() >= 2);
        int iH = ykVar.h();
        if (iH == 0) {
            strA = "";
        } else if (ykVar.b() >= 2 && ((cF = ykVar.f()) == 65279 || cF == 65534)) {
            strA = ykVar.a(iH, Charset.forName(C.UTF16_NAME));
        } else {
            strA = ykVar.a(iH, Charset.forName(C.UTF8_NAME));
        }
        if (strA.isEmpty()) {
            return vg.a;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strA);
        a(spannableStringBuilder, this.c, 0, 0, spannableStringBuilder.length(), 16711680);
        b(spannableStringBuilder, this.d, -1, 0, spannableStringBuilder.length(), 16711680);
        String str = this.e;
        int length = spannableStringBuilder.length();
        if (str != C.SANS_SERIF_NAME) {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length, 16711713);
        }
        float fA = this.f;
        while (this.a.b() >= 8) {
            int iD = this.a.d();
            int iO = this.a.o();
            int iO2 = this.a.o();
            if (iO2 == 1937013100) {
                a(this.a.b() >= 2);
                int iH2 = this.a.h();
                for (int i2 = 0; i2 < iH2; i2++) {
                    yk ykVar2 = this.a;
                    a(ykVar2.b() >= 12);
                    int iH3 = ykVar2.h();
                    int iH4 = ykVar2.h();
                    ykVar2.d(2);
                    int iG = ykVar2.g();
                    ykVar2.d(1);
                    int iO3 = ykVar2.o();
                    a(spannableStringBuilder, iG, this.c, iH3, iH4, 0);
                    b(spannableStringBuilder, iO3, this.d, iH3, iH4, 0);
                }
            } else if (iO2 == 1952608120 && this.b) {
                a(this.a.b() >= 2);
                fA = yw.a(this.a.h() / this.g, 0.0f, 0.95f);
            }
            this.a.c(iD + iO);
        }
        return new vg(new ty(spannableStringBuilder, (Layout.Alignment) null, fA, 0, 0, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f));
    }

    private static void a(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            int i6 = i5 | 33;
            boolean z = (i & 1) != 0;
            boolean z2 = (i & 2) != 0;
            if (z) {
                if (z2) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i3, i4, i6);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, i6);
                }
            } else if (z2) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, i6);
            }
            boolean z3 = (i & 4) != 0;
            if (z3) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, i6);
            }
            if (z3 || z || z2) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i3, i4, i6);
        }
    }

    private static void b(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i >>> 8) | ((i & 255) << 24)), i3, i4, i5 | 33);
        }
    }

    private static void a(boolean z) throws ud {
        if (!z) {
            throw new ud("Unexpected subtitle format.");
        }
    }
}
