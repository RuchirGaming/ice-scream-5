package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.om, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1724om {
    private final C1590jm a;
    private final C1590jm b;

    public C1724om() {
        this(new C1590jm(), new C1590jm());
    }

    public C1590jm a() {
        return this.a;
    }

    public C1590jm b() {
        return this.b;
    }

    public String toString() {
        return "AdvertisingIdsHolder{mGoogle=" + this.a + ", mHuawei=" + this.b + '}';
    }

    public C1724om(C1590jm c1590jm, C1590jm c1590jm2) {
        this.a = c1590jm;
        this.b = c1590jm2;
    }
}
