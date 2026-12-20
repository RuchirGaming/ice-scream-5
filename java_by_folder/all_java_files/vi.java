package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class vi extends tz {
    private final yk a;
    private final vl.a b;

    public vi() {
        super("Mp4WebvttDecoder");
        this.a = new yk();
        this.b = new vl.a();
    }

    @Override // com.yandex.mobile.ads.impl.tz
    protected final ub a(byte[] bArr, int i, boolean z) throws ud {
        this.a.a(bArr, i);
        ArrayList arrayList = new ArrayList();
        while (this.a.b() > 0) {
            if (this.a.b() < 8) {
                throw new ud("Incomplete Mp4Webvtt Top Level box header found.");
            }
            int iO = this.a.o();
            if (this.a.o() == 1987343459) {
                arrayList.add(a(this.a, this.b, iO - 8));
            } else {
                this.a.d(iO - 8);
            }
        }
        return new vj(arrayList);
    }

    private static ty a(yk ykVar, vl.a aVar, int i) throws ud {
        aVar.a();
        while (i > 0) {
            if (i < 8) {
                throw new ud("Incomplete vtt cue box header found.");
            }
            int iO = ykVar.o();
            int iO2 = ykVar.o();
            int i2 = iO - 8;
            String strA = yw.a(ykVar.a, ykVar.d(), i2);
            ykVar.d(i2);
            i = (i - 8) - i2;
            if (iO2 == 1937011815) {
                vm.a(strA, aVar);
            } else if (iO2 == 1885436268) {
                vm.a((String) null, strA.trim(), aVar, (List<vk>) Collections.emptyList());
            }
        }
        return aVar.b();
    }
}
