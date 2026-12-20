package com.yandex.metrica.ecommerce;

import com.yandex.metrica.impl.ob.Ml;
import com.yandex.metrica.impl.ob.Ol;
import com.yandex.metrica.impl.ob.Vl;
import com.yandex.metrica.impl.ob.Wl;
import com.yandex.metrica.impl.ob.Xl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ECommerceEventProvider {
    public ECommerceEvent addCartItemEvent(ECommerceCartItem eCommerceCartItem) {
        return new Ml(4, eCommerceCartItem);
    }

    public ECommerceEvent beginCheckoutEvent(ECommerceOrder eCommerceOrder) {
        return new Ol(6, eCommerceOrder);
    }

    public ECommerceEvent purchaseEvent(ECommerceOrder eCommerceOrder) {
        return new Ol(7, eCommerceOrder);
    }

    public ECommerceEvent removeCartItemEvent(ECommerceCartItem eCommerceCartItem) {
        return new Ml(5, eCommerceCartItem);
    }

    public ECommerceEvent showProductCardEvent(ECommerceProduct eCommerceProduct, ECommerceScreen eCommerceScreen) {
        return new Vl(eCommerceProduct, eCommerceScreen);
    }

    public ECommerceEvent showProductDetailsEvent(ECommerceProduct eCommerceProduct, ECommerceReferrer eCommerceReferrer) {
        return new Wl(eCommerceProduct, eCommerceReferrer);
    }

    public ECommerceEvent showScreenEvent(ECommerceScreen eCommerceScreen) {
        return new Xl(eCommerceScreen);
    }
}
