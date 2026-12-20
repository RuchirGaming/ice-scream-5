package com.yandex.metrica.profile;

import com.yandex.metrica.impl.ob.Pp;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class UserProfile {
    private final List<UserProfileUpdate<? extends Pp>> a;

    public static class Builder {
        private final LinkedList<UserProfileUpdate<? extends Pp>> a = new LinkedList<>();

        Builder() {
        }

        public Builder apply(UserProfileUpdate<? extends Pp> userProfileUpdate) {
            this.a.add(userProfileUpdate);
            return this;
        }

        public UserProfile build() {
            return new UserProfile(this.a);
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public List<UserProfileUpdate<? extends Pp>> getUserProfileUpdates() {
        return this.a;
    }

    private UserProfile(List<UserProfileUpdate<? extends Pp>> list) {
        this.a = Collections.unmodifiableList(list);
    }
}
