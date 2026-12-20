package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1684mz extends rz<Vu> {

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mz$a */
    public static class a implements sz<Vu> {
        @Override // com.yandex.metrica.impl.ob.sz
        public rz a(Vu vu) {
            return new C1684mz(vu);
        }
    }

    public C1684mz(Vu vu) {
        super(vu);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yandex.metrica.impl.ob.rz
    public boolean a(rz<Vu> rzVar) {
        Vu vu = rzVar.a;
        T t = this.a;
        if (t == vu) {
            return true;
        }
        if (((Vu) t).c() != vu.c()) {
            return false;
        }
        if (((Vu) this.a).k() == null ? vu.k() != null : !((Vu) this.a).k().equals(vu.k())) {
            return false;
        }
        if (((Vu) this.a).l() == null ? vu.l() != null : !((Vu) this.a).l().equals(vu.l())) {
            return false;
        }
        if (((Vu) this.a).e() == null ? vu.e() != null : !((Vu) this.a).e().equals(vu.e())) {
            return false;
        }
        if (((Vu) this.a).b() == null ? vu.b() != null : !((Vu) this.a).b().equals(vu.b())) {
            return false;
        }
        if (((Vu) this.a).m() == null ? vu.m() != null : !((Vu) this.a).m().equals(vu.m())) {
            return false;
        }
        if (((Vu) this.a).o() != null) {
            return ((Vu) this.a).o().equals(vu.o());
        }
        return vu.o() == null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        return ((((((((((((((Vu) this.a).k() != null ? ((Vu) this.a).k().hashCode() : 0) * 31) + (((Vu) this.a).l() != null ? ((Vu) this.a).l().hashCode() : 0)) * 31) + (((Vu) this.a).e() != null ? ((Vu) this.a).e().hashCode() : 0)) * 31) + (((Vu) this.a).b() != null ? ((Vu) this.a).b().hashCode() : 0)) * 31) + (((Vu) this.a).m() != null ? ((Vu) this.a).m().hashCode() : 0)) * 31) + ((Vu) this.a).c()) * 31) + (((Vu) this.a).o() != null ? ((Vu) this.a).o().hashCode() : 0);
    }
}
