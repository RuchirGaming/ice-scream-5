package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class AsyncTaskC0905Sb extends AsyncTask<String, Void, Bitmap[]> implements C8H {
    public static byte[] A0A;
    public static String[] A0B = {"Y", "r8ye64eLoQHeOJVpmB1uxWw1zCCHhuzX", "pvZIfONmKv3cVbimQPa9", "RLgA2SApOIsDDawooMs2KL5D8ZiCWoW1", "kM6akDIqkvY", "0vJdyNO9qrz2JF8Kt31GcmRDql8haFQB", "b8N1ZLVb0I2QrMIKflin5UtA7D7V4D", "X"};
    public int A00;
    public int A01;
    public InterfaceC0795Nt A02;
    public boolean A03;
    public final int A04;
    public final int A05;

    @Nullable
    public final WeakReference<C0793Nr> A06;
    public final WeakReference<XT> A07;

    @Nullable
    public final WeakReference<ImageView> A08;

    @Nullable
    public final WeakReference<ViewGroup> A09;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 48);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A0A = new byte[]{-89, -91, -82, -91, -78, -87, -93};
    }

    static {
        A01();
    }

    public AsyncTaskC0905Sb(ViewGroup viewGroup, int i, int i2, XT xt) {
        this.A03 = false;
        this.A00 = -1;
        this.A01 = -1;
        this.A07 = new WeakReference<>(xt);
        this.A06 = null;
        this.A08 = null;
        this.A09 = new WeakReference<>(viewGroup);
        this.A04 = i;
        this.A05 = i2;
    }

    public AsyncTaskC0905Sb(ViewGroup viewGroup, XT xt) {
        this(viewGroup, 12, 16, xt);
    }

    public AsyncTaskC0905Sb(ImageView imageView, XT xt) {
        this.A03 = false;
        this.A00 = -1;
        this.A01 = -1;
        this.A07 = new WeakReference<>(xt);
        this.A06 = null;
        this.A08 = new WeakReference<>(imageView);
        this.A09 = null;
        this.A04 = 0;
        this.A05 = 1;
    }

    public AsyncTaskC0905Sb(C0793Nr c0793Nr, XT xt) {
        this.A03 = false;
        this.A00 = -1;
        this.A01 = -1;
        this.A07 = new WeakReference<>(xt);
        this.A06 = new WeakReference<>(c0793Nr);
        this.A08 = null;
        this.A09 = null;
        this.A04 = 12;
        this.A05 = 16;
    }

    private final void A02(Bitmap[] bitmapArr) throws Throwable {
        C0793Nr c0793Nr;
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            if (this.A08 != null) {
                ImageView imageView = this.A08.get();
                if (bitmapArr[1] != null && !this.A03 && this.A04 != 0 && imageView != null) {
                    imageView.setImageBitmap(bitmapArr[1]);
                    return;
                } else if (imageView != null) {
                    imageView.setImageBitmap(bitmapArr[0]);
                }
            }
            if (this.A06 != null && (c0793Nr = this.A06.get()) != null) {
                c0793Nr.setImage(bitmapArr[0], bitmapArr[1]);
            }
            if (this.A09 != null && this.A09.get() != null && bitmapArr[1] != null) {
                M5.A0S(this.A09.get(), new BitmapDrawable(this.A07.get().getResources(), bitmapArr[1]));
            }
            if (this.A02 != null) {
                this.A02.AAi(bitmapArr[0] != null);
            }
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }

    private final Bitmap[] A03(String... strArr) throws Throwable {
        if (C0715Kn.A02(this)) {
            return null;
        }
        try {
            String str = strArr[0];
            Bitmap bitmapA0L = null;
            Bitmap bitmapA01 = null;
            XT xt = this.A07.get();
            if (xt == null) {
                return new Bitmap[]{null, null};
            }
            try {
                bitmapA0L = new C7J(xt).A0L(str, this.A00, this.A01);
                if (bitmapA0L != null && !this.A03) {
                    bitmapA01 = MC.A01(xt, bitmapA0L, this.A04, this.A05);
                }
            } catch (Throwable th) {
                xt.A06().A8q(A00(0, 7, 16), C04218m.A1K, new C04228n(th));
            }
            return new Bitmap[]{bitmapA0L, bitmapA01};
        } catch (Throwable th2) {
            C0715Kn.A00(th2, this);
            return null;
        }
    }

    public final AsyncTaskC0905Sb A04() {
        this.A00 = -1;
        this.A01 = -1;
        return this;
    }

    public final AsyncTaskC0905Sb A05(int i, int i2) {
        this.A00 = i;
        this.A01 = i2;
        return this;
    }

    public final AsyncTaskC0905Sb A06(InterfaceC0795Nt interfaceC0795Nt) {
        this.A02 = interfaceC0795Nt;
        return this;
    }

    public final void A07(String str) {
        if (TextUtils.isEmpty(str)) {
            InterfaceC0795Nt interfaceC0795Nt = this.A02;
            if (interfaceC0795Nt != null) {
                interfaceC0795Nt.AAi(false);
                return;
            }
            return;
        }
        executeOnExecutor(MA.A06, str);
    }

    @Override // com.facebook.ads.redexgen.X.C8H
    @Nullable
    public final XT A5Y() {
        return this.A07.get();
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Bitmap[] doInBackground(String[] strArr) throws Throwable {
        if (C0715Kn.A02(this)) {
            return null;
        }
        try {
            return A03(strArr);
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Bitmap[] bitmapArr) throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            A02(bitmapArr);
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
            String[] strArr = A0B;
            if (strArr[0].length() != strArr[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0B;
            strArr2[0] = "X";
            strArr2[7] = "y";
        }
    }
}
