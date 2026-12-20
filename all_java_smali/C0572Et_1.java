package com.facebook.ads.redexgen.X;

import android.graphics.PointF;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Et, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0572Et extends AbstractC1195bO {
    public static String[] A02 = {"C44Ajl3kvJruV1G0pt7gVRuztfjSJyFq", "J5x5lFquh7whloqA7FngbvBzLsCb", "NWBvU5bW0Pue", ExifInterface.GPS_MEASUREMENT_3D, "BTAVkHunqM91yRRN2KcoYuZCergWfboL", "2NY5ANPTvwBPWrnTgdotgLNYCmp8", "bg7eF9CjngMlwdFplTojabi", "lLeEucKPPYu6Z0yxrpg2o1MG4v3W39r2"};

    @Nullable
    public AnonymousClass46 A00;

    @Nullable
    public AnonymousClass46 A01;

    private int A00(@NonNull C4M c4m, @NonNull View view, AnonymousClass46 anonymousClass46) {
        int iA06;
        int iA0F = anonymousClass46.A0F(view) + (anonymousClass46.A0D(view) / 2);
        if (c4m.A1X()) {
            iA06 = anonymousClass46.A0A() + (anonymousClass46.A0B() / 2);
        } else {
            iA06 = anonymousClass46.A06() / 2;
        }
        return iA0F - iA06;
    }

    @Nullable
    private View A01(C4M c4m, AnonymousClass46 anonymousClass46) {
        int iA06;
        int absClosest = c4m.A0W();
        if (absClosest == 0) {
            return null;
        }
        View child = null;
        if (c4m.A1X()) {
            int iA0A = anonymousClass46.A0A();
            int iA0B = anonymousClass46.A0B();
            if (A02[3].length() != 1) {
                throw new RuntimeException();
            }
            A02[4] = "QSrTWOl4jyYASaYHeqwJw7nAVlZS9nVf";
            iA06 = iA0A + (iA0B / 2);
        } else {
            iA06 = anonymousClass46.A06() / 2;
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < absClosest; i2++) {
            View viewA0t = c4m.A0t(i2);
            int iA0F = anonymousClass46.A0F(viewA0t);
            int i3 = anonymousClass46.A0D(viewA0t);
            int childCenter = Math.abs((iA0F + (i3 / 2)) - iA06);
            if (childCenter < i) {
                i = childCenter;
                child = viewA0t;
            }
        }
        return child;
    }

    @Nullable
    private View A02(C4M c4m, AnonymousClass46 anonymousClass46) {
        int i = c4m.A0W();
        if (i == 0) {
            return null;
        }
        View view = null;
        int i2 = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < i; i3++) {
            View viewA0t = c4m.A0t(i3);
            int iA0F = anonymousClass46.A0F(viewA0t);
            if (iA0F < i2) {
                i2 = iA0F;
                int childStart = A02[3].length();
                if (childStart != 1) {
                    throw new RuntimeException();
                }
                A02[3] = "0";
                view = viewA0t;
            }
        }
        return view;
    }

    @NonNull
    private AnonymousClass46 A03(@NonNull C4M c4m) {
        AnonymousClass46 anonymousClass46 = this.A00;
        if (anonymousClass46 == null || anonymousClass46.A02 != c4m) {
            this.A00 = AnonymousClass46.A00(c4m);
        }
        return this.A00;
    }

    @NonNull
    private AnonymousClass46 A04(@NonNull C4M c4m) {
        AnonymousClass46 anonymousClass46 = this.A01;
        if (anonymousClass46 == null || anonymousClass46.A02 != c4m) {
            this.A01 = AnonymousClass46.A01(c4m);
        }
        return this.A01;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0087  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.ads.redexgen.X.AbstractC1195bO
    public final int A0C(C4M c4m, int i, int centerPosition) {
        int iA0p;
        boolean z;
        int iA0Z = c4m.A0Z();
        if (iA0Z == 0) {
            return -1;
        }
        View viewA02 = null;
        if (c4m.A25()) {
            viewA02 = A02(c4m, A04(c4m));
        } else if (c4m.A24()) {
            AnonymousClass46 anonymousClass46A03 = A03(c4m);
            if (A02[3].length() != 1) {
                throw new RuntimeException();
            }
            A02[4] = "gb7KateBwDTMhlVKT6fWGE4qrSBelOuo";
            viewA02 = A02(c4m, anonymousClass46A03);
        }
        if (viewA02 == null || (iA0p = c4m.A0p(viewA02)) == -1) {
            return -1;
        }
        if (c4m.A24()) {
            z = i > 0;
        } else {
            z = centerPosition > 0;
        }
        boolean z2 = false;
        if (c4m instanceof C4Y) {
            PointF pointFA43 = ((C4Y) c4m).A43(iA0Z - 1);
            if (A02[3].length() != 1) {
                String[] strArr = A02;
                strArr[6] = "yuw4mNpzW34AqVSRehlxNeo";
                strArr[2] = "wkUUhZpWZ02e";
                if (pointFA43 != null) {
                    z2 = pointFA43.x >= 0.0f || pointFA43.y < 0.0f;
                }
            } else {
                A02[0] = "mSLQWLSJnMsLfeZB8hd0gvJZQvTgwPgU";
                if (pointFA43 != null) {
                    z2 = pointFA43.x >= 0.0f || pointFA43.y < 0.0f;
                }
            }
        }
        if (z2) {
            return z ? iA0p - 1 : iA0p;
        }
        return z ? iA0p + 1 : iA0p;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1195bO
    @Nullable
    public final View A0D(C4M c4m) {
        if (c4m.A25()) {
            return A01(c4m, A04(c4m));
        }
        if (c4m.A24()) {
            return A01(c4m, A03(c4m));
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1195bO
    public final C1209bd A0E(C4M c4m) {
        if (!(c4m instanceof C4Y)) {
            return null;
        }
        return new Eu(this, super.A00.getContext());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1195bO
    @Nullable
    public final int[] A0H(@NonNull C4M c4m, @NonNull View view) {
        int[] iArr = new int[2];
        if (c4m.A24()) {
            iArr[0] = A00(c4m, view, A03(c4m));
        } else {
            iArr[0] = 0;
        }
        boolean zA25 = c4m.A25();
        String[] strArr = A02;
        if (strArr[1].length() != strArr[5].length()) {
            throw new RuntimeException();
        }
        A02[0] = "E62MX6H1I4NpqQbgkpQnwXfK7jhgOp7C";
        if (zA25) {
            iArr[1] = A00(c4m, view, A04(c4m));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }
}
