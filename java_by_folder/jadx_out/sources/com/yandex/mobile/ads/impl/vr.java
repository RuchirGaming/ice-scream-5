package com.yandex.mobile.ads.impl;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class vr implements vv {
    protected final tu a;
    protected final int b;
    protected final int[] c;
    private final le[] d;
    private final long[] e;
    private int f;

    @Override // com.yandex.mobile.ads.impl.vv
    public void a() {
    }

    @Override // com.yandex.mobile.ads.impl.vv
    public void a(float f) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public vr(tu tuVar, int... iArr) {
        int i = 0;
        Object[] objArr = 0;
        xu.b(iArr.length > 0);
        this.a = (tu) xu.b(tuVar);
        int length = iArr.length;
        this.b = length;
        this.d = new le[length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.d[i2] = tuVar.a(iArr[i2]);
        }
        Arrays.sort(this.d, new a(objArr == true ? 1 : 0));
        this.c = new int[this.b];
        while (true) {
            int i3 = this.b;
            if (i < i3) {
                this.c[i] = tuVar.a(this.d[i]);
                i++;
            } else {
                this.e = new long[i3];
                return;
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.vv
    public final tu c() {
        return this.a;
    }

    @Override // com.yandex.mobile.ads.impl.vv
    public final int d() {
        return this.c.length;
    }

    @Override // com.yandex.mobile.ads.impl.vv
    public final le a(int i) {
        return this.d[i];
    }

    @Override // com.yandex.mobile.ads.impl.vv
    public final int b(int i) {
        return this.c[i];
    }

    @Override // com.yandex.mobile.ads.impl.vv
    public final le e() {
        return this.d[b()];
    }

    public int hashCode() {
        if (this.f == 0) {
            this.f = (System.identityHashCode(this.a) * 31) + Arrays.hashCode(this.c);
        }
        return this.f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            vr vrVar = (vr) obj;
            if (this.a == vrVar.a && Arrays.equals(this.c, vrVar.c)) {
                return true;
            }
        }
        return false;
    }

    private static final class a implements Comparator<le> {
        private a() {
        }

        /* synthetic */ a(byte b) {
            this();
        }

        @Override // java.util.Comparator
        public final /* bridge */ /* synthetic */ int compare(le leVar, le leVar2) {
            return leVar2.e - leVar.e;
        }
    }
}
