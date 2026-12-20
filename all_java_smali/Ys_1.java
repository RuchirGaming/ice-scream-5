package com.yandex.metrica.impl.ob;

import com.yandex.metrica.profile.UserProfile;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Ys implements Hs {
    final /* synthetic */ UserProfile a;
    final /* synthetic */ C1463et b;

    Ys(C1463et c1463et, UserProfile userProfile) {
        this.b = c1463et;
        this.a = userProfile;
    }

    @Override // com.yandex.metrica.impl.ob.Hs
    public void a(Ja ja) {
        ja.reportUserProfile(this.a);
    }
}
