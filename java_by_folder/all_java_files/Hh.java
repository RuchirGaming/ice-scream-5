package com.yandex.metrica.impl.ob;

import android.app.AlarmManager;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Hh implements InterfaceC1629ky<AlarmManager> {
    final /* synthetic */ long a;
    final /* synthetic */ Jh b;

    Hh(Jh jh, long j) {
        this.b = jh;
        this.a = j;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1629ky
    public void a(AlarmManager alarmManager) throws Throwable {
        Jh jh = this.b;
        alarmManager.set(3, this.b.c.c() + this.a, jh.b(jh.a));
    }
}
