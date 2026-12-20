package com.facebook.ads.redexgen.X;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class GS {
    public static byte[] A0M;
    public static String[] A0N = {"GlVHckn51Vanl7Vih5Esv8zIqIMxBgkG", "Gu0mdIpKDUd91D8731Vgkf2rQInnPX0q", "LYxm1SmSDrFGckkqyRDu581qL7t4zqdr", "wLzi90m5JnQ3vlsc62fZXtuMGM726oCo", "LMTGU1aow53O5naV", "g0ywSDs0rh9PJAouvJPa5HkBHtmUXg07", "15rANKJrnjVxjOAN", "gGGCjWA2OtQnSQFuntVJeMpfRqk0w0Oj"};
    public static final int A0O;
    public static final int A0P;
    public static final int A0Q;
    public static final int[] A0R;
    public static final int[] A0S;
    public static final int[] A0T;
    public static final int[] A0U;
    public static final int[] A0V;
    public static final int[] A0W;
    public static final int[] A0X;
    public static final boolean[] A0Y;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public final List<SpannableString> A0L = new ArrayList();
    public final SpannableStringBuilder A0K = new SpannableStringBuilder();

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0M, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            int i5 = (bArrCopyOfRange[i4] ^ i3) ^ 47;
            String[] strArr = A0N;
            if (strArr[1].charAt(25) != strArr[0].charAt(25)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0N;
            strArr2[7] = "EGk9np7aMhyDNRiub589ymbWmiZaYsnv";
            strArr2[5] = "MoHjhkGHxknM09OundQuhqQ3IVB6xBhn";
            bArrCopyOfRange[i4] = (byte) i5;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A0M = new byte[]{87, 108, 103, 122, 114, 103, 97, 118, 103, 102, 34, 104, 119, 113, 118, 107, 100, 107, 97, 99, 118, 107, 109, 108, 34, 116, 99, 110, 119, 103, 56, 34};
    }

    static {
        A04();
        A0P = A01(2, 2, 2, 0);
        A0O = A01(0, 0, 0, 0);
        A0Q = A01(0, 0, 0, 3);
        A0V = new int[]{0, 0, 0, 0, 0, 2, 0};
        A0W = new int[]{0, 0, 0, 0, 0, 0, 2};
        A0X = new int[]{3, 3, 3, 3, 3, 3, 1};
        A0Y = new boolean[]{false, false, false, true, true, true, false};
        int i = A0O;
        int i2 = A0Q;
        A0U = new int[]{i, i2, i, i, i2, i, i};
        A0T = new int[]{0, 1, 2, 3, 4, 3, 4};
        A0S = new int[]{0, 0, 0, 0, 0, 3, 3};
        A0R = new int[]{i, i, i, i, i, i2, i2};
    }

    public GS() {
        A08();
    }

    public static int A00(int i, int i2, int i3) {
        return A01(i, i2, i3, 0);
    }

    public static int A01(int i, int i2, int alpha, int i3) {
        int i4;
        I6.A00(i, 0, 4);
        I6.A00(i2, 0, 4);
        I6.A00(alpha, 0, 4);
        I6.A00(i3, 0, 4);
        if (i3 == 0 || i3 == 1) {
            i4 = 255;
        } else if (i3 == 2) {
            i4 = 127;
        } else if (i3 != 3) {
            i4 = 255;
        } else {
            i4 = 0;
        }
        return Color.argb(i4, i > 1 ? 255 : 0, i2 > 1 ? 255 : 0, alpha > 1 ? 255 : 0);
    }

    private final SpannableString A02() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.A0K);
        int length = spannableStringBuilder.length();
        if (length > 0) {
            int length2 = this.A06;
            if (length2 != -1) {
                StyleSpan styleSpan = new StyleSpan(2);
                int length3 = this.A06;
                spannableStringBuilder.setSpan(styleSpan, length3, length, 33);
            }
            int length4 = this.A0C;
            if (length4 != -1) {
                UnderlineSpan underlineSpan = new UnderlineSpan();
                int length5 = this.A0C;
                spannableStringBuilder.setSpan(underlineSpan, length5, length, 33);
            }
            int length6 = this.A04;
            if (length6 != -1) {
                int length7 = this.A03;
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(length7);
                int length8 = this.A04;
                spannableStringBuilder.setSpan(foregroundColorSpan, length8, length, 33);
            }
            int length9 = this.A02;
            if (length9 != -1) {
                int length10 = this.A01;
                BackgroundColorSpan backgroundColorSpan = new BackgroundColorSpan(length10);
                int length11 = this.A02;
                spannableStringBuilder.setSpan(backgroundColorSpan, length11, length, 33);
            }
        }
        return new SpannableString(spannableStringBuilder);
    }

    public final C0979Ux A05() {
        Layout.Alignment alignment;
        float f;
        float f2;
        int i;
        int i2;
        if (A0H()) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i3 = 0; i3 < i; i3++) {
            spannableStringBuilder.append((CharSequence) this.A0L.get(i3));
            spannableStringBuilder.append('\n');
        }
        spannableStringBuilder.append((CharSequence) A02());
        int i4 = this.A07;
        if (i4 == 0) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else if (i4 == 1) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (i4 != 2) {
            if (i4 != 3) {
                throw new IllegalArgumentException(A03(0, 32, 45) + this.A07);
            }
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        if (this.A0H) {
            f = this.A05 / 99.0f;
            f2 = this.A0D / 99.0f;
        } else {
            f = this.A05 / 209.0f;
            f2 = this.A0D / 74.0f;
        }
        float f3 = (f * 0.9f) + 0.05f;
        float f4 = (0.9f * f2) + 0.05f;
        int i5 = this.A00;
        if (i5 % 3 == 0) {
            i = 0;
        } else if (i5 % 3 == 1) {
            i = 1;
        } else {
            i = 2;
        }
        int i6 = this.A00;
        int verticalAnchorType = i6 / 3;
        if (verticalAnchorType == 0) {
            i2 = 0;
        } else if (i6 / 3 == 1) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        int i7 = this.A0E;
        int horizontalAnchorType = A0O;
        return new C0979Ux(spannableStringBuilder, alignment, f4, 0, i, f3, i2, Float.MIN_VALUE, i7 != horizontalAnchorType, this.A0E, this.A09);
    }

    public final void A06() {
        int length = this.A0K.length();
        if (length > 0) {
            this.A0K.delete(length - 1, length);
        }
    }

    public final void A07() {
        this.A0L.clear();
        this.A0K.clear();
        this.A06 = -1;
        this.A0C = -1;
        this.A04 = -1;
        this.A02 = -1;
        this.A0A = 0;
    }

    public final void A08() {
        A07();
        this.A0G = false;
        this.A0J = false;
        this.A09 = 4;
        this.A0H = false;
        this.A0D = 0;
        this.A05 = 0;
        this.A00 = 0;
        this.A0B = 15;
        this.A0I = true;
        this.A07 = 0;
        this.A0F = 0;
        this.A08 = 0;
        int i = A0O;
        this.A0E = i;
        this.A03 = A0P;
        this.A01 = i;
    }

    public final void A09(char c) {
        if (c == '\n') {
            this.A0L.add(A02());
            this.A0K.clear();
            if (this.A06 != -1) {
                this.A06 = 0;
            }
            if (this.A0C != -1) {
                this.A0C = 0;
            }
            if (this.A04 != -1) {
                this.A04 = 0;
            }
            if (this.A02 != -1) {
                this.A02 = 0;
            }
            while (true) {
                boolean z = this.A0I;
                if (A0N[3].charAt(24) == '0') {
                    throw new RuntimeException();
                }
                String[] strArr = A0N;
                strArr[7] = "aB8IqMkBKAtMJJQueiQkJXGZRWNVG1wc";
                strArr[5] = "HNBMfcg7Bwld4TPuQ9QkuhinF76Nerqg";
                if ((z && this.A0L.size() >= this.A0B) || this.A0L.size() >= 15) {
                    this.A0L.remove(0);
                } else {
                    return;
                }
            }
        } else {
            this.A0K.append(c);
        }
    }

    public final void A0A(int i, int i2) {
        if (this.A0A != i) {
            A09('\n');
        }
        this.A0A = i;
    }

    public final void A0B(int i, int i2, int i3) {
        int i4;
        int i5;
        if (this.A04 != -1 && (i5 = this.A03) != i) {
            this.A0K.setSpan(new ForegroundColorSpan(i5), this.A04, this.A0K.length(), 33);
        }
        if (i != A0P) {
            this.A04 = this.A0K.length();
            this.A03 = i;
        }
        if (this.A02 != -1 && (i4 = this.A01) != i2) {
            this.A0K.setSpan(new BackgroundColorSpan(i4), this.A02, this.A0K.length(), 33);
        }
        if (i2 != A0O) {
            this.A02 = this.A0K.length();
            String[] strArr = A0N;
            if (strArr[6].length() != strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0N;
            strArr2[6] = "OSAarCZoTwMbWIGA";
            strArr2[4] = "WpQvoscifbPqGooX";
            this.A01 = i2;
        }
    }

    public final void A0C(int i, int i2, int i3, boolean z, boolean z2, int i4, int i5) {
        if (this.A06 != -1) {
            if (!z) {
                this.A0K.setSpan(new StyleSpan(2), this.A06, this.A0K.length(), 33);
                this.A06 = -1;
            }
        } else if (z) {
            this.A06 = this.A0K.length();
        }
        if (this.A0C != -1) {
            if (!z2) {
                this.A0K.setSpan(new UnderlineSpan(), this.A0C, this.A0K.length(), 33);
                this.A0C = -1;
                return;
            }
            return;
        }
        if (!z2) {
            return;
        }
        this.A0C = this.A0K.length();
    }

    public final void A0D(int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
        this.A0E = i;
        this.A07 = i6;
    }

    public final void A0E(boolean z) {
        this.A0J = z;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0056  */
    /* JADX WARN: Code duplicated, block: B:27:0x0067 A[EDGE_INSN: B:27:0x0067->B:15:0x0067 BREAK  A[LOOP:0: B:5:0x0024->B:14:0x0060], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0060 A[SYNTHETIC] */
    public final void A0F(boolean z, boolean z2, boolean z3, int i, boolean z4, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.A0G = true;
        this.A0J = z;
        this.A0I = z2;
        this.A09 = i;
        this.A0H = z4;
        this.A0D = i2;
        this.A05 = i3;
        this.A00 = i6;
        if (this.A0B != i4 + 1) {
            this.A0B = i4 + 1;
            while (true) {
                if (z2) {
                    int size = this.A0L.size();
                    String[] strArr = A0N;
                    if (strArr[7].charAt(15) != strArr[5].charAt(15)) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A0N;
                    strArr2[7] = "EXpWdjiBi1mKPV7ugtu9QNhbKu2j8WKd";
                    strArr2[5] = "slA42LvVtkzyGudujTr9E5uQpxev7D1e";
                    if (size >= this.A0B) {
                        continue;
                    } else if (this.A0L.size() >= 15) {
                        break;
                    }
                } else if (this.A0L.size() >= 15) {
                    break;
                    break;
                }
                this.A0L.remove(0);
            }
        }
        if (i7 != 0 && this.A0F != i7) {
            this.A0F = i7;
            int windowStyleIdIndex = i7 - 1;
            A0D(A0U[windowStyleIdIndex], A0Q, A0Y[windowStyleIdIndex], 0, A0W[windowStyleIdIndex], A0X[windowStyleIdIndex], A0V[windowStyleIdIndex]);
        }
        if (i8 != 0 && this.A08 != i8) {
            this.A08 = i8;
            int penStyleIdIndex = i8 - 1;
            A0C(0, 1, 1, false, false, A0S[penStyleIdIndex], A0T[penStyleIdIndex]);
            A0B(A0P, A0R[penStyleIdIndex], A0O);
        }
    }

    public final boolean A0G() {
        return this.A0G;
    }

    public final boolean A0H() {
        return !A0G() || (this.A0L.isEmpty() && this.A0K.length() == 0);
    }

    public final boolean A0I() {
        return this.A0J;
    }
}
