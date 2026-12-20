package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.google.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class NU implements View.OnClickListener {
    public static byte[] A02;
    public final /* synthetic */ XT A00;
    public final /* synthetic */ NW A01;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 66);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{-58, -57, -44, -38, -39, -97, -57, -47, -58, -45, -48, Ascii.DC4, 33, Ascii.ETB, 37, 34, Ascii.FS, Ascii.ETB, -31, Ascii.FS, 33, 39, Ascii.CAN, 33, 39, -31, Ascii.DC4, Ascii.SYN, 39, Ascii.FS, 34, 33, -31, 9, -4, -8, 10};
    }

    public NU(NW nw, XT xt) {
        this.A01 = nw;
        this.A00 = xt;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            if (!TextUtils.isEmpty(this.A01.A06) && !A00(0, 11, 35).equals(this.A01.A06)) {
                Intent intent = new Intent(A00(11, 26, 113), Uri.parse(this.A01.A06));
                intent.addFlags(268435456);
                this.A00.A0D().A82();
                L9.A0B(this.A00, intent);
            }
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
