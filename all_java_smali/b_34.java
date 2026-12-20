package com.yandex.metrica.impl.interact;

import com.yandex.metrica.impl.ob.C1975ye;
import com.yandex.metrica.impl.ob.InterfaceC1819se;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class b implements InterfaceC1819se<C1975ye> {
    final /* synthetic */ DeviceInfo a;

    b(DeviceInfo deviceInfo) {
        this.a = deviceInfo;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1819se
    public void a(C1975ye c1975ye) {
        this.a.locale = c1975ye.a;
    }
}
