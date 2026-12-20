package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1230c0 implements InterfaceC0741Lq<Bundle> {
    public static byte[] A04;
    public AnonymousClass29 A00;
    public final View A01;
    public final XT A02;
    public final List<C1229bz> A03;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 49);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{126, 121, 108, 121, 100, 126, 121, 100, 110, 126, 106, 123, 109, 106, 109};
    }

    public C1230c0(View view, List<AnonymousClass27> list, Bundle bundle, XT xt) {
        this.A02 = xt;
        this.A01 = view;
        this.A03 = new ArrayList(list.size());
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(A00(10, 5, 15));
        for (int i = 0; i < list.size(); i++) {
            this.A03.add(new C1229bz(list.get(i), (Bundle) parcelableArrayList.get(i)));
        }
        this.A00 = (AnonymousClass29) C0735Lk.A00(bundle.getByteArray(A00(0, 10, 28)));
    }

    public C1230c0(View view, List<AnonymousClass27> list, XT xt) {
        this.A02 = xt;
        this.A01 = view;
        this.A03 = new ArrayList(list.size());
        Iterator<AnonymousClass27> it = list.iterator();
        while (it.hasNext()) {
            this.A03.add(new C1229bz(it.next()));
        }
        this.A00 = new AnonymousClass29();
    }

    public final Bundle A02() {
        Bundle bundle = new Bundle();
        bundle.putByteArray(A00(0, 10, 28), C0735Lk.A01(this.A00));
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(this.A03.size());
        Iterator<C1229bz> it = this.A03.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().A05());
        }
        bundle.putParcelableArrayList(A00(10, 5, 15), arrayList);
        return bundle;
    }

    public final AnonymousClass29 A03() {
        return this.A00;
    }

    public final void A04() {
        this.A00.A03();
        for (C1229bz test : this.A03) {
            test.A06();
        }
    }

    public final void A05() {
        this.A00.A02();
    }

    public final void A06(double viewableRatio, double d) {
        if (d >= 0.0d) {
            this.A00.A05(viewableRatio, d);
        }
        double dA00 = QZ.A0E(this.A01, 0, this.A02).A00();
        this.A00.A04(viewableRatio, dA00);
        Iterator<C1229bz> it = this.A03.iterator();
        while (it.hasNext()) {
            it.next().A07(viewableRatio, dA00);
        }
    }
}
