package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioManager;
import android.os.SystemClock;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1105Zw extends C03676b {
    public static byte[] A01;
    public final AudioManager A00;

    static {
        A05();
    }

    public static String A04(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 33);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A01 = new byte[]{-22, -2, -19, -14, -8};
    }

    public C1105Zw(Context context, AnonymousClass61 anonymousClass61) {
        super(context, anonymousClass61);
        this.A00 = (AudioManager) context.getSystemService(A04(0, 5, 104));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"Nullable Dereference"})
    public AbstractC03916z A03(HashMap<Integer, C1106Zx> map) {
        return new C1033Xc(SystemClock.elapsedRealtime(), A02(), map, EnumC03906y.A06);
    }

    public final InterfaceC03766k A0G() {
        return new C1108Zz(this);
    }

    public final InterfaceC03766k A0H() {
        return new C1111a2(this);
    }

    public final InterfaceC03766k A0I() {
        return new C1110a1(this);
    }

    public final InterfaceC03766k A0J() {
        return new C1109a0(this);
    }

    public final InterfaceC03766k A0K(List<C03756j> list) {
        return new C1107Zy(this, list);
    }
}
