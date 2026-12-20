package com.yandex.mobile.ads.impl;

import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class alm extends ali {
    private final String a;
    private final List<aln> b;

    public alm(String str, String str2, List<aln> list) {
        super(str);
        this.a = str2;
        this.b = list;
    }

    public final String b() {
        return this.a;
    }

    public final List<aln> c() {
        return this.b;
    }

    @Override // com.yandex.mobile.ads.impl.ali
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        alm almVar = (alm) obj;
        if (this.a.equals(almVar.a)) {
            return this.b.equals(almVar.b);
        }
        return false;
    }

    @Override // com.yandex.mobile.ads.impl.ali
    public final int hashCode() {
        return (((super.hashCode() * 31) + this.a.hashCode()) * 31) + this.b.hashCode();
    }
}
