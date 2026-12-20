package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class So implements InterfaceC1481fk<Qo, Integer> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public Integer a(Qo qo) {
        int i = Ro.a[qo.ordinal()];
        if (i == 1) {
            return 1;
        }
        if (i != 2) {
            return i != 3 ? 0 : 3;
        }
        return 2;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Qo b(Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == 1) {
            return Qo.APP;
        }
        if (iIntValue == 2) {
            return Qo.RETAIL;
        }
        if (iIntValue != 3) {
            return Qo.UNDEFINED;
        }
        return Qo.SATELLITE;
    }
}
