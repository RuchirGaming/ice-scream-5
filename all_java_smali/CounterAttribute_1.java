package com.yandex.metrica.profile;

import com.yandex.metrica.impl.ob.Cp;
import com.yandex.metrica.impl.ob.Dp;
import com.yandex.metrica.impl.ob.InterfaceC1960xp;
import com.yandex.metrica.impl.ob.Iz;
import com.yandex.metrica.impl.ob.Pp;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class CounterAttribute {
    private final Dp a;

    CounterAttribute(String str, Iz<String> iz, InterfaceC1960xp interfaceC1960xp) {
        this.a = new Dp(str, iz, interfaceC1960xp);
    }

    public UserProfileUpdate<? extends Pp> withDelta(double d) {
        return new UserProfileUpdate<>(new Cp(this.a.a(), d));
    }
}
