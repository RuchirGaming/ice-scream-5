package com.yandex.metrica.impl.ob;

import android.app.AlarmManager;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Ih implements InterfaceC1629ky<AlarmManager> {
    final /* synthetic */ Jh a;

    Ih(Jh jh) {
        this.a = jh;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1629ky
    public void a(AlarmManager alarmManager) throws Throwable {
        Jh jh = this.a;
        alarmManager.cancel(jh.b(jh.a));
    }
}
