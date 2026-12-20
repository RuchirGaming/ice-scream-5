package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6b, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C03676b {
    public static byte[] A03;
    public static String[] A04 = {"o84FpHzEZxPfIbBPVc3PyJBEasuCfO6c", "JrI1dU8TTdtObirIwzr9PDFTf", "Oz2bxznKOZIoYiu00r0tMjRqahT5L8eX", "WyAMbI9dOM56rsavBzGbIzP4LEeOBa2a", "QAd1wzNDoH5I97BQWX3GR9O2v", "PJ66RTAVo3tttPzwttyvOY4w2twOeZmh", "FZtFZJQ3MyLobIqHR00oY", "wJgkVVpmtRvVSLM2dL7kjEoPPerdmE0p"};
    public final Context A00;
    public final Intent A01;
    public final AnonymousClass61 A02;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 8);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{-114, -101, -111, -97, -100, -106, -111, 91, -106, -101, -95, -110, -101, -95, 91, -114, -112, -95, -106, -100, -101, 91, 111, 110, -127, -127, 114, 127, -122, -116, 112, 117, 110, 123, 116, 114, 113};
    }

    static {
        A01();
    }

    public C03676b(Context context, AnonymousClass61 anonymousClass61) {
        this.A00 = context;
        this.A02 = anonymousClass61;
        this.A01 = this.A00.registerReceiver(null, new IntentFilter(A00(0, 37, 37)));
    }

    @Nullable
    public final C03896x A02() {
        if (this.A02.A0a() == EnumC03806o.A0G) {
            return null;
        }
        Context context = this.A00;
        String[] strArr = A04;
        if (strArr[6].length() == strArr[1].length()) {
            throw new RuntimeException();
        }
        A04[2] = "BdLEpYuR7vP7Yavjfaa4glVMZlrsrS6q";
        C03896x signalValueContext = new C03896x(context == null ? A00(0, 0, 34) : context.getPackageName());
        return signalValueContext;
    }

    public final AbstractC03916z A03(float f) {
        return new C1038Xh(SystemClock.elapsedRealtime(), A02(), f);
    }

    public final AbstractC03916z A04(int i) {
        return new C1036Xf(SystemClock.elapsedRealtime(), A02(), i);
    }

    public final AbstractC03916z A05(int i, HashMap<String, String> map) {
        if (this.A01 != null) {
            HashMap<String, Integer> map2 = new HashMap<>();
            for (String str : map.keySet()) {
                String[] strArr = A04;
                if (strArr[7].length() != strArr[0].length()) {
                    throw new RuntimeException();
                }
                A04[2] = "InQCvX9bMvCeYEwlTxFUxsBs8sRyWh3b";
                Intent intent = this.A01;
                String key = map.get(str);
                map2.put(str, Integer.valueOf(intent.getIntExtra(key, i)));
            }
            return A0C(map2);
        }
        return A07(EnumC03876v.A07);
    }

    public final AbstractC03916z A06(long j) {
        return new C1034Xd(SystemClock.elapsedRealtime(), A02(), j);
    }

    public final AbstractC03916z A07(EnumC03876v enumC03876v) {
        return new C1039Xi(SystemClock.elapsedRealtime(), A02(), new C03886w(enumC03876v));
    }

    public final AbstractC03916z A08(String str) {
        return new C1031Xa(SystemClock.elapsedRealtime(), A02(), str);
    }

    public final AbstractC03916z A09(String str) {
        Intent intent = this.A01;
        if (intent != null) {
            return A08(intent.getStringExtra(str));
        }
        return A07(EnumC03876v.A07);
    }

    public final AbstractC03916z A0A(String str, int i) {
        Intent intent = this.A01;
        if (intent != null) {
            int intExtra = intent.getIntExtra(str, i);
            if (A04[4].length() == 16) {
                throw new RuntimeException();
            }
            A04[2] = "oU3Fbet9HTJlYuGSJV9pu56iNwFexhrg";
            return A04(intExtra);
        }
        return A07(EnumC03876v.A07);
    }

    public final AbstractC03916z A0B(String str, boolean z) {
        Intent intent = this.A01;
        if (intent != null) {
            return A0F(intent.getBooleanExtra(str, z));
        }
        return A07(EnumC03876v.A07);
    }

    public final AbstractC03916z A0C(HashMap<String, Integer> map) {
        return new C1037Xg(SystemClock.elapsedRealtime(), A02(), map);
    }

    public final AbstractC03916z A0D(List<InterfaceC03826q> list) {
        return new C1035Xe(SystemClock.elapsedRealtime(), A02(), list, EnumC03906y.A03);
    }

    public final AbstractC03916z A0E(List<String> resultList) {
        return new C1035Xe(SystemClock.elapsedRealtime(), A02(), resultList, EnumC03906y.A0C);
    }

    public final AbstractC03916z A0F(boolean z) {
        return new C1041Xk(SystemClock.elapsedRealtime(), A02(), z);
    }
}
