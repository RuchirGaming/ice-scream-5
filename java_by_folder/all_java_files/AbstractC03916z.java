package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.EnumSet;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6z, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public abstract class AbstractC03916z<T> {
    public static byte[] A04;
    public static String[] A05 = {"IPzGtGdAf7dMWjoiAfsJwT8MSbfW", "XMCeZkZyu3cdrivUr2jZRBASAtioBKsk", "M9df3TmYW4NVaJXwV617xCLf0ka0RL", "QgNQyFbsObpuCkNzfa3XkTwr8fWterHM", "OM6XrXF8htknNzzoWXy", "2umg9hNEEJctkPlZR8BXtgIxIwG9FY0j", "MjJVouBCVmg2kVwWDhDqrlmadtoLZ7M", "22y3hOnyLMExHbJepmdK5jKs80KnwphC"};
    public static final String A06;
    public final long A00;

    @Nullable
    public final C03896x A01;
    public final EnumC03906y A02;
    public final T A03;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 10);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A04 = new byte[]{105, 126, 114, 40, 124};
    }

    public abstract int A06() throws Exception;

    public abstract JSONObject A08(JSONObject jSONObject) throws JSONException;

    public abstract boolean A0A(AbstractC03916z<T> abstractC03916z);

    static {
        A04();
        A06 = AbstractC03916z.class.getSimpleName();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.6z != com.facebook.ads.internal.botdetection.signals.model.signal_value.SignalValueTypeDef<T> */
    public AbstractC03916z(long j, @Nullable C03896x c03896x, T signalValue, EnumC03906y enumC03906y) {
        this.A00 = j;
        this.A01 = c03896x;
        this.A03 = signalValue;
        this.A02 = enumC03906y;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.6z != com.facebook.ads.internal.botdetection.signals.model.signal_value.SignalValueTypeDef<T> */
    private final long A00() {
        return this.A00;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.6z != com.facebook.ads.internal.botdetection.signals.model.signal_value.SignalValueTypeDef<T> */
    @Nullable
    private final C03896x A01() {
        return this.A01;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.6z != com.facebook.ads.internal.botdetection.signals.model.signal_value.SignalValueTypeDef<T> */
    private final EnumC03906y A02() {
        return this.A02;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.6z != com.facebook.ads.internal.botdetection.signals.model.signal_value.SignalValueTypeDef<T> */
    @SuppressLint({"CatchGeneralException"})
    public final int A05() {
        int length = (A01() != null ? A01().A02().getBytes().length : 0) + 8;
        try {
            return A06() + length;
        } catch (Exception e) {
            C6D.A03(e);
            return length;
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.6z != com.facebook.ads.internal.botdetection.signals.model.signal_value.SignalValueTypeDef<T> */
    public final T A07() {
        return this.A03;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003e A[Catch: all -> 0x0086, TRY_LEAVE, TryCatch #0 {all -> 0x0086, blocks: (B:4:0x0007, B:5:0x0018, B:8:0x001e, B:9:0x002e, B:11:0x0034, B:13:0x003a, B:14:0x003e, B:21:0x0067, B:22:0x0073, B:24:0x0077), top: B:28:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    /* JADX WARN: Code duplicated, block: B:19:0x0057  */
    /* JADX WARN: Code duplicated, block: B:21:0x0067 A[Catch: all -> 0x0086, TRY_ENTER, TryCatch #0 {all -> 0x0086, blocks: (B:4:0x0007, B:5:0x0018, B:8:0x001e, B:9:0x002e, B:11:0x0034, B:13:0x003a, B:14:0x003e, B:21:0x0067, B:22:0x0073, B:24:0x0077), top: B:28:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0073 A[Catch: all -> 0x0086, TryCatch #0 {all -> 0x0086, blocks: (B:4:0x0007, B:5:0x0018, B:8:0x001e, B:9:0x002e, B:11:0x0034, B:13:0x003a, B:14:0x003e, B:21:0x0067, B:22:0x0073, B:24:0x0077), top: B:28:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0077 A[Catch: all -> 0x0086, TRY_LEAVE, TryCatch #0 {all -> 0x0086, blocks: (B:4:0x0007, B:5:0x0018, B:8:0x001e, B:9:0x002e, B:11:0x0034, B:13:0x003a, B:14:0x003e, B:21:0x0067, B:22:0x0073, B:24:0x0077), top: B:28:0x0007 }] */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.6z != com.facebook.ads.internal.botdetection.signals.model.signal_value.SignalValueTypeDef<T> */
    @SuppressLint({"BadMethodUse-android.util.Log.e", "CatchGeneralException"})
    public final JSONObject A09(boolean z) {
        EnumC03906y enumC03906y;
        EnumC03906y enumC03906y2;
        String strA03;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            try {
                jSONObject.put(A03(4, 1, 2), this.A00 / 1000.0f);
                if (this.A01 != null && z) {
                    jSONObject.put(A03(0, 3, 0), this.A01.A03());
                }
                if (this.A02 == EnumC03906y.A04 && A07() != null) {
                    A08(jSONObject);
                } else {
                    enumC03906y = this.A02;
                    enumC03906y2 = EnumC03906y.A04;
                    if (A05[7].charAt(6) != 'n') {
                        throw new RuntimeException();
                    }
                    A05[7] = "j6hvLenmhks7DifvzYp6ZMm4s1P7WZuQ";
                    strA03 = A03(3, 1, 71);
                    if (enumC03906y == enumC03906y2) {
                        jSONObject.put(strA03, ((C03886w) this.A03).A08());
                    } else if (this.A03 == null) {
                        jSONObject.put(strA03, new C03886w(EnumC03876v.A07).A08());
                    }
                }
            } catch (Throwable th) {
                C6D.A03(th);
            }
        } else {
            if (this.A01 != null) {
                jSONObject.put(A03(0, 3, 0), this.A01.A03());
            }
            if (this.A02 == EnumC03906y.A04) {
                enumC03906y = this.A02;
                enumC03906y2 = EnumC03906y.A04;
                if (A05[7].charAt(6) != 'n') {
                    throw new RuntimeException();
                }
                A05[7] = "j6hvLenmhks7DifvzYp6ZMm4s1P7WZuQ";
                strA03 = A03(3, 1, 71);
                if (enumC03906y == enumC03906y2) {
                    jSONObject.put(strA03, ((C03886w) this.A03).A08());
                } else if (this.A03 == null) {
                    jSONObject.put(strA03, new C03886w(EnumC03876v.A07).A08());
                }
            } else {
                enumC03906y = this.A02;
                enumC03906y2 = EnumC03906y.A04;
                if (A05[7].charAt(6) != 'n') {
                    throw new RuntimeException();
                }
                A05[7] = "j6hvLenmhks7DifvzYp6ZMm4s1P7WZuQ";
                strA03 = A03(3, 1, 71);
                if (enumC03906y == enumC03906y2) {
                    jSONObject.put(strA03, ((C03886w) this.A03).A08());
                } else if (this.A03 == null) {
                    jSONObject.put(strA03, new C03886w(EnumC03876v.A07).A08());
                }
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.6z != com.facebook.ads.internal.botdetection.signals.model.signal_value.SignalValueTypeDef<T> */
    public final boolean A0B(@Nullable AbstractC03916z<T> abstractC03916z, EnumSet<EnumC03806o> enumSet) {
        long jA08;
        if (abstractC03916z == null || A02() != abstractC03916z.A02()) {
            return false;
        }
        if (A02() == EnumC03906y.A04 && abstractC03916z.A02() == EnumC03906y.A04) {
            return A0A(abstractC03916z);
        }
        boolean zA0A = false;
        if (enumSet.contains(EnumC03806o.A0E)) {
            zA0A = A0A(abstractC03916z);
        }
        if (enumSet.contains(EnumC03806o.A0C)) {
            zA0A &= (A01() == null || abstractC03916z.A01() == null || !A01().A02().equals(abstractC03916z.A01().A02())) ? false : true;
        }
        if (enumSet.contains(EnumC03806o.A0D)) {
            if (A02() == EnumC03906y.A0D || A02() == EnumC03906y.A0B) {
                jA08 = AnonymousClass61.A08();
            } else {
                jA08 = AnonymousClass61.A09();
            }
            long epsilon = Math.abs(this.A00 - abstractC03916z.A00());
            return zA0A & (epsilon < jA08);
        }
        return zA0A;
    }
}
