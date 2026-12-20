package com.facebook.ads.redexgen.X;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
@Nullsafe(Nullsafe.Mode.LOCAL)
public final class C1314dT {
    public static String[] A00 = {"TtNs1UbtruECXot", "tpaue", "s90Sw2xfipZOkULUf4YVkqTv1ri2JEFZ", "UW9U9pyLqubavRm8Co8t1ARkgbl4JN3Q", "Ubll", "jCd34Nuc8OSCD22", "PumDfveAcRoz4mAMU1oiRh2I021HXL7u", "7XnL499JY0auPeNFsvc8kwtFVWOKtFwM"};
    public static final Point A01 = new Point();

    public static boolean A00(View view, Rect rect, Rect rect2, Rect rect3) {
        if (!view.isShown()) {
            rect.setEmpty();
            rect2.setEmpty();
            return false;
        }
        if (!view.getGlobalVisibleRect(rect, A01)) {
            rect2.setEmpty();
            rect.setEmpty();
            return false;
        }
        if (!rect.intersect(rect3)) {
            rect2.setEmpty();
            rect.setEmpty();
            if (A00[6].charAt(7) != 'A') {
                throw new RuntimeException();
            }
            String[] strArr = A00;
            strArr[2] = "uPGJEhgdW6Zw1Sj0lSecSmwhOYLW8VRR";
            strArr[7] = "8DkF2pCK7gEKj1aPHzeGQpXB8g2QomLh";
            return false;
        }
        rect2.set(A01.x, A01.y, A01.x + view.getWidth(), A01.y + view.getHeight());
        return true;
    }
}
