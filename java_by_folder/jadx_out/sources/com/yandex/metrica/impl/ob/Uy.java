package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Uy extends Ry {
    public final int b;

    public Uy(int i, int i2) {
        super(i2);
        this.b = i;
    }

    @Override // com.yandex.metrica.impl.ob.Ry
    public String toString() {
        return "CollectionTrimInfo{itemsDropped=" + this.b + ", bytesTruncated=" + this.a + '}';
    }
}
