package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Xk {
    private C1762py a;

    public Xk() {
        this(new C1762py());
    }

    public Sj<C1514gq> a() {
        return new Qj(new Oj(), new C1788qy("AES/CBC/PKCS5Padding", this.a.b(), this.a.a()));
    }

    public Sj<C1567iq> b() {
        return new Qj(new Rj(), new C1788qy("AES/CBC/PKCS5Padding", this.a.b(), this.a.a()));
    }

    public Sj<C1594jq> c() {
        return new Qj(new Oo(), new C1788qy("AES/CBC/PKCS5Padding", this.a.b(), this.a.a()));
    }

    @Deprecated
    public Sj<C1594jq.a> d() {
        return new Qj(new Vo(), new C1788qy("AES/CBC/PKCS5Padding", this.a.b(), this.a.a()));
    }

    public Sj<C1621kq> e() {
        return new Qj(new Vj(), new C1788qy("AES/CBC/PKCS5Padding", this.a.b(), this.a.a()));
    }

    public Sj<C1648lq> f() {
        return new Wj();
    }

    public Sj<C1675mq> g() {
        return new Qj(new Xj(), new C1788qy("AES/CBC/PKCS5Padding", this.a.b(), this.a.a()));
    }

    public Sj<C1702nq> h() {
        return new Qj(new Yj(), new C1788qy("AES/CBC/PKCS5Padding", this.a.b(), this.a.a()));
    }

    Xk(C1762py c1762py) {
        this.a = c1762py;
    }
}
