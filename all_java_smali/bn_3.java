package com.yandex.mobile.ads.nativeads;

import com.yandex.mobile.ads.impl.akx;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class bn {
    private final String a;
    private final List<akx> b;
    private final List<com.yandex.mobile.ads.impl.bw> c;
    private final List<String> d;

    public bn(List<akx> list, List<com.yandex.mobile.ads.impl.bw> list2, List<String> list3, String str) {
        this.b = list;
        this.c = list2;
        this.d = list3;
        this.a = str;
    }

    public final List<akx> a() {
        List<akx> list = this.b;
        return list != null ? list : Collections.emptyList();
    }

    public final List<com.yandex.mobile.ads.impl.bw> b() {
        return this.c;
    }

    public final List<String> c() {
        return this.d;
    }

    public final String d() {
        return this.a;
    }
}
