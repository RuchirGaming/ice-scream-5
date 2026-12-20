package com.yandex.metrica.impl.ob;

import com.yandex.metrica.profile.UserProfile;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.rr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1806rr implements Runnable {
    final /* synthetic */ UserProfile a;
    final /* synthetic */ Gr b;

    RunnableC1806rr(Gr gr, UserProfile userProfile) {
        this.b = gr;
        this.a = userProfile;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.h().reportUserProfile(this.a);
    }
}
