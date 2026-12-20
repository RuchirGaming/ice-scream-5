package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Jm {
    public final Gn a;
    public final Hm b;

    public Jm(Gn gn, Hm hm) {
        this.a = gn;
        this.b = hm;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Jm.class != obj.getClass()) {
            return false;
        }
        Jm jm = (Jm) obj;
        if (!this.a.equals(jm.a)) {
            return false;
        }
        Hm hm = this.b;
        Hm hm2 = jm.b;
        if (hm != null) {
            return hm.equals(hm2);
        }
        return hm2 == null;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Hm hm = this.b;
        return iHashCode + (hm != null ? hm.hashCode() : 0);
    }

    public String toString() {
        return "GplCollectingConfig{providerAccessFlags=" + this.a + ", arguments=" + this.b + '}';
    }
}
