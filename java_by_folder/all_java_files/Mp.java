package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Mp extends Bp<String> {
    private final InterfaceC1416cz<String> g;

    public Mp(String str, String str2, InterfaceC1416cz<String> interfaceC1416cz, Iz<String> iz, AbstractC1986yp abstractC1986yp) {
        super(0, str, str2, iz, abstractC1986yp);
        this.g = interfaceC1416cz;
    }

    @Override // com.yandex.metrica.impl.ob.Bp
    protected void a(C1487fq.a aVar) {
        String strA = this.g.a(f());
        aVar.f.b = strA == null ? new byte[0] : strA.getBytes();
    }
}
