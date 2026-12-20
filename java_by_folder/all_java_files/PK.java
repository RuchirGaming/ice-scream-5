package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.widget.ImageView;
import com.google.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
@SuppressLint({"ViewConstructor"})
public final class PK extends ImageView {
    public static byte[] A03;
    public static final int A04;
    public final Paint A00;
    public final PI A01;
    public final PJ A02;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 78);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A03 = new byte[]{Ascii.VT, 47, 33, 40, Ascii.GS, -40, 36, Ascii.GS, Ascii.RS, 44, Ascii.SO, 50, 36, 43, 32, -37, 45, 36, 34, 35, 47};
    }

    static {
        A03();
        A04 = (int) (LY.A00 * 4.0f);
    }

    public PK(XT xt, PI pi, PJ pj) {
        super(xt);
        this.A01 = pi;
        this.A02 = pj;
        this.A00 = new Paint();
        this.A00.setColor(-1728053248);
        setColorFilter(-1);
        int i = A04;
        setPadding(i, i, i, i);
        boolean z = this.A01 == PI.A03;
        setContentDescription(z ? A02(0, 10, 106) : A02(10, 11, 109));
        Bitmap bitmapA01 = ME.A01(MD.TO_RIGHT_ARROW);
        if (z) {
            Matrix matrix = new Matrix();
            matrix.postRotate(180.0f);
            bitmapA01 = Bitmap.createBitmap(bitmapA01, 0, 0, bitmapA01.getWidth(), bitmapA01.getHeight(), matrix, true);
        }
        setImageBitmap(bitmapA01);
        setOnClickListener(new PH(this));
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        int width = getWidth() / 2;
        int height = getHeight() / 2;
        canvas.drawCircle(width, height, Math.min(width, height), this.A00);
        super.onDraw(canvas);
    }
}
