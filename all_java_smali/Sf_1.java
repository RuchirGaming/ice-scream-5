package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Sf {
    private Long a;
    private int b;
    private InterfaceC1468ey c;

    public static class a {
        public final long a;
        public final long b;
        public final int c;

        public a(long j, long j2, int i) {
            this.a = j;
            this.c = i;
            this.b = j2;
        }
    }

    public Sf() {
        this(new C1441dy());
    }

    public a a() {
        if (this.a == null) {
            this.a = Long.valueOf(this.c.b());
        }
        a aVar = new a(this.a.longValue(), this.a.longValue(), this.b);
        this.b++;
        return aVar;
    }

    public Sf(InterfaceC1468ey interfaceC1468ey) {
        this.c = interfaceC1468ey;
    }
}
