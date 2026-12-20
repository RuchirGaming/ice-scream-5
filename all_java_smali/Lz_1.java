package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Lz implements Iz<Integer> {
    Lz() {
    }

    @Override // com.yandex.metrica.impl.ob.Iz
    public Gz a(Integer num) {
        if (num == null || num.intValue() > 0) {
            return Gz.a(this);
        }
        return Gz.a(this, "Invalid quantity value " + num);
    }
}
