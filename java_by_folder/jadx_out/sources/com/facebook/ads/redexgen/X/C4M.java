package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4M, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public abstract class C4M {
    public static byte[] A0I;
    public static String[] A0J = {"NGwI4w5wjKKwr8vIXUEBgcadgt82Mvhc", "UEWVJJvMFTFlt7hH7ERCIJOXwkHPD", "VrTEPZjwbsMyuvHOm", "2WwBzOWctlsBfaK16SO", "SN9IkStz5", "kDHla2kaeJhueA2usdy0jZceB2KGO", "Oz8ehwpCKAgd43CqPtwSSE9zN5", "pRsAYaXPUkY6EiG3qKZOmbtQ8"};
    public int A00;
    public C02993k A01;

    @Nullable
    public C4Z A02;
    public C0569Eq A03;
    public boolean A08;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public final InterfaceC03224h A0G = new C1202bW(this);
    public final InterfaceC03224h A0H = new C1201bV(this);
    public C03244j A04 = new C03244j(this.A0G);
    public C03244j A05 = new C03244j(this.A0H);
    public boolean A09 = false;
    public boolean A07 = false;
    public boolean A06 = false;
    public boolean A0F = true;
    public boolean A0E = true;

    public static String A07(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0I, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 75);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        byte[] bArr = {-2, 33, 33, 34, 33, -35, 19, 38, 34, 52, -35, 37, Ascii.RS, 48, -35, Ascii.SI, 34, 32, 54, 32, 41, 34, 47, 19, 38, 34, 52, -35, Ascii.RS, 48, -35, 45, Ascii.RS, 47, 34, 43, 49, -35, Ascii.US, 50, 49, -35, 51, 38, 34, 52, -35, 38, 48, -35, 43, 44, 49, -35, Ascii.RS, -35, 47, 34, Ascii.RS, 41, -35, 32, 37, 38, 41, 33, -21, -35, Ascii.DC2, 43, 35, 38, 41, 49, 34, 47, 34, 33, -35, 38, 43, 33, 34, 53, -9, -35, -5, 8, 8, 9, Ascii.SO, -70, 7, 9, Ascii.DLE, -1, -70, -5, -70, -3, 2, 3, 6, -2, -70, 0, Ascii.FF, 9, 7, -70, 8, 9, 8, -57, -1, Ascii.DC2, 3, Ascii.CR, Ascii.SO, 3, 8, 1, -70, 3, 8, -2, -1, Ascii.DC2, -44, -80, -61, -63, -41, -63, -54, -61, -48, -76, -57, -61, -43, 9, Ascii.US, 37, -48, Ascii.GS, 37, 35, 36, -48, Ascii.US, 38, Ascii.NAK, 34, 34, Ascii.EM, Ascii.DC4, Ascii.NAK, -48, Ascii.US, Ascii.RS, -4, 17, 41, Ascii.US, 37, 36, -13, Ascii.CAN, Ascii.EM, Ascii.FS, Ascii.DC4, 34, Ascii.NAK, Ascii.RS, -40, 2, Ascii.NAK, 19, 41, 19, Ascii.FS, Ascii.NAK, 34, -48, 34, Ascii.NAK, 19, 41, 19, Ascii.FS, Ascii.NAK, 34, -36, -48, 3, 36, 17, 36, Ascii.NAK, -48, 35, 36, 17, 36, Ascii.NAK, -39, -48, -78, -56, -50, 121, -58, -50, -52, -51, 121, -56, -49, -66, -53, -53, -62, -67, -66, 121, -52, -58, -56, -56, -51, -63, -84, -68, -53, -56, -59, -59, -83, -56, -87, -56, -52, -62, -51, -62, -56, -57, 121, -51, -56, 121, -52, -50, -55, -55, -56, -53, -51, 121, -52, -58, -56, -56, -51, -63, 121, -52, -68, -53, -56, -59, -59, -62, -57, -64};
        String[] strArr = A0J;
        if (strArr[2].length() == strArr[4].length()) {
            throw new RuntimeException();
        }
        A0J[6] = "kyP20liVKsmkdJ";
        A0I = bArr;
    }

    public abstract C4N A1s();

    static {
        A08();
    }

    public static int A00(int mode, int size, int i) {
        int mode2 = View.MeasureSpec.getMode(mode);
        int size2 = View.MeasureSpec.getSize(mode);
        if (mode2 == Integer.MIN_VALUE) {
            return Math.min(size2, Math.max(size, i));
        }
        if (mode2 != 1073741824) {
            return Math.max(size, i);
        }
        return size2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0067  */
    public static int A01(int i, int resultSize, int i2, int i3, boolean z) {
        int size = Math.max(0, i - i2);
        int i4 = 0;
        int i5 = 0;
        if (z) {
            if (i3 >= 0) {
                i4 = i3;
                String[] strArr = A0J;
                if (strArr[5].length() == strArr[1].length()) {
                    A0J[6] = "ru0BYCJI67FO4KgBABZqajada";
                    i5 = 1073741824;
                }
                throw new RuntimeException();
            }
            if (i3 == -1) {
                if (resultSize == Integer.MIN_VALUE) {
                    i4 = size;
                    i5 = resultSize;
                } else if (resultSize != 0) {
                    if (resultSize == 1073741824) {
                        i4 = size;
                        i5 = resultSize;
                    }
                } else {
                    i4 = 0;
                    i5 = 0;
                }
            } else if (i3 == -2) {
                i4 = 0;
                if (A0J[7].length() != 8) {
                    A0J[7] = "MUtJOOU4WeR0TtYG1JH";
                    i5 = 0;
                } else {
                    i5 = 0;
                }
            }
            return View.MeasureSpec.makeMeasureSpec(i4, i5);
        }
        if (i3 >= 0) {
            i4 = i3;
            i5 = 1073741824;
        } else if (i3 == -1) {
            i4 = size;
            i5 = resultSize;
        } else if (i3 == -2) {
            i4 = size;
            if (A0J[0].charAt(31) != 'p') {
                String[] strArr2 = A0J;
                strArr2[2] = "mbdH64CAyADsqDHKi";
                strArr2[4] = "uvhJn14mL";
                i5 = (resultSize == Integer.MIN_VALUE || resultSize == 1073741824) ? Integer.MIN_VALUE : 0;
            }
            throw new RuntimeException();
        }
        return View.MeasureSpec.makeMeasureSpec(i4, i5);
    }

    private final int A02(View view) {
        return ((C4N) view.getLayoutParams()).A03.bottom;
    }

    private final int A03(View view) {
        return ((C4N) view.getLayoutParams()).A03.left;
    }

    private final int A04(View view) {
        return ((C4N) view.getLayoutParams()).A03.right;
    }

    private final int A05(View view) {
        return ((C4N) view.getLayoutParams()).A03.top;
    }

    private final int A06(C4U c4u, C03164b c03164b) {
        return 0;
    }

    private final void A09(int i) {
        A0C(i, A0t(i));
    }

    private final void A0A(int i) {
        if (A0t(i) != null) {
            this.A01.A0D(i);
        }
    }

    private final void A0B(int i, int i2) {
        View viewA0t = A0t(i);
        if (viewA0t != null) {
            A09(i);
            A0E(viewA0t, i2);
        } else {
            throw new IllegalArgumentException(A07(85, 44, 79) + i + this.A03.toString());
        }
    }

    private void A0C(int i, View view) {
        this.A01.A0C(i);
    }

    private final void A0D(View view) {
        this.A01.A0F(view);
    }

    private final void A0E(View view, int i) {
        A0F(view, i, (C4N) view.getLayoutParams());
    }

    private final void A0F(View view, int i, C4N c4n) {
        AbstractC03194e abstractC03194eA0G = C0569Eq.A0G(view);
        if (abstractC03194eA0G.A0c()) {
            this.A03.A0t.A09(abstractC03194eA0G);
        } else {
            C03274m c03274m = this.A03.A0t;
            String[] strArr = A0J;
            if (strArr[5].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            A0J[0] = "mtQ3Ck4zhf6OC1ISSa3eadAcnNcPftbe";
            c03274m.A0A(abstractC03194eA0G);
        }
        this.A01.A0H(view, i, c4n, abstractC03194eA0G.A0c());
    }

    private void A0G(View view, int currentIndex, boolean z) {
        AbstractC03194e abstractC03194eA0G = C0569Eq.A0G(view);
        if (z || abstractC03194eA0G.A0c()) {
            this.A03.A0t.A09(abstractC03194eA0G);
        } else {
            this.A03.A0t.A0A(abstractC03194eA0G);
        }
        C4N c4n = (C4N) view.getLayoutParams();
        if (abstractC03194eA0G.A0i() || abstractC03194eA0G.A0d()) {
            if (abstractC03194eA0G.A0d()) {
                abstractC03194eA0G.A0S();
            } else {
                abstractC03194eA0G.A0O();
            }
            this.A01.A0H(view, currentIndex, view.getLayoutParams(), false);
        } else {
            ViewParent parent = view.getParent();
            C0569Eq c0569Eq = this.A03;
            String[] strArr = A0J;
            if (strArr[5].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            A0J[7] = "5ABI9jSeQ";
            if (parent == c0569Eq) {
                int iA07 = this.A01.A07(view);
                if (currentIndex == -1) {
                    currentIndex = this.A01.A05();
                }
                if (iA07 != -1) {
                    if (iA07 != currentIndex) {
                        this.A03.A06.A0B(iA07, currentIndex);
                    }
                } else {
                    throw new IllegalStateException(A07(0, 85, 114) + this.A03.indexOfChild(view) + this.A03.A1I());
                }
            } else {
                this.A01.A0I(view, currentIndex, false);
                c4n.A01 = true;
                C4Z c4z = this.A02;
                if (c4z != null && c4z.A0F()) {
                    this.A02.A0C(view);
                }
            }
        }
        if (c4n.A02) {
            abstractC03194eA0G.A0H.invalidate();
            c4n.A02 = false;
        }
    }

    private final void A0H(View view, Rect rect) {
        C0569Eq.A0p(view, rect);
    }

    private void A0J(C4U c4u, int i, View view) {
        AbstractC03194e abstractC03194eA0G = C0569Eq.A0G(view);
        if (abstractC03194eA0G.A0h()) {
            return;
        }
        if (abstractC03194eA0G.A0b() && !abstractC03194eA0G.A0c() && !this.A03.A04.A0A()) {
            A0A(i);
            c4u.A0b(abstractC03194eA0G);
        } else {
            A09(i);
            c4u.A0W(view);
            this.A03.A0t.A0C(abstractC03194eA0G);
        }
    }

    private final void A0K(C4U c4u, C03164b c03164b, AccessibilityEvent accessibilityEvent) {
        C0569Eq c0569Eq = this.A03;
        if (c0569Eq == null || accessibilityEvent == null) {
            return;
        }
        boolean z = true;
        if (A0J[6].length() == 1) {
            throw new RuntimeException();
        }
        String[] strArr = A0J;
        strArr[2] = "A1LbQwkKC8kdEmdjm";
        strArr[4] = "mpAFCzQjd";
        if (!c0569Eq.canScrollVertically(1) && !this.A03.canScrollVertically(-1) && !this.A03.canScrollHorizontally(-1) && !this.A03.canScrollHorizontally(1)) {
            z = false;
        }
        accessibilityEvent.setScrollable(z);
        if (A0J[7].length() != 8) {
            A0J[0] = "LKoEdNrfwYhRE769hHSL4lsoF7TmWWKx";
            if (this.A03.A04 == null) {
                return;
            }
        } else if (this.A03.A04 == null) {
            return;
        }
        accessibilityEvent.setItemCount(this.A03.A04.A0D());
    }

    private final void A0L(C4U c4u, C03164b c03164b, C3Q c3q) {
        if (this.A03.canScrollVertically(-1) || this.A03.canScrollHorizontally(-1)) {
            c3q.A0N(8192);
            c3q.A0R(true);
        }
        if (this.A03.canScrollVertically(1) || this.A03.canScrollHorizontally(1)) {
            c3q.A0N(4096);
            String[] strArr = A0J;
            if (strArr[5].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0J;
            strArr2[2] = "WKK7ZU1nOyoZ4isR3";
            strArr2[4] = "S1xUaVTVF";
            c3q.A0R(true);
        }
        c3q.A0P(C3N.A00(A0r(c4u, c03164b), A0q(c4u, c03164b), A0P(c4u, c03164b), A06(c4u, c03164b)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0M(C4Z c4z) {
        if (this.A02 == c4z) {
            this.A02 = null;
        }
    }

    private final boolean A0N() {
        C4Z c4z = this.A02;
        return c4z != null && c4z.A0F();
    }

    public static boolean A0O(int specMode, int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (i2 > 0 && specMode != i2) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= specMode;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == specMode;
        }
        return true;
    }

    private final boolean A0P(C4U c4u, C03164b c03164b) {
        return false;
    }

    private final boolean A0Q(C4U c4u, C03164b c03164b, int hScroll, Bundle bundle) {
        C0569Eq c0569Eq = this.A03;
        if (c0569Eq == null) {
            return false;
        }
        int iA0X = 0;
        int iA0f = 0;
        if (hScroll == 4096) {
            if (c0569Eq.canScrollVertically(1)) {
                iA0X = (A0X() - A0g()) - A0d();
            }
            if (this.A03.canScrollHorizontally(1)) {
                int iA0h = A0h();
                int iA0e = A0e();
                if (A0J[7].length() == 8) {
                    throw new RuntimeException();
                }
                A0J[7] = "6TTpYbQ6a4";
                iA0f = (iA0h - iA0e) - A0f();
            }
        } else if (hScroll == 8192) {
            if (c0569Eq.canScrollVertically(-1)) {
                iA0X = -((A0X() - A0g()) - A0d());
            }
            if (this.A03.canScrollHorizontally(-1)) {
                iA0f = -((A0h() - A0e()) - A0f());
            }
        }
        if (iA0X == 0 && iA0f == 0) {
            return false;
        }
        this.A03.scrollBy(iA0f, iA0X);
        return true;
    }

    private final boolean A0R(C4U c4u, C03164b c03164b, View view, int i, Bundle bundle) {
        return false;
    }

    private boolean A0S(C0569Eq c0569Eq, int parentLeft, int parentTop) {
        View focusedChild = c0569Eq.getFocusedChild();
        if (focusedChild == null) {
            return false;
        }
        int iA0e = A0e();
        int iA0g = A0g();
        int iA0h = A0h() - A0f();
        int iA0X = A0X() - A0d();
        Rect rect = this.A03.A0p;
        A0H(focusedChild, rect);
        if (rect.left - parentLeft >= iA0h || rect.right - parentLeft <= iA0e || rect.top - parentTop >= iA0X || rect.bottom - parentTop <= iA0g) {
            return false;
        }
        if (A0J[3].length() == 28) {
            throw new RuntimeException();
        }
        A0J[0] = "D1nd79aIos3YYe4Hq7EzCaafqnQh2NEe";
        return true;
    }

    @Deprecated
    private final boolean A0T(C0569Eq c0569Eq, View view, View view2) {
        return A0N() || c0569Eq.A1u();
    }

    private int[] A0U(View view, Rect rect) {
        int[] iArr = new int[2];
        int childLeft = A0e();
        int childTop = A0g();
        int offScreenLeft = A0h() - A0f();
        int iA0X = A0X();
        int parentRight = A0d();
        int offScreenRight = iA0X - parentRight;
        int left = view.getLeft();
        int parentRight2 = rect.left;
        int i = left + parentRight2;
        int parentRight3 = view.getScrollX();
        int offScreenBottom = i - parentRight3;
        int top = view.getTop();
        int parentRight4 = rect.top;
        int i2 = top + parentRight4;
        int parentRight5 = view.getScrollY();
        int i3 = i2 - parentRight5;
        int iWidth = rect.width() + offScreenBottom;
        int iHeight = rect.height() + i3;
        int childBottom = offScreenBottom - childLeft;
        int iMin = Math.min(0, childBottom);
        int childBottom2 = i3 - childTop;
        int iMin2 = Math.min(0, childBottom2);
        int offScreenTop = iWidth - offScreenLeft;
        int iMax = Math.max(0, offScreenTop);
        int iMax2 = Math.max(0, iHeight - offScreenRight);
        int parentTop = A0a();
        if (parentTop == 1) {
            if (iMax == 0) {
                iMax = Math.max(iMin, iWidth - offScreenLeft);
            }
        } else {
            iMax = iMin != 0 ? iMin : Math.min(offScreenBottom - childLeft, iMax);
        }
        if (iMin2 == 0) {
            iMin2 = Math.min(i3 - childTop, iMax2);
        }
        iArr[0] = iMax;
        iArr[1] = iMin2;
        int parentTop2 = A0J[0].charAt(31);
        if (parentTop2 == 112) {
            throw new RuntimeException();
        }
        A0J[0] = "97vXAXgJ0WxvI5IvBZpOR2Ky1DZNuVnu";
        return iArr;
    }

    public final int A0V() {
        return -1;
    }

    public final int A0W() {
        C02993k c02993k = this.A01;
        if (c02993k != null) {
            return c02993k.A05();
        }
        return 0;
    }

    public final int A0X() {
        return this.A0A;
    }

    public final int A0Y() {
        return this.A0B;
    }

    public final int A0Z() {
        C0569Eq c0569Eq = this.A03;
        C4A adapter = c0569Eq != null ? c0569Eq.getAdapter() : null;
        if (adapter != null) {
            return adapter.A0D();
        }
        return 0;
    }

    public final int A0a() {
        return AnonymousClass31.A01(this.A03);
    }

    public final int A0b() {
        return AnonymousClass31.A02(this.A03);
    }

    public final int A0c() {
        return AnonymousClass31.A03(this.A03);
    }

    public final int A0d() {
        C0569Eq c0569Eq = this.A03;
        if (c0569Eq != null) {
            return c0569Eq.getPaddingBottom();
        }
        return 0;
    }

    public final int A0e() {
        C0569Eq c0569Eq = this.A03;
        if (c0569Eq != null) {
            return c0569Eq.getPaddingLeft();
        }
        return 0;
    }

    public final int A0f() {
        C0569Eq c0569Eq = this.A03;
        if (c0569Eq != null) {
            return c0569Eq.getPaddingRight();
        }
        return 0;
    }

    public final int A0g() {
        C0569Eq c0569Eq = this.A03;
        if (c0569Eq != null) {
            return c0569Eq.getPaddingTop();
        }
        return 0;
    }

    public final int A0h() {
        return this.A0C;
    }

    public final int A0i() {
        return this.A0D;
    }

    public final int A0j(View view) {
        return view.getBottom() + A02(view);
    }

    public final int A0k(View view) {
        return view.getLeft() - A03(view);
    }

    public final int A0l(View view) {
        Rect rect = ((C4N) view.getLayoutParams()).A03;
        return view.getMeasuredHeight() + rect.top + rect.bottom;
    }

    public final int A0m(View view) {
        Rect rect = ((C4N) view.getLayoutParams()).A03;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    public final int A0n(View view) {
        return view.getRight() + A04(view);
    }

    public final int A0o(View view) {
        return view.getTop() - A05(view);
    }

    public final int A0p(View view) {
        return ((C4N) view.getLayoutParams()).A00();
    }

    public int A0q(C4U c4u, C03164b c03164b) {
        C0569Eq c0569Eq = this.A03;
        if (c0569Eq == null || c0569Eq.A04 == null || !A24()) {
            return 1;
        }
        return this.A03.A04.A0D();
    }

    public int A0r(C4U c4u, C03164b c03164b) {
        C0569Eq c0569Eq = this.A03;
        if (c0569Eq == null || c0569Eq.A04 == null || !A25()) {
            return 1;
        }
        return this.A03.A04.A0D();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005b A[RETURN] */
    public final View A0s() {
        C0569Eq c0569Eq = this.A03;
        if (c0569Eq == null) {
            return null;
        }
        View focusedChild = c0569Eq.getFocusedChild();
        String[] strArr = A0J;
        if (strArr[5].length() != strArr[1].length()) {
            throw new RuntimeException();
        }
        A0J[3] = "iiKud1wfkCloFGZ1U";
        if (focusedChild != null) {
            C02993k c02993k = this.A01;
            String[] strArr2 = A0J;
            if (strArr2[5].length() != strArr2[1].length()) {
                A0J[0] = "7ET4ZuKdeEmot2qkcvXky1gJdqYIXUUX";
                if (!c02993k.A0K(focusedChild)) {
                    return focusedChild;
                }
            } else {
                A0J[7] = "xPYIlKgRfeB9qWlMIQGlIgoODb";
                if (!c02993k.A0K(focusedChild)) {
                    return focusedChild;
                }
            }
        }
        return null;
    }

    public final View A0t(int i) {
        C02993k c02993k = this.A01;
        if (c02993k != null) {
            return c02993k.A09(i);
        }
        return null;
    }

    public final View A0u(View view, int i) {
        return null;
    }

    public C4N A0v(Context context, AttributeSet attributeSet) {
        return new C4N(context, attributeSet);
    }

    public C4N A0w(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C4N) {
            return new C4N((C4N) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C4N((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C4N(layoutParams);
    }

    public final void A0x() {
        C4Z c4z = this.A02;
        if (c4z != null) {
            c4z.A09();
        }
    }

    public final void A0y() {
        C0569Eq c0569Eq = this.A03;
        if (c0569Eq != null) {
            c0569Eq.requestLayout();
        }
    }

    public final void A0z(int i) {
        C0569Eq c0569Eq = this.A03;
        if (c0569Eq != null) {
            c0569Eq.A1T(i);
        }
    }

    public final void A10(int i) {
        C0569Eq c0569Eq = this.A03;
        if (c0569Eq != null) {
            c0569Eq.A1U(i);
        }
    }

    public final void A11(int i, int i2) {
        this.A0C = View.MeasureSpec.getSize(i);
        this.A0D = View.MeasureSpec.getMode(i);
        if (this.A0D == 0 && !C0569Eq.A1B) {
            this.A0C = 0;
        }
        this.A0A = View.MeasureSpec.getSize(i2);
        this.A0B = View.MeasureSpec.getMode(i2);
        if (this.A0B == 0 && !C0569Eq.A1B) {
            this.A0A = 0;
        }
    }

    public final void A12(int minX, int minY) {
        int maxX = A0W();
        if (maxX == 0) {
            this.A03.A1a(minX, minY);
            return;
        }
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MAX_VALUE;
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MIN_VALUE;
        for (int i5 = 0; i5 < maxX; i5++) {
            View viewA0t = A0t(i5);
            Rect rect = this.A03.A0p;
            A0H(viewA0t, rect);
            int maxY = rect.left;
            if (maxY < i) {
                i = rect.left;
            }
            int maxY2 = rect.right;
            if (maxY2 > i3) {
                i3 = rect.right;
            }
            int maxY3 = rect.top;
            if (maxY3 < i2) {
                i2 = rect.top;
            }
            int maxY4 = rect.bottom;
            if (maxY4 > i4) {
                i4 = rect.bottom;
            }
        }
        this.A03.A0p.set(i, i2, i3, i4);
        String[] strArr = A0J;
        String str = strArr[2];
        String str2 = strArr[4];
        int length = str.length();
        int maxY5 = str2.length();
        if (length == maxY5) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0J;
        strArr2[2] = "hT857kPIBtMq0qM94";
        strArr2[4] = "qfhhOTku3";
        A15(this.A03.A0p, minX, minY);
    }

    public final void A13(int i, int i2) {
        this.A03.setMeasuredDimension(i, i2);
    }

    public final void A14(int i, C4U c4u) {
        View viewA0t = A0t(i);
        A0A(i);
        c4u.A0X(viewA0t);
    }

    public void A15(Rect rect, int i, int i2) {
        A13(A00(i, rect.width() + A0e() + A0f(), A0c()), A00(i2, rect.height() + A0g() + A0d(), A0b()));
    }

    public final void A16(View view) {
        A18(view, -1);
    }

    public final void A17(View view) {
        A19(view, -1);
    }

    public final void A18(View view, int i) {
        A0G(view, i, true);
    }

    public final void A19(View view, int i) {
        A0G(view, i, false);
    }

    public final void A1A(View view, int i, int i2) {
        C4N c4n = (C4N) view.getLayoutParams();
        Rect rectA1E = this.A03.A1E(view);
        int i3 = i + rectA1E.left + rectA1E.right;
        int i4 = i2 + rectA1E.top + rectA1E.bottom;
        int iA01 = A01(A0h(), A0i(), A0e() + A0f() + c4n.leftMargin + c4n.rightMargin + i3, c4n.width, A24());
        int iA02 = A01(A0X(), A0Y(), A0g() + A0d() + c4n.topMargin + c4n.bottomMargin + i4, c4n.height, A25());
        if (A1a(view, iA01, iA02, c4n)) {
            view.measure(iA01, iA02);
        }
    }

    public final void A1B(View view, int i, int i2, int i3, int i4) {
        C4N c4n = (C4N) view.getLayoutParams();
        Rect rect = c4n.A03;
        view.layout(rect.left + i + c4n.leftMargin, rect.top + i2 + c4n.topMargin, (i3 - rect.right) - c4n.rightMargin, (i4 - rect.bottom) - c4n.bottomMargin);
    }

    public final void A1C(View view, C3Q c3q) {
        AbstractC03194e abstractC03194eA0G = C0569Eq.A0G(view);
        if (abstractC03194eA0G != null && !abstractC03194eA0G.A0c() && !this.A01.A0K(abstractC03194eA0G.A0H)) {
            A1K(this.A03.A0r, this.A03.A0s, view, c3q);
        }
    }

    public final void A1D(View view, C4U c4u) {
        A0D(view);
        c4u.A0X(view);
    }

    public final void A1E(View view, boolean z, Rect rect) {
        Matrix matrix;
        if (z) {
            Rect rect2 = ((C4N) view.getLayoutParams()).A03;
            rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        } else {
            rect.set(0, 0, view.getWidth(), view.getHeight());
        }
        if (this.A03 != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.A03.A0q;
            rectF.set(rect);
            matrix.mapRect(rectF);
            int iFloor = (int) Math.floor(rectF.left);
            int iFloor2 = (int) Math.floor(rectF.top);
            float f = rectF.right;
            String[] strArr = A0J;
            if (strArr[5].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            A0J[7] = "WbBFuKAltYM";
            rect.set(iFloor, iFloor2, (int) Math.ceil(f), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public final void A1F(C3Q c3q) {
        A0L(this.A03.A0r, this.A03.A0s, c3q);
    }

    public final void A1G(C4U c4u) {
        int iA0E = c4u.A0E();
        for (int i = iA0E - 1; i >= 0; i--) {
            View viewA0F = c4u.A0F(i);
            AbstractC03194e abstractC03194eA0G = C0569Eq.A0G(viewA0F);
            if (!abstractC03194eA0G.A0h()) {
                abstractC03194eA0G.A0Z(false);
                if (abstractC03194eA0G.A0e()) {
                    this.A03.removeDetachedView(viewA0F, false);
                }
                if (this.A03.A05 != null) {
                    this.A03.A05.A0K(abstractC03194eA0G);
                }
                abstractC03194eA0G.A0Z(true);
                c4u.A0V(viewA0F);
            }
        }
        c4u.A0L();
        if (iA0E > 0) {
            this.A03.invalidate();
        }
    }

    public final void A1H(C4U c4u) {
        for (int iA0W = A0W() - 1; iA0W >= 0; iA0W--) {
            View v = A0t(iA0W);
            A0J(c4u, iA0W, v);
        }
    }

    public final void A1I(C4U c4u) {
        for (int iA0W = A0W() - 1; iA0W >= 0; iA0W--) {
            if (!C0569Eq.A0G(A0t(iA0W)).A0h()) {
                A14(iA0W, c4u);
            }
        }
    }

    public void A1J(C4U c4u, C03164b c03164b, int i, int i2) {
        this.A03.A1a(i, i2);
    }

    public void A1K(C4U c4u, C03164b c03164b, View view, C3Q c3q) {
        int iA0p = A25() ? A0p(view) : 0;
        int iA0p2 = A24() ? A0p(view) : 0;
        String[] strArr = A0J;
        if (strArr[5].length() != strArr[1].length()) {
            throw new RuntimeException();
        }
        A0J[3] = "h476R5jl";
        c3q.A0Q(C3O.A00(iA0p, 1, iA0p2, 1, false, false));
    }

    public final void A1L(C4Z c4z) {
        C4Z c4z2 = this.A02;
        if (c4z2 != null && c4z != c4z2 && c4z2.A0F()) {
            this.A02.A09();
        }
        this.A02 = c4z;
        this.A02.A0D(this.A03, this);
    }

    public void A1M(C0569Eq c0569Eq) {
    }

    public final void A1N(C0569Eq c0569Eq) {
        this.A07 = true;
    }

    public final void A1O(C0569Eq c0569Eq) {
        A11(View.MeasureSpec.makeMeasureSpec(c0569Eq.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(c0569Eq.getHeight(), 1073741824));
    }

    public final void A1P(C0569Eq c0569Eq) {
        if (c0569Eq == null) {
            this.A03 = null;
            this.A01 = null;
            this.A0C = 0;
            this.A0A = 0;
        } else {
            this.A03 = c0569Eq;
            this.A01 = c0569Eq.A01;
            this.A0C = c0569Eq.getWidth();
            this.A0A = c0569Eq.getHeight();
        }
        this.A0D = 1073741824;
        this.A0B = 1073741824;
    }

    public void A1Q(C0569Eq c0569Eq, int i, int i2) {
    }

    public void A1R(C0569Eq c0569Eq, int i, int i2) {
    }

    public void A1S(C0569Eq c0569Eq, int i, int i2, int i3) {
    }

    public void A1T(C0569Eq c0569Eq, int i, int i2, Object obj) {
    }

    public final void A1U(C0569Eq c0569Eq, C4U c4u) {
        this.A07 = false;
        A20(c0569Eq, c4u);
    }

    public final void A1V(boolean z) {
        this.A06 = z;
    }

    public final boolean A1W() {
        int i = A0W();
        for (int i2 = 0; i2 < i; i2++) {
            ViewGroup.LayoutParams layoutParams = A0t(i2).getLayoutParams();
            if (layoutParams.width < 0 && layoutParams.height < 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean A1X() {
        C0569Eq c0569Eq = this.A03;
        return c0569Eq != null && c0569Eq.A0B;
    }

    public final boolean A1Y() {
        return this.A0E;
    }

    public final boolean A1Z(int i, Bundle bundle) {
        return A0Q(this.A03.A0r, this.A03.A0s, i, bundle);
    }

    public final boolean A1a(View view, int i, int i2, C4N c4n) {
        return (!view.isLayoutRequested() && this.A0F && A0O(view.getWidth(), i, c4n.width) && A0O(view.getHeight(), i2, c4n.height)) ? false : true;
    }

    public final boolean A1b(View view, int i, Bundle bundle) {
        return A0R(this.A03.A0r, this.A03.A0s, view, i, bundle);
    }

    public boolean A1c(C4N c4n) {
        return c4n != null;
    }

    public final boolean A1d(C0569Eq c0569Eq, View view, Rect rect, boolean z) {
        return A1e(c0569Eq, view, rect, z, false);
    }

    public final boolean A1e(C0569Eq c0569Eq, View view, Rect rect, boolean z, boolean z2) {
        int[] iArrA0U = A0U(view, rect);
        int i = iArrA0U[0];
        int i2 = iArrA0U[1];
        if ((z2 && !A0S(c0569Eq, i, i2)) || (i == 0 && i2 == 0)) {
            return false;
        }
        if (z) {
            c0569Eq.scrollBy(i, i2);
        } else {
            c0569Eq.A1e(i, i2);
        }
        return true;
    }

    public final boolean A1f(C0569Eq c0569Eq, C03164b c03164b, View view, View view2) {
        return A0T(c0569Eq, view, view2);
    }

    public final boolean A1g(C0569Eq c0569Eq, ArrayList<View> arrayList, int i, int i2) {
        return false;
    }

    public int A1h(int i, C4U c4u, C03164b c03164b) {
        return 0;
    }

    public int A1i(int i, C4U c4u, C03164b c03164b) {
        return 0;
    }

    public int A1j(C03164b c03164b) {
        return 0;
    }

    public int A1k(C03164b c03164b) {
        return 0;
    }

    public int A1l(C03164b c03164b) {
        return 0;
    }

    public int A1m(C03164b c03164b) {
        return 0;
    }

    public int A1n(C03164b c03164b) {
        return 0;
    }

    public int A1o(C03164b c03164b) {
        return 0;
    }

    public Parcelable A1p() {
        return null;
    }

    @Nullable
    public View A1q(int i) {
        int iA0W = A0W();
        for (int i2 = 0; i2 < iA0W; i2++) {
            View viewA0t = A0t(i2);
            AbstractC03194e abstractC03194eA0G = C0569Eq.A0G(viewA0t);
            if (abstractC03194eA0G != null && abstractC03194eA0G.A0I() == i && !abstractC03194eA0G.A0h() && (this.A03.A0s.A07() || !abstractC03194eA0G.A0c())) {
                return viewA0t;
            }
        }
        return null;
    }

    @Nullable
    public View A1r(View view, int i, C4U c4u, C03164b c03164b) {
        return null;
    }

    public void A1t(int i) {
    }

    public void A1u(int i, int i2, C03164b c03164b, C4K c4k) {
    }

    public void A1v(int i, C4K c4k) {
    }

    public void A1w(Parcelable parcelable) {
    }

    public void A1x(AccessibilityEvent accessibilityEvent) {
        A0K(this.A03.A0r, this.A03.A0s, accessibilityEvent);
    }

    public void A1y(C4U c4u, C03164b c03164b) {
        Log.e(A07(TsExtractor.TS_STREAM_TYPE_AC3, 12, 19), A07(141, 67, 101));
    }

    public void A1z(C03164b c03164b) {
    }

    @CallSuper
    public void A20(C0569Eq c0569Eq, C4U c4u) {
    }

    public void A21(C0569Eq c0569Eq, C03164b c03164b, int i) {
        Log.e(A07(TsExtractor.TS_STREAM_TYPE_AC3, 12, 19), A07(208, 68, 14));
    }

    public void A22(String str) {
        C0569Eq c0569Eq = this.A03;
        if (c0569Eq != null) {
            c0569Eq.A1p(str);
        }
    }

    public boolean A23() {
        return false;
    }

    public boolean A24() {
        return false;
    }

    public boolean A25() {
        return false;
    }

    public boolean A26() {
        return false;
    }
}
