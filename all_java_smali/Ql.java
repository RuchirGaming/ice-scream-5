package com.yandex.metrica.impl.ob;

import com.yandex.metrica.ecommerce.ECommerceAmount;
import com.yandex.metrica.ecommerce.ECommercePrice;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ql {
    public final Ll a;
    public final List<Ll> b;

    public Ql(ECommercePrice eCommercePrice) {
        this(new Ll(eCommercePrice.getFiat()), a(eCommercePrice.getInternalComponents()));
    }

    public static List<Ll> a(List<ECommerceAmount> list) {
        if (list == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        Iterator<ECommerceAmount> it = list.iterator();
        while (it.hasNext()) {
            linkedList.add(new Ll(it.next()));
        }
        return linkedList;
    }

    public String toString() {
        return "PriceWrapper{fiat=" + this.a + ", internalComponents=" + this.b + '}';
    }

    public Ql(Ll ll, List<Ll> list) {
        this.a = ll;
        this.b = list;
    }
}
