package com.yandex.metrica.impl.ob;

import com.yandex.metrica.ecommerce.ECommerceReferrer;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Tl {
    public final String a;
    public final String b;
    public final Ul c;

    public Tl(ECommerceReferrer eCommerceReferrer) {
        this(eCommerceReferrer.getType(), eCommerceReferrer.getIdentifier(), eCommerceReferrer.getScreen() == null ? null : new Ul(eCommerceReferrer.getScreen()));
    }

    public String toString() {
        return "ReferrerWrapper{type='" + this.a + "', identifier='" + this.b + "', screen=" + this.c + '}';
    }

    public Tl(String str, String str2, Ul ul) {
        this.a = str;
        this.b = str2;
        this.c = ul;
    }
}
