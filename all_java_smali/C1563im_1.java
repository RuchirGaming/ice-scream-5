package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.im, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1563im {
    public final a a;
    public final String b;
    public final Boolean c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.im$a */
    public enum a {
        GOOGLE,
        HMS
    }

    public C1563im(a aVar, String str, Boolean bool) {
        this.a = aVar;
        this.b = str;
        this.c = bool;
    }

    public String toString() {
        return "AdTrackingInfo{provider=" + this.a + ", advId='" + this.b + "', limitedAdTracking=" + this.c + '}';
    }
}
