package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.73, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class AnonymousClass73 {
    public static byte[] A06;
    public static String[] A07 = {"aJ4yIqlrLMt", "EKTEccEpmR5675IOZ9lerUvwdG3ro5hY", "jTSIV3oRBrHoNrPkrRMeoeXpEd5JgTWm", "V52m2mthgbiWP0xFHXCG", "Wq", "BEItf56ADM92z1bkMxhlUdx7QMuMYd3L", "2Z", "ce4p6sp9ssAJXyOyOHhkkoq4sskZtb0W"};
    public int A00;
    public final Context A01;
    public final AnonymousClass61 A02;
    public final AnonymousClass70 A03;
    public final AnonymousClass71 A04;
    public final Set<C03736h> A05 = new HashSet();

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A07;
            if (strArr[6].length() != strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A07;
            strArr2[6] = "0R";
            strArr2[4] = "EB";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 50);
            i4++;
        }
    }

    public static void A02() {
        A06 = new byte[]{91, 77, 92, 100, 73, 91, 92, 120, 77, 90, 65, 71, 76, 65, 75, 107, 71, 68, 68, 77, 75, 92, 65, 71, 70, 124, 65, 69, 77, 101, 91};
    }

    static {
        A02();
    }

    public AnonymousClass73(Context context, AnonymousClass61 anonymousClass61) {
        this.A02 = anonymousClass61;
        this.A01 = context;
        this.A04 = anonymousClass61.A0c();
        this.A03 = anonymousClass61.A0b();
    }

    @Nullable
    private C03896x A00() {
        if (this.A02.A0a() == EnumC03806o.A0G) {
            return null;
        }
        Context context = this.A01;
        return new C03896x(context == null ? A01(0, 0, 58) : context.getPackageName());
    }

    @SuppressLint({"CatchGeneralException"})
    private void A03(long j) {
        AbstractC03916z signalValueTypeDef;
        try {
            JSONObject jSONObject = new JSONObject();
            for (C03736h c03736h : this.A05) {
                InterfaceC03766k interfaceC03766kA01 = c03736h.A01();
                if (interfaceC03766kA01 == null) {
                    signalValueTypeDef = new C1039Xi(SystemClock.elapsedRealtime(), A00(), new C03886w(EnumC03876v.A04));
                } else {
                    try {
                        signalValueTypeDef = interfaceC03766kA01.A5G();
                    } catch (Throwable th) {
                        signalValueTypeDef = AnonymousClass78.A04(this.A01.getPackageName(), th);
                    }
                }
                jSONObject.put(Integer.toString(c03736h.A00()), signalValueTypeDef.A09(false));
            }
            Throwable t = new NullPointerException(A01(0, 31, 26));
            throw t;
        } catch (Throwable t2) {
            C6D.A03(t2);
        }
    }

    @SuppressLint({"CatchGeneralException"})
    private void A04(long j) {
        try {
            this.A02.A0j().schedule(new Runnable() { // from class: com.facebook.ads.redexgen.X.72
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    if (C0715Kn.A02(this)) {
                        return;
                    }
                    try {
                        this.A00.A05();
                    } catch (Throwable th) {
                        C0715Kn.A00(th, this);
                    }
                }
            }, j, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            C6D.A03(th);
        }
    }

    @SuppressLint({"BadMethodUse-java.lang.System.currentTimeMillis"})
    public final void A05() {
        if (this.A02.A0W() <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.A04.getLastPeriodicCollectionTimeMs() >= this.A02.A0W()) {
            A03(jCurrentTimeMillis);
            A04(this.A02.A0W());
        } else {
            A04(Math.abs(jCurrentTimeMillis - (this.A04.getLastPeriodicCollectionTimeMs() + this.A02.A0W())));
        }
    }

    public final void A06(int i) {
        this.A00 = i;
    }

    public final void A07(C03736h c03736h) {
        this.A05.add(c03736h);
    }
}
