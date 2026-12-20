package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1330dj<ModelType, StateType> {
    public static byte[] A05;
    public static final C1330dj A06;
    public final C1330dj A00;
    public final ModelType A01;
    public final StateType A02;
    public final String A03;
    public final List<InterfaceC1333dm<ModelType, StateType>> A04;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 113);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A05 = new byte[]{81, 89, 92, 96, 101};
    }

    static {
        A02();
        A06 = new C1330dj(null, null, A01(0, 5, 123), Collections.emptyList(), A06);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.dj != com.instagram.common.viewpoint.core.ViewpointData<ModelType, StateType> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.dk != com.instagram.common.viewpoint.core.ViewpointData$Builder<ModelType, StateType> */
    /* JADX WARN: Illegal instructions before constructor call */
    public C1330dj(C1331dk<ModelType, StateType> c1331dk) {
        List listEmptyList;
        Object obj = c1331dk.A02;
        Object obj2 = c1331dk.A03;
        String str = c1331dk.A04;
        if (c1331dk.A01 == null) {
            listEmptyList = Collections.emptyList();
        } else {
            listEmptyList = c1331dk.A01;
        }
        this(obj, obj2, str, listEmptyList, c1331dk.A00);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.dj != com.instagram.common.viewpoint.core.ViewpointData<ModelType, StateType> */
    public C1330dj(ModelType model, StateType state, String str, List<InterfaceC1333dm<ModelType, StateType>> list, C1330dj c1330dj) {
        this.A01 = model;
        this.A02 = state;
        this.A03 = str;
        this.A00 = c1330dj;
        this.A04 = list;
    }

    public static <ModelType, StateType> C1331dk<ModelType, StateType> A00(ModelType modeltype, StateType statetype, String str) {
        return new C1331dk<>(modeltype, statetype, str);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.dj != com.instagram.common.viewpoint.core.ViewpointData<ModelType, StateType> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.dm != com.instagram.common.viewpoint.core.ViewpointAction<ModelType, StateType> */
    public final void A03(InterfaceC1319dY interfaceC1319dY) {
        Iterator<InterfaceC1333dm<ModelType, StateType>> it = this.A04.iterator();
        while (it.hasNext()) {
            it.next().A5F(this, interfaceC1319dY);
        }
    }
}
