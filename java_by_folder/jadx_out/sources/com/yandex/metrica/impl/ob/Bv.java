package com.yandex.metrica.impl.ob;

import android.telephony.SubscriptionInfo;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class Bv {
    private final Integer a;
    private final Integer b;
    private final boolean c;
    private final String d;
    private final String e;

    public Bv(Integer num, Integer num2, boolean z, String str) {
        this(num, num2, z, str, null);
    }

    public String a() {
        return this.e;
    }

    public String b() {
        return this.d;
    }

    public Integer c() {
        return this.a;
    }

    public Integer d() {
        return this.b;
    }

    public boolean e() {
        return this.c;
    }

    public Bv(SubscriptionInfo subscriptionInfo) {
        this(Integer.valueOf(subscriptionInfo.getMcc()), Integer.valueOf(subscriptionInfo.getMnc()), subscriptionInfo.getDataRoaming() == 1, subscriptionInfo.getCarrierName().toString());
    }

    public Bv(Integer num, Integer num2, boolean z, String str, String str2) {
        this.a = num;
        this.b = num2;
        this.c = z;
        this.d = str;
        this.e = str2;
    }
}
