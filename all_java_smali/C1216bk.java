package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1216bk implements C3U {
    public final /* synthetic */ C0574Ex A00;
    public final /* synthetic */ C3S A01;

    public C1216bk(C0574Ex c0574Ex, C3S c3s) {
        this.A00 = c0574Ex;
        this.A01 = c3s;
    }

    @Override // com.facebook.ads.redexgen.X.C3U
    public final Object A4B(int i) {
        C3Q c3qA00 = this.A01.A00(i);
        if (c3qA00 == null) {
            return null;
        }
        return c3qA00.A0M();
    }

    @Override // com.facebook.ads.redexgen.X.C3U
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

    @Override // com.facebook.ads.redexgen.X.C3U
    public final boolean ACr(int i, int i2, Bundle bundle) {
        return this.A01.A04(i, i2, bundle);
    }
}
