package com.yandex.metrica.impl.ob;

import android.util.Pair;
import com.yandex.metrica.Revenue;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Wc {
    private final Revenue a;
    private final InterfaceC1416cz<String> b;
    private final InterfaceC1416cz<String> c;
    private final InterfaceC1416cz<String> d;
    private final Wx e;

    Wc(Revenue revenue, Wx wx) {
        this.e = wx;
        this.a = revenue;
        this.b = new _y(30720, "revenue payload", wx);
        this.c = new C1389bz(new _y(184320, "receipt data", this.e), "<truncated data was not sent, see METRIKALIB-4568>");
        this.d = new C1389bz(new C1362az(1000, "receipt signature", this.e), "<truncated data was not sent, see METRIKALIB-4568>");
    }

    Pair<byte[], Integer> a() {
        C1460eq c1460eq = new C1460eq();
        c1460eq.d = this.a.currency.getCurrencyCode().getBytes();
        if (C1818sd.a(this.a.price)) {
            c1460eq.c = this.a.price.doubleValue();
        }
        if (C1818sd.a(this.a.priceMicros)) {
            c1460eq.h = this.a.priceMicros.longValue();
        }
        c1460eq.e = C1662md.f(new C1362az(200, "revenue productID", this.e).a(this.a.productID));
        c1460eq.b = ((Integer) C1549hy.a((int) this.a.quantity, 1)).intValue();
        c1460eq.f = C1662md.f(this.b.a(this.a.payload));
        int length = 0;
        if (C1818sd.a(this.a.receipt)) {
            C1460eq.a aVar = new C1460eq.a();
            String strA = this.c.a(this.a.receipt.data);
            length = Wy.a(this.a.receipt.data, strA) ? this.a.receipt.data.length() + 0 : 0;
            String strA2 = this.d.a(this.a.receipt.signature);
            aVar.b = C1662md.f(strA);
            aVar.c = C1662md.f(strA2);
            c1460eq.g = aVar;
        }
        return new Pair<>(AbstractC1443e.a(c1460eq), Integer.valueOf(length));
    }
}
