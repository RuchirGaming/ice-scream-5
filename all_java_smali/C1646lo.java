package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1646lo implements InterfaceC1673mo {
    private final InterfaceC1673mo a;
    private final InterfaceC1673mo b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lo$a */
    public static class a {
        private InterfaceC1673mo a;
        private InterfaceC1673mo b;

        public a(InterfaceC1673mo interfaceC1673mo, InterfaceC1673mo interfaceC1673mo2) {
            this.a = interfaceC1673mo;
            this.b = interfaceC1673mo2;
        }

        public a a(C1411cu c1411cu) {
            this.b = new C1907vo(c1411cu.D);
            return this;
        }

        public a a(boolean z) {
            this.a = new C1700no(z);
            return this;
        }

        public C1646lo a() {
            return new C1646lo(this.a, this.b);
        }
    }

    C1646lo(InterfaceC1673mo interfaceC1673mo, InterfaceC1673mo interfaceC1673mo2) {
        this.a = interfaceC1673mo;
        this.b = interfaceC1673mo2;
    }

    public static a b() {
        return new a(new C1700no(false), new C1907vo(null));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1673mo
    public boolean a(String str) {
        return this.b.a(str) && this.a.a(str);
    }

    public String toString() {
        return "AskForPermissionsStrategy{mLocationFlagStrategy=" + this.a + ", mStartupStateStrategy=" + this.b + '}';
    }

    public a a() {
        return new a(this.a, this.b);
    }
}
