package com.facebook.ads.redexgen.X;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ConfigurationInfo;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1133aO extends C03676b {
    public static byte[] A04;

    @Nullable
    public ConfigurationInfo A00;
    public final ActivityManager.RunningAppProcessInfo A01;
    public final ActivityManager A02;
    public final Context A03;

    static {
        A05();
    }

    public static String A04(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 6);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A04 = new byte[]{Ascii.CR, Ascii.SI, Ascii.CAN, 5, Ascii.SUB, 5, Ascii.CAN, Ascii.NAK};
    }

    public C1133aO(Context context, AnonymousClass61 anonymousClass61) {
        super(context, anonymousClass61);
        this.A03 = context;
        this.A02 = (ActivityManager) this.A03.getSystemService(A04(0, 8, 106));
        ActivityManager activityManager = this.A02;
        if (activityManager != null) {
            this.A00 = activityManager.getDeviceConfigurationInfo();
        }
        this.A01 = new ActivityManager.RunningAppProcessInfo();
    }

    public final InterfaceC03766k A0G() {
        return new C1136aR(this);
    }

    public final InterfaceC03766k A0H() {
        return new C1135aQ(this);
    }

    public final InterfaceC03766k A0I() {
        return new C1140aV(this);
    }

    public final InterfaceC03766k A0J() {
        return new C1139aU(this);
    }

    public final InterfaceC03766k A0K() {
        return new C1138aT(this);
    }

    public final InterfaceC03766k A0L() {
        return new C1141aW(this);
    }

    public final InterfaceC03766k A0M() {
        return new C1137aS(this);
    }

    public final InterfaceC03766k A0N() {
        return new C1142aX(this);
    }

    public final InterfaceC03766k A0O() {
        return new C1134aP(this);
    }

    public final InterfaceC03766k A0P() {
        return new C1144aZ(this);
    }

    public final InterfaceC03766k A0Q() {
        return new C1143aY(this);
    }
}
