package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1043Xm implements InterfaceC03766k {
    public static byte[] A01;
    public final /* synthetic */ C1042Xl A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 2);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{84, 91, 81, 71, 90, 92, 81, Ascii.ESC, 93, 84, 71, 81, 66, 84, 71, 80, Ascii.ESC, SignedBytes.MAX_POWER_OF_TWO, 70, 87, Ascii.ESC, 84, 86, 65, 92, 90, 91, Ascii.ESC, 96, 102, 119, 106, 102, 97, 116, 97, 112, Ascii.FS, Ascii.DLE, 17, 17, Ascii.SUB, Ascii.FS, Ascii.VT, Ascii.SUB, Ascii.ESC};
    }

    public C1043Xm(C1042Xl c1042Xl) {
        this.A00 = c1042Xl;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        Intent intent = this.A00.A00.registerReceiver(null, new IntentFilter(A00(0, 37, 55)));
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            return this.A00.A0F(extras.getBoolean(A00(37, 9, 125)));
        }
        return this.A00.A07(EnumC03876v.A07);
    }
}
