package com.yandex.mobile.ads.nativeads;

import com.yandex.mobile.ads.impl.ahm;
import com.yandex.mobile.ads.impl.ais;
import com.yandex.mobile.ads.impl.akx;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ak implements bl {
    private final List<akx> a;

    @Override // com.yandex.mobile.ads.nativeads.bl
    public final void a() {
    }

    @Override // com.yandex.mobile.ads.nativeads.bl
    public final void a(am amVar) {
    }

    ak(List<akx> list) {
        this.a = list;
    }

    @Override // com.yandex.mobile.ads.nativeads.bl
    public final void a(am amVar, f fVar) {
        if (this.a != null) {
            ais aisVar = new ais(amVar, fVar);
            for (akx akxVar : this.a) {
                ahm ahmVarA = amVar.a(akxVar);
                if (ahmVarA != null) {
                    ahmVarA.a(akxVar.c());
                    ahmVarA.a(akxVar, aisVar);
                }
            }
        }
    }
}
