package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1215bj implements C3X {
    public final /* synthetic */ C0573Ew A00;
    public final /* synthetic */ C3S A01;

    public C1215bj(C0573Ew c0573Ew, C3S c3s) {
        this.A00 = c0573Ew;
        this.A01 = c3s;
    }

    @Override // com.facebook.ads.redexgen.X.C3X
    public final Object A4B(int i) {
        C3Q c3qA00 = this.A01.A00(i);
        if (c3qA00 == null) {
            return null;
        }
        return c3qA00.A0M();
    }

    @Override // com.facebook.ads.redexgen.X.C3X
    public final List<Object> A5L(String str, int i) {
        List<C3Q> listA03 = this.A01.A03(str, i);
        if (listA03 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int size = listA03.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(listA03.get(i2).A0M());
        }
        return arrayList;
    }

    @Override // com.facebook.ads.redexgen.X.C3X
    public final Object A5M(int i) {
        C3Q c3qA01 = this.A01.A01(i);
        if (c3qA01 == null) {
            return null;
        }
        return c3qA01.A0M();
    }

    @Override // com.facebook.ads.redexgen.X.C3X
    public final boolean ACr(int i, int i2, Bundle bundle) {
        return this.A01.A04(i, i2, bundle);
    }
}
