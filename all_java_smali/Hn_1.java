package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.location.Location;
import android.text.TextUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Hn extends U<Location> {
    private Pi b;
    private Cm c;
    private C1441dy d;
    private final C1996z e;
    private final C1737p f;

    public Hn(Context context, T<Location> t) {
        this(t, C1616kl.a(context).d(), new Cm(context), new C1441dy(), Ba.g().c(), Ba.g().b());
    }

    @Override // com.yandex.metrica.impl.ob.U
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(Location location) {
        if (location != null) {
            C1958xn c1958xn = new C1958xn(C1377bn.a.a(this.f.b()), this.d.a(), this.d.c(), location, this.e.b());
            String strA = this.c.a(c1958xn);
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            this.b.b(c1958xn.e(), strA);
        }
    }

    Hn(T<Location> t, Pi pi, Cm cm, C1441dy c1441dy, C1996z c1996z, C1737p c1737p) {
        super(t);
        this.b = pi;
        this.c = cm;
        this.d = c1441dy;
        this.e = c1996z;
        this.f = c1737p;
    }
}
