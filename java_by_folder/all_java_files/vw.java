package com.yandex.mobile.ads.impl;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class vw {
    public final int a;
    private final vv[] b;
    private int c;

    public vw(vv... vvVarArr) {
        this.b = vvVarArr;
        this.a = vvVarArr.length;
    }

    public final vv a(int i) {
        return this.b[i];
    }

    public final vv[] a() {
        return (vv[]) this.b.clone();
    }

    public final int hashCode() {
        if (this.c == 0) {
            this.c = Arrays.hashCode(this.b) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        }
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.b, ((vw) obj).b);
    }
}
