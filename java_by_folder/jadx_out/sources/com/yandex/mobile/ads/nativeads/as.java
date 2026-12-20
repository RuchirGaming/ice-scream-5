package com.yandex.mobile.ads.nativeads;

import com.yandex.mobile.ads.impl.ahm;
import com.yandex.mobile.ads.impl.ahp;
import com.yandex.mobile.ads.impl.ait;
import com.yandex.mobile.ads.impl.akx;
import com.yandex.mobile.ads.impl.ale;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class as implements bl {
    private final ale a;
    private am b;

    as(ale aleVar) {
        this.a = aleVar;
    }

    @Override // com.yandex.mobile.ads.nativeads.bl
    public final void a(am amVar) {
        amVar.a();
    }

    @Override // com.yandex.mobile.ads.nativeads.bl
    public final void a(am amVar, f fVar) {
        this.b = amVar;
        ait aitVar = new ait(amVar, fVar, this.a.a());
        for (akx akxVar : this.a.c()) {
            ahm ahmVarA = amVar.a(akxVar);
            if (ahmVarA != null) {
                ahmVarA.a(akxVar.c());
                ahmVarA.a(akxVar, aitVar);
            }
        }
    }

    @Override // com.yandex.mobile.ads.nativeads.bl
    public final void a() {
        if (this.b != null) {
            for (akx akxVar : this.a.c()) {
                ahm ahmVarA = this.b.a(akxVar);
                if (ahmVarA instanceof ahp) {
                    ((ahp) ahmVarA).c(akxVar.c());
                }
            }
        }
    }
}
