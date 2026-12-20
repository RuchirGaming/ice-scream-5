package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class C1771qh {
    private final EnumC1952xh a;
    private final Integer b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qh$a */
    static final class a {
        private EnumC1952xh a;
        private Integer b;

        private a(EnumC1952xh enumC1952xh) {
            this.a = enumC1952xh;
        }

        public a a(int i) {
            this.b = Integer.valueOf(i);
            return this;
        }

        public C1771qh a() {
            return new C1771qh(this);
        }
    }

    public static final a a(EnumC1952xh enumC1952xh) {
        return new a(enumC1952xh);
    }

    public EnumC1952xh b() {
        return this.a;
    }

    private C1771qh(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
    }

    public Integer a() {
        return this.b;
    }
}
