package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class yz extends rz<C1870ud> {
    final /* synthetic */ zz b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    yz(zz zzVar, C1870ud c1870ud) {
        super(c1870ud);
        this.b = zzVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yandex.metrica.impl.ob.rz
    protected boolean a(rz<C1870ud> rzVar) {
        C1870ud c1870ud = (C1870ud) this.a;
        if (c1870ud.a == null ? rzVar.a.a != null : !c1870ud.a.equals(rzVar.a.a)) {
            return false;
        }
        C1870ud c1870ud2 = (C1870ud) this.a;
        if (c1870ud2.b != null) {
            return c1870ud2.b.equals(rzVar.a.b);
        }
        return rzVar.a.b == null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        C1870ud c1870ud = (C1870ud) this.a;
        int iHashCode = (c1870ud.a != null ? c1870ud.a.hashCode() : 0) * 31;
        C1870ud c1870ud2 = (C1870ud) this.a;
        return iHashCode + (c1870ud2.b != null ? c1870ud2.b.hashCode() : 0);
    }
}
