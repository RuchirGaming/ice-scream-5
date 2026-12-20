package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ch extends asp<ht> {
    private final eb<ht> a;

    public ch(String str, eb<ht> ebVar, asp.a<ht> aVar) {
        super(0, str, aVar);
        this.a = ebVar;
    }

    @Override // com.yandex.mobile.ads.impl.arm
    protected final aro<ht> a_(arl arlVar) {
        int i;
        if (200 == arlVar.a) {
            ht htVarA = this.a.a(arlVar);
            if (htVarA != null) {
                return aro.a(htVarA, asd.a(arlVar));
            }
            i = 5;
        } else {
            i = 8;
        }
        return aro.a(new r(arlVar, i));
    }

    @Override // com.yandex.mobile.ads.impl.arm
    protected final arz a(arz arzVar) {
        return super.a((arz) r.b(arzVar.a));
    }
}
