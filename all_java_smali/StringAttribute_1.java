package com.yandex.metrica.profile;

import com.yandex.metrica.impl.ob.Ap;
import com.yandex.metrica.impl.ob.Dp;
import com.yandex.metrica.impl.ob.InterfaceC1416cz;
import com.yandex.metrica.impl.ob.InterfaceC1960xp;
import com.yandex.metrica.impl.ob.Iz;
import com.yandex.metrica.impl.ob.Jp;
import com.yandex.metrica.impl.ob.Kp;
import com.yandex.metrica.impl.ob.Mp;
import com.yandex.metrica.impl.ob.Pp;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class StringAttribute {
    private final InterfaceC1416cz<String> a;
    private final Dp b;

    StringAttribute(String str, InterfaceC1416cz<String> interfaceC1416cz, Iz<String> iz, InterfaceC1960xp interfaceC1960xp) {
        this.b = new Dp(str, iz, interfaceC1960xp);
        this.a = interfaceC1416cz;
    }

    public UserProfileUpdate<? extends Pp> withValue(String str) {
        return new UserProfileUpdate<>(new Mp(this.b.a(), str, this.a, this.b.b(), new Ap(this.b.c())));
    }

    public UserProfileUpdate<? extends Pp> withValueIfUndefined(String str) {
        return new UserProfileUpdate<>(new Mp(this.b.a(), str, this.a, this.b.b(), new Kp(this.b.c())));
    }

    public UserProfileUpdate<? extends Pp> withValueReset() {
        return new UserProfileUpdate<>(new Jp(0, this.b.a(), this.b.b(), this.b.c()));
    }
}
