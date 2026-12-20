package com.yandex.metrica.impl.ob;

import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1953xi implements InterfaceC1481fk<C1667mi, Tp> {
    private final C1875ui<C1746pi> a;
    private final a b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xi$a */
    static class a implements _j<Tp> {
        a() {
        }

        @Override // com.yandex.metrica.impl.ob._j
        public /* bridge */ /* synthetic */ byte[] a(Tp tp) {
            a2(tp);
            throw null;
        }

        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
        public byte[] a2(Tp tp) {
            throw new UnsupportedOperationException("Error should not be serialized to byte array during conversion");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yandex.metrica.impl.ob._j
        public Tp a(byte[] bArr) throws IOException {
            return Tp.a(bArr);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yandex.metrica.impl.ob._j
        public Tp a() {
            return new Tp();
        }
    }

    public C1953xi() {
        this(new C1875ui(new Ci()), new a());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public /* bridge */ /* synthetic */ C1667mi b(Tp tp) {
        a(tp);
        throw null;
    }

    C1953xi(C1875ui<C1746pi> c1875ui, a aVar) {
        this.a = c1875ui;
        this.b = aVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public Tp a(C1667mi c1667mi) {
        try {
            Tp tpA = c1667mi.b == null ? this.b.a() : this.b.a(this.a.a(c1667mi.b));
            tpA.g = (String) C1549hy.a(c1667mi.a, "");
            return tpA;
        } catch (IOException unused) {
            return this.b.a();
        }
    }

    public C1667mi a(Tp tp) {
        throw new UnsupportedOperationException();
    }
}
