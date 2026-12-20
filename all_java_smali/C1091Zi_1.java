package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.BatteryManager;
import android.os.Build;
import com.google.common.base.Ascii;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Set;
import javax.inject.Singleton;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
@Singleton
public final class C1091Zi extends C03676b {
    public static byte[] A01;
    public static String[] A02 = {"bPMdIRdGv", "GS1RiQ0Fe2OXcQcIkCuEDku7WILZ5IDY", "TsFhxeN3ooiOzKyGYimy4dCB8t9rX6Qk", "tDBwPFCmRryD0Q4apJFJlrgk6DNKamUD", "oUUA5cBoIxHqACzkd5Y2T9kUvSWODdEm", "FnX3lwsUZnwMMkDv8sp6DIbywwAIHXWj", "YZLb9o623eUfyZOuivTCDkgv5wbAGsEp", "CfH0aVj4RQl6Eoew8HOriE9Hjjy"};
    public final BatteryManager A00;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 124);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{-7, 19, Ascii.DC2, 37, 37, Ascii.SYN, 35, 42, Ascii.RS, Ascii.DC2, Ascii.US, Ascii.DC2, Ascii.CAN, Ascii.SYN, 35, 42, -11, -18, -1, -18, -11, 60, 81, 0, -16, -18, -7, -14};
    }

    static {
        A02();
    }

    public C1091Zi(Context context, AnonymousClass61 anonymousClass61) {
        super(context, anonymousClass61);
        this.A00 = (BatteryManager) context.getSystemService(A01(1, 14, 53));
    }

    public final InterfaceC03766k A0G() {
        return new C1099Zq(this);
    }

    public final InterfaceC03766k A0H() {
        return new C1093Zk(this);
    }

    public final InterfaceC03766k A0I() {
        HashMap map = new HashMap();
        map.put(A01(21, 1, 82), 2);
        map.put(A01(0, 1, 28), 3);
        return new C1094Zl(this, map);
    }

    public final InterfaceC03766k A0J() {
        HashMap map = new HashMap();
        map.put(A01(15, 1, 66), A01(16, 5, 13));
        map.put(A01(22, 1, 98), A01(23, 5, 17));
        return new C1104Zv(this, map);
    }

    public final InterfaceC03766k A0K() {
        return new C1096Zn(this);
    }

    public final InterfaceC03766k A0L() {
        return new C1101Zs(this);
    }

    public final InterfaceC03766k A0M() {
        return new C1098Zp(this);
    }

    public final InterfaceC03766k A0N() {
        return new C1092Zj(this);
    }

    public final InterfaceC03766k A0O() {
        return new C1100Zr(this);
    }

    public final InterfaceC03766k A0P() {
        return new C1103Zu(this);
    }

    public final InterfaceC03766k A0Q() {
        return new C1097Zo(this);
    }

    public final InterfaceC03766k A0R() {
        return new C1102Zt(this);
    }

    public final InterfaceC03766k A0S() {
        return new C1095Zm(this);
    }

    public final AbstractC03916z A0T(int i) {
        if (Build.VERSION.SDK_INT < 21) {
            return A07(EnumC03876v.A05);
        }
        BatteryManager batteryManager = this.A00;
        if (A02[4].charAt(5) != 'c') {
            throw new RuntimeException();
        }
        String[] strArr = A02;
        strArr[3] = "Z0BpikLZimvh7GQ0e0YfQZg6u7WmYRcx";
        strArr[6] = "N2CtCcOuXuTLuGr2kU7dW0gd7w3dfDGl";
        if (batteryManager != null) {
            return A04(batteryManager.getIntProperty(i));
        }
        return A07(EnumC03876v.A07);
    }

    @SuppressLint({"Nullable Dereference"})
    public final AbstractC03916z A0U(HashMap<String, Integer> resultMap) {
        if (Build.VERSION.SDK_INT < 21) {
            return A07(EnumC03876v.A05);
        }
        BatteryManager batteryManager = this.A00;
        if (A02[4].charAt(5) != 'c') {
            throw new RuntimeException();
        }
        String[] strArr = A02;
        strArr[3] = "VX9OpHMsf9E36khSHc5jiQggPTjCMNcl";
        strArr[6] = "9ZxqnrvyvCCPPfnmtmMIQlgDqEWsMyB8";
        if (batteryManager != null) {
            Set<String> setKeySet = resultMap.keySet();
            HashMap<String, Integer> map = new HashMap<>();
            for (String str : setKeySet) {
                map.put(str, Integer.valueOf(this.A00.getIntProperty(resultMap.get(str).intValue())));
            }
            return A0C(map);
        }
        return A07(EnumC03876v.A07);
    }
}
