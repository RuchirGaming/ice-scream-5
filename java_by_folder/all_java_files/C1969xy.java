package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1969xy {
    private final Sx<EnumC1995yy, InterfaceC1943wy> a;
    private final Sx<C1789ra.a, InterfaceC1943wy> b;

    public C1969xy() {
        this(new C1891uy(), new C2021zy(), new C1813ry());
    }

    public InterfaceC1943wy a(EnumC1995yy enumC1995yy) {
        return this.a.a(enumC1995yy);
    }

    public C1969xy(InterfaceC1943wy interfaceC1943wy, InterfaceC1943wy interfaceC1943wy2, InterfaceC1943wy interfaceC1943wy3) {
        Sx<EnumC1995yy, InterfaceC1943wy> sx = new Sx<>(interfaceC1943wy);
        this.a = sx;
        sx.a(EnumC1995yy.NONE, interfaceC1943wy);
        this.a.a(EnumC1995yy.EXTERNALLY_ENCRYPTED_EVENT_CRYPTER, interfaceC1943wy2);
        this.a.a(EnumC1995yy.AES_VALUE_ENCRYPTION, interfaceC1943wy3);
        Sx<C1789ra.a, InterfaceC1943wy> sx2 = new Sx<>(interfaceC1943wy);
        this.b = sx2;
        sx2.a(C1789ra.a.EVENT_TYPE_IDENTITY, interfaceC1943wy3);
    }

    public InterfaceC1943wy a(W w) {
        return a(C1789ra.a.a(w.l()));
    }

    private InterfaceC1943wy a(C1789ra.a aVar) {
        return this.b.a(aVar);
    }
}
