package com.yandex.metrica.profile;

import com.yandex.metrica.impl.ob.Ap;
import com.yandex.metrica.impl.ob.C2012zp;
import com.yandex.metrica.impl.ob.Dp;
import com.yandex.metrica.impl.ob.InterfaceC1960xp;
import com.yandex.metrica.impl.ob.Iz;
import com.yandex.metrica.impl.ob.Jp;
import com.yandex.metrica.impl.ob.Kp;
import com.yandex.metrica.impl.ob.Pp;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class BooleanAttribute {
    private final Dp a;

    BooleanAttribute(String str, Iz<String> iz, InterfaceC1960xp interfaceC1960xp) {
        this.a = new Dp(str, iz, interfaceC1960xp);
    }

    public UserProfileUpdate<? extends Pp> withValue(boolean z) {
        return new UserProfileUpdate<>(new C2012zp(this.a.a(), z, this.a.b(), new Ap(this.a.c())));
    }

    public UserProfileUpdate<? extends Pp> withValueIfUndefined(boolean z) {
        return new UserProfileUpdate<>(new C2012zp(this.a.a(), z, this.a.b(), new Kp(this.a.c())));
    }

    public UserProfileUpdate<? extends Pp> withValueReset() {
        return new UserProfileUpdate<>(new Jp(3, this.a.a(), this.a.b(), this.a.c()));
    }
}
