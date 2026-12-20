package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Em {
    public final Gn a;
    public final Dm b;

    public Em(Gn gn, Dm dm) {
        this.a = gn;
        this.b = dm;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Em.class != obj.getClass()) {
            return false;
        }
        Em em = (Em) obj;
        if (!this.a.equals(em.a)) {
            return false;
        }
        Dm dm = this.b;
        Dm dm2 = em.b;
        if (dm != null) {
            return dm.equals(dm2);
        }
        return dm2 == null;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Dm dm = this.b;
        return iHashCode + (dm != null ? dm.hashCode() : 0);
    }

    public String toString() {
        return "ForcedCollectingConfig{providerAccessFlags=" + this.a + ", arguments=" + this.b + '}';
    }
}
