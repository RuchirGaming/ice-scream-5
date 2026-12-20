package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class Gz {
    private final Class<? extends Iz> a;
    private final boolean b;
    private final String c;

    private Gz(Iz<?> iz, boolean z, String str) {
        this.a = iz.getClass();
        this.b = z;
        this.c = str;
    }

    public final String a() {
        return this.c;
    }

    public final boolean b() {
        return this.b;
    }

    public static final Gz a(Iz<?> iz) {
        return new Gz(iz, true, "");
    }

    public static final Gz a(Iz<?> iz, String str) {
        return new Gz(iz, false, str);
    }
}
