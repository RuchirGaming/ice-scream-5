package com.yandex.metrica.impl.ob;

import com.yandex.metrica.profile.UserProfile;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Iq implements Runnable {
    final /* synthetic */ UserProfile a;
    final /* synthetic */ Sq b;

    Iq(Sq sq, UserProfile userProfile) {
        this.b = sq;
        this.a = userProfile;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.b().reportUserProfile(this.a);
    }
}
