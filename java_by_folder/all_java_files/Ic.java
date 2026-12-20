package com.yandex.metrica.impl.ob;

import android.os.Bundle;
import com.yandex.metrica.CounterConfiguration;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ic extends Ce {
    protected C1712oa c;
    protected Xo d;
    private boolean e;

    protected Ic(Ee ee, CounterConfiguration counterConfiguration) {
        super(ee, counterConfiguration);
        this.e = true;
    }

    void a(Zy zy) {
        this.c = new C1712oa(zy);
    }

    void b(Yt yt) {
        a(yt);
    }

    Bundle c() {
        Bundle bundle = new Bundle();
        b().c(bundle);
        a().b(bundle);
        return bundle;
    }

    public String d() {
        return this.c.a();
    }

    Xo e() {
        return this.d;
    }

    boolean f() {
        return this.e;
    }

    void g() {
        this.e = true;
    }

    void h() {
        this.e = false;
    }

    void a(Yt yt) {
        if (yt != null) {
            b().d(yt.a());
        }
    }

    void a(String str, String str2) {
        this.c.a(str, str2);
    }

    void a(Xo xo) {
        this.d = xo;
    }
}
