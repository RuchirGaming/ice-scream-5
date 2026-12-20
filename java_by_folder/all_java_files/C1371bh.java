package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1371bh {
    private final int a;
    private final C1478fh b;
    private C1398ch c;

    public C1371bh(Context context, Le le, int i) {
        this(new C1478fh(context, le), i);
    }

    private void b() {
        C1398ch c1398chA = this.b.a();
        this.c = c1398chA;
        int iD = c1398chA.d();
        int i = this.a;
        if (iD != i) {
            this.c.b(i);
            c();
        }
    }

    private void c() {
        this.b.a(this.c);
    }

    public EnumC1919wa a(String str) {
        if (this.c == null) {
            b();
        }
        int iB = b(str);
        if (this.c.b().contains(Integer.valueOf(iB))) {
            return EnumC1919wa.NON_FIRST_OCCURENCE;
        }
        EnumC1919wa enumC1919wa = this.c.e() ? EnumC1919wa.FIRST_OCCURRENCE : EnumC1919wa.UNKNOWN;
        if (this.c.c() < 1000) {
            this.c.a(iB);
        } else {
            this.c.a(false);
        }
        c();
        return enumC1919wa;
    }

    C1371bh(C1478fh c1478fh, int i) {
        this.a = i;
        this.b = c1478fh;
    }

    private int b(String str) {
        return str.hashCode();
    }

    public void a() {
        if (this.c == null) {
            b();
        }
        this.c.a();
        this.c.a(true);
        c();
    }
}
