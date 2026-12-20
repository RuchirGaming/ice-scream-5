package com.yandex.metrica.profile;

import com.yandex.metrica.impl.ob.C1362az;
import com.yandex.metrica.impl.ob.Ep;
import com.yandex.metrica.impl.ob.Fp;
import com.yandex.metrica.impl.ob.Ty;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Attribute {
    public static BirthDateAttribute birthDate() {
        return new BirthDateAttribute();
    }

    public static BooleanAttribute customBoolean(String str) {
        return new BooleanAttribute(str, new Ep(), new Fp(new Ty(100)));
    }

    public static CounterAttribute customCounter(String str) {
        return new CounterAttribute(str, new Ep(), new Fp(new Ty(100)));
    }

    public static NumberAttribute customNumber(String str) {
        return new NumberAttribute(str, new Ep(), new Fp(new Ty(100)));
    }

    public static StringAttribute customString(String str) {
        return new StringAttribute(str, new C1362az(200, "String attribute \"" + str + "\""), new Ep(), new Fp(new Ty(100)));
    }

    public static GenderAttribute gender() {
        return new GenderAttribute();
    }

    public static NameAttribute name() {
        return new NameAttribute();
    }

    public static NotificationsEnabledAttribute notificationsEnabled() {
        return new NotificationsEnabledAttribute();
    }
}
