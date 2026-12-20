package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Qw implements _v {
    private final int a;

    public Qw(int i) {
        this.a = i;
    }

    @Override // com.yandex.metrica.impl.ob._v
    public void a(Sw sw) {
        if (sw.h.length() > this.a) {
            int length = sw.h.length();
            int i = this.a;
            sw.h = sw.h.substring(0, i);
            sw.j = Integer.valueOf(sw.h.length() + (length - i));
        }
    }
}
