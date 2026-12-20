package com.yandex.metrica.profile;

import com.yandex.metrica.impl.ob.Ap;
import com.yandex.metrica.impl.ob.Bz;
import com.yandex.metrica.impl.ob.Dp;
import com.yandex.metrica.impl.ob.Jp;
import com.yandex.metrica.impl.ob.Kp;
import com.yandex.metrica.impl.ob.Lp;
import com.yandex.metrica.impl.ob.Mp;
import com.yandex.metrica.impl.ob.Pp;
import com.yandex.metrica.impl.ob.Vy;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class GenderAttribute {
    private final Dp a = new Dp("appmetrica_gender", new Bz(), new Lp());

    public enum Gender {
        MALE("M"),
        FEMALE("F"),
        OTHER("O");

        private final String mStringValue;

        Gender(String str) {
            this.mStringValue = str;
        }

        public String getStringValue() {
            return this.mStringValue;
        }
    }

    GenderAttribute() {
    }

    public UserProfileUpdate<? extends Pp> withValue(Gender gender) {
        return new UserProfileUpdate<>(new Mp(this.a.a(), gender.getStringValue(), new Vy(), this.a.b(), new Ap(this.a.c())));
    }

    public UserProfileUpdate<? extends Pp> withValueIfUndefined(Gender gender) {
        return new UserProfileUpdate<>(new Mp(this.a.a(), gender.getStringValue(), new Vy(), this.a.b(), new Kp(this.a.c())));
    }

    public UserProfileUpdate<? extends Pp> withValueReset() {
        return new UserProfileUpdate<>(new Jp(0, this.a.a(), this.a.b(), this.a.c()));
    }
}
