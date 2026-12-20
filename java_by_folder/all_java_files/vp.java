package com.yandex.mobile.ads.impl;

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class vp implements ub {
    private final List<vl> a;
    private final int b;
    private final long[] c;
    private final long[] d;

    public vp(List<vl> list) {
        this.a = list;
        int size = list.size();
        this.b = size;
        this.c = new long[size * 2];
        for (int i = 0; i < this.b; i++) {
            vl vlVar = list.get(i);
            int i2 = i * 2;
            this.c[i2] = vlVar.p;
            this.c[i2 + 1] = vlVar.q;
        }
        long[] jArr = this.c;
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        this.d = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    @Override // com.yandex.mobile.ads.impl.ub
    public final int a(long j) {
        int iB = yw.b(this.d, j, false);
        if (iB < this.d.length) {
            return iB;
        }
        return -1;
    }

    @Override // com.yandex.mobile.ads.impl.ub
    public final int b() {
        return this.d.length;
    }

    @Override // com.yandex.mobile.ads.impl.ub
    public final long a(int i) {
        xu.a(i >= 0);
        xu.a(i < this.d.length);
        return this.d[i];
    }

    @Override // com.yandex.mobile.ads.impl.ub
    public final List<ty> b(long j) {
        ArrayList arrayList = new ArrayList();
        SpannableStringBuilder spannableStringBuilder = null;
        vl vlVar = null;
        for (int i = 0; i < this.b; i++) {
            long[] jArr = this.c;
            int i2 = i * 2;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                vl vlVar2 = this.a.get(i);
                if (!(vlVar2.e == -3.4028235E38f && vlVar2.h == 0.5f)) {
                    arrayList.add(vlVar2);
                } else if (vlVar == null) {
                    vlVar = vlVar2;
                } else if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) xu.b(vlVar.b)).append((CharSequence) "\n").append((CharSequence) xu.b(vlVar2.b));
                } else {
                    spannableStringBuilder.append((CharSequence) "\n").append((CharSequence) xu.b(vlVar2.b));
                }
            }
        }
        if (spannableStringBuilder != null) {
            arrayList.add(new vl.a().a(spannableStringBuilder).b());
        } else if (vlVar != null) {
            arrayList.add(vlVar);
        }
        return arrayList;
    }
}
