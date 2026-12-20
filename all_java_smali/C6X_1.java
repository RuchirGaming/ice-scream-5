package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.Context;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6X, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public abstract class C6X {
    public static String[] A02 = {"HSkcF60AiAyYJizD2I8vIjqhfibhLk4F", "vdkNajAjw36u5RvY9xFki59AuKhwr3og", "", "sseZ8EdYk7i", "1PxOfa9BsFlCUZKt15VhEMgvVyvUPrjN", "QpqokUuVk7nKJb7TmK", "vU9iDbhGXBQk4voVJMEMlbxkWIFvNann", "KoP5O6PQnxDmDbSqeBv0xhaZ"};
    public final Context A00;
    public final AnonymousClass61 A01;

    public C6X(Context context, AnonymousClass61 anonymousClass61) {
        this.A00 = context;
        this.A01 = anonymousClass61;
    }

    private int A00(AnonymousClass61 anonymousClass61, C03736h c03736h) {
        if (anonymousClass61.A0e(c03736h.A00()) != null) {
            return anonymousClass61.A0e(c03736h.A00()).intValue();
        }
        if (c03736h.A03().contains(EnumC03806o.A0B)) {
            return anonymousClass61.A0S();
        }
        if (c03736h.A03().contains(EnumC03806o.A08)) {
            return anonymousClass61.A0R();
        }
        return anonymousClass61.A0V();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.66 != com.facebook.ads.internal.botdetection.interval.buffer.CircularBuffer<com.facebook.ads.internal.botdetection.signals.model.signal_value.SignalValueTypeDef> */
    @SuppressLint({"CatchGeneralException"})
    public final synchronized void A01(EnumC03776l enumC03776l, List<C03736h> list) {
        AbstractC03916z abstractC03916zA04;
        AbstractC03916z abstractC03916zA02;
        Map<Integer, AnonymousClass66<AbstractC03916z>> mapA03 = C03786m.A01().A03();
        for (C03736h c03736h : list) {
            InterfaceC03766k signalExecutor = c03736h.A02(enumC03776l);
            if (signalExecutor != null) {
                try {
                    abstractC03916zA04 = signalExecutor.A5G();
                } catch (Throwable th) {
                    abstractC03916zA04 = AnonymousClass78.A04(this.A00.getPackageName(), th);
                }
                if (abstractC03916zA04 != null && abstractC03916zA04.A07() != null) {
                    if (c03736h.A03().contains(EnumC03806o.A0B) && mapA03.containsKey(Integer.valueOf(c03736h.A00()))) {
                        AnonymousClass66<AbstractC03916z> anonymousClass66 = mapA03.get(Integer.valueOf(c03736h.A00()));
                        if (anonymousClass66 != null) {
                            abstractC03916zA02 = anonymousClass66.A02();
                        } else {
                            abstractC03916zA02 = null;
                        }
                        if (anonymousClass66 == null) {
                            anonymousClass66 = new AnonymousClass66<>(A00(this.A01, c03736h));
                        }
                        if (abstractC03916zA02 == null || !abstractC03916zA04.A0B(abstractC03916zA02, c03736h.A03())) {
                            anonymousClass66.A04(abstractC03916zA04);
                            C03786m.A01().A04(c03736h.A00(), anonymousClass66, abstractC03916zA04.A05());
                        }
                    } else {
                        AnonymousClass66<AbstractC03916z> anonymousClass67 = new AnonymousClass66<>(A00(this.A01, c03736h));
                        anonymousClass67.A04(abstractC03916zA04);
                        C03786m.A01().A04(c03736h.A00(), anonymousClass67, abstractC03916zA04.A05());
                    }
                }
            }
        }
        String[] strArr = A02;
        if (strArr[0].charAt(9) == strArr[1].charAt(9)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[5] = "mCdjiAVU6tB7YULC7P";
        strArr2[2] = "";
    }
}
