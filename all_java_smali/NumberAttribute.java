package com.yandex.metrica.profile;

import com.yandex.metrica.impl.ob.Ap;
import com.yandex.metrica.impl.ob.Dp;
import com.yandex.metrica.impl.ob.Ep;
import com.yandex.metrica.impl.ob.Fp;
import com.yandex.metrica.impl.ob.Hp;
import com.yandex.metrica.impl.ob.InterfaceC1960xp;
import com.yandex.metrica.impl.ob.Iz;
import com.yandex.metrica.impl.ob.Jp;
import com.yandex.metrica.impl.ob.Kp;
import com.yandex.metrica.impl.ob.Pp;
import com.yandex.metrica.impl.ob.Ty;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class NumberAttribute {
    private final Dp a;

    NumberAttribute(String str, Iz<String> iz, InterfaceC1960xp interfaceC1960xp) {
        this.a = new Dp(str, iz, interfaceC1960xp);
    }

    public UserProfileUpdate<? extends Pp> withValue(double d) {
        return new UserProfileUpdate<>(new Hp(this.a.a(), d, new Ep(), new Ap(new Fp(new Ty(100)))));
    }

    public UserProfileUpdate<? extends Pp> withValueIfUndefined(double d) {
        return new UserProfileUpdate<>(new Hp(this.a.a(), d, new Ep(), new Kp(new Fp(new Ty(100)))));
    }

    public UserProfileUpdate<? extends Pp> withValueReset() {
        return new UserProfileUpdate<>(new Jp(1, this.a.a(), new Ep(), new Fp(new Ty(100))));
    }
}
