package com.yandex.metrica.impl.ob;

import com.yandex.metrica.ecommerce.ECommerceCartItem;
import com.yandex.metrica.ecommerce.ECommerceEvent;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ml extends ECommerceEvent {
    public final int b;
    public final Nl c;
    private final InterfaceC1982yl<Ml> d;

    public Ml(int i, ECommerceCartItem eCommerceCartItem) {
        this(i, new Nl(eCommerceCartItem), new C1878ul());
    }

    @Override // com.yandex.metrica.impl.ob.Sl
    public List<Gl<Xp, Sy>> a() {
        return this.d.a(this);
    }

    @Override // com.yandex.metrica.ecommerce.ECommerceEvent
    public String getPublicDescription() {
        int i = this.b;
        if (i != 4) {
            return i != 5 ? "unknown cart action info" : "remove cart item info";
        }
        return "add cart item info";
    }

    public String toString() {
        return "CartActionInfoEvent{eventType=" + this.b + ", cartItem=" + this.c + ", converter=" + this.d + '}';
    }

    public Ml(int i, Nl nl, InterfaceC1982yl<Ml> interfaceC1982yl) {
        this.b = i;
        this.c = nl;
        this.d = interfaceC1982yl;
    }
}
