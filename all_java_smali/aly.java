package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aly extends cf<alf> {
    public aly(Context context, eb<alf> ebVar, hg hgVar, String str, String str2, asp.a<aa<alf>> aVar) {
        super(context, hgVar, str, str2, new alz(ebVar), aVar, new aoc());
    }

    @Override // com.yandex.mobile.ads.impl.cf
    protected final boolean b(arl arlVar, int i) {
        return (200 == i || a(i)) && a(arlVar);
    }
}
