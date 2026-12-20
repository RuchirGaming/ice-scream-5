package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Yy {
    private final C1362az a;
    private final C1362az b;
    private final Ty c;
    private final Wx d;
    private final String e;

    public Yy(int i, int i2, int i3, String str, Wx wx) {
        this(new Ty(i), new C1362az(i2, str + "map key", wx), new C1362az(i3, str + "map value", wx), str, wx);
    }

    public Ty a() {
        return this.c;
    }

    public C1362az b() {
        return this.a;
    }

    public C1362az c() {
        return this.b;
    }

    Yy(Ty ty, C1362az c1362az, C1362az c1362az2, String str, Wx wx) {
        this.c = ty;
        this.a = c1362az;
        this.b = c1362az2;
        this.e = str;
        this.d = wx;
    }

    public void a(String str) {
        if (this.d.c()) {
            this.d.e("The %s has reached the limit of %d items. Item with key %s will be ignored", this.e, Integer.valueOf(this.c.a()), str);
        }
    }
}
