package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Jx extends Nx {
    private static final Jx d = new Jx();

    public Jx(String str) {
        super(str);
    }

    public static Jx h() {
        return d;
    }

    @Override // com.yandex.metrica.logger.a
    public String b() {
        return "AppMetricaInternal";
    }

    @Override // com.yandex.metrica.logger.a
    protected boolean g() {
        super.g();
        return false;
    }

    private Jx() {
        this("");
    }
}
